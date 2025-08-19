package com.ss.android.ugc.aweme.social.camera.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class SocialCameraFlowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SocialCameraFlowType[] $VALUES;
    public static final SocialCameraFlowType AI_SHOOT;
    public static final SocialCameraFlowType DEFAULT;
    public static final SocialCameraFlowType FOLLOW_SHOOT;
    public static final SocialCameraFlowType MAIN_SHOOT;
    public static final SocialCameraFlowType TEXT;

    public static EnumEntries<SocialCameraFlowType> getEntries() {
        return $ENTRIES;
    }

    public static SocialCameraFlowType[] values() {
        return (SocialCameraFlowType[]) $VALUES.clone();
    }

    static {
        SocialCameraFlowType socialCameraFlowType = new SocialCameraFlowType("DEFAULT", 0);
        DEFAULT = socialCameraFlowType;
        SocialCameraFlowType socialCameraFlowType2 = new SocialCameraFlowType("MAIN_SHOOT", 1);
        MAIN_SHOOT = socialCameraFlowType2;
        SocialCameraFlowType socialCameraFlowType3 = new SocialCameraFlowType("FOLLOW_SHOOT", 2);
        FOLLOW_SHOOT = socialCameraFlowType3;
        SocialCameraFlowType socialCameraFlowType4 = new SocialCameraFlowType("AI_SHOOT", 3);
        AI_SHOOT = socialCameraFlowType4;
        SocialCameraFlowType socialCameraFlowType5 = new SocialCameraFlowType("TEXT", 4);
        TEXT = socialCameraFlowType5;
        SocialCameraFlowType[] socialCameraFlowTypeArr = {socialCameraFlowType, socialCameraFlowType2, socialCameraFlowType3, socialCameraFlowType4, socialCameraFlowType5};
        $VALUES = socialCameraFlowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(socialCameraFlowTypeArr);
    }

    public static SocialCameraFlowType valueOf(String str) {
        return (SocialCameraFlowType) Enum.valueOf(SocialCameraFlowType.class, str);
    }

    public SocialCameraFlowType(String str, int i) {
    }
}
