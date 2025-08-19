package com.ss.android.ugc.aweme.feed.mensa.behavior.event;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class MensaEventPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MensaEventPriority[] $VALUES;
    public static final MensaEventPriority AD;
    public static final MensaEventPriority GUEST_MODE;
    public static final MensaEventPriority LONG_PRESS_PANEL;
    public static final MensaEventPriority LONG_VIDEO_PLUS;
    public static final MensaEventPriority MASK_LAYER;
    public static final MensaEventPriority ORIGIN;
    public static final MensaEventPriority PRIVACY_POLICY;
    public static final MensaEventPriority RECORD_CLICK;
    public static final MensaEventPriority RELATED_RECOMMEND;
    public static final MensaEventPriority RELATED_VIDEO;
    public static final MensaEventPriority SLIDE_ARTICLE;
    public static final MensaEventPriority SLIDE_PHOTO;
    public final int priority;

    public static EnumEntries<MensaEventPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static MensaEventPriority[] values() {
        return (MensaEventPriority[]) $VALUES.clone();
    }

    static {
        MensaEventPriority mensaEventPriority = new MensaEventPriority("RECORD_CLICK", 0, UserPublishActiveness.INVALID_VALUE);
        RECORD_CLICK = mensaEventPriority;
        MensaEventPriority mensaEventPriority2 = new MensaEventPriority("PRIVACY_POLICY", 1, 2147483646);
        PRIVACY_POLICY = mensaEventPriority2;
        MensaEventPriority mensaEventPriority3 = new MensaEventPriority("GUEST_MODE", 2, 2147483645);
        GUEST_MODE = mensaEventPriority3;
        MensaEventPriority mensaEventPriority4 = new MensaEventPriority("AD", 3, 10000);
        AD = mensaEventPriority4;
        MensaEventPriority mensaEventPriority5 = new MensaEventPriority("RELATED_RECOMMEND", 4, 5000);
        RELATED_RECOMMEND = mensaEventPriority5;
        MensaEventPriority mensaEventPriority6 = new MensaEventPriority("LONG_VIDEO_PLUS", 5, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        LONG_VIDEO_PLUS = mensaEventPriority6;
        MensaEventPriority mensaEventPriority7 = new MensaEventPriority("SLIDE_ARTICLE", 6, 1001);
        SLIDE_ARTICLE = mensaEventPriority7;
        MensaEventPriority mensaEventPriority8 = new MensaEventPriority("SLIDE_PHOTO", 7, 1000);
        SLIDE_PHOTO = mensaEventPriority8;
        MensaEventPriority mensaEventPriority9 = new MensaEventPriority("RELATED_VIDEO", 8, 950);
        RELATED_VIDEO = mensaEventPriority9;
        MensaEventPriority mensaEventPriority10 = new MensaEventPriority("MASK_LAYER", 9, 900);
        MASK_LAYER = mensaEventPriority10;
        MensaEventPriority mensaEventPriority11 = new MensaEventPriority("LONG_PRESS_PANEL", 10, 0);
        LONG_PRESS_PANEL = mensaEventPriority11;
        MensaEventPriority mensaEventPriority12 = new MensaEventPriority("ORIGIN", 11, Integer.MIN_VALUE);
        ORIGIN = mensaEventPriority12;
        MensaEventPriority[] mensaEventPriorityArr = {mensaEventPriority, mensaEventPriority2, mensaEventPriority3, mensaEventPriority4, mensaEventPriority5, mensaEventPriority6, mensaEventPriority7, mensaEventPriority8, mensaEventPriority9, mensaEventPriority10, mensaEventPriority11, mensaEventPriority12};
        $VALUES = mensaEventPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mensaEventPriorityArr);
    }

    public static MensaEventPriority valueOf(String str) {
        return (MensaEventPriority) Enum.valueOf(MensaEventPriority.class, str);
    }

    public MensaEventPriority(String str, int i, int i2) {
        this.priority = i2;
    }
}
