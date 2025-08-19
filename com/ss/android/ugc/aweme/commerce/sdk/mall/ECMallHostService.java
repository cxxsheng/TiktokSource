package com.ss.android.ugc.aweme.commerce.sdk.mall;

import X.C0I2W;
import X.C0NG4;
import X.C0NG5;
import X.C0NG6;
import X.C1252150ia2;
import X.C1259950imc;
import X.C1528520pln;
import X.C583450Mnk;
import X.C584410MpI;
import X.C997103oM;
import X.InterfaceC584580MpZ;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.shopping.api.mall.IECMallHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.feed.live.ECCheckliveStatusManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.EntranceLynxEnvHelper;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallHostService extends GeckoUpdateListener implements IECMallHostService {
    public static volatile ECMallHostService LIZJ;
    public final Set<InterfaceC584580MpZ> LIZ = new LinkedHashSet();
    public final long LIZIZ = -1;

    public static ECMallHostService LJIIJ() {
        if (LIZJ == null) {
            synchronized (ECMallHostService.class) {
                if (LIZJ == null) {
                    LIZJ = new ECMallHostService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHostService
    public final void LJI() {
        EntranceLynxEnvHelper.LIZ.LIZ();
    }

    public static IECMallHostService LJIIIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMallHostService.class, false);
        if (serviceFromMap != null) {
            return (IECMallHostService) serviceFromMap;
        }
        return LJIIJ();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHostService
    public final void LIZJ() {
        CopyOnWriteArraySet<Function0<Unit>> copyOnWriteArraySet = C0I2W.d;
        if (copyOnWriteArraySet.size() != 0) {
            synchronized (copyOnWriteArraySet) {
                copyOnWriteArraySet.clear();
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHostService
    public final Map<String, Object> LJ() {
        Object objCreateFailure;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            C1252150ia2.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            objCreateFailure = Boolean.valueOf(C1252150ia2.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ecm10", "gappboo1met2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        linkedHashMap.put("app_first_launch", Integer.valueOf(Intrinsics.areEqual(objCreateFailure, Boolean.TRUE) ? 1 : 0));
        C1259950imc c1259950imc = C997103oM.LIZ;
        linkedHashMap.put("app_cold_boot", Integer.valueOf(c1259950imc.LJIJI ? 1 : 0));
        linkedHashMap.put("app_user_agree_privacy", Integer.valueOf(c1259950imc.LJIJJ ? 1 : 0));
        linkedHashMap.put("t_app_attach_base_context_begin", Long.valueOf(c1259950imc.LJIIIIZZ));
        linkedHashMap.put("t_app_attach_base_context_end", Long.valueOf(c1259950imc.LJIIIZ));
        linkedHashMap.put("t_app_create_begin", Long.valueOf(c1259950imc.LJIIJ));
        linkedHashMap.put("t_app_create_end", Long.valueOf(c1259950imc.LJIIJJI));
        linkedHashMap.put("t_homepage_create_begin", Long.valueOf(c1259950imc.LJIILIIL));
        linkedHashMap.put("t_homepage_create_end", Long.valueOf(c1259950imc.LJIILJJIL));
        linkedHashMap.put("t_homepage_resume_begin", Long.valueOf(c1259950imc.LJIILL));
        linkedHashMap.put("t_homepage_resume_end", Long.valueOf(c1259950imc.LJIILLIIL));
        linkedHashMap.put("t_privacy_dialog_showed", Long.valueOf(c1259950imc.LJIIZILJ));
        linkedHashMap.put("t_privacy_dialog_dismissed", Long.valueOf(c1259950imc.LJIJ));
        c1259950imc.getClass();
        linkedHashMap.put("has_splash_marketing", Boolean.FALSE);
        linkedHashMap.put("t_prefetch_task_start", Long.valueOf(this.LIZIZ));
        return linkedHashMap;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHostService
    public final Map<String, Object> LIZ(String apiKey) {
        Map<String, Object> mapLIZ;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        if (iLegouBizServiceLJJIJLIJ == null || (mapLIZ = iLegouBizServiceLJJIJLIJ.LIZ(apiKey)) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return mapLIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHostService
    public final void LIZLLL(C584410MpI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.LIZ) {
            if (this.LIZ.isEmpty()) {
                this.LIZ.add(listener);
                GeckoGlobalManager.registerGeckoUpdateListener(this);
            }
            this.LIZ.add(listener);
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onCleanRes(GeckoUpdateListener.GeckoParams geckoParams) {
        String str;
        synchronized (this.LIZ) {
            for (InterfaceC584580MpZ interfaceC584580MpZ : this.LIZ) {
                Long lValueOf = null;
                if (geckoParams != null) {
                    str = geckoParams.channel;
                    lValueOf = Long.valueOf(geckoParams.version);
                } else {
                    str = null;
                }
                interfaceC584580MpZ.LIZIZ(lValueOf, str);
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHostService
    public final Map<String, Object> LJII(Context context) {
        Integer numLIZJ;
        Integer numLIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C0NG6.LIZ() && (numLIZJ = C0NG6.LIZJ(context)) != null && numLIZJ.intValue() > 0 && (numLIZLLL = C0NG6.LIZLLL(context)) != null) {
            float fIntValue = (numLIZLLL.intValue() - numLIZJ.intValue()) / 2.0f;
            return MapsKt__MapsKt.mapOf(TuplesKt.to("mallContainerRealWidth", numLIZJ), TuplesKt.to("mallContainerMarginLeft", Float.valueOf(fIntValue)), TuplesKt.to("mallContainerMarginRight", Float.valueOf(fIntValue)));
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHostService
    public final C583450Mnk LJFF(C583450Mnk c583450Mnk) {
        C583450Mnk firstScreenAnalyseBean = c583450Mnk;
        Intrinsics.checkNotNullParameter(firstScreenAnalyseBean, "firstScreenAnalyseBean");
        C0NG5 c0ng5LIZIZ = C0NG4.LIZIZ("MainPageFragment");
        if (c0ng5LIZIZ.LIZ()) {
            firstScreenAnalyseBean = C583450Mnk.LIZ(firstScreenAnalyseBean, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, c0ng5LIZIZ.LIZ, c0ng5LIZIZ.LIZIZ, c0ng5LIZIZ.LIZJ, c0ng5LIZIZ.LIZLLL, c0ng5LIZIZ.LJ, c0ng5LIZIZ.LJFF, c0ng5LIZIZ.LJI, c0ng5LIZIZ.LJII, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -1, 67108863, 1073741820);
        }
        C0NG5 c0ng5LIZIZ2 = C0NG4.LIZIZ("MallHomeFragment");
        C0NG5 c0ng5LIZIZ3 = C0NG4.LIZIZ("MallCategoryTabFragment");
        if (c0ng5LIZIZ3.LIZ() && c0ng5LIZIZ2.LIZ()) {
            firstScreenAnalyseBean = C583450Mnk.LIZ(firstScreenAnalyseBean, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, c0ng5LIZIZ3.LIZ, c0ng5LIZIZ3.LIZIZ, c0ng5LIZIZ3.LIZJ, c0ng5LIZIZ3.LIZLLL, c0ng5LIZIZ3.LJ, c0ng5LIZIZ3.LJFF, c0ng5LIZIZ3.LJI, c0ng5LIZIZ3.LJII, c0ng5LIZIZ2.LIZ, c0ng5LIZIZ2.LIZIZ, c0ng5LIZIZ2.LIZJ, c0ng5LIZIZ2.LIZLLL, c0ng5LIZIZ2.LJ, c0ng5LIZIZ2.LJFF, c0ng5LIZIZ2.LJI, c0ng5LIZIZ2.LJII, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -1, -67107841, 1073741823);
        }
        return C583450Mnk.LIZ(firstScreenAnalyseBean, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, C0NG4.LIZ("ec_hybrid_recycle_view_layout_start"), C0NG4.LIZ("ec_hybrid_recycle_view_layout_end"), C0NG4.LIZ("ec_hybrid_recycle_view_real_data_layout_start"), C0NG4.LIZ("ec_hybrid_recycle_view_real_data_layout_end"), C0NG4.LIZ("ec_hybrid_recycle_view_draw_start"), C0NG4.LIZ("ec_hybrid_recycle_view_draw_end"), C0NG4.LIZ("ec_hybrid_recycle_view_real_data_draw_start"), C0NG4.LIZ("ec_hybrid_recycle_view_real_data_draw_end"), null, null, null, null, null, null, C0NG4.LIZ("t_mall_pre_init_lynx_start"), C0NG4.LIZ("t_mall_pre_init_lynx_end"), null, null, C0NG4.LIZ("optimize_config_center_end"), null, null, C0NG4.LIZ("ttnet_init_end"), null, false, -1, -1, -1, 1001651203);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
        String channel;
        synchronized (this.LIZ) {
            for (InterfaceC584580MpZ interfaceC584580MpZ : this.LIZ) {
                if (updatePackage != null) {
                    channel = updatePackage.getChannel();
                } else {
                    channel = null;
                }
                interfaceC584580MpZ.LIZ(Long.valueOf(j), channel);
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHostService
    public final ECCheckliveStatusManager LJIIIIZZ(String scene, ECHybridListEngine eCHybridListEngine, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        return new ECCheckliveStatusManager(scene, eCHybridListEngine, lifecycle);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHostService
    public final void LIZIZ(String url, String str, PreloadType preloadType, int i, boolean z, boolean z2) throws Throwable {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(preloadType, "preloadType");
        String str2 = "mall";
        if (z2) {
            Forest forest = ForestLoader.INSTANCE.getDefault();
            if (str != null) {
                str2 = str;
            }
            TaskConfig taskConfig = new TaskConfig("");
            taskConfig.setCustomMaxAge(Integer.valueOf(i));
            ForestLoader.LJFF(forest, url, null, str2, null, preloadType, taskConfig, new C1528520pln(null, 3), z);
            return;
        }
        Forest forest2 = ForestLoader.INSTANCE.getDefault();
        if (str != null) {
            str2 = str;
        }
        TaskConfig taskConfig2 = new TaskConfig("");
        taskConfig2.setCustomMaxAge(Integer.valueOf(i));
        ForestLoader.LIZLLL(forest2, url, null, str2, null, preloadType, taskConfig2, z);
    }
}
