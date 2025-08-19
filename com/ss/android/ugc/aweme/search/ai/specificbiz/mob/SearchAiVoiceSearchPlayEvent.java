package com.ss.android.ugc.aweme.search.ai.specificbiz.mob;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiVoiceSearchPlayEvent extends SearchAiVoiceEvent<SearchAiVoiceSearchPlayEvent> {
    public final long LJJIFFI;

    public SearchAiVoiceSearchPlayEvent() {
        super("ai_voice_search_play");
        this.LJJIFFI = System.currentTimeMillis();
    }

    public final SearchAiVoiceSearchPlayCancelEvent LJLJLJ() {
        SearchAiVoiceSearchPlayCancelEvent searchAiVoiceSearchPlayCancelEvent = new SearchAiVoiceSearchPlayCancelEvent();
        searchAiVoiceSearchPlayCancelEvent.LJJIJIIJI((String) ((HashMap) this.LJIILIIL).get("enter_from"));
        searchAiVoiceSearchPlayCancelEvent.LJJJLZIJ((String) ((HashMap) this.LJIILIIL).get("enter_method"));
        searchAiVoiceSearchPlayCancelEvent.LJJJLL((String) ((HashMap) this.LJIILIIL).get("enter_from_second"));
        searchAiVoiceSearchPlayCancelEvent.LJJIJIL((String) ((HashMap) this.LJIILIIL).get("group_id"));
        searchAiVoiceSearchPlayCancelEvent.LJJZ((String) ((HashMap) this.LJIILIIL).get("search_keyword"));
        searchAiVoiceSearchPlayCancelEvent.LJJLL((String) ((HashMap) this.LJIILIIL).get("search_id"));
        searchAiVoiceSearchPlayCancelEvent.LJJI("search_session_id", (String) ((HashMap) this.LJIILIIL).get("search_session_id"));
        Intrinsics.checkNotNull(searchAiVoiceSearchPlayCancelEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiVoiceEvent");
        searchAiVoiceSearchPlayCancelEvent.LJLJL((String) ((HashMap) this.LJIILIIL).get("voice_scene"));
        return searchAiVoiceSearchPlayCancelEvent;
    }
}
