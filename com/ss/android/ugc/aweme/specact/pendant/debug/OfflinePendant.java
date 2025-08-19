package com.ss.android.ugc.aweme.specact.pendant.debug;

import X.C1FQA;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl;
import com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.local_test.services.UgDebugEditButtonViewProvider;
import com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import com.ss.android.ugc.aweme.specact.pendant.sync.PendantSyncData;
import com.ss.android.ugc.aweme.specact.utils.ServerTimeUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class OfflinePendant implements UgDebugEditButtonViewProvider {
    public static volatile OfflinePendant LIZ;

    public static OfflinePendant LIZ() {
        if (LIZ == null) {
            synchronized (OfflinePendant.class) {
                if (LIZ == null) {
                    LIZ = new OfflinePendant();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugEditButtonViewProvider
    public final String btnText() {
        return "下线挂件";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugEditButtonViewProvider
    public final String debugTitle() {
        return "挂件下线/熔断";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugEditButtonViewProvider
    public final Function1<String, Unit> btnClickAction() {
        return (AnonymousClass1) new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.specact.pendant.debug.OfflinePendant.btnClickAction.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                Object objCreateFailure;
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    objCreateFailure = Long.valueOf(Long.parseLong(it));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.pen1.deb.OfflinePendant$btnClickAction$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    final long jLongValue = ((Number) objCreateFailure).longValue();
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "OfflinePendant$btnClickAction$1_invoke");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0fvI
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            PendantSyncData pendantSyncData = new PendantSyncData();
                            long j = jLongValue;
                            pendantSyncData.setNotPullBack(true);
                            pendantSyncData.setDataType(3);
                            pendantSyncData.getResourceType();
                            pendantSyncData.setResourceId(j);
                            pendantSyncData.setOnlineVersion(Long.MAX_VALUE);
                            ServerTimeUtil.LIZ.getClass();
                            pendantSyncData.setServerPushTime(Long.valueOf(ServerTimeUtil.LIZ()));
                            C1117450f4m.LIZ(pendantSyncData);
                        }
                    }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppMonitor.INSTANCE.getCurrentActivity(), "resource_id为" + jLongValue + "的10s后将挂件下线", 1));
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppMonitor.INSTANCE.getCurrentActivity(), "输入的resource_id有误", 1));
                }
                return Unit.INSTANCE;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugEditButtonViewProvider
    public final String hintText() {
        C1FQA lastFissionFeedPendantManager;
        UniversalPendantManager universalPendantManager;
        UgAwemeActivitySetting ugAwemeActivitySetting;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ;
        IRecommendFeedComponentService iRecommendFeedComponentServiceLIZIZ = RecommendFeedComponentServiceImpl.LIZIZ();
        Long resourceId = null;
        if (iRecommendFeedComponentServiceLIZIZ != null && (feedFragmentPanelServiceImplLIZ = iRecommendFeedComponentServiceLIZIZ.LIZ()) != null) {
            lastFissionFeedPendantManager = feedFragmentPanelServiceImplLIZ.getLastFissionFeedPendantManager();
        } else {
            lastFissionFeedPendantManager = null;
        }
        if (lastFissionFeedPendantManager instanceof UniversalPendantManager) {
            universalPendantManager = (UniversalPendantManager) lastFissionFeedPendantManager;
        } else {
            universalPendantManager = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前挂件resource_id为");
        if (universalPendantManager != null && (ugAwemeActivitySetting = universalPendantManager.c) != null) {
            resourceId = ugAwemeActivitySetting.getResourceId();
        }
        sb.append(resourceId);
        return StringBuilderCache.release(sb);
    }
}
