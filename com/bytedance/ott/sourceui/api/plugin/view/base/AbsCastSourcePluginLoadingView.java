package com.bytedance.ott.sourceui.api.plugin.view.base;

import X.C0XNL;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.bean.ICastLoadingView;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public abstract class AbsCastSourcePluginLoadingView extends FrameLayout {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    public final Lazy contentView$delegate;
    public final ICastPluginLoader controller;
    public final ICastSourceUIDepend depend;
    public long enterLoadTimestamp;
    public final Lazy errorStatusView$delegate;
    public final Lazy loadingStatusIv$delegate;
    public final Lazy loadingStatusView$delegate;
    public boolean logPageShow;
    public Function0<Unit> onBackClick;
    public Function0<Unit> onRetryClick;
    public final Runnable retryRunnable;
    public final Lazy retryTv$delegate;

    public static final class Companion {
    }

    public boolean com_bytedance_ott_sourceui_api_plugin_view_base_AbsCastSourcePluginLoadingView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public final View getContentView() {
        Lazy lazy = this.contentView$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (View) lazy.getValue();
    }

    public final View getErrorStatusView() {
        Lazy lazy = this.errorStatusView$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (View) lazy.getValue();
    }

    public abstract int getLayout();

    public final ICastLoadingView getLoadingStatusIv() {
        Lazy lazy = this.loadingStatusIv$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (ICastLoadingView) lazy.getValue();
    }

    public final ViewGroup getLoadingStatusView() {
        Lazy lazy = this.loadingStatusView$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (ViewGroup) lazy.getValue();
    }

    public final TextView getRetryTv() {
        Lazy lazy = this.retryTv$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (TextView) lazy.getValue();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ott_sourceui_api_plugin_view_base_AbsCastSourcePluginLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final ICastPluginLoader getController() {
        return this.controller;
    }

    public final ICastSourceUIDepend getDepend() {
        return this.depend;
    }

    public final boolean getLogPageShow() {
        return this.logPageShow;
    }

    public final Function0<Unit> getOnBackClick() {
        return this.onBackClick;
    }

    public final Function0<Unit> getOnRetryClick() {
        return this.onRetryClick;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws JSONException {
        super.onAttachedToWindow();
        updateViewStatus(1);
        this.enterLoadTimestamp = SystemClock.uptimeMillis();
        if (!this.logPageShow) {
            this.logPageShow = true;
            CastSourceUIApiAppLogEvent.INSTANCE.sendPluginPageShow(this.depend, false);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsCastSourcePluginLoadingView.class), "contentView", "getContentView()Landroid/view/View;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsCastSourcePluginLoadingView.class), "errorStatusView", "getErrorStatusView()Landroid/view/View;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsCastSourcePluginLoadingView.class), "loadingStatusIv", "getLoadingStatusIv()Lcom/bytedance/ott/sourceui/api/bean/ICastLoadingView;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsCastSourcePluginLoadingView.class), "loadingStatusView", "getLoadingStatusView()Landroid/view/ViewGroup;");
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsCastSourcePluginLoadingView.class), "retryTv", "getRetryTv()Landroid/widget/TextView;");
        Reflection.property1(propertyReference1Impl5);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        Companion = new Companion();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() throws JSONException {
        int i;
        Integer numValueOf;
        super.onDetachedFromWindow();
        ICastLoadingView loadingStatusIv = getLoadingStatusIv();
        if (loadingStatusIv != null) {
            loadingStatusIv.stopAnimation();
        }
        boolean zHasSdkInit = CastSourceUIManager.INSTANCE.hasSdkInit();
        ICastPluginLoader iCastPluginLoader = this.controller;
        if (iCastPluginLoader != null && iCastPluginLoader.hasLoadedController()) {
            i = 1;
        } else {
            i = 0;
        }
        View contentView = getContentView();
        if (contentView != null) {
            numValueOf = Integer.valueOf(contentView.getHeight());
        } else {
            numValueOf = null;
        }
        CastSourceUIApiAppLogEvent.INSTANCE.sendPluginPageClose(this.depend, zHasSdkInit ? 1 : 0, i, numValueOf.intValue(), SystemClock.uptimeMillis() - this.enterLoadTimestamp);
        TimonTransmit.android_view_View_removeCallbacks(this, this.retryRunnable);
    }

    public final void setLogPageShow(boolean z) {
        this.logPageShow = z;
    }

    public final void setOnBackClick(Function0<Unit> function0) {
        this.onBackClick = function0;
    }

    public final void setOnRetryClick(Function0<Unit> function0) {
        this.onRetryClick = function0;
    }

    public AbsCastSourcePluginLoadingView(Context context) {
        this(context, null, 0, null, null);
    }

    public void updateViewStatus(int i) {
        ICastLoadingView loadingStatusIv;
        ICastLoadingView loadingStatusIv2;
        if (i != 1) {
            if (i == 2) {
                getErrorStatusView().setVisibility(0);
                getLoadingStatusView().setVisibility(8);
                ICastLoadingView loadingStatusIv3 = getLoadingStatusIv();
                if (loadingStatusIv3 != null && loadingStatusIv3.isAnimating() && (loadingStatusIv2 = getLoadingStatusIv()) != null) {
                    loadingStatusIv2.stopAnimation();
                    return;
                }
                return;
            }
            return;
        }
        getErrorStatusView().setVisibility(8);
        getLoadingStatusView().setVisibility(0);
        ICastLoadingView loadingStatusIv4 = getLoadingStatusIv();
        if (loadingStatusIv4 == null || loadingStatusIv4.isAnimating() || (loadingStatusIv = getLoadingStatusIv()) == null) {
            return;
        }
        loadingStatusIv.startAnimation();
    }

    public static boolean com_bytedance_ott_sourceui_api_plugin_view_base_AbsCastSourcePluginLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AbsCastSourcePluginLoadingView absCastSourcePluginLoadingView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(absCastSourcePluginLoadingView.com_bytedance_ott_sourceui_api_plugin_view_base_AbsCastSourcePluginLoadingView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, absCastSourcePluginLoadingView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.plu.v.ba.AbsCastSourcePluginLoadingView", "com_bytedance_ott_sourceui_api_plugin_view_base_AbsCastSourcePluginLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AbsCastSourcePluginLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, null);
    }

    public AbsCastSourcePluginLoadingView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null, null);
    }

    public AbsCastSourcePluginLoadingView(Context context, AttributeSet attributeSet, int i, ICastSourceUIDepend iCastSourceUIDepend) {
        this(context, attributeSet, i, iCastSourceUIDepend, null);
    }

    public AbsCastSourcePluginLoadingView(Context context, AttributeSet attributeSet, int i, ICastSourceUIDepend iCastSourceUIDepend, ICastPluginLoader iCastPluginLoader) {
        super(context, attributeSet, i);
        this.depend = iCastSourceUIDepend;
        this.controller = iCastPluginLoader;
        this.onBackClick = AFLambdaS346S0000000_48.get$arr$(29);
        this.onRetryClick = AFLambdaS346S0000000_48.get$arr$(30);
        this.contentView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS573S0200000_48(this, context, 4));
        this.errorStatusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 41));
        this.loadingStatusIv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS573S0200000_48(this, context, 5));
        this.loadingStatusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 42));
        this.retryTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 512));
        this.retryRunnable = new Runnable() { // from class: com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingView$retryRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.getOnRetryClick().invoke();
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
    }
}
