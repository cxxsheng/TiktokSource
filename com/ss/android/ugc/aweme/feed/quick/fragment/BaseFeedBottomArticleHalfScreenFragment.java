package com.ss.android.ugc.aweme.feed.quick.fragment;

import X.AbstractC20613515ec;
import X.C1200520hEl;
import X.C1324640kSx;
import X.C19MS;
import X.C19MT;
import X.C1EW0;
import X.C2157908Qs;
import Y.ACListenerS42S0100000_4;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS91S0100100_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public abstract class BaseFeedBottomArticleHalfScreenFragment extends AbstractC20613515ec {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f10010t = 0;
    public CoordinatorLayout h;
    public BulletContainerView j;
    public BulletContainerView k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public CustomBottomBehavior<View> f10011m;
    public FrameLayout n;
    public FrameLayout o;
    public C1EW0 p;
    public boolean q;
    public final String e = "BaseFeedBottomArticleHalfScreenFragment";
    public final String f = "onSaveState";
    public final String g = "toutiao_related_article_70screen_popup_cost_time";
    public String r = "";
    public final C2157908Qs s = new JsEventSubscriber() { // from class: X.08Qs
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            CustomBottomBehavior<View> customBottomBehavior = this.a.f10011m;
            if (customBottomBehavior != null) {
                customBottomBehavior.setState(5);
            }
        }
    };

    public void CV() {
    }

    public void EV() {
    }

    public abstract int getLayoutId();

    @Override // X.AbstractC20613515ec, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/quick/fragment/BaseFeedBottomArticleHalfScreenFragment";
    }

    @Override // X.AbstractC20613515ec, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseFeedBottomArticleHalfScreenFragment";
    }

    public abstract void onShowHeightPercentChange(float f);

    public abstract Uri vV();

    public abstract Uri wV();

    public void FV() {
        EventCenter.registerJsEventSubscriber("closeNativeWebview", this.s);
    }

    public void HV() {
        EventCenter.unregisterJsEventSubscriber("closeNativeWebview", this.s);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1EW7] */
    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        final ?? r2 = new IEvent() { // from class: X.1EW7
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return "onHide";
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return new JSONObject();
            }
        };
        BulletContainerView bulletContainerView = this.k;
        if (bulletContainerView != null) {
            TimonTransmit.android_view_View_post(bulletContainerView, new Runnable() { // from class: X.1EW4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BulletContainerView bulletContainerView2 = this.a.k;
                    if (bulletContainerView2 != null) {
                        bulletContainerView2.onEvent(r2);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        HV();
        C1EW0 c1ew0 = this.p;
        if (c1ew0 != null) {
            c1ew0.onDestroy();
        }
        BulletContainerView bulletContainerView = this.k;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        BulletContainerView bulletContainerView2 = this.j;
        if (bulletContainerView2 != null) {
            bulletContainerView2.release();
        }
        this.r = "";
        this.q = false;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1EW8] */
    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        Boolean boolValueOf;
        super.onResume();
        final ?? r2 = new IEvent() { // from class: X.1EW8
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return "onShow";
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return new JSONObject();
            }
        };
        BulletContainerView bulletContainerView = this.k;
        if (bulletContainerView != null) {
            TimonTransmit.android_view_View_post(bulletContainerView, new Runnable() { // from class: X.1EW1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BulletContainerView bulletContainerView2 = this.a.k;
                    if (bulletContainerView2 != null) {
                        bulletContainerView2.onEvent(r2);
                    }
                    BaseFeedBottomArticleHalfScreenFragment.AV(this.a.k);
                }
            });
        }
        C1EW0 c1ew0 = this.p;
        if (c1ew0 != null) {
            boolValueOf = Boolean.valueOf(c1ew0.LIZJ());
        } else {
            boolValueOf = null;
        }
        FrameLayout frameLayout = this.o;
        if (frameLayout != null && boolValueOf != null && !Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            ALogService.LIZLLL("FeedHalfScreenDiversionHelper", "[onResume]");
            C1324640kSx.LIZ(frameLayout);
        }
    }

    public void xV() {
        long jLIZIZ;
        String str = this.g;
        JSONObject jSONObject = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1EW0 c1ew0 = this.p;
        if (c1ew0 != null) {
            jLIZIZ = c1ew0.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        jSONObject.put("cost_time", jCurrentTimeMillis - jLIZIZ);
        jSONObject.put("type", "panel_show");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment", "com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment", "reportPanelShow", "()V", "0");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        BulletContainerView bulletContainerView = this.k;
        if (bulletContainerView != null) {
            bulletContainerView.loadUri(vV(), null, null, null, new C1200520hEl(new ALambdaS91S0100100_49(this, jCurrentTimeMillis2, 0), new ALambdaS880S0100000_49(this, 148)));
        }
        BulletContainerView bulletContainerView2 = this.j;
        if (bulletContainerView2 != null) {
            bulletContainerView2.loadUri(wV(), null, null, null, new C1200520hEl(new ALambdaS880S0100000_49(this, 149), null));
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1E7R] */
    public static void AV(final BulletContainerView bulletContainerView) {
        final ?? r1 = new IEvent() { // from class: X.1E7R
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return "viewAppeared";
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return new JSONObject();
            }
        };
        if (bulletContainerView != null) {
            TimonTransmit.android_view_View_post(bulletContainerView, new Runnable() { // from class: X.1E7S
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    bulletContainerView.onEvent(r1);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean(this.f, true);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1EVs] */
    public void BV(final float f) {
        final ?? r2 = new IEvent() { // from class: X.1EVs
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return "notifyLynxViewHeight";
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                float f2 = f;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heightPercent", String.valueOf(f2));
                jSONObject.put("data", jSONObject2);
                return jSONObject;
            }
        };
        BulletContainerView bulletContainerView = this.j;
        if (bulletContainerView != null) {
            TimonTransmit.android_view_View_post(bulletContainerView, new Runnable() { // from class: X.1EVt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BulletContainerView bulletContainerView2 = this.a.j;
                    if (bulletContainerView2 != null) {
                        bulletContainerView2.onEvent(r2);
                    }
                }
            });
        }
        BulletContainerView bulletContainerView2 = this.k;
        if (bulletContainerView2 != null) {
            TimonTransmit.android_view_View_post(bulletContainerView2, new Runnable() { // from class: X.1EW3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BulletContainerView bulletContainerView3 = this.a.k;
                    if (bulletContainerView3 != null) {
                        bulletContainerView3.onEvent(r2);
                    }
                }
            });
        }
    }

    public void zV(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        String str = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("err: ");
        sb.append(e.getMessage());
        sb.append(" contentViewUri: ");
        sb.append(vV());
        sb.append(" topViewUri: ");
        sb.append(wV());
        ALogService.LIZ(str, StringBuilderCache.release(sb));
    }

    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.h = (CoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ts8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_1);
        this.j = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qa__res_0x7f0a6c8c);
        this.k = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qao);
        this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.knz);
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.loading_view);
        this.o = new FrameLayout(view.getContext());
    }

    @Override // X.AbstractC20613515ec, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        CoordinatorLayout coordinatorLayout = this.h;
        if (coordinatorLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(coordinatorLayout, new ACListenerS42S0100000_4(this, 277));
        }
        if (bundle != null && bundle.getBoolean(this.f)) {
            C19MT callback = C19MS.LIZLLL();
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.p = callback;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void GV(String str, ClientParamsConfig clientParamsConfig) throws JSONException {
        Float fLIZIZ;
        int iAreEqual;
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("source", this.r);
        jSONObject.putOpt("action", str);
        if (clientParamsConfig != null) {
            fLIZIZ = clientParamsConfig.LIZIZ();
        } else {
            fLIZIZ = null;
        }
        jSONObject.putOpt("height_ratio", fLIZIZ);
        int iAreEqual2 = 0;
        if (clientParamsConfig != null) {
            iAreEqual = Intrinsics.areEqual(clientParamsConfig.isVideoPause(), Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        jSONObject.putOpt("is_video_pause", Integer.valueOf(iAreEqual));
        if (clientParamsConfig != null) {
            iAreEqual2 = Intrinsics.areEqual(clientParamsConfig.LIZJ(), Boolean.TRUE);
        }
        jSONObject.putOpt("is_video_scale", Integer.valueOf(iAreEqual2));
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("toutiao_related_article_panel_event", jSONObject, "com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment", "com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment", "reportPanelEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/quick/fragment/ClientParamsConfig;)V", "0");
    }

    @Override // X.AbstractC20613515ec
    public final void uV(CoordinatorLayout coordinatorLayout, LayoutInflater inflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        coordinatorLayout.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getLayoutId(), viewGroup, false));
    }
}
