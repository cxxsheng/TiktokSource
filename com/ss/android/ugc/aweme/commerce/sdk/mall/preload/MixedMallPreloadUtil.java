package com.ss.android.ugc.aweme.commerce.sdk.mall.preload;

import X.C01ZB;
import X.C0NA8;
import X.C0NAA;
import X.C0NB9;
import X.C0NBW;
import X.C0NBX;
import X.C0NFR;
import X.C0OEE;
import X.C501530Jeu;
import X.C588560Mvz;
import X.C592460N5l;
import X.C592530N5s;
import X.InterfaceC584010Moe;
import Y.AConsumerS101S0100000_14;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ec.host.impl.HybridHostService;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECMallConfigs;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkDTO;
import com.bytedance.android.ec.hybrid.data.entity.NativeTemplateItem;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.api.mall.MallCommonPreloadContext;
import com.bytedance.android.shopping.mall.homepage.card.flexible.LayoutFactory;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ab.BooleanLockOpt;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECMallPreloadExecutorOpt;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil$startPreloadWithConfig$1;
import com.ss.android.ugc.aweme.experiment.ShoppingMallOptExperiment;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouColdStartLauncherService;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class MixedMallPreloadUtil {
    public static final MixedMallPreloadUtil LIZ = new MixedMallPreloadUtil();
    public static final C0NB9 LIZIZ = C0NB9.LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(578));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(194));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(577));
    public static final BehaviorSubject<ECHybridConfigDTO> LJFF;
    public static volatile IECNativeDataEngine LJI;
    public static volatile boolean LJII;
    public static volatile boolean LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static volatile String LJIIJ;
    public static volatile Long LJIIJJI;
    public static volatile boolean LJIIL;
    public static final Lazy LJIILIIL;
    public static final Object LJIILJJIL;
    public static String LJIILL;
    public static final Map<String, Object> LJIILLIIL;
    public static volatile String LJIIZILJ;
    public static volatile boolean LJIJ;

    public static boolean LJIIIZ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static ExecutorService LIZLLL() {
        if (((Number) ECMallPreloadExecutorOpt.LIZ.getValue()).intValue() == 2) {
            return (ExecutorService) LIZLLL.getValue();
        }
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNull(iOExecutor);
        return iOExecutor;
    }

    public static RequestParams LJ() {
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL;
        NativeMallGeckoHelper nativeMallGeckoHelperLJFF;
        if (C01ZB.LIZJ && ECMallConfigs.INSTANCE.getLegouBuiltinResourceEnable() && (iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL()) != null && (nativeMallGeckoHelperLJFF = iECNativeHomeServiceLJIILJJIL.LJFF()) != null) {
            return nativeMallGeckoHelperLJFF.LIZLLL();
        }
        return null;
    }

    public static String LJFF() {
        if (AppContextManager.INSTANCE.isLegou()) {
            LegouExperimentServiceDefault.LJIJJ().LJIILL();
        }
        if (C0OEE.LIZ()) {
            return "bottom_xtab";
        }
        return "top_xtab";
    }

    public static String LJIIJJI() {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NB9 c0nb9 = C0NB9.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadForPersonalPageEntrance, timestamp = ");
        sb.append(System.currentTimeMillis());
        ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb));
        C0NAA c0naa = (C0NAA) LIZJ.getValue();
        int iLJIIL = c0naa.LJIIL();
        List<String> listLIZJ = c0naa.LIZJ();
        if (listLIZJ != null && listLIZJ.contains("order_homepage")) {
            if (iLJIIL == 2 || iLJIIL == 3) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                LJIILJJIL(string, "order_homepage", "whole_page_data_engine", true, false, "whole_page_data_engine", null);
                return string;
            }
            return null;
        }
        return null;
    }

    static {
        BehaviorSubject<ECHybridConfigDTO> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        LJFF = behaviorSubjectCreate;
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(576));
        LJIIJ = "";
        LJIIJJI = 0L;
        LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(575));
        LJIILJJIL = new Object();
        LJIILL = UUID.randomUUID().toString();
        LJIILLIIL = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ() {
        /*
            com.bytedance.android.shopping.api.mall.IECNativeHomeService r0 = com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl.LJIILJJIL()
            r6 = 0
            if (r0 == 0) goto L97
            com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper r4 = r0.LJFF()
            if (r4 == 0) goto L97
            java.lang.String r1 = X.C407901bW.LIZ()
            r5 = 1
            if (r1 == 0) goto L96
            int r0 = r1.length()
            if (r0 == 0) goto L96
            boolean r0 = X.C01ZB.LIZJ
            if (r0 == 0) goto L84
            com.bytedance.android.ec.hybrid.ECMallConfigs r0 = com.bytedance.android.ec.hybrid.ECMallConfigs.INSTANCE
            boolean r0 = r0.getLegouBuiltinResourceEnable()
            if (r0 == 0) goto L84
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L61
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L61
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L61
            java.lang.String r1 = r4.LIZ()     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = r4.LIZIZ()     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = com.bytedance.geckox.utils.ResLoadUtils.getChannelPath(r2, r1, r0)     // Catch: java.lang.Throwable -> L61
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L61
            java.io.File[] r4 = r3.listFiles()     // Catch: java.lang.Throwable -> L61
            if (r4 == 0) goto L58
            int r3 = r4.length     // Catch: java.lang.Throwable -> L61
            r2 = 0
            goto L47
        L45:
            int r2 = r2 + 1
        L47:
            if (r2 >= r3) goto L58
            r0 = r4[r2]     // Catch: java.lang.Throwable -> L61
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = "config.json"
            boolean r0 = kotlin.text.StringsKt.equals(r1, r0, r5)     // Catch: java.lang.Throwable -> L61
            if (r0 != 0) goto L59
            goto L45
        L58:
            r5 = 0
        L59:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> L61
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L61
            goto L74
        L61:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com2.sd.ma.pre1.mix11"
            java.lang.String r2 = "gecexi1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L74:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L7b
            r1 = 0
        L7b:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L97
            boolean r6 = r1.booleanValue()
            return r6
        L84:
            java.io.File r2 = new java.io.File
            r2.<init>(r1)
            java.lang.String r1 = r4.LIZ()
            java.lang.String r0 = r4.LIZIZ()
            boolean r6 = com.bytedance.geckox.utils.ResLoadUtils.checkExist(r2, r1, r0)
            return r6
        L96:
            return r6
        L97:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil.LIZIZ():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZJ() {
        /*
            java.util.Map<java.lang.String, java.lang.Object> r3 = com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil.LJIILLIIL
            r0 = r3
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            java.lang.String r1 = X.C0NFX.LIZ()
            java.lang.String r0 = "enter_from"
            r3.put(r0, r1)
            com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil.LJIIZILJ = r1
            java.lang.String r1 = "page_name"
            java.lang.String r0 = "xtab_homepage"
            r3.put(r1, r0)
            java.lang.Float r0 = X.C555301zI.LIZ()
            if (r0 == 0) goto L2d
            float r0 = r0.floatValue()
            java.lang.String r1 = "ec_device_score"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.put(r1, r0)
        L2d:
            android.app.Activity r4 = com.ss.android.ugc.aweme.utils.ActivityStack.getMainActivity()
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lbc
            r0 = r4
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = X.C2002107m4.al1(r0)
            r6 = 0
            if (r5 == 0) goto L59
            boolean r0 = r5.isLive()
            if (r0 == 0) goto Lbf
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.getLiveRoom()
            if (r0 == 0) goto L59
            long r0 = r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = r0.toString()
        L57:
            if (r1 != 0) goto L5b
        L59:
            java.lang.String r1 = ""
        L5b:
            java.lang.String r0 = "group_id"
            r3.put(r0, r1)
            com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.MallRecommendInfoHelper r1 = new com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.MallRecommendInfoHelper
            r1.<init>(r3)
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto Lbd
            java.lang.String r0 = r0.currentShowTab()
        L6f:
            r2 = 1
            java.util.Map r0 = r1.LIZ(r0, r6, r2)
            if (r0 == 0) goto L8a
            java.util.Map r1 = kotlin.collections.MapsKt.toMutableMap(r0)
            if (r1 == 0) goto L8a
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r2) goto L8a
            X.C03WL.LIZ(r5, r1)
            r3.putAll(r1)
        L8a:
            boolean r0 = X.C0NA8.LJFF()
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabListBffData r0 = X.C592530N5s.LIZLLL(r4)
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabList r0 = r0.getLynxData()
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.NextShowTabConfig r0 = r0.getNextShowTabConfig()
            if (r0 == 0) goto Lb3
            java.lang.String r1 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r0)
            if (r1 == 0) goto Lb3
            int r0 = r1.length()
            if (r0 == 0) goto Lb3
            java.lang.String r0 = "top_multi_tab_config"
            r3.put(r0, r1)
        Lb3:
            X.C0NA8.LIZLLL(r3)
            X.C593480N9j.LIZ(r3)
            X.C593550N9q.LIZ(r3)
        Lbc:
            return r3
        Lbd:
            r0 = r6
            goto L6f
        Lbf:
            java.lang.String r1 = r5.getAid()
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil.LIZJ():java.util.Map");
    }

    public static void LJIILLIIL(String str) {
        if (LJIIIZ()) {
            ((ConcurrentHashMap) LJIILIIL.getValue()).put(str, Boolean.TRUE);
        } else {
            LJIIL = true;
        }
    }

    public static boolean LJI(String str) {
        if (LJIIIZ()) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJIIIZ.getValue();
            if (str == null) {
                str = "";
            }
            Boolean bool = (Boolean) concurrentHashMap.get(str);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        return LJIIIIZZ;
    }

    public static void LJIIIIZZ(Map map) {
        boolean zIsFirstColdLaunch;
        Intrinsics.checkNotNullParameter(map, "map");
        if (AppContextManager.INSTANCE.isLegou()) {
            ILegouColdStartLauncherService iLegouColdStartLauncherService = (ILegouColdStartLauncherService) ServiceManager.get().getService(ILegouColdStartLauncherService.class);
            if (iLegouColdStartLauncherService != null) {
                zIsFirstColdLaunch = iLegouColdStartLauncherService.isFirstColdLaunch();
            } else {
                zIsFirstColdLaunch = false;
            }
            map.put("is_first_cold_start", Boolean.valueOf(zIsFirstColdLaunch));
        }
    }

    public static void LJIILL(String str) {
        if (LJIIIZ()) {
            ((ConcurrentHashMap) LJIIIZ.getValue()).remove(str);
            synchronized (LJIILJJIL) {
                LIZ.getClass();
            }
        }
    }

    public static void LJIILIIL(String timing) {
        ExecutorService executor;
        InterfaceC584010Moe interfaceC584010MoeLIZJ = IECNativeMallHomePageServiceImpl.LJIILJJIL().LIZJ("xtab_homepage");
        if (interfaceC584010MoeLIZJ != null) {
            Activity mainActivity = ActivityStack.getMainActivity();
            Context applicationCtx = AppContextManager.INSTANCE.getApplicationContext();
            int iIntValue = ((Number) ECMallPreloadExecutorOpt.LIZ.getValue()).intValue();
            LIZ.getClass();
            String dataEngineTag = LJFF();
            if (iIntValue > 0) {
                executor = LIZLLL();
            } else {
                executor = ThreadPoolHelper.getDefaultExecutor();
            }
            Intrinsics.checkNotNull(executor);
            Intrinsics.checkNotNullParameter(applicationCtx, "applicationCtx");
            Intrinsics.checkNotNullParameter(dataEngineTag, "dataEngineTag");
            Intrinsics.checkNotNullParameter(executor, "executor");
            Intrinsics.checkNotNullParameter(timing, "timing");
            interfaceC584010MoeLIZJ.LIZIZ(new MallCommonPreloadContext(applicationCtx, mainActivity, dataEngineTag, executor, timing));
        }
    }

    public static void LJIIZILJ(String str, boolean z) {
        if (LJIIIZ()) {
            Boolean boolValueOf = Boolean.valueOf(z);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJIIIZ.getValue();
            if (str == null) {
                str = "";
            }
            concurrentHashMap.put(str, boolValueOf);
            return;
        }
        LJIIIIZZ = z;
    }

    public static void LJIIL(String dataEngineTag, boolean z) {
        String str;
        boolean z2;
        Intrinsics.checkNotNullParameter(dataEngineTag, "dataEngineTag");
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NB9 c0nb9 = C0NB9.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadForTabEntrance, timestamp = ");
        sb.append(System.currentTimeMillis());
        sb.append(", isEnterMall = ");
        sb.append(z);
        sb.append(", dataEngineTag = ");
        sb.append(dataEngineTag);
        ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb));
        if (z) {
            str = "on_enter_mall";
        } else {
            str = "before_mall";
        }
        LJIILIIL(str);
        C0NAA c0naa = (C0NAA) LIZJ.getValue();
        int iLJIIL = c0naa.LJIIL();
        List<String> listLIZJ = c0naa.LIZJ();
        if (listLIZJ != null && listLIZJ.contains("xtab_homepage")) {
            if (z) {
                if (iLJIIL != 2 && iLJIIL != 3) {
                    return;
                }
            } else if (iLJIIL != 1 && iLJIIL != 3) {
                return;
            }
            String str2 = LJIILL;
            if (!z) {
                z2 = true;
            } else {
                z2 = false;
            }
            LJIILJJIL(str2, "xtab_homepage", "homepage_cache", z, z2, dataEngineTag, CollectionsKt__CollectionsJVMKt.listOf(C592530N5s.LIZ));
        }
    }

    public final synchronized IECNativeDataEngine LJII(String str, Map<String, ? extends Object> map) {
        Object objValueOf;
        boolean zBooleanValue;
        IECNativeDataEngine iECNativeDataEngine;
        IECNativeDataEngine dataEngine;
        if (((Boolean) BooleanLockOpt.LJ.getValue()).booleanValue()) {
            objValueOf = LJIILJJIL;
        } else {
            objValueOf = Boolean.valueOf(LJIIL);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NFR c0nfr = C0NFR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("use lock in preload is ");
        sb.append(objValueOf);
        ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb));
        synchronized (objValueOf) {
            LIZ.getClass();
            if (LJIIIZ()) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJIILIIL.getValue();
                if (str == null) {
                    str = "";
                }
                Boolean bool = (Boolean) concurrentHashMap.get(str);
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
            } else {
                zBooleanValue = LJIIL;
            }
            iECNativeDataEngine = null;
            if (!zBooleanValue) {
                ECHybrid eCHybrid = ECHybrid.INSTANCE;
                HybridHostService hybridHostService = new HybridHostService();
                ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                eCHybrid.getClass();
                ECHybrid.LJ(hybridHostService, iOExecutor);
                if (LJI == null) {
                    IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
                    if (iECNativeHomeServiceLJIILJJIL != null) {
                        dataEngine = iECNativeHomeServiceLJIILJJIL.getDataEngine(LJFF());
                    } else {
                        dataEngine = null;
                    }
                } else {
                    dataEngine = LJI;
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = null;
                }
                LJI = (IECNativeDataEngine) callScope.getCallResult().value;
                if (dataEngine != null) {
                    C592460N5l.LIZ.getClass();
                    dataEngine.initDataEngine(C592460N5l.LIZ().LIZ(), map);
                }
                iECNativeDataEngine = dataEngine;
            }
        }
        return iECNativeDataEngine;
    }

    public static boolean LIZ(String str, Map queryMap) {
        String str2;
        Object obj;
        String string;
        String str3;
        String str4;
        boolean z;
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Object obj2 = queryMap.get("enter_from");
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        Object obj3 = queryMap.get("triggers");
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        boolean z2 = false;
        ECFeedProductCardShow.j = false;
        EventCenter.unregisterJsEventSubscriber("ec.feed_product_card_will_show", ECFeedProductCardShow.l.getValue());
        ECFeedProductCardClick.i = false;
        EventCenter.unregisterJsEventSubscriber("ec.feed_product_card_will_click", ECFeedProductCardClick.j.getValue());
        boolean z3 = MallDrainageUtil.LIZ;
        if (str2 != null) {
            if (Intrinsics.areEqual(str2, MallDrainageUtil.LIZIZ) && MallDrainageUtil.LIZ) {
                z = true;
            } else {
                z = false;
            }
            MallDrainageUtil.LIZ = false;
            MallDrainageUtil.LIZIZ = "";
            if (z) {
                return true;
            }
        }
        if (ECFeedProductCardShow.c.getValue().booleanValue() && str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "feed_product_card", false, 2, (Object) null)) {
            C0NBX.LIZ(9);
        }
        String str5 = ECFeedProductCardShow.i;
        if (str5 != null && str5.length() != 0 && (str4 = ECFeedProductCardShow.h) != null && str4.length() != 0 && Intrinsics.areEqual(str2, ECFeedProductCardShow.h) && Intrinsics.areEqual(obj3, ECFeedProductCardShow.i)) {
            C0NBX.LIZ(1);
            ECFeedProductCardShow.h = null;
            ECFeedProductCardShow.i = null;
            return true;
        }
        if (ECFeedProductCardClick.c.getValue().booleanValue() && str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "feed_product_card", false, 2, (Object) null)) {
            C0NBW.LIZ(9);
        }
        String str6 = ECFeedProductCardClick.h;
        if (str6 != null && str6.length() != 0 && (str3 = ECFeedProductCardClick.g) != null && str3.length() != 0 && Intrinsics.areEqual(str2, ECFeedProductCardClick.g) && Intrinsics.areEqual(obj3, ECFeedProductCardClick.h)) {
            C0NBW.LIZ(1);
            ECFeedProductCardClick.g = null;
            ECFeedProductCardClick.h = null;
            return true;
        }
        if (LJI(str2) && (Intrinsics.areEqual(queryMap.get("force_reuse_request"), ProfileManager.VERSION) || Intrinsics.areEqual(queryMap.get("force_reuse_request"), (Object) 1) || ((str == null || str.length() == 0) && Intrinsics.areEqual(LJIIZILJ, String.valueOf(queryMap.get("enter_from"))) && ((obj = queryMap.get("xtab_toast_info")) == null || (string = obj.toString()) == null || string.length() == 0)))) {
            z2 = true;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixedMallPreloadUtil#couldReusePreviousPrefetch, couldReuse = ");
        sb.append(z2);
        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
        return z2;
    }

    public static void LJIIJ(MixedMallPreloadUtil mixedMallPreloadUtil, boolean z, boolean z2, final boolean z3, final String str, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        final Map map = null;
        if ((i & 8) != 0) {
            str = null;
        }
        mixedMallPreloadUtil.getClass();
        if (!LJIJ) {
            if (ECFeedProductCardShow.c.getValue().booleanValue()) {
                EventCenter.registerJsEventSubscriber("ec.feed_product_card_will_show", ECFeedProductCardShow.l.getValue());
            }
            if (ECFeedProductCardClick.c.getValue().booleanValue()) {
                EventCenter.registerJsEventSubscriber("ec.feed_product_card_will_click", ECFeedProductCardClick.j.getValue());
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NB9 c0nb9 = C0NB9.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload config start, timestamp = ");
            sb.append(System.currentTimeMillis());
            ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb));
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (appContextManager.isLegou() && ABManager.getInstance().getIntValue(true, "ec_mall_legou_preload_task_opt", 31744, 0) == 2) {
                LJIIL(LJFF(), false);
            }
            Map<String, ? extends Object> map2 = LJIILLIIL;
            C0NA8.LIZLLL(map2);
            if (z || ABManager.getInstance().getIntValue(true, "mixed_mall_preload_config", 31744, 0) > 0) {
                final IECNativeDataEngine iECNativeDataEngineLJII = mixedMallPreloadUtil.LJII(str, map2);
                if (iECNativeDataEngineLJII != null) {
                    Runnable runnable = new Runnable() { // from class: X.0NA6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final IECNativeDataEngine iECNativeDataEngine = iECNativeDataEngineLJII;
                            final boolean z4 = z3;
                            final String str2 = str;
                            final Map<String, Object> map3 = map;
                            iECNativeDataEngine.LJIILIIL(System.currentTimeMillis());
                            MixedMallPreloadUtil.LIZ.getClass();
                            iECNativeDataEngine.LJIJ(MixedMallPreloadUtil.LJ(), new InterfaceC587780Muj() { // from class: X.0NA3
                                public boolean LIZ;

                                @Override // X.InterfaceC587780Muj
                                public final void LIZ(Long l, Map<String, ECHybridNetworkDTO> apiConfigDTOMap) {
                                    Intrinsics.checkNotNullParameter(apiConfigDTOMap, "apiConfigDTOMap");
                                    this.LIZ = true;
                                    MixedMallPreloadUtil mixedMallPreloadUtil2 = MixedMallPreloadUtil.LIZ;
                                    MixedMallPreloadUtil.LJIIJJI = l;
                                    MixedMallPreloadUtil mixedMallPreloadUtil3 = MixedMallPreloadUtil.LIZ;
                                    IECNativeDataEngine iECNativeDataEngine2 = iECNativeDataEngine;
                                    boolean z5 = z4;
                                    String str3 = str2;
                                    Map<String, Object> map4 = map3;
                                    mixedMallPreloadUtil3.getClass();
                                    if (z5) {
                                        C0I2W.a.LIZIZ(new ALambdaS143S1200000_14(str3, (String) map4, (Map<String, ? extends Object>) iECNativeDataEngine2, (IECNativeDataEngine) 22));
                                    }
                                    MixedMallPreloadUtil.LJIIZILJ(str3, z5);
                                }

                                @Override // X.InterfaceC587780Muj
                                public final void LIZJ(Long l, String str3, Throwable th) {
                                    String message;
                                    Lazy lazy2 = ECMallLogUtil.LIZ;
                                    C0NFS c0nfs = C0NFS.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("check version in feed failed, from: ");
                                    sb2.append(str3);
                                    sb2.append(", version: ");
                                    sb2.append(l);
                                    sb2.append(", error: ");
                                    if (th != null) {
                                        message = th.getMessage();
                                    } else {
                                        message = null;
                                    }
                                    sb2.append(message);
                                    ECMallLogUtil.LIZLLL(c0nfs, StringBuilderCache.release(sb2));
                                    iECNativeDataEngine.LJIILJJIL(System.currentTimeMillis(), str3, false);
                                }

                                @Override // X.InterfaceC587780Muj
                                public final void LIZIZ(String str3, Long l, ECHybridConfigDTO eCHybridConfigDTO, Map<String, ? extends Object> map4) {
                                    List<NativeTemplateItem> nativeTemplates;
                                    Lazy lazy2 = ECMallLogUtil.LIZ;
                                    C0NFS c0nfs = C0NFS.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("check version in feed success, from: ");
                                    sb2.append(str3);
                                    sb2.append(", version: ");
                                    sb2.append(l);
                                    ECMallLogUtil.LIZLLL(c0nfs, StringBuilderCache.release(sb2));
                                    iECNativeDataEngine.LJIILJJIL(System.currentTimeMillis(), str3, true);
                                    MixedMallPreloadUtil mixedMallPreloadUtil2 = MixedMallPreloadUtil.LIZ;
                                    MixedMallPreloadUtil.LJIIJJI = l;
                                    if (str3 != null) {
                                        MixedMallPreloadUtil.LJIIJ = str3;
                                    }
                                    MixedMallPreloadUtil.LJII = true;
                                    if (eCHybridConfigDTO != null) {
                                        MixedMallPreloadUtil.LJFF.onNext(eCHybridConfigDTO);
                                    }
                                    if (!this.LIZ) {
                                        this.LIZ = true;
                                        MixedMallPreloadUtil mixedMallPreloadUtil3 = MixedMallPreloadUtil.LIZ;
                                        IECNativeDataEngine iECNativeDataEngine2 = iECNativeDataEngine;
                                        boolean z5 = z4;
                                        String str4 = str2;
                                        Map<String, Object> map5 = map3;
                                        mixedMallPreloadUtil3.getClass();
                                        if (z5) {
                                            C0I2W.a.LIZIZ(new ALambdaS143S1200000_14(str4, (String) map5, (Map<String, ? extends Object>) iECNativeDataEngine2, (IECNativeDataEngine) 22));
                                        }
                                        MixedMallPreloadUtil.LJIIZILJ(str4, z5);
                                    }
                                    if (eCHybridConfigDTO != null && (nativeTemplates = eCHybridConfigDTO.getNativeTemplates()) != null) {
                                        IECNativeDataEngine iECNativeDataEngine3 = iECNativeDataEngine;
                                        ECMallLogUtil.LIZLLL(c0nfs, "start preload native template");
                                        LayoutFactory.LIZIZ(iECNativeDataEngine3, nativeTemplates);
                                    }
                                }
                            });
                        }
                    };
                    if (z2) {
                        runnable.run();
                    } else {
                        LIZLLL().submit(runnable);
                    }
                } else {
                    return;
                }
            }
            if (!appContextManager.isLegou() && ShoppingMallOptExperiment.LIZ()) {
                LJIIL(LJFF(), false);
            } else {
                if (!appContextManager.isLegou() || ABManager.getInstance().getIntValue(true, "ec_mall_legou_preload_task_opt", 31744, 0) == 2) {
                    return;
                }
                LJIIL(LJFF(), false);
            }
        }
    }

    public static void LJIILJJIL(final String str, final String str2, final String str3, final boolean z, final boolean z2, final String str4, final List list) {
        Runnable runnable = new Runnable() { // from class: X.0NAQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MixedMallPreloadUtil mixedMallPreloadUtil = MixedMallPreloadUtil.LIZ;
                boolean z3 = z;
                String str5 = str;
                String str6 = str2;
                String str7 = str3;
                String str8 = str4;
                boolean z4 = z2;
                List<InterfaceC584340MpB> list2 = list;
                mixedMallPreloadUtil.getClass();
                Lazy lazy = ECMallLogUtil.LIZ;
                C0NB9 c0nb9 = MixedMallPreloadUtil.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startPreloadWithConfig, timestamp = ");
                sb.append(System.currentTimeMillis());
                sb.append(", enterMall = ");
                sb.append(z3);
                sb.append(", sceneID = ");
                sb.append(str5);
                sb.append(", pageName = ");
                sb.append(str6);
                sb.append(", cacheKey = ");
                sb.append(str7);
                sb.append(", dataEngineTag = ");
                sb.append(str8);
                ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb));
                ECHybrid eCHybrid = ECHybrid.INSTANCE;
                HybridHostService hybridHostService = new HybridHostService();
                ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                eCHybrid.getClass();
                if (ECHybrid.LIZ == null || ECHybrid.LIZIZ == null) {
                    ECHybrid.LJ(hybridHostService, iOExecutor);
                }
                Activity mainActivity = ActivityStack.getMainActivity();
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                InterfaceC584010Moe interfaceC584010MoeLIZJ = IECNativeMallHomePageServiceImpl.LJIILJJIL().LIZJ(str6);
                if (interfaceC584010MoeLIZJ != null) {
                    ExecutorService executorService = (ExecutorService) MixedMallPreloadUtil.LIZLLL.getValue();
                    MixedMallPreloadUtil$startPreloadWithConfig$1 mixedMallPreloadUtil$startPreloadWithConfig$1 = new MixedMallPreloadUtil$startPreloadWithConfig$1(mixedMallPreloadUtil);
                    ScheduledExecutorService scheduledExecutor = ThreadPoolHelper.getScheduledExecutor();
                    Intrinsics.checkNotNullExpressionValue(scheduledExecutor, "getScheduledExecutor(...)");
                    interfaceC584010MoeLIZJ.LIZJ(new C0NAP(applicationContext, str6, str7, z4, mainActivity, str8, executorService, z3, mixedMallPreloadUtil$startPreloadWithConfig$1, scheduledExecutor, str5, list2, MixedMallPreloadUtil.LJFF), (C0NAA) MixedMallPreloadUtil.LIZJ.getValue());
                }
            }
        };
        if (ABManager.getInstance().getIntValue(true, "ec_mall_preload_dispatch_opt", 31744, 0) > 0) {
            if (C501530Jeu.LIZ()) {
                LIZLLL().submit(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        LJFF.take(1L).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(runnable, 567), 122));
    }
}
