package com.ss.android.ugc.aweme.social.camera.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class SocialCameraCreationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SocialCameraCreationType[] $VALUES;
    public static final SocialCameraCreationType AI_SHOOT;
    public static final SocialCameraCreationType DEFAULT;
    public static final SocialCameraCreationType FOLLOW_SHOOT;
    public static final SocialCameraCreationType MAIN_SHOOT;
    public static final SocialCameraCreationType SCHEME;
    public static final SocialCameraCreationType TEXT;

    public static EnumEntries<SocialCameraCreationType> getEntries() {
        return $ENTRIES;
    }

    public static SocialCameraCreationType[] values() {
        return (SocialCameraCreationType[]) $VALUES.clone();
    }

    static {
        SocialCameraCreationType socialCameraCreationType = new SocialCameraCreationType("DEFAULT", 0);
        DEFAULT = socialCameraCreationType;
        SocialCameraCreationType socialCameraCreationType2 = new SocialCameraCreationType("MAIN_SHOOT", 1);
        MAIN_SHOOT = socialCameraCreationType2;
        SocialCameraCreationType socialCameraCreationType3 = new SocialCameraCreationType("FOLLOW_SHOOT", 2);
        FOLLOW_SHOOT = socialCameraCreationType3;
        SocialCameraCreationType socialCameraCreationType4 = new SocialCameraCreationType("AI_SHOOT", 3);
        AI_SHOOT = socialCameraCreationType4;
        SocialCameraCreationType socialCameraCreationType5 = new SocialCameraCreationType("TEXT", 4);
        TEXT = socialCameraCreationType5;
        SocialCameraCreationType socialCameraCreationType6 = new SocialCameraCreationType("SCHEME", 5);
        SCHEME = socialCameraCreationType6;
        SocialCameraCreationType[] socialCameraCreationTypeArr = {socialCameraCreationType, socialCameraCreationType2, socialCameraCreationType3, socialCameraCreationType4, socialCameraCreationType5, socialCameraCreationType6};
        $VALUES = socialCameraCreationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(socialCameraCreationTypeArr);
    }

    public static SocialCameraCreationType valueOf(String str) {
        return (SocialCameraCreationType) Enum.valueOf(SocialCameraCreationType.class, str);
    }

    public SocialCameraCreationType(String str, int i) {
    }
}
