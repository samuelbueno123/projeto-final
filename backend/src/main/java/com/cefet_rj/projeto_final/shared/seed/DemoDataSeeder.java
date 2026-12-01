package com.cefet_rj.projeto_final.shared.seed;

import com.cefet_rj.projeto_final.announcements.entities.Announcement;
import com.cefet_rj.projeto_final.announcements.entities.AnnouncementRead;
import com.cefet_rj.projeto_final.announcements.repositories.AnnouncementReadRepository;
import com.cefet_rj.projeto_final.announcements.repositories.AnnouncementRepository;
import com.cefet_rj.projeto_final.assemblies.entities.AssemblyParticipant;
import com.cefet_rj.projeto_final.assemblies.entities.AssemblyTopic;
import com.cefet_rj.projeto_final.assemblies.entities.AssemblyVote;
import com.cefet_rj.projeto_final.assemblies.entities.CondominiumAssembly;
import com.cefet_rj.projeto_final.assemblies.repositories.AssemblyParticipantRepository;
import com.cefet_rj.projeto_final.assemblies.repositories.AssemblyTopicRepository;
import com.cefet_rj.projeto_final.assemblies.repositories.AssemblyVoteRepository;
import com.cefet_rj.projeto_final.assemblies.repositories.CondominiumAssemblyRepository;
import com.cefet_rj.projeto_final.billing.entities.BillingPlan;
import com.cefet_rj.projeto_final.billing.entities.CondominiumSubscription;
import com.cefet_rj.projeto_final.billing.enums.BillingCycle;
import com.cefet_rj.projeto_final.billing.enums.SubscriptionStatus;
import com.cefet_rj.projeto_final.billing.repositories.BillingPlanRepository;
import com.cefet_rj.projeto_final.billing.repositories.CondominiumSubscriptionRepository;
import com.cefet_rj.projeto_final.community.entities.*;
import com.cefet_rj.projeto_final.community.repositories.*;
import com.cefet_rj.projeto_final.condominiums.entities.*;
import com.cefet_rj.projeto_final.condominiums.enums.MembershipStatus;
import com.cefet_rj.projeto_final.condominiums.enums.ResidentType;
import com.cefet_rj.projeto_final.condominiums.enums.SectorStructuralType;
import com.cefet_rj.projeto_final.condominiums.repositories.*;
import com.cefet_rj.projeto_final.financial.entities.BudgetForecast;
import com.cefet_rj.projeto_final.financial.entities.CondominiumExpense;
import com.cefet_rj.projeto_final.financial.repositories.BudgetForecastRepository;
import com.cefet_rj.projeto_final.financial.repositories.CondominiumExpenseRepository;
import com.cefet_rj.projeto_final.maintenance.entities.*;
import com.cefet_rj.projeto_final.maintenance.repositories.*;
import com.cefet_rj.projeto_final.manager.entities.UnitPayment;
import com.cefet_rj.projeto_final.manager.enums.UnitPaymentStatus;
import com.cefet_rj.projeto_final.manager.repositories.UnitPaymentRepository;
import com.cefet_rj.projeto_final.notifications.entities.Notification;
import com.cefet_rj.projeto_final.notifications.enums.NotificationType;
import com.cefet_rj.projeto_final.notifications.repositories.NotificationRepository;
import com.cefet_rj.projeto_final.packages.entities.Package;
import com.cefet_rj.projeto_final.packages.enums.PackageStatus;
import com.cefet_rj.projeto_final.packages.history.entities.PackageHistory;
import com.cefet_rj.projeto_final.packages.history.enums.PackageHistoryActorType;
import com.cefet_rj.projeto_final.packages.history.repositories.PackageHistoryRepository;
import com.cefet_rj.projeto_final.packages.repositories.PackageRepository;
import com.cefet_rj.projeto_final.reservations.entities.CommonArea;
import com.cefet_rj.projeto_final.reservations.entities.Reservation;
import com.cefet_rj.projeto_final.reservations.enums.ReservationStatus;
import com.cefet_rj.projeto_final.reservations.repositories.CommonAreaRepository;
import com.cefet_rj.projeto_final.reservations.repositories.ReservationRepository;
import com.cefet_rj.projeto_final.shared.observability.entities.AuditLog;
import com.cefet_rj.projeto_final.shared.observability.repositories.AuditLogRepository;
import com.cefet_rj.projeto_final.users.entities.Role;
import com.cefet_rj.projeto_final.users.entities.User;
import com.cefet_rj.projeto_final.users.repositories.RoleRepository;
import com.cefet_rj.projeto_final.users.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
@Profile({"dev", "demo"})
@Order(2)
@RequiredArgsConstructor
@Slf4j
public class DemoDataSeeder implements CommandLineRunner {

    private static final String DEMO_PASSWORD = "12345678";

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final BillingPlanRepository billingPlanRepository;
    private final CondominiumSubscriptionRepository subscriptionRepository;
    private final CondominiumRepository condominiumRepository;
    private final SectorRepository sectorRepository;
    private final UnitRepository unitRepository;
    private final MembershipRepository membershipRepository;
    private final ResidentRepository residentRepository;
    private final PackageRepository packageRepository;
    private final PackageHistoryRepository packageHistoryRepository;
    private final CommonAreaRepository commonAreaRepository;
    private final ReservationRepository reservationRepository;
    private final AnnouncementRepository announcementRepository;
    private final AnnouncementReadRepository announcementReadRepository;
    private final NotificationRepository notificationRepository;
    private final UnitPaymentRepository unitPaymentRepository;
    private final CondominiumExpenseRepository expenseRepository;
    private final BudgetForecastRepository budgetForecastRepository;
    private final CondominiumAssemblyRepository assemblyRepository;
    private final AssemblyTopicRepository assemblyTopicRepository;
    private final AssemblyParticipantRepository assemblyParticipantRepository;
    private final AssemblyVoteRepository assemblyVoteRepository;
    private final SupplierRepository supplierRepository;
    private final MaintenanceEquipmentRepository equipmentRepository;
    private final MaintenanceOrderRepository maintenanceOrderRepository;
    private final MaintenanceChecklistRepository checklistRepository;
    private final ServiceContractRepository serviceContractRepository;
    private final OccurrenceTicketRepository ticketRepository;
    private final VisitorAccessRepository visitorAccessRepository;
    private final GuestEntryRepository guestEntryRepository;
    private final VehicleRepository vehicleRepository;
    private final ParkingSpotRepository parkingSpotRepository;
    private final PetRepository petRepository;
    private final PollRepository pollRepository;
    private final PollOptionRepository pollOptionRepository;
    private final PollVoteRepository pollVoteRepository;
    private final ClassifiedAdRepository classifiedAdRepository;
    private final LostFoundItemRepository lostFoundItemRepository;
    private final LostFoundMessageRepository lostFoundMessageRepository;
    private final CondominiumDocumentRepository documentRepository;
    private final DoormanChatMessageRepository doormanChatRepository;
    private final ConciergeShiftLogRepository shiftLogRepository;
    private final KeyRegistryEntryRepository keyRegistryRepository;
    private final SmartLockerCompartmentRepository lockerRepository;
    private final MovingRequestRepository movingRequestRepository;
    private final RenovationRequestRepository renovationRequestRepository;
    private final CondominiumInfractionRepository infractionRepository;
    private final EmergencyAlertRepository emergencyAlertRepository;
    private final UtilityReadingRepository utilityReadingRepository;
    private final EventGuestListRepository eventGuestListRepository;
    private final AuditLogRepository auditLogRepository;

    @Override
    @Transactional
    public void run(String... args) {
        String encodedPassword = passwordEncoder.encode(DEMO_PASSWORD);

        userRepository.findByEmail("admin@ancora.com").ifPresent(admin -> {
            admin.setPassword(encodedPassword);
            userRepository.save(admin);
        });

        if (userRepository.findByEmail("sindico@demo.com").isPresent()) {
            condominiumRepository.findAll().forEach(this::ensureSubscriptionExists);
            log.info("[DemoDataSeeder] Dados de demonstração já existem. Senha admin sincronizada.");
            return;
        }

        log.info("[DemoDataSeeder] Gerando dados mockados completos para demonstração (senha padrão: 12345678)...");

        Role roleManager = roleRepository.findByAuthority("ROLE_MANAGER");
        Role roleDoorman = roleRepository.findByAuthority("ROLE_DOORMAN");
        Role roleResident = roleRepository.findByAuthority("ROLE_RESIDENT");

        // 1. USUÁRIOS
        User sindico1 = createUser("Carlos", "Mendes", "sindico@demo.com", encodedPassword, roleManager);
        User sindico2 = createUser("Fernanda", "Oliveira", "sindico2@demo.com", encodedPassword, roleManager);
        User porteiro1 = createUser("João", "Silva", "porteiro@demo.com", encodedPassword, roleDoorman);
        User porteiro2 = createUser("Marcos", "Souza", "porteiro2@demo.com", encodedPassword, roleDoorman);
        User morador1 = createUser("Ana", "Paula", "morador1@demo.com", encodedPassword, roleResident);
        User morador2 = createUser("Bruno", "Costa", "morador2@demo.com", encodedPassword, roleResident);
        User morador3 = createUser("Camila", "Santos", "morador3@demo.com", encodedPassword, roleResident);
        User morador4 = createUser("Diego", "Ferreira", "morador4@demo.com", encodedPassword, roleResident);
        User morador5 = createUser("Elena", "Rodrigues", "morador5@demo.com", encodedPassword, roleResident);
        User morador6 = createUser("Felipe", "Almeida", "morador6@demo.com", encodedPassword, roleResident);

        // 2. PLANOS E CONDOMÍNIOS
        List<BillingPlan> plans = billingPlanRepository.findAll();
        BillingPlan planBasic = plans.isEmpty() ? null : plans.get(0);
        BillingPlan planPro = plans.size() > 1 ? plans.get(1) : planBasic;
        BillingPlan planEnterprise = plans.size() > 2 ? plans.get(2) : planPro;

        Condominium condo1 = createCondominium("Residencial Jardim das Palmeiras", "Av. das Américas, 4500 - Barra da Tijuca, RJ", planEnterprise, true);
        Condominium condo2 = createCondominium("Condomínio Parque das Águas", "Rua Marquês de Paraná, 120 - Niterói, RJ", planPro, true);
        Condominium condo3 = createCondominium("Edifício Horizonte Azul", "Av. Atlântica, 2100 - Copacabana, RJ", planBasic, true);

        ensureSubscriptionExists(condo1);
        ensureSubscriptionExists(condo2);
        ensureSubscriptionExists(condo3);

        // 3. SETORES E UNIDADES
        Sector c1BlocoA = createSector("Bloco A", SectorStructuralType.BLOCK, condo1);
        Sector c1BlocoB = createSector("Bloco B", SectorStructuralType.BLOCK, condo1);
        Sector c2TorreNorte = createSector("Torre Norte", SectorStructuralType.BLOCK, condo2);
        Sector c3Unico = createSector("Torre Única", SectorStructuralType.BLOCK, condo3);

        Unit u101 = createUnit("101", c1BlocoA);
        Unit u102 = createUnit("102", c1BlocoA);
        Unit u201 = createUnit("201", c1BlocoA);
        Unit u202 = createUnit("202", c1BlocoB);
        Unit u301 = createUnit("301", c1BlocoB);
        Unit uC2_101 = createUnit("101", c2TorreNorte);
        Unit uC3_101 = createUnit("101", c3Unico);

        // 4. MEMBERSHIPS & RESIDENTS
        createMembership(sindico1, condo1, roleManager, MembershipStatus.ACTIVE, null);
        createMembership(sindico2, condo2, roleManager, MembershipStatus.ACTIVE, null);
        createMembership(sindico1, condo3, roleManager, MembershipStatus.ACTIVE, null);
        createMembership(porteiro1, condo1, roleDoorman, MembershipStatus.ACTIVE, null);
        createMembership(porteiro2, condo2, roleDoorman, MembershipStatus.ACTIVE, null);

        createMembership(morador1, condo1, roleResident, MembershipStatus.ACTIVE, u101);
        createMembership(morador2, condo1, roleResident, MembershipStatus.ACTIVE, u102);
        createMembership(morador3, condo1, roleResident, MembershipStatus.ACTIVE, u201);
        createMembership(morador4, condo1, roleResident, MembershipStatus.ACTIVE, u202);
        createMembership(morador5, condo1, roleResident, MembershipStatus.PENDING, u301);
        createMembership(morador6, condo2, roleResident, MembershipStatus.ACTIVE, uC2_101);
        createMembership(morador1, condo3, roleResident, MembershipStatus.ACTIVE, uC3_101);

        createResident(morador1, u101, ResidentType.OWNER);
        createResident(morador2, u102, ResidentType.TENANT);
        createResident(morador3, u201, ResidentType.OWNER);
        createResident(morador4, u202, ResidentType.OWNER);
        createResident(morador6, uC2_101, ResidentType.OWNER);
        createResident(morador1, uC3_101, ResidentType.OWNER);

        // 5. ENCOMENDAS E HISTÓRICO
        Package pkg1 = createPackage("Amazon Brasil - Caixa Média", PackageStatus.RECEIVED, u101, morador1);
        createPackage("Mercado Livre - Envelope", PackageStatus.NOTIFIED, u102, morador2);
        Package pkg3 = createPackage("iFood / Farmácia", PackageStatus.PICKED_UP, u201, morador3);
        createPackageHistory(pkg1, null, PackageStatus.RECEIVED, porteiro1, PackageHistoryActorType.USER, "Encomenda recebida na portaria");
        createPackageHistory(pkg3, PackageStatus.RECEIVED, PackageStatus.PICKED_UP, morador3, PackageHistoryActorType.USER, "Encomenda retirada pelo morador");

        // 6. ÁREAS COMUNS E RESERVAS
        CommonArea salao = createCommonArea("Salão de Festas Principal", "Capacidade para 80 pessoas, com cozinha equipada e som.", 80, condo1);
        CommonArea churrasqueira = createCommonArea("Espaço Gourmet & Churrasqueira", "Área coberta com churrasqueira a carvão e chopeira.", 25, condo1);
        createCommonArea("Academia Fitness", "Equipamentos aeróbicos e musculação.", 15, condo1);

        Reservation res1 = createReservation(salao, morador1, LocalDateTime.now().plusDays(5).withHour(18).withMinute(0), LocalDateTime.now().plusDays(5).withHour(23).withMinute(0), ReservationStatus.CONFIRMED, "Aniversário de 30 anos");
        createReservation(churrasqueira, morador2, LocalDateTime.now().plusDays(10).withHour(12).withMinute(0), LocalDateTime.now().plusDays(10).withHour(17).withMinute(0), ReservationStatus.PENDING, "Almoço de família");
        createReservation(salao, morador3, LocalDateTime.now().minusDays(4).withHour(19).withMinute(0), LocalDateTime.now().minusDays(4).withHour(22).withMinute(0), ReservationStatus.CONFIRMED, "Confraternização");

        // 7. COMUNICADOS E LEITURAS
        Announcement ann1 = createAnnouncement("Manutenção Preventiva dos Elevadores", "Informamos que na próxima quarta-feira das 09h às 12h o elevador social do Bloco A passará por manutenção.", condo1, sindico1);
        createAnnouncement("Assembleia Geral Ordinária 2026", "Convocamos todos os condôminos para a AGO que ocorrerá no Salão de Festas e também por votação online.", condo1, sindico1);
        createAnnouncementRead(ann1, morador1);

        // 8. NOTIFICAÇÕES
        createNotification(morador1, condo1, NotificationType.PACKAGE_RECEIVED, "Nova Encomenda", "Você recebeu uma encomenda da Amazon Brasil na portaria.");
        createNotification(morador1, condo1, NotificationType.RESERVATION, "Reserva Confirmada", "Sua reserva no Salão de Festas Principal foi confirmada.");
        createNotification(sindico1, condo1, NotificationType.ANNOUNCEMENT, "Nova Ocorrência", "Morador da unidade 102 abriu um chamado sobre iluminação.");

        // 9. FINANCEIRO
        createUnitPayment(u101, new BigDecimal("850.00"), LocalDate.now().minusDays(5), UnitPaymentStatus.PAID, "Taxa Condominial - Mês Atual", sindico1);
        createUnitPayment(u102, new BigDecimal("850.00"), LocalDate.now().plusDays(10), UnitPaymentStatus.PENDING, "Taxa Condominial - Mês Atual", sindico1);
        createUnitPayment(u201, new BigDecimal("850.00"), LocalDate.now().minusDays(15), UnitPaymentStatus.OVERDUE, "Taxa Condominial - Mês Anterior", sindico1);

        createExpense(condo1, "Conta de Energia Elétrica (Áreas Comuns)", "UTILITIES", new BigDecimal("4250.80"), LocalDate.now().minusDays(3));
        createExpense(condo1, "Manutenção Mensal de Elevadores", "MAINTENANCE", new BigDecimal("3100.00"), LocalDate.now().minusDays(7));
        createExpense(condo1, "Serviço de Jardinagem e Paisagismo", "CLEANING", new BigDecimal("1800.00"), LocalDate.now().minusDays(12));

        createBudgetForecast(condo1, LocalDate.now().getYear(), LocalDate.now().getMonthValue(), new BigDecimal("45000.00"), new BigDecimal("42300.00"));

        // 10. ASSEMBLEIAS E VOTAÇÕES
        CondominiumAssembly assembly = createAssembly(condo1, "AGO 2026 - Prestação de Contas e Obras", "Aprovação de contas de 2025 e reforma da fachada.", "OPEN");
        AssemblyTopic topic1 = createAssemblyTopic(assembly, "Aprovação da Prestação de Contas 2025", "Votação para aprovação do balanço financeiro.");
        createAssemblyTopic(assembly, "Instalação de Energia Solar nas Áreas Comuns", "Investimento estimado em R$ 65.000,00.");
        AssemblyParticipant part1 = createAssemblyParticipant(assembly, morador1, u101);
        createAssemblyVote(topic1, part1, "IN_FAVOR");

        // 11. MANUTENÇÃO E FORNECEDORES
        Supplier supplier1 = createSupplier(condo1, "ElevaTech Manutenções Ltda", "12.345.678/0001-90", "(21) 99999-1111", "contato@elevatech.com.br");
        MaintenanceEquipment equip1 = createEquipment(condo1, "Elevador Social Bloco A", "Atlas Schindler", "Bloco A - Hall");
        createMaintenanceOrder(condo1, equip1, supplier1, "Troca de cabos e lubrificação", "HIGH", "IN_PROGRESS");
        createChecklist(condo1, "Inspeção Semanal Casa de Bombas", "Verificar pressão e vazamentos", "COMPLETED", sindico1);
        createServiceContract(condo1, supplier1, "Contrato Anual de Manutenção de Elevadores", new BigDecimal("3100.00"));

        // 12. COMUNIDADE E PORTARIA
        createTicket(condo1, u102, morador2, "Lâmpada queimada no corredor do 1º andar", "A lâmpada próximo ao apartamento 102 está piscando e apagou.", "OPEN");
        createTicket(condo1, u201, morador3, "Vazamento na garagem G1", "Pequeno gotejamento próximo à vaga 12.", "IN_PROGRESS");

        createVisitorAccess(condo1, u101, morador1, "Lucas Pereira", "123.456.789-00", "GUEST", "Visita familiar");
        EventGuestList guestList = createEventGuestList(condo1, res1, morador1, "Lista Aniversário 30 anos");
        createGuestEntry(guestList, "Mariana Lima", "987.654.321-00");
        createVehicle(condo1, u101, morador1, "Honda Civic", "Prata", "RIO2A26");
        createParkingSpot(condo1, u101, "G1-01", "CAR");
        createPet(condo1, u101, morador1, "Thor", "DOG", "Golden Retriever");

        Poll poll = createPoll(condo1, sindico1, "Qual cor você prefere para a nova pintura da fachada?");
        PollOption opt1 = createPollOption(poll, "Cinza Urbano com Branco");
        createPollOption(poll, "Bege Areia Clássico");
        createPollVote(poll, opt1, morador1);

        createClassifiedAd(condo1, morador2, "Bicicleta Aro 29 seminova", "Pouco uso, acompanha capacete.", new BigDecimal("950.00"));
        LostFoundItem lf = createLostFoundItem(condo1, porteiro1, "Chaveiro com 3 chaves", "Encontrado próximo à portaria principal.");
        createLostFoundMessage(lf, morador1, "Acredito que seja meu! Vou passar na portaria para confirmar.");

        createDocument(condo1, sindico1, "Regimento Interno 2026", "REGULATION", "https://exemplo.com/regimento-2026.pdf");
        createDoormanChat(condo1, morador1, porteiro1, "Boa tarde João, o entregador da Amazon já chegou?");
        createShiftLog(condo1, porteiro1, "Plantão tranquilo. Recebidas 12 encomendas e liberado acesso da manutenção de elevadores.");
        createKeyRegistry(condo1, "Chave Casa de Máquinas", "Portaria Central", porteiro1);
        createLocker(condo1, "ARM-01", true, pkg1);
        createMovingRequest(condo1, u202, morador4, LocalDate.now().plusDays(12), "Entrada de móveis pela manhã");
        createRenovationRequest(condo1, u101, morador1, "Troca de piso da cozinha", LocalDate.now().plusDays(15), LocalDate.now().plusDays(25));
        createInfraction(condo1, u201, sindico1, "Som alto após às 22h", new BigDecimal("250.00"));
        createEmergencyAlert(condo1, morador3, u201, "Princípio de curto-circuito no quadro de luz");
        createUtilityReading(condo1, u101, "WATER", new BigDecimal("14.5"), LocalDate.now().minusDays(2));

        // 13. LOGS DE AUDITORIA (WORM)
        createAuditLog("AUTH", "LOGIN_SUCCESS", "INFO", "admin@ancora.com", "AUTHENTICATE", "User", "1", condo1.getId(), condo1.getName(), "SUCCESS", "Login administrativo realizado com sucesso");
        createAuditLog("ADMIN_OP", "CONDO_CREATED", "INFO", "admin@ancora.com", "CREATE", "Condominium", condo1.getId().toString(), condo1.getId(), condo1.getName(), "SUCCESS", "Condomínio de demonstração provisionado");
        createAuditLog("SECURITY", "ROLE_ASSIGNED", "WARN", "sindico@demo.com", "GRANT_ROLE", "Membership", "1", condo1.getId(), condo1.getName(), "SUCCESS", "Acesso de portaria concedido");
        createAuditLog("SYSTEM", "DEMO_SEED_COMPLETED", "INFO", "SYSTEM", "SEED", "Database", "ALL", null, null, "SUCCESS", "Carga completa de dados mockados concluída");

        log.info("[DemoDataSeeder] Dados de demonstração gerados com sucesso!");
    }

    private User createUser(String first, String last, String email, String encodedPwd, Role role) {
        User u = new User();
        u.setFirstName(first);
        u.setLastName(last);
        u.setEmail(email);
        u.setPassword(encodedPwd);
        if (role != null) u.addRole(role);
        return userRepository.save(u);
    }

    private Condominium createCondominium(String name, String address, BillingPlan plan, boolean active) {
        Condominium c = new Condominium();
        c.setName(name);
        c.setAddress(address);
        c.setBillingPlan(plan);
        c.setIsActive(active);
        c.setPlanSelected(true);
        return condominiumRepository.save(c);
    }

    private void ensureSubscriptionExists(Condominium condo) {
        if (condo == null || condo.getId() == null || condo.getBillingPlan() == null) {
            return;
        }
        if (subscriptionRepository.findByCondominiumId(condo.getId()).isPresent()) {
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        CondominiumSubscription sub = new CondominiumSubscription();
        sub.setCondominium(condo);
        sub.setBillingPlan(condo.getBillingPlan());
        sub.setStatus(Boolean.TRUE.equals(condo.getIsActive()) ? SubscriptionStatus.ACTIVE : SubscriptionStatus.SUSPENDED);
        sub.setBillingCycle(BillingCycle.MONTHLY);
        sub.setStartedAt(now);
        sub.setCurrentPeriodStart(now);
        sub.setCurrentPeriodEnd(now.plusMonths(1));
        sub.setAutoRenew(Boolean.TRUE);
        sub.setUpdatedAt(now);
        subscriptionRepository.save(sub);
    }

    private Sector createSector(String name, SectorStructuralType type, Condominium condo) {
        Sector s = new Sector();
        s.setName(name);
        s.setStructuralType(type);
        s.setCondominium(condo);
        return sectorRepository.save(s);
    }

    private Unit createUnit(String identifier, Sector sector) {
        Unit u = new Unit();
        u.setIdentifier(identifier);
        u.setSector(sector);
        return unitRepository.save(u);
    }

    private void createMembership(User user, Condominium condo, Role role, MembershipStatus status, Unit unit) {
        Membership m = new Membership();
        m.setUser(user);
        m.setCondominium(condo);
        m.setRole(role);
        m.setStatus(status);
        m.setRequestedUnit(unit);
        m.setHasSeenWelcome(true);
        membershipRepository.save(m);
    }

    private void createResident(User user, Unit unit, ResidentType type) {
        Resident r = new Resident();
        r.setUser(user);
        r.setUnit(unit);
        r.setType(type);
        residentRepository.save(r);
    }

    private Package createPackage(String desc, PackageStatus status, Unit unit, User recipient) {
        Package p = new Package();
        p.setDescription(desc);
        p.setStatus(status);
        p.setUnit(unit);
        p.setRecipient(recipient);
        p.setReceivedAt(LocalDateTime.now().minusHours(4));
        return packageRepository.save(p);
    }

    private void createPackageHistory(Package pkg, PackageStatus prev, PackageStatus next, User actor, PackageHistoryActorType actorType, String notes) {
        PackageHistory h = new PackageHistory();
        h.setPackageEntity(pkg);
        h.setPreviousStatus(prev);
        h.setNewStatus(next);
        h.setPerformedBy(actor);
        h.setActorType(actorType);
        h.setPerformedAt(LocalDateTime.now());
        h.setNotes(notes);
        packageHistoryRepository.save(h);
    }

    private CommonArea createCommonArea(String name, String desc, int capacity, Condominium condo) {
        CommonArea a = new CommonArea();
        a.setName(name);
        a.setDescription(desc);
        a.setCapacity(capacity);
        a.setCondominium(condo);
        return commonAreaRepository.save(a);
    }

    private Reservation createReservation(CommonArea area, User user, LocalDateTime start, LocalDateTime end, ReservationStatus status, String notes) {
        Reservation r = new Reservation();
        r.setCommonArea(area);
        r.setReservedBy(user);
        r.setStartAt(start);
        r.setEndAt(end);
        r.setStatus(status);
        r.setNotes(notes);
        r.setCreatedAt(LocalDateTime.now());
        return reservationRepository.save(r);
    }

    private Announcement createAnnouncement(String title, String content, Condominium condo, User author) {
        Announcement a = new Announcement();
        a.setTitle(title);
        a.setContent(content);
        a.setCondominium(condo);
        a.setCreatedBy(author);
        a.setCreatedAt(LocalDateTime.now().minusDays(1));
        a.setActive(true);
        return announcementRepository.save(a);
    }

    private void createAnnouncementRead(Announcement ann, User user) {
        AnnouncementRead r = new AnnouncementRead();
        r.setAnnouncement(ann);
        r.setUser(user);
        r.setReadAt(LocalDateTime.now());
        announcementReadRepository.save(r);
    }

    private void createNotification(User user, Condominium condo, NotificationType type, String title, String message) {
        Notification n = new Notification();
        n.setRecipient(user);
        n.setCondominiumId(condo.getId());
        n.setCondominiumName(condo.getName());
        n.setType(type);
        n.setTitle(title);
        n.setMessage(message);
        n.setRead(false);
        n.setCreatedAt(LocalDateTime.now());
        notificationRepository.save(n);
    }

    private void createUnitPayment(Unit unit, BigDecimal amount, LocalDate dueDate, UnitPaymentStatus status, String desc, User updatedBy) {
        UnitPayment p = new UnitPayment();
        p.setUnit(unit);
        p.setAmount(amount);
        p.setDueDate(dueDate);
        p.setStatus(status);
        p.setInvoiceTitle(desc);
        p.setUpdatedAt(LocalDateTime.now());
        p.setUpdatedBy(updatedBy);
        unitPaymentRepository.save(p);
    }

    private void createExpense(Condominium condo, String desc, String category, BigDecimal amount, LocalDate date) {
        CondominiumExpense e = new CondominiumExpense();
        e.setCondominium(condo);
        e.setDescription(desc);
        e.setCategory(category);
        e.setAmount(amount);
        e.setDueDate(date);
        expenseRepository.save(e);
    }

    private void createBudgetForecast(Condominium condo, int year, int month, BigDecimal plannedIncome, BigDecimal plannedExpense) {
        BudgetForecast b = new BudgetForecast();
        b.setCondominium(condo);
        b.setYear(year);
        b.setMonth(month);
        b.setCategory("MAINTENANCE");
        b.setBudgetedAmount(plannedExpense);
        b.setNotes("Previsão mensal de manutenção e custeio");
        budgetForecastRepository.save(b);
    }

    private CondominiumAssembly createAssembly(Condominium condo, String title, String desc, String status) {
        CondominiumAssembly a = new CondominiumAssembly();
        a.setCondominium(condo);
        a.setTitle(title);
        a.setDescription(desc);
        a.setStatus(status);
        a.setMeetingDate(LocalDateTime.now().plusDays(7));
        return assemblyRepository.save(a);
    }

    private AssemblyTopic createAssemblyTopic(CondominiumAssembly assembly, String title, String desc) {
        AssemblyTopic t = new AssemblyTopic();
        t.setAssembly(assembly);
        t.setTitle(title);
        t.setDescription(desc);
        return assemblyTopicRepository.save(t);
    }

    private AssemblyParticipant createAssemblyParticipant(CondominiumAssembly assembly, User user, Unit unit) {
        AssemblyParticipant p = new AssemblyParticipant();
        p.setAssembly(assembly);
        p.setUser(user);
        p.setUnit(unit);
        return assemblyParticipantRepository.save(p);
    }

    private void createAssemblyVote(AssemblyTopic topic, AssemblyParticipant participant, String choice) {
        AssemblyVote v = new AssemblyVote();
        v.setTopic(topic);
        v.setUser(participant.getUser());
        v.setUnit(participant.getUnit());
        v.setVoteChoice(choice);
        assemblyVoteRepository.save(v);
    }

    private Supplier createSupplier(Condominium condo, String name, String cnpj, String phone, String email) {
        Supplier s = new Supplier();
        s.setCondominium(condo);
        s.setCompanyName(name);
        s.setDocumentNumber(cnpj);
        s.setPhone(phone);
        s.setEmail(email);
        return supplierRepository.save(s);
    }

    private MaintenanceEquipment createEquipment(Condominium condo, String name, String brand, String location) {
        MaintenanceEquipment e = new MaintenanceEquipment();
        e.setCondominium(condo);
        e.setName(name);
        e.setManufacturer(brand);
        e.setLocation(location);
        e.setNextMaintenanceDate(LocalDate.now().plusDays(30));
        return equipmentRepository.save(e);
    }

    private void createMaintenanceOrder(Condominium condo, MaintenanceEquipment equip, Supplier supplier, String desc, String priority, String status) {
        MaintenanceOrder o = new MaintenanceOrder();
        o.setCondominium(condo);
        o.setEquipment(equip);
        o.setSupplier(supplier);
        o.setTitle("Manutenção " + equip.getName());
        o.setCategory("ELEVADORES");
        o.setContractorName(supplier.getCompanyName());
        o.setContractorContact(supplier.getPhone());
        o.setDescription(desc);
        o.setPriority(priority);
        o.setStatus(status);
        maintenanceOrderRepository.save(o);
    }

    private void createChecklist(Condominium condo, String title, String notes, String status, User user) {
        MaintenanceChecklist c = new MaintenanceChecklist();
        c.setCondominium(condo);
        c.setTitle(title);
        c.setGeneralNotes(notes);
        c.setStatus(status);
        c.setInspector(user);
        checklistRepository.save(c);
    }

    private void createServiceContract(Condominium condo, Supplier supplier, String title, BigDecimal monthlyValue) {
        ServiceContract c = new ServiceContract();
        c.setCondominium(condo);
        c.setSupplier(supplier);
        c.setTitle(title);
        c.setCategory("ELEVADORES");
        c.setMonthlyValue(monthlyValue);
        c.setStartDate(LocalDate.now().minusMonths(6));
        c.setEndDate(LocalDate.now().plusMonths(6));
        serviceContractRepository.save(c);
    }

    private void createTicket(Condominium condo, Unit unit, User reporter, String title, String desc, String status) {
        OccurrenceTicket t = new OccurrenceTicket();
        t.setCondominium(condo);
        t.setUnit(unit);
        t.setAuthor(reporter);
        t.setCategory("MANUTENCAO");
        t.setTitle(title);
        t.setDescription(desc);
        t.setStatus(status);
        ticketRepository.save(t);
    }

    private void createVisitorAccess(Condominium condo, Unit unit, User resident, String name, String doc, String type, String reason) {
        VisitorAccess v = new VisitorAccess();
        v.setCondominium(condo);
        v.setUnit(unit);
        v.setResident(resident);
        v.setVisitorName(name);
        v.setDocumentNumber(doc);
        v.setVisitorType(type);
        v.setAccessCode("VIS-2026-001");
        v.setNotes(reason);
        visitorAccessRepository.save(v);
    }

    private EventGuestList createEventGuestList(Condominium condo, Reservation res, User owner, String title) {
        EventGuestList g = new EventGuestList();
        g.setCondominium(condo);
        g.setReservation(res);
        g.setHost(owner);
        g.setEventTitle(title);
        g.setEventDate(res.getStartAt());
        return eventGuestListRepository.save(g);
    }

    private void createGuestEntry(EventGuestList list, String name, String doc) {
        GuestEntry g = new GuestEntry();
        g.setGuestList(list);
        g.setGuestName(name);
        g.setDocumentNumber(doc);
        guestEntryRepository.save(g);
    }

    private void createVehicle(Condominium condo, Unit unit, User owner, String model, String color, String plate) {
        Vehicle v = new Vehicle();
        v.setCondominium(condo);
        v.setUnit(unit);
        v.setOwner(owner);
        v.setBrandModel(model);
        v.setColor(color);
        v.setLicensePlate(plate);
        vehicleRepository.save(v);
    }

    private void createParkingSpot(Condominium condo, Unit unit, String code, String type) {
        ParkingSpot p = new ParkingSpot();
        p.setCondominium(condo);
        p.setUnit(unit);
        p.setCode(code);
        p.setSpotType(type);
        parkingSpotRepository.save(p);
    }

    private void createPet(Condominium condo, Unit unit, User owner, String name, String species, String breed) {
        Pet p = new Pet();
        p.setCondominium(condo);
        p.setUnit(unit);
        p.setOwner(owner);
        p.setName(name);
        p.setSpecies(species);
        p.setBreed(breed);
        petRepository.save(p);
    }

    private Poll createPoll(Condominium condo, User creator, String question) {
        Poll p = new Poll();
        p.setCondominium(condo);
        p.setCreatedBy(creator);
        p.setTitle(question);
        p.setActive(true);
        return pollRepository.save(p);
    }

    private PollOption createPollOption(Poll poll, String text) {
        PollOption o = new PollOption();
        o.setPoll(poll);
        o.setLabel(text);
        return pollOptionRepository.save(o);
    }

    private void createPollVote(Poll poll, PollOption option, User voter) {
        PollVote v = new PollVote();
        v.setPoll(poll);
        v.setOption(option);
        v.setVoter(voter);
        pollVoteRepository.save(v);
    }

    private void createClassifiedAd(Condominium condo, User seller, String title, String desc, BigDecimal price) {
        ClassifiedAd ad = new ClassifiedAd();
        ad.setCondominium(condo);
        ad.setAuthor(seller);
        ad.setTitle(title);
        ad.setDescription(desc);
        ad.setPrice(price);
        classifiedAdRepository.save(ad);
    }

    private LostFoundItem createLostFoundItem(Condominium condo, User reporter, String title, String desc) {
        LostFoundItem item = new LostFoundItem();
        item.setCondominium(condo);
        item.setReportedBy(reporter);
        item.setTitle(title);
        item.setDescription(desc);
        return lostFoundItemRepository.save(item);
    }

    private void createLostFoundMessage(LostFoundItem item, User sender, String msg) {
        LostFoundMessage m = new LostFoundMessage();
        m.setItem(item);
        m.setSender(sender);
        m.setMessage(msg);
        lostFoundMessageRepository.save(m);
    }

    private void createDocument(Condominium condo, User uploader, String title, String category, String url) {
        CondominiumDocument d = new CondominiumDocument();
        d.setCondominium(condo);
        d.setCreatedBy(uploader);
        d.setTitle(title);
        d.setCategory(category);
        d.setContentOrUrl(url);
        documentRepository.save(d);
    }

    private void createDoormanChat(Condominium condo, User resident, User doorman, String msg) {
        DoormanChatMessage m = new DoormanChatMessage();
        m.setCondominium(condo);
        m.setSender(resident);
        m.setRecipient(doorman);
        m.setSenderRole("ROLE_RESIDENT");
        m.setMessage(msg);
        doormanChatRepository.save(m);
    }

    private void createShiftLog(Condominium condo, User doorman, String notes) {
        ConciergeShiftLog l = new ConciergeShiftLog();
        l.setCondominium(condo);
        l.setOutgoingDoorman(doorman);
        l.setShiftType("MORNING");
        l.setShiftDate(LocalDate.now());
        l.setOccurrencesSummary(notes);
        shiftLogRepository.save(l);
    }

    private void createKeyRegistry(Condominium condo, String keyName, String location, User custodian) {
        KeyRegistryEntry k = new KeyRegistryEntry();
        k.setCondominium(condo);
        k.setKeyCode("KEY-01");
        k.setDescription(keyName + " - " + location);
        k.setCheckedOutBy(custodian);
        keyRegistryRepository.save(k);
    }

    private void createLocker(Condominium condo, String code, boolean occupied, Package pkg) {
        SmartLockerCompartment l = new SmartLockerCompartment();
        l.setCondominium(condo);
        l.setCompartmentNumber(code);
        l.setPinCode("4829");
        l.setStatus(occupied ? "OCCUPIED" : "AVAILABLE");
        l.setUnit(pkg.getUnit());
        l.setRecipient(pkg.getRecipient());
        l.setDescription(pkg.getDescription());
        lockerRepository.save(l);
    }

    private void createMovingRequest(Condominium condo, Unit unit, User user, LocalDate date, String notes) {
        MovingRequest m = new MovingRequest();
        m.setCondominium(condo);
        m.setUnit(unit);
        m.setRequestedBy(user);
        m.setMovingDate(date);
        m.setNotes(notes);
        movingRequestRepository.save(m);
    }

    private void createRenovationRequest(Condominium condo, Unit unit, User user, String desc, LocalDate start, LocalDate end) {
        RenovationRequest r = new RenovationRequest();
        r.setCondominium(condo);
        r.setUnit(unit);
        r.setRequester(user);
        r.setTitle("Reforma Unidade " + unit.getIdentifier());
        r.setDescription(desc);
        r.setStartDate(start);
        r.setExpectedEndDate(end);
        renovationRequestRepository.save(r);
    }

    private void createInfraction(Condominium condo, Unit unit, User issuedBy, String reason, BigDecimal fine) {
        CondominiumInfraction i = new CondominiumInfraction();
        i.setCondominium(condo);
        i.setUnit(unit);
        i.setIssuedBy(issuedBy);
        i.setTitle("Notificação de Infração");
        i.setDescription(reason);
        i.setPenaltyAmount(fine);
        infractionRepository.save(i);
    }

    private void createEmergencyAlert(Condominium condo, User user, Unit unit, String message) {
        EmergencyAlert e = new EmergencyAlert();
        e.setCondominium(condo);
        e.setResident(user);
        e.setUnit(unit);
        e.setEmergencyType("OTHER");
        e.setDetails(message);
        emergencyAlertRepository.save(e);
    }

    private void createUtilityReading(Condominium condo, Unit unit, String type, BigDecimal value, LocalDate date) {
        UtilityReading r = new UtilityReading();
        r.setCondominium(condo);
        r.setUnit(unit);
        r.setUtilityType(type);
        r.setYear(date.getYear());
        r.setMonth(date.getMonthValue());
        r.setPreviousReading(new BigDecimal("100.00"));
        r.setCurrentReading(new BigDecimal("100.00").add(value));
        r.setConsumption(value);
        r.setReadingDate(date);
        utilityReadingRepository.save(r);
    }

    private void createAuditLog(String category, String eventType, String severity, String principal, String action,
                                String resourceType, String resourceId, Long condoId, String condoName, String outcome, String details) {
        AuditLog logEntry = new AuditLog();
        logEntry.setTimestamp(LocalDateTime.now().minusHours(1));
        logEntry.setCategory(category);
        logEntry.setEventType(eventType);
        logEntry.setSeverity(severity);
        logEntry.setPrincipal(principal);
        logEntry.setAction(action);
        logEntry.setResourceType(resourceType);
        logEntry.setResourceId(resourceId);
        logEntry.setCondominiumId(condoId);
        logEntry.setCondominiumName(condoName);
        logEntry.setOutcome(outcome);
        logEntry.setDetails(details);
        auditLogRepository.save(logEntry);
    }
}
