package com.ss.android.ugc.aweme.commercialize.views.cards.native_card;

import X.AnonymousClass1938;
import X.C0XNL;
import X.C1069280dp5;
import X.C10788043r;
import X.C1567880qnH;
import X.C195K;
import X.InterfaceC1333190kgk;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public abstract class BaseAdCardNativeView extends FrameLayout implements C195K {
    public Map<Integer, View> a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public int f;
    public boolean g;
    public Aweme h;
    public Bundle i;
    public View j;
    public int k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1333190kgk f9215m;
    public boolean n;

    public abstract void LIZIZ(Aweme aweme);

    public abstract void LIZJ(Context context);

    @Override // X.C195K
    public final void enableScrollWebViewInside(boolean z) {
    }

    @Override // X.C195K
    public final JSONArray errorCache() {
        return null;
    }

    @Override // X.C195K
    public final boolean loadLynxError() {
        return false;
    }

    @Override // X.C195K
    public final boolean loadLynxSuccess() {
        return false;
    }

    @Override // X.C195K
    public final void loadNow() {
    }

    @Override // X.C195K
    public final void loadUrl(String str) {
    }

    @Override // X.C195K
    public final void sendJsEvent(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.C195K
    public void setContextProvider(ContextProviderFactory contextProviderFactory) {
    }

    public final Bundle getArguments() {
        return this.i;
    }

    public final Aweme getAweme() {
        return this.h;
    }

    public final int getCloseBtnRes() {
        return this.k;
    }

    public final View getContentView() {
        return this.j;
    }

    @Override // X.C195K
    public View getWebView() {
        return this.j;
    }

    @Override // X.C195K
    public final boolean loadError() {
        if (this.f != 1) {
            return true;
        }
        return false;
    }

    @Override // X.C195K
    public final boolean loadSuccess() {
        if (this.f == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C195K
    public final void onAdCardActionReady() {
        this.g = true;
        LIZLLL();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.n = false;
        super.onDetachedFromWindow();
    }

    private final ImageView getMCloseBtn() {
        return (ImageView) this.d.getValue();
    }

    private final ViewGroup getMContainerView() {
        return (ViewGroup) this.b.getValue();
    }

    private final View getMCoverView() {
        return (View) this.c.getValue();
    }

    private final View getMDebugInfoView() {
        return (View) this.e.getValue();
    }

    private final LifecycleOwner getMLifecycleOwner() {
        return (LifecycleOwner) this.l.getValue();
    }

    @Override // X.C195K
    public LifecycleOwner getLifecycleOwner() {
        LifecycleOwner lifecycleOwner;
        Object context = getContext();
        if (!(context instanceof LifecycleOwner) || (lifecycleOwner = (LifecycleOwner) context) == null) {
            return getMLifecycleOwner();
        }
        return lifecycleOwner;
    }

    public final void LIZLLL() {
        int i;
        if (this.g && (i = this.f) != -1) {
            if (i == 1) {
                C1567880qnH c1567880qnH = new C1567880qnH(1, 1, 1, true);
                c1567880qnH.LJ = hashCode();
                EventBusWrapper.post(c1567880qnH);
            } else {
                InterfaceC1333190kgk interfaceC1333190kgk = this.f9215m;
                if (interfaceC1333190kgk == null) {
                    return;
                }
                interfaceC1333190kgk.LIZIZ(-1, "Load native card data failed");
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        String string;
        super.onAttachedToWindow();
        this.n = true;
        InterfaceC1333190kgk interfaceC1333190kgk = this.f9215m;
        if (interfaceC1333190kgk != null) {
            interfaceC1333190kgk.onLoadStart();
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LIZJ(context);
        View view = this.j;
        if (view != null) {
            getMContainerView().addView(view);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMCoverView(), new ACListenerS41S0100000_3(this, 302));
        getMDebugInfoView().setVisibility(8);
        Bundle bundle = this.i;
        if (bundle != null && (string = bundle.getString("url", "")) != null) {
            StringsKt__StringsKt.trim((CharSequence) string).toString();
        }
        LIZIZ(this.h);
        LIZLLL();
    }

    public final void setArguments(Bundle bundle) {
        this.i = bundle;
    }

    public final void setAweme(Aweme aweme) {
        this.h = aweme;
    }

    public final void setContentView(View view) {
        this.j = view;
    }

    @Override // X.C195K
    public final void hide(FragmentManager fragmentManager) {
        setVisibility(8);
    }

    @Override // X.C195K
    public final void initCallback(InterfaceC1333190kgk callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f9215m = callback;
    }

    public final void setCloseBtnRes(int i) {
        if (i == 0) {
            return;
        }
        this.k = i;
    }

    @Override // X.C195K
    public void setCloseBtnVisibility(int i) {
        getMCloseBtn().setVisibility(i);
    }

    @Override // X.C195K
    public final void show(FragmentManager fragmentManager) {
        setVisibility(0);
    }

    @Override // X.C195K
    public final void enableTouchWebViewInside(boolean z) {
        if (!this.n) {
            return;
        }
        if (z) {
            getMCoverView().setVisibility(8);
        } else {
            getMCoverView().setVisibility(0);
        }
    }

    @Override // X.C195K
    public void setCloseButtonOffsetTop(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = getMCloseBtn().getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin += i;
            getMCloseBtn().requestLayout();
        }
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.car4.nat11.bas133", "com_ss_android_ugc_aweme_commercialize_views_cards_native_card_BaseAdCardNativeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C195K
    public final void initCloseBtnRes(int i) {
        Drawable drawable;
        setCloseBtnRes(i);
        getMCloseBtn().setImageResource(this.k);
        int i2 = this.k;
        if (i2 == R.drawable.__res_0x7f083235) {
            getMCloseBtn().setPadding(UnitUtils.dp2px(12.0d), UnitUtils.dp2px(4.0d), UnitUtils.dp2px(4.0d), UnitUtils.dp2px(7.0d));
        } else if (i2 == R.drawable.__res_0x7f083231) {
            ViewGroup.LayoutParams layoutParams = getMCloseBtn().getLayoutParams();
            layoutParams.width = UnitUtils.dp2px(44.0d);
            layoutParams.height = UnitUtils.dp2px(44.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMCloseBtn(), layoutParams);
            getMCloseBtn().setPadding(UnitUtils.dp2px(22.0d), UnitUtils.dp2px(8.0d), UnitUtils.dp2px(10.0d), UnitUtils.dp2px(24.0d));
        } else if (i2 == R.drawable.__res_0x7f083233) {
            Resources resources = getResources();
            int i3 = this.k;
            AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
            if (resources != null && (drawable = resources.getDrawable(i3)) != null) {
                drawable.setAutoMirrored(true);
                if (C1069280dp5.LIZ(getContext())) {
                    getMCloseBtn().setImageDrawable(drawable);
                }
            }
            ViewGroup.LayoutParams layoutParams2 = getMCloseBtn().getLayoutParams();
            int iDp2px = UnitUtils.dp2px(40.0d);
            layoutParams2.width = iDp2px;
            layoutParams2.height = iDp2px;
            getMCloseBtn().setPadding(0, 0, 0, 0);
        } else if (i2 == R.drawable.__res_0x7f083232) {
            ImageView mCloseBtn = getMCloseBtn();
            mCloseBtn.getLayoutParams().width = UnitUtils.dp2px(36.0d);
            mCloseBtn.getLayoutParams().height = UnitUtils.dp2px(36.0d);
            int iDp2px2 = UnitUtils.dp2px(12.0d);
            mCloseBtn.setPadding(iDp2px2, iDp2px2, iDp2px2, iDp2px2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMCloseBtn(), new ACListenerS41S0100000_3(this, 301));
        C10788043r.LIZ(getMCloseBtn());
    }

    @Override // X.C195K
    public final void detach(final ViewGroup viewGroup, FragmentManager fragmentManager) {
        Boolean boolValueOf;
        if (viewGroup == null) {
            boolValueOf = null;
        } else {
            try {
                boolValueOf = Boolean.valueOf(TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0Axl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
                    }
                }));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.vie3.car4.nat11.bas133", "det4", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(boolValueOf);
    }

    @Override // X.C195K
    public final void attach(final ViewGroup viewGroup, FragmentManager fragmentManager, String str) {
        setTag(str);
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0Axc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup.addView(this, new FrameLayout.LayoutParams(-1, -1));
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAdCardNativeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 109));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 110));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 108));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 111));
        this.f = -1;
        this.k = R.drawable.__res_0x7f08322f;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 282));
    }
}
