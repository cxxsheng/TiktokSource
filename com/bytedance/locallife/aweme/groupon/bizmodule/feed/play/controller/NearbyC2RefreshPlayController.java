package com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.controller;

import X.C1793080weV;
import X.C979780bUj;
import X.C979800bUl;
import X.C989900bl3;
import X.InterfaceC972570bJ6;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.bizmodule.c2feed.NearbyDualAbManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2RefreshPlayController implements InterfaceC972570bJ6 {
    public static final NearbyC2RefreshPlayController LIZ = new NearbyC2RefreshPlayController();

    @Group(isDefault = true)
    public static final C979780bUj LIZIZ;
    public static final C979780bUj LIZJ;
    public static AffectScene LIZLLL;
    public static final C1793080weV LJ;
    public static final C1793080weV LJFF;

    @Override // X.InterfaceC972570bJ6
    public final void LIZ() {
        LIZJ(AffectScene.RESUME);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AffectScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AffectScene[] $VALUES;
        public static final AffectScene NONE;
        public static final AffectScene REFRESH;
        public static final AffectScene RESUME;
        public static final AffectScene SCROLL;

        public static EnumEntries<AffectScene> getEntries() {
            return $ENTRIES;
        }

        public static AffectScene[] values() {
            return (AffectScene[]) $VALUES.clone();
        }

        static {
            AffectScene affectScene = new AffectScene("REFRESH", 0);
            REFRESH = affectScene;
            AffectScene affectScene2 = new AffectScene("SCROLL", 1);
            SCROLL = affectScene2;
            AffectScene affectScene3 = new AffectScene("RESUME", 2);
            RESUME = affectScene3;
            AffectScene affectScene4 = new AffectScene("NONE", 3);
            NONE = affectScene4;
            AffectScene[] affectSceneArr = {affectScene, affectScene2, affectScene3, affectScene4};
            $VALUES = affectSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(affectSceneArr);
        }

        public static AffectScene valueOf(String str) {
            return (AffectScene) Enum.valueOf(AffectScene.class, str);
        }

        public AffectScene(String str, int i) {
        }
    }

    @Override // X.InterfaceC972570bJ6
    public final boolean LIZIZ() {
        C979780bUj c979780bUj;
        if (LIZLLL != AffectScene.REFRESH) {
            return true;
        }
        C979800bUl c979800bUlLJI = C989900bl3.LJI(NearbyPageType.TAB_NEARBY);
        if (c979800bUlLJI != null && (c979780bUj = c979800bUlLJI.LIZIZ) != null && (LJ.LIZIZ() <= c979780bUj.LIZ() || (c979780bUj = LIZIZ) != null)) {
            return c979780bUj.LIZIZ();
        }
        int iLIZIZ = LJFF.LIZIZ();
        C979780bUj c979780bUj2 = LIZJ;
        if (iLIZIZ > c979780bUj2.LIZ()) {
            c979780bUj2 = LIZIZ;
        }
        return c979780bUj2.LIZIZ();
    }

    static {
        C979780bUj c979780bUj;
        C979780bUj c979780bUj2 = new C979780bUj(true, UserPublishActiveness.INVALID_VALUE);
        LIZIZ = c979780bUj2;
        NearbyDualAbManager nearbyDualAbManagerLIZ = NearbyDualAbManager.LJIIL.LIZ(NearbyPageType.TAB_NEARBY, true);
        if (nearbyDualAbManagerLIZ != null && (c979780bUj = (C979780bUj) nearbyDualAbManagerLIZ.LJIIIZ.getValue()) != null && c979780bUj.LIZIZ()) {
            c979780bUj2 = c979780bUj;
        }
        LIZJ = c979780bUj2;
        LIZLLL = AffectScene.NONE;
        LJ = new C1793080weV(0);
        LJFF = new C1793080weV(0);
    }

    public static void LIZJ(AffectScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == AffectScene.RESUME) {
            return;
        }
        LIZLLL = scene;
    }
}
