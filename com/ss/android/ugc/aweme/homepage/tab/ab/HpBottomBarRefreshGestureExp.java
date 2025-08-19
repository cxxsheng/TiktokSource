package com.ss.android.ugc.aweme.homepage.tab.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

@ABKey("hp_bottom_bar_refresh_gesture_exp")
/* loaded from: classes14.dex */
public final class HpBottomBarRefreshGestureExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(450));

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1BO1 LIZ() {
        /*
            kotlin.Lazy r8 = com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZ
            java.lang.Object r0 = r8.getValue()
            r1 = 0
            if (r0 == 0) goto La6
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry.LIZIZ()
            r6 = 0
            r3 = 1
            java.lang.String r2 = "homepage_hot_container"
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.api.IC2PreviewSettingService r0 = com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl.LJ()
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto Lad
            java.lang.String r0 = r0.currentShowTab()
        L27:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto Lb0
            r5 = 1
        L2e:
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2HomePageLongPressExp.LIZIZ()
            if (r0 == 0) goto Lab
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto La9
            java.lang.String r0 = r0.currentShowTab()
        L3e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto Lab
            r7 = 1
        L45:
            boolean r0 = com.ss.android.ugc.aweme.homepage.experiment.HomePageControllerExpr.LIZ()
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService r0 = com.ss.android.ugc.aweme.c2recommend.FeedC2RecommendServiceImpl.LIZ()
            boolean r0 = r0.showBottomEntrance()
            if (r0 != 0) goto La7
            r4 = 1
        L56:
            kotlin.Lazy r2 = com.ss.android.ugc.aweme.homepage.experiment.BottomTabHomeTabRefreshOptExp.LIZIZ
            java.lang.Object r0 = r2.getValue()
            X.0XXf r0 = (X.C854480XXf) r0
            int r0 = r0.LIZ()
            if (r0 == r3) goto L70
            java.lang.Object r0 = r2.getValue()
            X.0XXf r0 = (X.C854480XXf) r0
            int r0 = r0.LIZIZ()
            if (r0 != r3) goto L71
        L70:
            r6 = 1
        L71:
            X.1BMi r3 = X.C2207811BMi.LIZIZ
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enableC2FeedSwitchPreviewEntry: "
            r2.append(r0)
            r2.append(r5)
            java.lang.String r0 = ", enableHomePageController: "
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = ", enableBottomTabGesture: "
            r2.append(r0)
            r2.append(r6)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "HpBottomBarRefreshGestureExp"
            r3.LIZLLL(r0, r2)
            if (r5 != 0) goto La6
            if (r4 != 0) goto La6
            if (r6 != 0) goto La6
            if (r7 != 0) goto La6
            java.lang.Object r1 = r8.getValue()
            X.1BO1 r1 = (X.C1BO1) r1
        La6:
            return r1
        La7:
            r4 = 0
            goto L56
        La9:
            r0 = r1
            goto L3e
        Lab:
            r7 = 0
            goto L45
        Lad:
            r0 = r1
            goto L27
        Lb0:
            r5 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZ():X.1BO1");
    }

    public static boolean LIZIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (Intrinsics.areEqual("homepage_home", tabId) && LIZ() != null) {
            return true;
        }
        return false;
    }
}
