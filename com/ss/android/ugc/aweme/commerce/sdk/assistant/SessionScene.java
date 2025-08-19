package com.ss.android.ugc.aweme.commerce.sdk.assistant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SessionScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SessionScene[] $VALUES;
    public static final SessionScene DEFAULT;
    public static final SessionScene GIFT;

    public static EnumEntries<SessionScene> getEntries() {
        return $ENTRIES;
    }

    public static SessionScene[] values() {
        return (SessionScene[]) $VALUES.clone();
    }

    static {
        SessionScene sessionScene = new SessionScene("DEFAULT", 0);
        DEFAULT = sessionScene;
        SessionScene sessionScene2 = new SessionScene("GIFT", 1);
        GIFT = sessionScene2;
        SessionScene[] sessionSceneArr = {sessionScene, sessionScene2};
        $VALUES = sessionSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sessionSceneArr);
    }

    public static SessionScene valueOf(String str) {
        return (SessionScene) Enum.valueOf(SessionScene.class, str);
    }

    public SessionScene(String str, int i) {
    }
}
