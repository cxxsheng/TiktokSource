package com.ss.android.ugc.aweme.social.camera.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class SocialCameraFeatureType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SocialCameraFeatureType[] $VALUES;
    public static final SocialCameraFeatureType AI_SHOOT;
    public static final SocialCameraFeatureType DEFAULT;
    public static final SocialCameraFeatureType FOLLOW_SHOOT;
    public static final SocialCameraFeatureType MAIN_SHOOT;
    public static final SocialCameraFeatureType SCHEME;
    public static final SocialCameraFeatureType TEXT;

    public static EnumEntries<SocialCameraFeatureType> getEntries() {
        return $ENTRIES;
    }

    public static SocialCameraFeatureType[] values() {
        return (SocialCameraFeatureType[]) $VALUES.clone();
    }

    static {
        SocialCameraFeatureType socialCameraFeatureType = new SocialCameraFeatureType("DEFAULT", 0);
        DEFAULT = socialCameraFeatureType;
        SocialCameraFeatureType socialCameraFeatureType2 = new SocialCameraFeatureType("MAIN_SHOOT", 1);
        MAIN_SHOOT = socialCameraFeatureType2;
        SocialCameraFeatureType socialCameraFeatureType3 = new SocialCameraFeatureType("FOLLOW_SHOOT", 2);
        FOLLOW_SHOOT = socialCameraFeatureType3;
        SocialCameraFeatureType socialCameraFeatureType4 = new SocialCameraFeatureType("AI_SHOOT", 3);
        AI_SHOOT = socialCameraFeatureType4;
        SocialCameraFeatureType socialCameraFeatureType5 = new SocialCameraFeatureType("TEXT", 4);
        TEXT = socialCameraFeatureType5;
        SocialCameraFeatureType socialCameraFeatureType6 = new SocialCameraFeatureType("SCHEME", 5);
        SCHEME = socialCameraFeatureType6;
        SocialCameraFeatureType[] socialCameraFeatureTypeArr = {socialCameraFeatureType, socialCameraFeatureType2, socialCameraFeatureType3, socialCameraFeatureType4, socialCameraFeatureType5, socialCameraFeatureType6};
        $VALUES = socialCameraFeatureTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(socialCameraFeatureTypeArr);
    }

    public static SocialCameraFeatureType valueOf(String str) {
        return (SocialCameraFeatureType) Enum.valueOf(SocialCameraFeatureType.class, str);
    }

    public SocialCameraFeatureType(String str, int i) {
    }
}
