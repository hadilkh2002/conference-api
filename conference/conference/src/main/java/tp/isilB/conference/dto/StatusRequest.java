package tp.isilB.conference.dto;

import tp.isilB.conference.entities.ConferenceStatus;

public record StatusRequest(Long editorId, ConferenceStatus status) {
}