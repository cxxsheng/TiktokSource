package com.ss.android.ugc.aweme.ad.feed.quickpendant.base;

import X.C21417318ky;
import X.InterfaceC21417518l0;
import X.InterfaceC879140YUb;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.commercialize.depend.CommercializeAdServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.AdComponentMonitorLogService;
import com.ss.android.ugc.aweme.commercialize.service.IAdComponentMonitorLogService;
import com.ss.android.ugc.aweme.commercialize_ad_api.service.ICommercializeAdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes40.dex */
public abstract class BasePendantPresenter extends QPresenter implements View.OnClickListener {
    public static final Companion c = new Companion();
    public C21417318ky a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy((BasePendantPresenter$adDepend$2) new Function0<InterfaceC21417518l0>() { // from class: com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter$adDepend$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ InterfaceC21417518l0 invoke() {
            ICommercializeAdService iCommercializeAdServiceLIZIZ;
            KProperty<Object>[] kPropertyArr = CommercializeAdServiceImpl.LIZIZ;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercializeAdService.class, false);
            if (serviceFromMap != null) {
                iCommercializeAdServiceLIZIZ = (ICommercializeAdService) serviceFromMap;
            } else {
                iCommercializeAdServiceLIZIZ = CommercializeAdServiceImpl.LIZIZ();
            }
            InterfaceC879140YUb interfaceC879140YUbLIZ = iCommercializeAdServiceLIZIZ.LIZ(4);
            if (interfaceC879140YUbLIZ instanceof InterfaceC21417518l0) {
                return (InterfaceC21417518l0) interfaceC879140YUbLIZ;
            }
            return null;
        }
    });

    public void T(C21417318ky model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public abstract void U(Aweme aweme, String str, boolean z);

    public abstract boolean V(QModel qModel);

    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C21417318ky c21417318ky;
        Aweme aweme;
        boolean z;
        if (!V(qModel)) {
            return;
        }
        boolean z2 = qModel instanceof C21417318ky;
        String str = null;
        if (z2) {
            c21417318ky = (C21417318ky) qModel;
        } else {
            c21417318ky = null;
        }
        this.a = c21417318ky;
        if (c21417318ky != null && (aweme = c21417318ky.c) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().view(), this);
            C21417318ky c21417318ky2 = this.a;
            if (c21417318ky2 != null) {
                z = c21417318ky2.a;
                str = c21417318ky2.b;
            } else {
                z = false;
            }
            U(aweme, str, z);
            if (!z2) {
                return;
            }
            T((C21417318ky) qModel);
        }
    }

    /* loaded from: classes14.dex */
    public static final class Companion {
        @JvmStatic
        public static void LIZ(Aweme aweme, String str, AnimationImageView pendantView, boolean z, Runnable runnable) {
            AwemeRawAd awemeRawAdLIZIZ;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(pendantView, "pendantView");
            if (str != null && str.length() > 0) {
                IAdComponentMonitorLogService iAdComponentMonitorLogServiceLJ = AdComponentMonitorLogService.LJ();
                pendantView.loop(true);
                if (!z && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    iAdComponentMonitorLogServiceLJ = iAdComponentMonitorLogServiceLJ;
                    iAdComponentMonitorLogServiceLJ.LIZLLL(-1, awemeRawAdLIZIZ.getCreativeId(), "preload_start", awemeRawAdLIZIZ.getLogExtra(), aweme.getAid());
                }
                try {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new BasePendantPresenter$Companion$bindLottieView$2(z, aweme, pendantView, str, iAdComponentMonitorLogServiceLJ, runnable, null), 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.qui19.ba.bas190", "bilotv", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
            }
        }
    }
}
