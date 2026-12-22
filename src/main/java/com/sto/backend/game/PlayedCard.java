package com.sto.backend.game;

/**
 * A card played in the {@link RoundPhase#CARDS} phase, public once the phase is over.
 *
 * @param targetId the player the card is aimed at (the player themselves for self cards)
 * @param voided   the card is used up but has no effect: a Peek card of a player who bets first
 *                 (a Peek target or the Open bet event's leader)
 */
public record PlayedCard(String playerId, Card card, String targetId, boolean voided) {

	public PlayedCard(String playerId, Card card, String targetId) {
		this(playerId, card, targetId, false);
	}

	PlayedCard asVoided() {
		return new PlayedCard(playerId, card, targetId, true);
	}
}
