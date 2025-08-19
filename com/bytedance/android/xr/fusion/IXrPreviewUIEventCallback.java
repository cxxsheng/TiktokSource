package com.bytedance.android.xr.fusion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes31.dex */
public interface IXrPreviewUIEventCallback {
    void onPreviewUIEvent(int i, Object obj);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class XrPreviewUIEvent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ XrPreviewUIEvent[] $VALUES;
        public static final XrPreviewUIEvent CHAT_BUBBLE_CLICK;
        public static final XrPreviewUIEvent CLOSE_VOIP;
        public static final XrPreviewUIEvent FLOAT_WINDOW_UPDATE_SIZE;
        public static final XrPreviewUIEvent INVITE;
        public static final XrPreviewUIEvent PARTICIPANT_LIST;
        public static final XrPreviewUIEvent RECOVERY_FULL_SCREEN;
        public static final XrPreviewUIEvent SCREEN_CLICK;
        public static final XrPreviewUIEvent SHOW_IM_CHAT;
        public static final XrPreviewUIEvent VOLUME_CHANGE;
        public final int value;

        public static EnumEntries<XrPreviewUIEvent> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static XrPreviewUIEvent[] values() {
            return (XrPreviewUIEvent[]) $VALUES.clone();
        }

        static {
            XrPreviewUIEvent xrPreviewUIEvent = new XrPreviewUIEvent("SCREEN_CLICK", 0, 0);
            SCREEN_CLICK = xrPreviewUIEvent;
            XrPreviewUIEvent xrPreviewUIEvent2 = new XrPreviewUIEvent("INVITE", 1, 1);
            INVITE = xrPreviewUIEvent2;
            XrPreviewUIEvent xrPreviewUIEvent3 = new XrPreviewUIEvent("CHAT_BUBBLE_CLICK", 2, 2);
            CHAT_BUBBLE_CLICK = xrPreviewUIEvent3;
            XrPreviewUIEvent xrPreviewUIEvent4 = new XrPreviewUIEvent("CLOSE_VOIP", 3, 3);
            CLOSE_VOIP = xrPreviewUIEvent4;
            XrPreviewUIEvent xrPreviewUIEvent5 = new XrPreviewUIEvent("RECOVERY_FULL_SCREEN", 4, 4);
            RECOVERY_FULL_SCREEN = xrPreviewUIEvent5;
            XrPreviewUIEvent xrPreviewUIEvent6 = new XrPreviewUIEvent("SHOW_IM_CHAT", 5, 6);
            SHOW_IM_CHAT = xrPreviewUIEvent6;
            XrPreviewUIEvent xrPreviewUIEvent7 = new XrPreviewUIEvent("PARTICIPANT_LIST", 6, 7);
            PARTICIPANT_LIST = xrPreviewUIEvent7;
            XrPreviewUIEvent xrPreviewUIEvent8 = new XrPreviewUIEvent("VOLUME_CHANGE", 7, 8);
            VOLUME_CHANGE = xrPreviewUIEvent8;
            XrPreviewUIEvent xrPreviewUIEvent9 = new XrPreviewUIEvent("FLOAT_WINDOW_UPDATE_SIZE", 8, 100);
            FLOAT_WINDOW_UPDATE_SIZE = xrPreviewUIEvent9;
            XrPreviewUIEvent[] xrPreviewUIEventArr = {xrPreviewUIEvent, xrPreviewUIEvent2, xrPreviewUIEvent3, xrPreviewUIEvent4, xrPreviewUIEvent5, xrPreviewUIEvent6, xrPreviewUIEvent7, xrPreviewUIEvent8, xrPreviewUIEvent9};
            $VALUES = xrPreviewUIEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(xrPreviewUIEventArr);
        }

        public static XrPreviewUIEvent valueOf(String str) {
            return (XrPreviewUIEvent) Enum.valueOf(XrPreviewUIEvent.class, str);
        }

        public XrPreviewUIEvent(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
