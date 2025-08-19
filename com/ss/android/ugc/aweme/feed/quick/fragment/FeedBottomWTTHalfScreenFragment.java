package com.ss.android.ugc.aweme.feed.quick.fragment;

import X.C1200520hEl;
import X.C1EW9;
import X.C2286671EVq;
import Y.AUListenerS234S0200000_49;
import android.animation.ValueAnimator;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.fragment.FeedBottomWTTHalfScreenFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.net.URLDecoder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class FeedBottomWTTHalfScreenFragment extends BaseFeedBottomArticleHalfScreenFragment {
    public BulletContainerView v;
    public BulletContainerView w;
    public NestedScrollView x;
    public final float y;
    public final String u = "FeedBottomWTTHalfScreenFragment";
    public final C2286671EVq z = new JsEventSubscriber() { // from class: X.1EVq
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Integer numValueOf;
            int height;
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            if (params != null && (numValueOf = Integer.valueOf(params.getInt("topLength"))) != null) {
                FeedBottomWTTHalfScreenFragment feedBottomWTTHalfScreenFragment = this.a;
                numValueOf.intValue();
                float fDip2Px = UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), numValueOf.intValue());
                BulletContainerView bulletContainerView = feedBottomWTTHalfScreenFragment.j;
                if (bulletContainerView != null) {
                    height = bulletContainerView.getHeight();
                } else {
                    height = 0;
                }
                int i = (int) ((fDip2Px + height) - feedBottomWTTHalfScreenFragment.y);
                Scroller scroller = new Scroller(feedBottomWTTHalfScreenFragment.getContext());
                NestedScrollView nestedScrollView = feedBottomWTTHalfScreenFragment.x;
                if (nestedScrollView != null) {
                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(nestedScrollView);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
                }
                scroller.startScroll(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, 0, i - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(500L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS234S0200000_49(scroller, feedBottomWTTHalfScreenFragment, 5));
                valueAnimatorOfFloat.start();
            }
        }
    };
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 152));

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d07f9;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment, X.AbstractC20613515ec, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/quick/fragment/FeedBottomWTTHalfScreenFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment, X.AbstractC20613515ec, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FeedBottomWTTHalfScreenFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment
    public final void CV() {
        BulletContainerView bulletContainerView = this.w;
        if (bulletContainerView != null) {
            bulletContainerView.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment
    public final void EV() {
        BulletContainerView bulletContainerView = this.w;
        if (bulletContainerView != null) {
            bulletContainerView.setVisibility(4);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment
    public final void FV() {
        super.FV();
        EventCenter.registerJsEventSubscriber("notifyScrollToComment", this.z);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment
    public final void HV() {
        super.HV();
        EventCenter.unregisterJsEventSubscriber("notifyScrollToComment", this.z);
    }

    public final C1EW9 JV() {
        return (C1EW9) this.A.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        BulletContainerView bulletContainerView = this.v;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        BulletContainerView bulletContainerView2 = this.w;
        if (bulletContainerView2 != null) {
            bulletContainerView2.release();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment
    public final Uri vV() {
        String strLJFF;
        C1EW9 c1ew9JV = JV();
        if (c1ew9JV != null) {
            strLJFF = c1ew9JV.LJFF();
        } else {
            strLJFF = null;
        }
        Uri uri = Uri.parse(strLJFF);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment
    public final Uri wV() {
        String strLJII;
        C1EW9 c1ew9JV = JV();
        if (c1ew9JV != null) {
            getContext();
            strLJII = c1ew9JV.LJII();
        } else {
            strLJII = null;
        }
        Uri uri = Uri.parse(strLJII);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1EVq] */
    public FeedBottomWTTHalfScreenFragment() {
        this.y = UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 48.0f) + UIUtils.getStatusBarHeight(r2.getApplicationContext());
    }

    public final boolean KV() {
        try {
            return Intrinsics.areEqual(Uri.parse(URLDecoder.decode(wV().getQueryParameter("url"))).getQueryParameter("has_wtt_imgs"), "true");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.fra.fee100", "shostopv", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment
    public final void xV() {
        BulletContainerView bulletContainerView;
        String strLIZ;
        String strLJI;
        super.xV();
        BulletContainerView bulletContainerView2 = this.v;
        if (bulletContainerView2 != null) {
            C1EW9 c1ew9JV = JV();
            if (c1ew9JV != null) {
                getContext();
                strLJI = c1ew9JV.LJI();
            } else {
                strLJI = null;
            }
            Uri uri = Uri.parse(strLJI);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            bulletContainerView2.loadUri(uri, null, null, null, new C1200520hEl(new ALambdaS880S0100000_49(this, 150), null));
        }
        BulletContainerView bulletContainerView3 = this.w;
        if (bulletContainerView3 != null) {
            C1EW9 c1ew9JV2 = JV();
            if (c1ew9JV2 != null) {
                getContext();
                strLIZ = c1ew9JV2.LIZ();
            } else {
                strLIZ = null;
            }
            Uri uri2 = Uri.parse(strLIZ);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            bulletContainerView3.loadUri(uri2, null, null, null, new C1200520hEl(new ALambdaS880S0100000_49(this, 151), null));
        }
        if (KV() && (bulletContainerView = this.j) != null) {
            bulletContainerView.setVisibility(0);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1EVr] */
    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment
    public final void BV(final float f) {
        final ?? r2 = new IEvent() { // from class: X.1EVr
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return "notifyLynxViewHeight";
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                float f2 = f;
                FeedBottomWTTHalfScreenFragment feedBottomWTTHalfScreenFragment = this;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heightPercent", String.valueOf(f2));
                BulletContainerView bulletContainerView = feedBottomWTTHalfScreenFragment.j;
                if (bulletContainerView != null) {
                    float width = bulletContainerView.getWidth();
                    if (feedBottomWTTHalfScreenFragment.j != null) {
                        jSONObject2.put("heightRatioWidth", String.valueOf(r0.getHeight() / width));
                    }
                }
                jSONObject.put("data", jSONObject2);
                return jSONObject;
            }
        };
        BulletContainerView bulletContainerView = this.j;
        if (bulletContainerView != null) {
            TimonTransmit.android_view_View_post(bulletContainerView, new Runnable() { // from class: X.1EVu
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
            TimonTransmit.android_view_View_post(bulletContainerView2, new Runnable() { // from class: X.1EW2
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
        BulletContainerView bulletContainerView3 = this.v;
        if (bulletContainerView3 != null) {
            TimonTransmit.android_view_View_post(bulletContainerView3, new Runnable() { // from class: X.1EVv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BulletContainerView bulletContainerView4 = this.a.v;
                    if (bulletContainerView4 != null) {
                        bulletContainerView4.onEvent(r2);
                    }
                }
            });
        }
        BulletContainerView bulletContainerView4 = this.w;
        if (bulletContainerView4 != null) {
            TimonTransmit.android_view_View_post(bulletContainerView4, new Runnable() { // from class: X.1EVw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BulletContainerView bulletContainerView5 = this.a.w;
                    if (bulletContainerView5 != null) {
                        bulletContainerView5.onEvent(r2);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment
    public final void initView(View view) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        BulletContainerView bulletContainerView = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qa1);
        this.v = bulletContainerView;
        if (bulletContainerView != null && (layoutParams = bulletContainerView.getLayoutParams()) != null) {
            layoutParams.height = (int) this.y;
        }
        this.w = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qae);
        this.x = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qa2);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment
    public final void onShowHeightPercentChange(float f) {
        boolean z;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        ViewGroup.LayoutParams layoutParams;
        if (KV()) {
            BulletContainerView bulletContainerView = this.j;
            if (bulletContainerView != null) {
                layoutParams = bulletContainerView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            int iMax = Math.max(IV(f), IV(0.7f));
            if (layoutParams != null) {
                layoutParams.height = iMax;
            }
            BulletContainerView bulletContainerView2 = this.j;
            if (bulletContainerView2 != null) {
                bulletContainerView2.requestLayout();
            }
        }
        if (f == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z && (frameLayout3 = this.l) != null && frameLayout3.getVisibility() == 0 && (frameLayout4 = this.l) != null) {
            frameLayout4.setVisibility(4);
        }
        if (f < 1.0f && (frameLayout = this.l) != null && frameLayout.getVisibility() == 4 && (frameLayout2 = this.l) != null) {
            frameLayout2.setVisibility(0);
        }
        C1EW9 c1ew9JV = JV();
        if (c1ew9JV != null) {
            c1ew9JV.onShowHeightPercentChange(f);
        }
        BV(f);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.BaseFeedBottomArticleHalfScreenFragment
    public final void zV(Exception e) {
        String strLJI;
        Intrinsics.checkNotNullParameter(e, "e");
        String str = this.u;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("err: ");
        sb.append(e.getMessage());
        sb.append(" contentViewUri: ");
        sb.append(vV());
        sb.append(" topViewUri: ");
        sb.append(wV());
        sb.append(" navigationUri: ");
        C1EW9 c1ew9JV = JV();
        String strLIZ = null;
        if (c1ew9JV != null) {
            getContext();
            strLJI = c1ew9JV.LJI();
        } else {
            strLJI = null;
        }
        Uri uri = Uri.parse(strLJI);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        sb.append(uri);
        sb.append(" weitoutiaoBottomBarUri: ");
        C1EW9 c1ew9JV2 = JV();
        if (c1ew9JV2 != null) {
            getContext();
            strLIZ = c1ew9JV2.LIZ();
        }
        Uri uri2 = Uri.parse(strLIZ);
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
        sb.append(uri2);
        sb.append(' ');
        ALogService.LIZ(str, StringBuilderCache.release(sb));
    }

    public final int IV(float f) throws NumberFormatException {
        String strLJII;
        float f2;
        int screenWidth = UIUtils.getScreenWidth(getContext());
        try {
            C1EW9 c1ew9JV = JV();
            if (c1ew9JV != null) {
                getContext();
                strLJII = c1ew9JV.LJII();
            } else {
                strLJII = null;
            }
            String queryParameter = Uri.parse(Uri.parse(strLJII).getQueryParameter("url")).getQueryParameter("img_max_pct");
            if (queryParameter != null) {
                float f3 = Float.parseFloat(queryParameter);
                if (f3 <= 0.5625f) {
                    f2 = screenWidth * 0.5625f;
                } else if (0.5625f < f3 && f3 < 1.0f) {
                    f2 = screenWidth * f3;
                } else {
                    if (1.0f < f3 && f3 < 1.3333334f) {
                        float f4 = screenWidth;
                        return (int) (screenWidth + (((f - 0.7d) / 0.3d) * ((f3 * f4) - f4)));
                    }
                    if (f3 < 1.3333334f) {
                        return screenWidth;
                    }
                    float f5 = screenWidth;
                    return (int) (screenWidth + (((f - 0.7d) / 0.3d) * ((1.3333334f * f5) - f5)));
                }
                return (int) f2;
            }
            return screenWidth;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.fra.fee100", "gtopvhecor", "java/lang/Exception", ProfileManager.VERSION);
            return screenWidth;
        }
    }
}
