package com.ss.android.ugc.aweme.campaign_impl.service;

import X.C0UKI;
import X.C0UKO;
import X.C0UKP;
import X.C0UN5;
import X.C1039703vE;
import X.C1102070efy;
import X.C1102100eg1;
import X.C1106150emY;
import X.C1106190emc;
import X.C1106640enL;
import X.C1107000env;
import X.C1107060eo1;
import X.C1107100eo5;
import X.C1109170erQ;
import X.C970803k7;
import X.InterfaceC1102640egt;
import X.InterfaceC1103280ehv;
import X.InterfaceC1106010emK;
import X.InterfaceC1106670enO;
import X.InterfaceC1107040enz;
import X.InterfaceC1107450eoe;
import X.InterfaceC774730UKm;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignDependencyService;
import com.ss.android.ugc.aweme.campaign_impl.event.LivePreviewLiveData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.campaign.host.CoinServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public final class CampaignDependencyServiceDouyinImpl implements ICampaignDependencyService, ByteXGenericLifecycleObserver {
    public static volatile CampaignDependencyServiceDouyinImpl b;
    public final String a = "CampaignDependencyServiceDouyinImpl";

    public static CampaignDependencyServiceDouyinImpl LIZ() {
        if (b == null) {
            synchronized (CampaignDependencyServiceDouyinImpl.class) {
                if (b == null) {
                    b = new CampaignDependencyServiceDouyinImpl();
                }
            }
        }
        return b;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.campaign_api.api.ICampaignDependencyService
    public final void initDependency(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        try {
            C970803k7 c970803k7 = new C970803k7();
            C1039703vE.LIZ.getClass();
            ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
            Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
            if (obj != null && (obj instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class), c970803k7);
            C1106640enL c1106640enL = new C1106640enL();
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class));
            if (obj2 != null && (obj2 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj2).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class), c1106640enL);
            C1102100eg1 c1102100eg1 = new C1102100eg1();
            Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKO.class));
            if (obj3 != null && (obj3 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj3).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(C0UKO.class), c1102100eg1);
            C1102070efy c1102070efy = new C1102070efy();
            Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKP.class));
            if (obj4 != null && (obj4 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj4).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(C0UKP.class), c1102070efy);
            C1107060eo1 c1107060eo1 = new C1107060eo1(fragmentActivity);
            Object obj5 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
            if (obj5 != null && (obj5 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj5).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class), c1107060eo1);
            C1107000env c1107000env = new C1107000env(fragmentActivity);
            Object obj6 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UN5.class));
            if (obj6 != null && (obj6 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj6).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(C0UN5.class), c1107000env);
            C1109170erQ c1109170erQ = new C1109170erQ(fragmentActivity);
            Object obj7 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
            if (obj7 != null && (obj7 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj7).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class), c1109170erQ);
            C1106190emc c1106190emc = new C1106190emc(fragmentActivity);
            Object obj8 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKI.class));
            if (obj8 != null && (obj8 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj8).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(C0UKI.class), c1106190emc);
            C1107100eo5 c1107100eo5 = new C1107100eo5();
            Object obj9 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC774730UKm.class));
            if (obj9 != null && (obj9 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj9).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC774730UKm.class), c1107100eo5);
            LivePreviewLiveData livePreviewLiveData = new LivePreviewLiveData();
            Object obj10 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1103280ehv.class));
            if (obj10 != null && (obj10 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj10).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1103280ehv.class), livePreviewLiveData);
            CoinServiceImpl.LJIIIZ().LJI(fragmentActivity);
            CampaignLogger.INSTANCE.i(this.a, "init done");
            EventBusWrapper.post(new C1106150emY());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.se.cam59", "indep1", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e(this.a, "init: ", e);
            CrashlyticsWrapper.log(this.a, "init : " + e);
        }
    }
}
