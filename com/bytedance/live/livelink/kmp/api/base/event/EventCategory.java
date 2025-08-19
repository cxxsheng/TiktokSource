package com.bytedance.live.livelink.kmp.api.base.event;

/* loaded from: classes8.dex */
public enum EventCategory {
    RTC_ENGINE_MANAGER("rtc_engine_manager"),
    RTC_ROOM_MANAGER("rtc_room_manager"),
    LINK_MANAGER("link_manager"),
    RTC_ENGINE_EVENT("rtc_engine_event_handler"),
    RTC_ENGINE_EVENT_EX("rtc_engine_event_handler_ex"),
    RTC_ROOM_EVENT("rtc_room_event_handler"),
    RTC_ROOM_EVENT_EX("rtc_room_event_handler_ex"),
    RTC_MIXER_EVENT("rtc_mixer_event_handler"),
    RTC_WTN_STREAM_EVENT("rtc_wtn_stream_event_handler"),
    LINK_USER_MANAGER("link_user_manager"),
    VIDEO_MANAGER("video_manager"),
    AUDIO_MANAGER("audio_manager"),
    SEI_MANAGER("sei_manager");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    EventCategory(String str) {
        this.value = str;
    }
}
