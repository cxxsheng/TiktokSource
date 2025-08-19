package com.ss.android.ugc.push.permission_dialog.popupnotice;

import O.O;
import X.C1341050ktQ;
import X.C15D7;
import X.C15DJ;
import X.C3191015m;
import X.C453970HkO;
import X.C788780Uq9;
import X.InterfaceC1659530tB6;
import Y.AObjectS141S0100000_1;
import Y.AObjectS177S0100000_40;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.HashSet;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PushPermissionFollowTabComponent extends AbsFeedComponent {
    public final HashSet<Integer> j;
    public boolean k;
    public final TransmitHandler l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS177S0100000_40 f14083m;
    public final AObjectS177S0100000_40 n;
    public final AObjectS177S0100000_40 o;
    public final AObjectS177S0100000_40 p;
    public final AObjectS141S0100000_1 q;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PushPermissionFollowTabComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushPermissionFollowTabComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        if (C453970HkO.LIZ == null) {
            C453970HkO.LIZ = this;
        }
        this.j = new HashSet<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PushPermissionFollowTabComponent_<init>_handler");
        this.l = transmitHandler;
        this.f14083m = new AObjectS177S0100000_40(this, 76);
        this.n = new AObjectS177S0100000_40(this, 75);
        this.o = new AObjectS177S0100000_40(this, 74);
        this.p = new AObjectS177S0100000_40(this, 77);
        this.q = new AObjectS141S0100000_1(this, 75);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(final int i) {
        FeedItemFragmentVM feedVM;
        super.onPageSelected(i);
        FeedItemFragmentVM feedVM2 = null;
        QmiHandler.removeCallbacksAndMessages2(this.l, null);
        this.l.postDelayed(new Runnable() { // from class: X.12ow
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.j.contains(Integer.valueOf(i))) {
                    this.a.j.add(Integer.valueOf(i));
                }
            }
        }, 2000L);
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            feedVM = currentViewHolder.getFeedVM();
        } else {
            feedVM = null;
        }
        if (getFragment() != null && feedVM != null) {
            QLiveData<String> qLiveData = feedVM.p;
            if (qLiveData != null) {
                qLiveData.removeObserver(this.f14083m);
            }
            QLiveData<String> qLiveData2 = feedVM.P3;
            if (qLiveData2 != null) {
                qLiveData2.removeObserver(this.f14083m);
            }
            QLiveData<C788780Uq9> qLiveData3 = feedVM.A4;
            if (qLiveData3 != null) {
                qLiveData3.removeObserver(this.n);
            }
            QLiveData<Pair<C1341050ktQ, Boolean>> qLiveData4 = feedVM.C4;
            if (qLiveData4 != null) {
                qLiveData4.removeObserver(this.o);
            }
            QLiveData<ShareCompleteEvent> qLiveData5 = feedVM.u1;
            if (qLiveData5 != null) {
                qLiveData5.removeObserver(this.p);
            }
            QLiveData<Boolean> qLiveData6 = feedVM.r;
            if (qLiveData6 != null) {
                qLiveData6.removeObserver(this.q);
            }
        }
        IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
        if (currentViewHolder2 != null) {
            feedVM2 = currentViewHolder2.getFeedVM();
        }
        Fragment fragment = getFragment();
        if (fragment != null && feedVM2 != null) {
            QLiveData<String> qLiveData7 = feedVM2.p;
            if (qLiveData7 != null) {
                qLiveData7.observe(fragment, this.f14083m);
            }
            QLiveData<String> qLiveData8 = feedVM2.P3;
            if (qLiveData8 != null) {
                qLiveData8.observe(fragment, this.f14083m);
            }
            QLiveData<C788780Uq9> qLiveData9 = feedVM2.A4;
            if (qLiveData9 != null) {
                qLiveData9.observe(fragment, this.n);
            }
            QLiveData<Pair<C1341050ktQ, Boolean>> qLiveData10 = feedVM2.C4;
            if (qLiveData10 != null) {
                qLiveData10.observe(fragment, this.o);
            }
            QLiveData<ShareCompleteEvent> qLiveData11 = feedVM2.u1;
            if (qLiveData11 != null) {
                qLiveData11.observe(fragment, this.p);
            }
            QLiveData<Boolean> qLiveData12 = feedVM2.r;
            if (qLiveData12 != null) {
                qLiveData12.observe(fragment, this.q);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, X.15DJ] */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.lang.Boolean] */
    public static boolean LJJZ(PushPermissionFollowTabComponent pushPermissionFollowTabComponent) {
        boolean z;
        Long l;
        boolean z2 = false;
        if (!pushPermissionFollowTabComponent.k || !C3191015m.LIZ()) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enter_from", "homepage_follow");
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            Aweme currentAweme = pushPermissionFollowTabComponent.getCurrentAweme();
            if (currentAweme != null) {
                l = currentAweme.authorUserId;
            } else {
                l = null;
            }
            jSONObject3.put("event_author_id", l);
            jSONObject2.put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            jSONObject2.put("toast_enable", ProfileManager.VERSION);
            jSONObject2.put("event_type", PermissionScene.SCENE_HOMEPAGE_FOLLOW_DEPTH.getScene());
            jSONObject.put("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.pop21.pus37", "re", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("reportEventForNoticePermission exception ", e.getMessage()));
        }
        FragmentActivity nullableActivity = pushPermissionFollowTabComponent.getNullableActivity();
        if (nullableActivity != null) {
            IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
            PermissionScene permissionScene = PermissionScene.SCENE_HOMEPAGE_FOLLOW_DEPTH;
            iPushApiCreateIPushApibyMonsterPlugin.unregisterPitayaPushPermissionGuideTriggerListener(permissionScene);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (ABManager.getInstance().getIntValue(true, "follow_show_push_guide", 31744, 0) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                callResult.value = Boolean.valueOf(z);
            }
            if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    callScope2.getCallResult().value = new C15DJ(nullableActivity);
                }
                iPushApiCreateIPushApibyMonsterPlugin.registerPitayaPushPermissionGuideTriggerListener(permissionScene, (IBasePushPermissionLoadStrategy) callScope2.getCallResult().value);
            } else {
                CallScope callScope3 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope3.getHasMatched()) {
                    CallResult callResult2 = callScope3.getCallResult();
                    if (ABManager.getInstance().getIntValue(true, "follow_show_push_guide", 31744, 0) == 2) {
                        z2 = true;
                    }
                    callResult2.value = Boolean.valueOf(z2);
                }
                if (((Boolean) callScope3.getCallResult().value).booleanValue()) {
                    iPushApiCreateIPushApibyMonsterPlugin.registerPitayaPushPermissionGuideTriggerListener(permissionScene, new C15D7(nullableActivity));
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_follow_depth_consumption", jSONObject, "com.ss.android.ugc.push.permission_dialog.popupnotice.PushPermissionFollowTabComponent", "com.ss.android.ugc.push.permission_dialog.popupnotice.PushPermissionFollowTabComponent", "reportEvent", "(Ljava/lang/String;)V", "0");
            return true;
        }
        return true;
    }
}
