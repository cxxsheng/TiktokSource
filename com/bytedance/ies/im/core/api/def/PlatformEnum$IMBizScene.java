package com.bytedance.ies.im.core.api.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlatformEnum$IMBizScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlatformEnum$IMBizScene[] $VALUES;
    public static final PlatformEnum$IMBizScene ENTER_CHAT_ROOM;
    public static final PlatformEnum$IMBizScene ENTER_IM_SEARCH;
    public static final PlatformEnum$IMBizScene ENTER_SESSION_LIST;
    public static final PlatformEnum$IMBizScene ENTER_SHARE_PANEL;

    public static EnumEntries<PlatformEnum$IMBizScene> getEntries() {
        return $ENTRIES;
    }

    public static PlatformEnum$IMBizScene[] values() {
        return (PlatformEnum$IMBizScene[]) $VALUES.clone();
    }

    static {
        PlatformEnum$IMBizScene platformEnum$IMBizScene = new PlatformEnum$IMBizScene("ENTER_SESSION_LIST", 0);
        ENTER_SESSION_LIST = platformEnum$IMBizScene;
        PlatformEnum$IMBizScene platformEnum$IMBizScene2 = new PlatformEnum$IMBizScene("ENTER_SHARE_PANEL", 1);
        ENTER_SHARE_PANEL = platformEnum$IMBizScene2;
        PlatformEnum$IMBizScene platformEnum$IMBizScene3 = new PlatformEnum$IMBizScene("ENTER_CHAT_ROOM", 2);
        ENTER_CHAT_ROOM = platformEnum$IMBizScene3;
        PlatformEnum$IMBizScene platformEnum$IMBizScene4 = new PlatformEnum$IMBizScene("ENTER_IM_SEARCH", 3);
        ENTER_IM_SEARCH = platformEnum$IMBizScene4;
        PlatformEnum$IMBizScene[] platformEnum$IMBizSceneArr = {platformEnum$IMBizScene, platformEnum$IMBizScene2, platformEnum$IMBizScene3, platformEnum$IMBizScene4};
        $VALUES = platformEnum$IMBizSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(platformEnum$IMBizSceneArr);
    }

    public static PlatformEnum$IMBizScene valueOf(String str) {
        return (PlatformEnum$IMBizScene) Enum.valueOf(PlatformEnum$IMBizScene.class, str);
    }

    public PlatformEnum$IMBizScene(String str, int i) {
    }
}
