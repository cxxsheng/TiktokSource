package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PushCheckerScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PushCheckerScene[] $VALUES;
    public static final PushCheckerScene DEFAULT;
    public static final PushCheckerScene ST_NOTICE;

    public static EnumEntries<PushCheckerScene> getEntries() {
        return $ENTRIES;
    }

    public static PushCheckerScene[] values() {
        return (PushCheckerScene[]) $VALUES.clone();
    }

    static {
        PushCheckerScene pushCheckerScene = new PushCheckerScene("DEFAULT", 0);
        DEFAULT = pushCheckerScene;
        PushCheckerScene pushCheckerScene2 = new PushCheckerScene("ST_NOTICE", 1);
        ST_NOTICE = pushCheckerScene2;
        PushCheckerScene[] pushCheckerSceneArr = {pushCheckerScene, pushCheckerScene2};
        $VALUES = pushCheckerSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pushCheckerSceneArr);
    }

    public static PushCheckerScene valueOf(String str) {
        return (PushCheckerScene) Enum.valueOf(PushCheckerScene.class, str);
    }

    public PushCheckerScene(String str, int i) {
    }
}
