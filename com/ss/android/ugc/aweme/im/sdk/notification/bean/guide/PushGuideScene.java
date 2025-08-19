package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class PushGuideScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PushGuideScene[] $VALUES;
    public static final PushGuideScene CHAT;
    public static final PushGuideScene CLOSE_FRIEND;
    public static final PushGuideScene DEFAULT;
    public static final PushGuideScene FIRST_CHAT;

    public static EnumEntries<PushGuideScene> getEntries() {
        return $ENTRIES;
    }

    public static PushGuideScene[] values() {
        return (PushGuideScene[]) $VALUES.clone();
    }

    static {
        PushGuideScene pushGuideScene = new PushGuideScene("DEFAULT", 0);
        DEFAULT = pushGuideScene;
        PushGuideScene pushGuideScene2 = new PushGuideScene("CHAT", 1);
        CHAT = pushGuideScene2;
        PushGuideScene pushGuideScene3 = new PushGuideScene("FIRST_CHAT", 2);
        FIRST_CHAT = pushGuideScene3;
        PushGuideScene pushGuideScene4 = new PushGuideScene("CLOSE_FRIEND", 3);
        CLOSE_FRIEND = pushGuideScene4;
        PushGuideScene[] pushGuideSceneArr = {pushGuideScene, pushGuideScene2, pushGuideScene3, pushGuideScene4};
        $VALUES = pushGuideSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pushGuideSceneArr);
    }

    public static PushGuideScene valueOf(String str) {
        return (PushGuideScene) Enum.valueOf(PushGuideScene.class, str);
    }

    public PushGuideScene(String str, int i) {
    }
}
