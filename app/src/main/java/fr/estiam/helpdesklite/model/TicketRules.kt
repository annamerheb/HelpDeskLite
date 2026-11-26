package fr.estiam.helpdesklite.model

object TicketRules {
    fun canTransition(from: Status, to: Status): Boolean =
        (from == Status.OPEN && to == Status.IN_PROGRESS) ||
            (from == Status.IN_PROGRESS && to == Status.RESOLVED)

    fun sortByPriority(tickets: List<SupportTicket>): List<SupportTicket> =
        tickets.sortedByDescending { it.priority.ordinal }
}
