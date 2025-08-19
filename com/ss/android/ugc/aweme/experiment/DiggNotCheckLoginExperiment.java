package com.ss.android.ugc.aweme.experiment;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DiggNotCheckLoginExperiment {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(DiggNotCheckLoginScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes45.dex */
    public static final class DiggNotCheckLoginScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DiggNotCheckLoginScene[] $VALUES;
        public static final DiggNotCheckLoginScene DiggInComment;
        public static final DiggNotCheckLoginScene DiggInFeed;

        public static EnumEntries<DiggNotCheckLoginScene> getEntries() {
            return $ENTRIES;
        }

        public static DiggNotCheckLoginScene[] values() {
            return (DiggNotCheckLoginScene[]) $VALUES.clone();
        }

        static {
            DiggNotCheckLoginScene diggNotCheckLoginScene = new DiggNotCheckLoginScene("DiggInFeed", 0);
            DiggInFeed = diggNotCheckLoginScene;
            DiggNotCheckLoginScene diggNotCheckLoginScene2 = new DiggNotCheckLoginScene("DiggInComment", 1);
            DiggInComment = diggNotCheckLoginScene2;
            DiggNotCheckLoginScene[] diggNotCheckLoginSceneArr = {diggNotCheckLoginScene, diggNotCheckLoginScene2};
            $VALUES = diggNotCheckLoginSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(diggNotCheckLoginSceneArr);
        }

        public static DiggNotCheckLoginScene valueOf(String str) {
            return (DiggNotCheckLoginScene) Enum.valueOf(DiggNotCheckLoginScene.class, str);
        }

        public DiggNotCheckLoginScene(String str, int i) {
        }
    }

    public static String LIZ() {
        if (AccountProxyService.userService().isLogin()) {
            return "like_comment";
        }
        return "unlogin_like_comment";
    }

    public static String LIZIZ() {
        if (AccountProxyService.userService().isLogin()) {
            return "like_cancel";
        }
        return "unlogin_like_cancel";
    }

    public static String LIZJ() {
        if (AccountProxyService.userService().isLogin()) {
            return "like";
        }
        return "unlogin_like";
    }

    public static boolean LJ() {
        return !AccountProxyService.userService().isLogin();
    }

    public static boolean LJFF() {
        return !AccountProxyService.userService().isLogin();
    }
}
