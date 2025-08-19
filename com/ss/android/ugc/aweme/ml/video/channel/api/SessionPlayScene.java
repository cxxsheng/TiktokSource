package com.ss.android.ugc.aweme.ml.video.channel.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class SessionPlayScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SessionPlayScene[] $VALUES;
    public static final SessionPlayScene INNER_FLOW;
    public static final SessionPlayScene LANDSCAPE_FLOW;
    public static final SessionPlayScene OUT_FLOW;
    public static final SessionPlayScene RELATED_VIDEO;
    public static final SessionPlayScene UNKNOWN;

    public static EnumEntries<SessionPlayScene> getEntries() {
        return $ENTRIES;
    }

    public static SessionPlayScene[] values() {
        return (SessionPlayScene[]) $VALUES.clone();
    }

    static {
        SessionPlayScene sessionPlayScene = new SessionPlayScene("OUT_FLOW", 0);
        OUT_FLOW = sessionPlayScene;
        SessionPlayScene sessionPlayScene2 = new SessionPlayScene("INNER_FLOW", 1);
        INNER_FLOW = sessionPlayScene2;
        SessionPlayScene sessionPlayScene3 = new SessionPlayScene("LANDSCAPE_FLOW", 2);
        LANDSCAPE_FLOW = sessionPlayScene3;
        SessionPlayScene sessionPlayScene4 = new SessionPlayScene("RELATED_VIDEO", 3);
        RELATED_VIDEO = sessionPlayScene4;
        SessionPlayScene sessionPlayScene5 = new SessionPlayScene("UNKNOWN", 4);
        UNKNOWN = sessionPlayScene5;
        SessionPlayScene[] sessionPlaySceneArr = {sessionPlayScene, sessionPlayScene2, sessionPlayScene3, sessionPlayScene4, sessionPlayScene5};
        $VALUES = sessionPlaySceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sessionPlaySceneArr);
    }

    public static SessionPlayScene valueOf(String str) {
        return (SessionPlayScene) Enum.valueOf(SessionPlayScene.class, str);
    }

    public SessionPlayScene(String str, int i) {
    }
}
