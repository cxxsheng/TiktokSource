package com.bytedance.scx.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class SCXEventName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SCXEventName[] $VALUES;
    public static final SCXEventName ENGINE_READY = new SCXEventName("ENGINE_READY", 0);
    public static final SCXEventName UNITY_PROCESS_INITED = new SCXEventName("UNITY_PROCESS_INITED", 1);
    public static final SCXEventName UNITY_PROCESS_TRIM_MEMORY = new SCXEventName("UNITY_PROCESS_TRIM_MEMORY", 2);
    public static final SCXEventName UNITY_PROCESS_DIED = new SCXEventName("UNITY_PROCESS_DIED", 3);
    public static final SCXEventName UNITY_PROCESS_KILLED = new SCXEventName("UNITY_PROCESS_KILLED", 4);
    public static final SCXEventName UNITY_PROCESS_RUNNING = new SCXEventName("UNITY_PROCESS_RUNNING", 5);
    public static final SCXEventName UNITY_RESPONSE_LONG = new SCXEventName("UNITY_RESPONSE_LONG", 6);
    public static final SCXEventName AUTO_RESTART_UNITY_PROCESS = new SCXEventName("AUTO_RESTART_UNITY_PROCESS", 7);
    public static final SCXEventName XPLAY_QUEUE_FULL = new SCXEventName("XPLAY_QUEUE_FULL", 8);
    public static final SCXEventName XPLAY_QUEUE_START = new SCXEventName("XPLAY_QUEUE_START", 9);
    public static final SCXEventName XPLAY_QUEUE_UPDATE = new SCXEventName("XPLAY_QUEUE_UPDATE", 10);
    public static final SCXEventName XPLAY_QUEUE_READY = new SCXEventName("XPLAY_QUEUE_READY", 11);
    public static final SCXEventName XPLAY_QUEUE_ERROR = new SCXEventName("XPLAY_QUEUE_ERROR", 12);
    public static final SCXEventName XPLAY_QUEUE_EXIT = new SCXEventName("XPLAY_QUEUE_EXIT", 13);
    public static final SCXEventName XPLAY_VIDEO_STATE_CHANGE = new SCXEventName("XPLAY_VIDEO_STATE_CHANGE", 14);
    public static final SCXEventName XPLAY_AUD_UPSTREAM = new SCXEventName("XPLAY_AUD_UPSTREAM", 15);
    public static final SCXEventName XPLAY_REMOTE_VIDEO_ROTATION_CHANGED = new SCXEventName("XPLAY_REMOTE_VIDEO_ROTATION_CHANGED", 16);
    public static final SCXEventName XPLAY_DETECT_DELAY = new SCXEventName("XPLAY_DETECT_DELAY", 17);
    public static final SCXEventName XPLAY_PERFORMANCE_STATS = new SCXEventName("XPLAY_PERFORMANCE_STATS", 18);
    public static final SCXEventName XPLAY_NETWORK_DETECTION_RESULT = new SCXEventName("XPLAY_NETWORK_DETECTION_RESULT", 19);
    public static final SCXEventName XPLAY_NETWORK_DETECTION_STOP = new SCXEventName("XPLAY_NETWORK_DETECTION_STOP", 20);
    public static final SCXEventName XPLAY_NETWORK_QUALITY_FLUCTUATED = new SCXEventName("XPLAY_NETWORK_QUALITY_FLUCTUATED", 21);
    public static final SCXEventName XPLAY_EVENT_NETWORK_CHANGE = new SCXEventName("XPLAY_EVENT_NETWORK_CHANGE", 22);
    public static final SCXEventName XPLAY_CONNECTION_LOST = new SCXEventName("XPLAY_CONNECTION_LOST", 23);
    public static final SCXEventName XPLAY_RECONNECTION = new SCXEventName("XPLAY_RECONNECTION", 24);
    public static final SCXEventName XPLAY_RECONNECTION_FAIL = new SCXEventName("XPLAY_RECONNECTION_FAIL", 25);
    public static final SCXEventName XPLAY_CONNECTION_INTERRUPTED = new SCXEventName("XPLAY_CONNECTION_INTERRUPTED", 26);
    public static final SCXEventName XPLAY_STOP = new SCXEventName("XPLAY_STOP", 27);
    public static final SCXEventName XPLAY_PLAY = new SCXEventName("XPLAY_PLAY", 28);
    public static final SCXEventName XPLAY_PAUSE = new SCXEventName("XPLAY_PAUSE", 29);
    public static final SCXEventName XPLAY_GAME_EXIT = new SCXEventName("XPLAY_GAME_EXIT", 30);
    public static final SCXEventName XPLAY_GAME_CLOSE = new SCXEventName("XPLAY_GAME_CLOSE", 31);
    public static final SCXEventName XPLAY_TIME_DOWN_START = new SCXEventName("XPLAY_TIME_DOWN_START", 32);
    public static final SCXEventName XPLAY_TIME_DOWN_CALLBACK = new SCXEventName("XPLAY_TIME_DOWN_CALLBACK", 33);
    public static final SCXEventName XPLAY_TIME_UPDATE = new SCXEventName("XPLAY_TIME_UPDATE", 34);
    public static final SCXEventName XPLAY_TIME_OVER = new SCXEventName("XPLAY_TIME_OVER", 35);
    public static final SCXEventName XPLAY_FIRST_FRAME = new SCXEventName("XPLAY_FIRST_FRAME", 36);
    public static final SCXEventName XPLAY_FIRST_FRAME_TIMEOUT = new SCXEventName("XPLAY_FIRST_FRAME_TIMEOUT", 37);
    public static final SCXEventName XPLAY_TOKEN_EXPIRE = new SCXEventName("XPLAY_TOKEN_EXPIRE", 38);
    public static final SCXEventName XPLAY_INIT_CODE_FAILED = new SCXEventName("XPLAY_INIT_CODE_FAILED", 39);
    public static final SCXEventName XPLAY_INIT_FAILED = new SCXEventName("XPLAY_INIT_FAILED", 40);
    public static final SCXEventName XPLAY_INIT_SUCCESS = new SCXEventName("XPLAY_INIT_SUCCESS", 41);
    public static final SCXEventName XPLAY_REQ_INIT_SUCCESS = new SCXEventName("XPLAY_REQ_INIT_SUCCESS", 42);
    public static final SCXEventName XPLAY_PLAY_FAILED = new SCXEventName("XPLAY_PLAY_FAILED", 43);

    public static final /* synthetic */ SCXEventName[] $values() {
        return new SCXEventName[]{ENGINE_READY, UNITY_PROCESS_INITED, UNITY_PROCESS_TRIM_MEMORY, UNITY_PROCESS_DIED, UNITY_PROCESS_KILLED, UNITY_PROCESS_RUNNING, UNITY_RESPONSE_LONG, AUTO_RESTART_UNITY_PROCESS, XPLAY_QUEUE_FULL, XPLAY_QUEUE_START, XPLAY_QUEUE_UPDATE, XPLAY_QUEUE_READY, XPLAY_QUEUE_ERROR, XPLAY_QUEUE_EXIT, XPLAY_VIDEO_STATE_CHANGE, XPLAY_AUD_UPSTREAM, XPLAY_REMOTE_VIDEO_ROTATION_CHANGED, XPLAY_DETECT_DELAY, XPLAY_PERFORMANCE_STATS, XPLAY_NETWORK_DETECTION_RESULT, XPLAY_NETWORK_DETECTION_STOP, XPLAY_NETWORK_QUALITY_FLUCTUATED, XPLAY_EVENT_NETWORK_CHANGE, XPLAY_CONNECTION_LOST, XPLAY_RECONNECTION, XPLAY_RECONNECTION_FAIL, XPLAY_CONNECTION_INTERRUPTED, XPLAY_STOP, XPLAY_PLAY, XPLAY_PAUSE, XPLAY_GAME_EXIT, XPLAY_GAME_CLOSE, XPLAY_TIME_DOWN_START, XPLAY_TIME_DOWN_CALLBACK, XPLAY_TIME_UPDATE, XPLAY_TIME_OVER, XPLAY_FIRST_FRAME, XPLAY_FIRST_FRAME_TIMEOUT, XPLAY_TOKEN_EXPIRE, XPLAY_INIT_CODE_FAILED, XPLAY_INIT_FAILED, XPLAY_INIT_SUCCESS, XPLAY_REQ_INIT_SUCCESS, XPLAY_PLAY_FAILED};
    }

    public static EnumEntries<SCXEventName> getEntries() {
        return $ENTRIES;
    }

    public static SCXEventName[] values() {
        return (SCXEventName[]) $VALUES.clone();
    }

    static {
        SCXEventName[] sCXEventNameArr$values = $values();
        $VALUES = sCXEventNameArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sCXEventNameArr$values);
    }

    public static SCXEventName valueOf(String str) {
        return (SCXEventName) Enum.valueOf(SCXEventName.class, str);
    }

    public SCXEventName(String str, int i) {
    }
}
