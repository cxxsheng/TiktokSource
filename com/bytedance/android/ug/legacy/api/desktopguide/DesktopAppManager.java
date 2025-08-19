package com.bytedance.android.ug.legacy.api.desktopguide;

import O.O;
import X.AbstractC1110330etI;
import X.AbstractC1110360etL;
import X.AbstractC1110410etQ;
import X.C01AL;
import X.C1110210et6;
import X.C1110260etB;
import X.C1110340etJ;
import X.C1110350etK;
import X.C1110420etR;
import X.C1110520etb;
import X.C1110630etm;
import X.C1110760etz;
import X.C1110830eu6;
import X.C200500jA;
import X.C442040HEx;
import X.InterfaceC1110430etS;
import X.InterfaceC1110450etU;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.PitayaIntelligenceAbility;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS115S1300000_25;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class DesktopAppManager {
    public static InterfaceC1110430etS LIZLLL;
    public static AbstractC1110330etI LJFF;
    public static C1110260etB LJI;
    public static InterfaceC1110450etU LJIIIIZZ;
    public static boolean LJIIIZ;
    public static final TransmitHandler LJIIJ;
    public static final DesktopAppManager INSTANCE = new DesktopAppManager();
    public static final AtomicInteger LIZ = new AtomicInteger(0);
    public static final ConcurrentHashMap<String, AbstractC1110330etI> LIZIZ = new ConcurrentHashMap<>();
    public static final AtomicInteger LIZJ = new AtomicInteger(0);
    public static final AtomicInteger LJ = new AtomicInteger(0);
    public static final AtomicInteger LJII = new AtomicInteger(0);

    public static AbstractC1110330etI LIZJ() {
        AtomicInteger atomicInteger = LJ;
        if (atomicInteger.get() < 2 && LJFF == null) {
            C442040HEx.LIZ(atomicInteger, AFLambdaS323S0000000_25.get$arr$(64));
        }
        return LJFF;
    }

    public static InterfaceC1110430etS LJ() {
        AtomicInteger atomicInteger = LIZJ;
        if (atomicInteger.get() < 2 && LIZLLL == null) {
            C442040HEx.LIZ(atomicInteger, AFLambdaS323S0000000_25.get$arr$(65));
        }
        return LIZLLL;
    }

    public static InterfaceC1110450etU LJFF() {
        AtomicInteger atomicInteger = LJII;
        if (atomicInteger.get() < 2 && LJIIIIZZ == null) {
            C442040HEx.LIZ(atomicInteger, AFLambdaS323S0000000_25.get$arr$(68));
        }
        return LJIIIIZZ;
    }

    public static ConcurrentHashMap LJIIIZ() {
        AtomicInteger atomicInteger = LIZ;
        if (atomicInteger.get() < 2) {
            C442040HEx.LIZ(atomicInteger, AFLambdaS323S0000000_25.get$arr$(69));
        }
        return LIZIZ;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DesktopAppManager_<clinit>_handlerForMainThread");
        LJIIJ = transmitHandler;
    }

    public static C1110260etB LIZLLL() {
        if (LJI != null) {
            Keva.getRepo("app_widget_keva_storage").storeString("ug_desktop_cache_info", FormatExtensionKtKt.toJSONString(LJI));
        } else {
            String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("app_widget_keva_storage", 1).getString("ug_desktop_cache_info", "{}");
            if (!TextUtils.isEmpty(string)) {
                try {
                    LJI = (C1110260etB) GsonUtil.fromJson(string, C1110260etB.class);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.api.des.des7", "getDesktopCacheInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        C1110260etB c1110260etB = LJI;
        if (c1110260etB == null) {
            String str = null;
            return new C1110260etB(str, str, str, str, str, str, 255);
        }
        return c1110260etB;
    }

    public static AbstractC1110330etI LJII(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        AbstractC1110330etI abstractC1110330etI = (AbstractC1110330etI) LJIIIZ().get(sceneName);
        if (abstractC1110330etI == null) {
            return LIZJ();
        }
        return abstractC1110330etI;
    }

    public static InterfaceC1110450etU LJIIJJI(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        AbstractC1110330etI abstractC1110330etI = (AbstractC1110330etI) LJIIIZ().get(sceneName);
        if (abstractC1110330etI == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getShowInterceptor() use defaultSceneStrategyConfig to replace for sceneName = ");
            sb.append(sceneName);
            ALog.i("DesktopAppManager", StringBuilderCache.release(sb));
            AbstractC1110330etI abstractC1110330etILIZJ = LIZJ();
            if (abstractC1110330etILIZJ != null) {
                return abstractC1110330etILIZJ.LIZ();
            }
            return null;
        }
        return abstractC1110330etI.LIZ();
    }

    public static boolean LIZIZ(DesktopAppManager desktopAppManager, DesktopRequestData desktopRequestData) {
        desktopAppManager.getClass();
        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
        return PitayaIntelligenceAbility.LIZIZ(desktopRequestData, null, null);
    }

    public static AbstractC1110360etL LJI(String sceneName, String guideStyleType) {
        AbstractC1110360etL<?> abstractC1110360etL;
        ConcurrentHashMap<String, AbstractC1110360etL<?>> concurrentHashMap;
        ConcurrentHashMap<String, AbstractC1110360etL<?>> concurrentHashMap2;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(guideStyleType, "guideStyleType");
        AbstractC1110330etI abstractC1110330etI = (AbstractC1110330etI) LJIIIZ().get(sceneName);
        if (abstractC1110330etI == null || (concurrentHashMap2 = abstractC1110330etI.LIZJ) == null || (abstractC1110360etL = concurrentHashMap2.get(guideStyleType)) == null) {
            AbstractC1110330etI abstractC1110330etILIZJ = LIZJ();
            if (abstractC1110330etILIZJ != null && (concurrentHashMap = abstractC1110330etILIZJ.LIZJ) != null) {
                abstractC1110360etL = concurrentHashMap.get(guideStyleType);
            } else {
                abstractC1110360etL = null;
            }
            ALog.i("DesktopAppManager", O.C("getGuideStrategy: use defaultSceneStrategyConfig to replace for sceneName = ", sceneName, " ,guideStyleType = ", guideStyleType));
            if (abstractC1110360etL == null) {
                return null;
            }
        }
        return abstractC1110360etL;
    }

    public static AbstractC1110330etI LJIIIIZZ(String sceneName, String guideStyleType) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(guideStyleType, "guideStyleType");
        AbstractC1110330etI abstractC1110330etI = (AbstractC1110330etI) LJIIIZ().get(sceneName);
        if ((abstractC1110330etI == null || abstractC1110330etI.LIZJ.get(guideStyleType) == null) && LIZJ() != null) {
            AbstractC1110330etI abstractC1110330etILIZJ = LIZJ();
            Intrinsics.checkNotNull(abstractC1110330etILIZJ);
            if (abstractC1110330etILIZJ.LIZJ.get(guideStyleType) != null) {
                AbstractC1110330etI abstractC1110330etILIZJ2 = LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getSceneStrategyConfig: use defaultSceneStrategyConfig to replace for sceneName = ");
                sb.append(sceneName);
                sb.append(" ,guideStyleType = ");
                sb.append(guideStyleType);
                ALog.i("DesktopAppManager", StringBuilderCache.release(sb));
                return abstractC1110330etILIZJ2;
            }
            return abstractC1110330etI;
        }
        return abstractC1110330etI;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILLIIL(X.C1110300etF r19, X.C1110260etB r20) {
        /*
            java.lang.String r1 = "desktopAppIncrementStatusInfo"
            r0 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            boolean r1 = com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.LJIIIZ
            java.lang.String r2 = "DesktopAppManager"
            if (r1 != 0) goto L13
            java.lang.String r0 = "reportDesktopAppIncrementStatus: hasn't init!"
            com.ss.android.agilelogger.ALog.e(r2, r0)
            return
        L13:
            com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel r1 = com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel.LIZ
            com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r3 = new com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData
            java.lang.String r4 = ""
            java.lang.String r5 = ""
            java.lang.String r6 = ""
            r12 = 0
            java.lang.String r1 = r0.LIZ
            if (r1 != 0) goto L24
            java.lang.String r1 = ""
        L24:
            r15 = 0
            r11 = 0
            java.lang.String r7 = ""
            java.lang.String r8 = "0"
            r9 = r1
            r10 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            java.lang.String r17 = "desktop_increment"
            java.lang.String r18 = "real_show_install"
            com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel r13 = com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel.LIZ
            r19 = 1
            r14 = r3
            r16 = r15
            r13.LIZLLL(r14, r15, r16, r17, r18, r19)
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "reportDesktopAppIncrementStatus() called with: desktopAppIncrementStatusInfo = "
            r3.append(r1)
            r3.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            com.ss.android.agilelogger.ALog.i(r2, r1)
            java.lang.String r2 = r0.LIZIZ
            X.0etB r1 = com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.LJI
            r13 = 0
            if (r1 == 0) goto Lcc
            java.lang.String r1 = r1.LIZIZ
        L59:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 == 0) goto L77
            java.lang.String r2 = r0.LIZJ
            X.0etB r1 = com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.LJI
            if (r1 == 0) goto Lca
            java.lang.String r1 = r1.LIZ
        L67:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 == 0) goto L77
            java.lang.String r2 = r0.LIZLLL
            java.lang.String r1 = "install"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 != 0) goto L79
        L77:
            com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.LJI = r15
        L79:
            X.0etB r1 = com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.LJI
            if (r1 == 0) goto L98
            com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r2 = r1.LJI
            if (r2 == 0) goto L98
            com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData r1 = r1.LJII
            if (r1 == 0) goto L8f
            X.0eso r1 = r1.LIZ()
            if (r1 == 0) goto L8f
            java.util.HashMap r15 = r1.LIZLLL()
        L8f:
            java.util.HashMap r2 = r2.LIZLLL(r15)
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r0.LJI
            r1.putAll(r2)
        L98:
            X.0etB r2 = com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.LJI
            if (r2 != 0) goto L9e
            r2 = r20
        L9e:
            com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager r1 = com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.INSTANCE
            r1.getClass()
            X.0etS r1 = LJ()
            if (r1 == 0) goto Lc7
            X.0et9 r3 = new X.0et9
            java.lang.String r4 = r0.LIZIZ
            java.lang.String r5 = r0.LIZJ
            java.lang.String r6 = r0.LIZLLL
            java.lang.String r7 = r0.LJ
            long r8 = r0.LJFF
            if (r2 == 0) goto Lc8
            java.lang.String r10 = r2.LIZJ
            java.lang.String r11 = r2.LIZLLL
            java.lang.String r12 = r2.LJ
            java.lang.String r13 = r2.LJFF
        Lbf:
            java.util.HashMap<java.lang.String, java.lang.String> r14 = r0.LJI
            r3.<init>(r4, r5, r6, r7, r8, r10, r11, r12, r13, r14)
            r1.LJIJI(r3)
        Lc7:
            return
        Lc8:
            r10 = r11
            goto Lbf
        Lca:
            r1 = r15
            goto L67
        Lcc:
            r1 = r15
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.LJIILLIIL(X.0etF, X.0etB):void");
    }

    public static void LJIIZILJ(boolean z, DesktopRequestData requestData) {
        String str;
        String str2;
        String str3;
        String strOptString;
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        ALog.i("DesktopAppManager", "showDesktopGuide() called with: requestData = " + requestData + ", showWithFrequencyControl = " + z);
        if (z) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_guide_scene_mob", requestData.LIZJ(), "com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager", "com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager", "showDesktopGuide", "(Lcom/bytedance/android/ug/legacy/api/desktopguide/DesktopRequestData;Z)V", "0");
            C1110830eu6.LIZJ(requestData, false, LJ());
            return;
        }
        C1110830eu6.LIZJ(requestData, true, LJ());
        DesktopGuideMonitorModel desktopGuideMonitorModel = DesktopGuideMonitorModel.LIZ;
        String str4 = requestData.LIZ;
        String enterFrom = requestData.getEnterFrom();
        String str5 = requestData.LIZJ;
        String str6 = requestData.LJFF;
        String str7 = str4 + '_' + enterFrom;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("scene_name", str4);
        pairArr[1] = TuplesKt.to("enter_from", enterFrom);
        pairArr[2] = TuplesKt.to("pop_type", str5);
        if (DesktopGuideMonitorModel.LJFF.contains(str7)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("has_pre_check", str);
        pairArr[4] = TuplesKt.to("trace_id", str6);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_action_count", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel", "com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel", "onDesktopGuideStart", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        C1110520etb c1110520etb = new C1110520etb();
        c1110520etb.LIZJ(requestData.LIZJ);
        JSONObject jSONObject = requestData.LJI;
        if (jSONObject != null && (strOptString = jSONObject.optString("pitaya_result")) != null && !StringsKt__StringsKt.isBlank(strOptString)) {
            DesktopGuideMonitorModel.LIZ.LIZLLL(requestData, c1110520etb, null, strOptString, "receive_pitaya_data", true);
            C1110350etK c1110350etK = new C1110350etK(new C1110420etR(), new C1110520etb(), new C1110340etJ(), requestData);
            InterfaceC1110430etS interfaceC1110430etSLJ = LJ();
            if (interfaceC1110430etSLJ == null) {
                return;
            }
            interfaceC1110430etSLJ.LIZIZ(c1110350etK, strOptString);
            return;
        }
        DesktopGuideMonitorModel.LIZ.LIZLLL(requestData, c1110520etb, null, null, "receive_pitaya_data", false);
        boolean z2 = !C01AL.LIZ;
        if (LJIIIZ && z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showDirect() called with: sceneDesktopRequestData = ");
            sb.append(requestData);
            ALog.i("DesktopAppManager", StringBuilderCache.release(sb));
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new DesktopAppManager$showDirect$1(requestData, null), 3, null);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reportDesktopAppIncrementStatus: hasn't ");
        if (!LJIIIZ) {
            str2 = "init";
        } else {
            str2 = "active";
        }
        sb2.append(str2);
        sb2.append('!');
        ALog.e("DesktopAppManager", StringBuilderCache.release(sb2));
        if (!LJIIIZ) {
            str3 = "pitaya_not_init";
        } else {
            str3 = "framework_not_active";
        }
        String str8 = str3;
        DesktopGuideMonitorModel.LIZ.LIZLLL(requestData, null, null, str8, "receive_pitaya_data", true);
        C1110350etK c1110350etK2 = new C1110350etK(new C1110420etR(), new C1110520etb(), new C1110340etJ(), requestData);
        InterfaceC1110430etS interfaceC1110430etSLJ2 = LJ();
        if (interfaceC1110430etSLJ2 == null) {
            return;
        }
        interfaceC1110430etSLJ2.LIZIZ(c1110350etK2, str8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c8  */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, X.0etb] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, X.0etJ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILL(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instructions count: 945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.LJIILL(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJ(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r14, X.AbstractC1110330etI r15, kotlin.coroutines.Continuation<? super com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData> r16) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.LJIIJ(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData, X.0etI, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJIILIIL(DesktopRequestData desktopRequestData, Long l, String str, Function2 function2) {
        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
        DesktopGuideMonitorModel desktopGuideMonitorModel = DesktopGuideMonitorModel.LIZ;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_preload_count", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scene_name", desktopRequestData.LIZ), TuplesKt.to("enter_from", desktopRequestData.getEnterFrom()), TuplesKt.to("pop_type", desktopRequestData.LIZJ), TuplesKt.to("pass_control_level", desktopRequestData.LIZLLL)), "com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel", "com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel", "onDesktopGuidePreloadStart", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        Lazy lazy = PitayaIntelligenceAbility.LIZ;
        PitayaIntelligenceAbility.LIZJ(desktopRequestData, "scene_can_show_in_x_hour", str, new ALambdaS115S1300000_25(desktopRequestData, (DesktopRequestData) l, (Long) str, (String) function2, (Function2<? super Boolean, ? super SceneStrategyData, Unit>) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0etE] */
    public static void LJIILJJIL(final C1110350etK c1110350etK, final String str, AbstractC1110410etQ abstractC1110410etQ, final C1110340etJ c1110340etJ) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realShowInstallStrategy() called with: sceneName = ");
        sb.append(c1110350etK.LIZLLL.LIZ);
        sb.append(", guideStyleType = ");
        sb.append(str);
        sb.append(", desktopInstallConfig = ");
        sb.append(c1110340etJ);
        ALog.i("DesktopAppManager", StringBuilderCache.release(sb));
        C1110520etb c1110520etb = new C1110520etb();
        c1110520etb.LIZJ(str);
        DesktopGuideMonitorModel desktopGuideMonitorModel = DesktopGuideMonitorModel.LIZ;
        DesktopGuideMonitorModel.LIZ.LIZLLL(c1110350etK.LIZLLL, c1110520etb, c1110340etJ, null, "to_show_install", false);
        abstractC1110410etQ.LIZIZ(c1110350etK, c1110340etJ, new IDesktopInstallListener() { // from class: X.0etE
            @Override // com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener
            public final void onFailed() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onInstallFailed() called with: errorCode = ");
                sb2.append(-1);
                sb2.append(", errorMsg = ");
                sb2.append("download failed");
                ALog.e("DesktopAppManager", StringBuilderCache.release(sb2));
                DesktopGuideMonitorModel desktopGuideMonitorModel2 = DesktopGuideMonitorModel.LIZ;
                DesktopGuideMonitorModel.LIZ.LIZLLL(c1110350etK.LIZLLL, null, c1110340etJ, "install_on_failed", null, true);
            }

            @Override // com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener
            public final void LIZIZ(Bundle bundle) {
                String strLIZJ;
                HashMap<String, String> mapLIZLLL;
                SceneStrategyData sceneStrategyData;
                C1110030eso c1110030esoLIZ;
                String str2 = "";
                if ((bundle == null || (strLIZJ = bundle.getString("install_style_type")) == null) && (strLIZJ = c1110340etJ.LIZJ()) == null) {
                    strLIZJ = "";
                }
                String strLIZLLL = c1110340etJ.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                String strLIZIZ = c1110340etJ.LIZIZ();
                if (strLIZIZ != null) {
                    str2 = strLIZIZ;
                }
                String str3 = str;
                DesktopRequestData desktopRequestData = c1110350etK.LIZLLL;
                String str4 = desktopRequestData.LIZ;
                String enterFrom = desktopRequestData.getEnterFrom();
                DesktopRequestData desktopRequestData2 = c1110350etK.LIZLLL;
                C1110260etB c1110260etB = DesktopAppManager.LJI;
                if (c1110260etB != null && (sceneStrategyData = c1110260etB.LJII) != null && (c1110030esoLIZ = sceneStrategyData.LIZ()) != null) {
                    mapLIZLLL = c1110030esoLIZ.LIZLLL();
                } else {
                    mapLIZLLL = null;
                }
                C1110230et8 c1110230et8 = new C1110230et8(strLIZLLL, str2, str3, strLIZJ, str4, enterFrom, desktopRequestData2.LIZLLL(mapLIZLLL));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onInstallShow() called,desktopAppStrategyInfo = ");
                sb2.append(c1110230et8);
                ALog.i("DesktopAppManager", StringBuilderCache.release(sb2));
                DesktopAppManager.INSTANCE.getClass();
                InterfaceC1110430etS interfaceC1110430etSLJ = DesktopAppManager.LJ();
                if (interfaceC1110430etSLJ != null) {
                    interfaceC1110430etSLJ.LJ(c1110350etK, c1110230et8);
                }
                DesktopGuideMonitorModel desktopGuideMonitorModel2 = DesktopGuideMonitorModel.LIZ;
                DesktopGuideMonitorModel.LIZ.LIZLLL(c1110350etK.LIZLLL, null, c1110340etJ, null, "real_show_install", false);
            }

            @Override // com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener
            public final void LIZ(Bundle bundle, String type) {
                String strLIZJ;
                HashMap<String, String> mapLIZLLL;
                SceneStrategyData sceneStrategyData;
                C1110030eso c1110030esoLIZ;
                Intrinsics.checkNotNullParameter(type, "type");
                String str2 = "";
                if ((bundle == null || (strLIZJ = bundle.getString("install_style_type")) == null) && (strLIZJ = c1110340etJ.LIZJ()) == null) {
                    strLIZJ = "";
                }
                String strLIZLLL = c1110340etJ.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                String strLIZIZ = c1110340etJ.LIZIZ();
                if (strLIZIZ != null) {
                    str2 = strLIZIZ;
                }
                String str3 = str;
                DesktopRequestData desktopRequestData = c1110350etK.LIZLLL;
                String str4 = desktopRequestData.LIZ;
                String enterFrom = desktopRequestData.getEnterFrom();
                DesktopRequestData desktopRequestData2 = c1110350etK.LIZLLL;
                C1110260etB c1110260etB = DesktopAppManager.LJI;
                if (c1110260etB != null && (sceneStrategyData = c1110260etB.LJII) != null && (c1110030esoLIZ = sceneStrategyData.LIZ()) != null) {
                    mapLIZLLL = c1110030esoLIZ.LIZLLL();
                } else {
                    mapLIZLLL = null;
                }
                C1110250etA c1110250etA = new C1110250etA(strLIZLLL, str2, type, str3, strLIZJ, str4, enterFrom, desktopRequestData2.LIZLLL(mapLIZLLL));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onInstallClick() called with: desktopAppGuideClickInfo = ");
                sb2.append(c1110250etA);
                ALog.i("DesktopAppManager", StringBuilderCache.release(sb2));
                DesktopAppManager.INSTANCE.getClass();
                InterfaceC1110430etS interfaceC1110430etSLJ = DesktopAppManager.LJ();
                if (interfaceC1110430etSLJ != null) {
                    interfaceC1110430etSLJ.LJFF(c1110350etK, c1110250etA);
                }
                C1110520etb c1110520etb2 = new C1110520etb();
                c1110520etb2.LIZJ(str);
                DesktopGuideMonitorModel.LIZ.LIZLLL(c1110350etK.LIZLLL, c1110520etb2, c1110340etJ, "success", "real_show_install", true);
            }
        });
    }

    public final synchronized void LJIIL(C1110760etz c1110760etz, List list, C1110210et6 c1110210et6, C1110630etm c1110630etm) {
        if (LJIIIZ) {
            ALog.e("DesktopAppManager", "init: double init!");
            return;
        }
        LJIIIZ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init() called with: defaultSceneStrategyConfig = ");
        sb.append(c1110760etz);
        sb.append(", sceneStrategyConfigList = ");
        sb.append(list);
        sb.append(", desktopListener = ");
        sb.append(c1110210et6);
        sb.append(", showInterceptor = ");
        sb.append(c1110630etm);
        ALog.i("DesktopAppManager", StringBuilderCache.release(sb));
        LJFF = c1110760etz;
        LIZLLL = c1110210et6;
        LJIIIIZZ = c1110630etm;
        LIZ.compareAndSet(0, 2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1110330etI abstractC1110330etI = (AbstractC1110330etI) it.next();
            INSTANCE.getClass();
            LJIIIZ().put(abstractC1110330etI.LIZ, abstractC1110330etI);
        }
    }

    public static void LIZ(DesktopRequestData desktopRequestData, String str, boolean z, Long l, Function2 function2) {
        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
        if (l == null) {
            l = C200500jA.LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowDesktopGuide() called with: desktopRequestData is ");
        sb.append(desktopRequestData);
        sb.append(", callback = ");
        sb.append(function2);
        ALog.i("DesktopAppManager", StringBuilderCache.release(sb));
        Lazy lazy = PitayaIntelligenceAbility.LIZ;
        PitayaIntelligenceAbility.LIZ(desktopRequestData, str, z, l, new ALambdaS941S0100000_4(function2, (Function2<? super Boolean, ? super SceneStrategyData, Unit>) 2));
    }
}
