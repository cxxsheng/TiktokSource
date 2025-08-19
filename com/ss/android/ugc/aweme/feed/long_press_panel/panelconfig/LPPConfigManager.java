package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig;

import X.C1091280eOZ;
import X.C1091340eOf;
import X.C1091350eOg;
import X.InterfaceC1091370eOi;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfigV2;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.ConfigModuleRepoResult;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigTipsRepo;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes18.dex */
public final class LPPConfigManager {
    public static boolean LJ;
    public static Map<String, Boolean> LJI;
    public static String LJII;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(567));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(419));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(420));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(421));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(150));

    public static LPPConfigTipsRepo LIZ() {
        return (LPPConfigTipsRepo) LIZLLL.getValue();
    }

    public static CoroutineScope LIZJ() {
        return (CoroutineScope) LJFF.getValue();
    }

    public static void LJFF() {
        LJII = null;
        BuildersKt__Builders_commonKt.launch$default(LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LPPConfigManager$storeSharePanelFeedGuideShown$1(null), 2, null);
    }

    public static void LJII() {
        BuildersKt__Builders_commonKt.launch$default(LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LPPConfigManager$storeSpeedCapsuleGuideShown$1(null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ() {
        /*
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfigV2.LIZIZ
            java.lang.Object r0 = r1.getValue()
            X.0eOh r0 = (X.C1091360eOh) r0
            boolean r0 = r0.LIZ()
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L27
            java.lang.Object r0 = r1.getValue()
            X.0eOh r0 = (X.C1091360eOh) r0
            java.lang.String[] r1 = r0.LIZJ()
            if (r1 != 0) goto L1e
            java.lang.String[] r1 = new java.lang.String[r2]
        L1e:
            java.lang.String r0 = "common"
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 == 0) goto L27
        L26:
            return r3
        L27:
            java.lang.String r0 = "homepage_hot"
            boolean r0 = com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfigV2.LIZLLL(r0)
            if (r0 != 0) goto L26
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager.LIZIZ():boolean");
    }

    static {
        if (!LJ) {
            LJ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LPPConfigManager init, v2: ");
            sb.append(LIZIZ());
            C1091280eOZ.LIZ(StringBuilderCache.release(sb));
            if (LIZIZ()) {
                BuildersKt__Builders_commonKt.launch$default(LIZJ(), null, null, new LPPConfigManager$onInit$1(null), 3, null);
            }
            BuildersKt__Builders_commonKt.launch$default(LIZJ(), null, null, new LPPConfigManager$onInit$2(null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(LIZJ(), null, null, new LPPConfigManager$onInit$3(null), 3, null);
        }
    }

    public static void LJI(String tipsId) {
        Intrinsics.checkNotNullParameter(tipsId, "tipsId");
        BuildersKt__Builders_commonKt.launch$default(LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LPPConfigManager$storeShownTipsId$1(tipsId, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x03ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r23) {
        /*
            Method dump skipped, instructions count: 1633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager.LIZLLL(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams):void");
    }

    public static void LJIIIIZZ(LPPModuleStruct configTips, int i) {
        Intrinsics.checkNotNullParameter(configTips, "configTips");
        BuildersKt__Builders_commonKt.launch$default(LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LPPConfigManager$storeTipsAction$1(configTips, i, null), 2, null);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    public static void LJ(ConfigModuleRepoResult.ResultType resultType, LongPressPanelParams longPressPanelParams, boolean z) {
        InterfaceC1091370eOi interfaceC1091370eOi;
        String strLIZIZ = longPressPanelParams.LIZIZ();
        boolean zLIZ = LPPFunctionConfigV2.LIZ(strLIZIZ);
        if (zLIZ) {
            interfaceC1091370eOi = (C1091350eOg) LIZJ.getValue();
        } else {
            interfaceC1091370eOi = (C1091340eOf) LIZIZ.getValue();
        }
        if (!interfaceC1091370eOi.LJFF(strLIZIZ) && !interfaceC1091370eOi.LJI(strLIZIZ)) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = interfaceC1091370eOi.LIZIZ(strLIZIZ);
            BuildersKt__Builders_commonKt.launch$default(LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LPPConfigManager$requestLatestConfig$1(z, objectRef, resultType, strLIZIZ, zLIZ, interfaceC1091370eOi, null), 2, null);
        }
    }
}
