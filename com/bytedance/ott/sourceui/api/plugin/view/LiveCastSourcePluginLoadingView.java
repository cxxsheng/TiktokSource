package com.bytedance.ott.sourceui.api.plugin.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.live.base.LiveScreenMode;
import com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader;
import com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingView;
import com.bytedance.ott.sourceui.api.utils.CastSourceUIUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes44.dex */
public class LiveCastSourcePluginLoadingView extends AbsCastSourcePluginLoadingView {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final Lazy darkMode$delegate;
    public final LiveScreenMode liveScreenMode;
    public final Lazy searchViewOpt$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LiveCastSourcePluginLoadingView.class), "searchViewOpt", "getSearchViewOpt()Z");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LiveCastSourcePluginLoadingView.class), "darkMode", "getDarkMode()Z");
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final boolean getDarkMode() {
        Lazy lazy = this.darkMode$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    private final boolean getSearchViewOpt() {
        Lazy lazy = this.searchViewOpt$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    public boolean com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private final boolean isPad() {
        Boolean boolIsPad;
        ICastSourceUIDepend depend = getDepend();
        if (depend != null) {
            boolIsPad = depend.isPad();
        } else {
            boolIsPad = null;
        }
        return Intrinsics.areEqual(boolIsPad, Boolean.TRUE);
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingView
    public int getLayout() {
        Boolean boolIsPad;
        if (getSearchViewOpt()) {
            if (this.liveScreenMode == LiveScreenMode.FULL_SCREEN && !isPad()) {
                return R.layout.__res_0x7f0d3580;
            }
            if (getDarkMode()) {
                return R.layout.__res_0x7f0d3579;
            }
            return R.layout.__res_0x7f0d357a;
        }
        if (this.liveScreenMode == LiveScreenMode.FULL_SCREEN) {
            ICastSourceUIDepend depend = getDepend();
            if (depend != null) {
                boolIsPad = depend.isPad();
            } else {
                boolIsPad = null;
            }
            if (!Intrinsics.areEqual(boolIsPad, Boolean.TRUE)) {
                return R.layout.__res_0x7f0d3580;
            }
            return R.layout.__res_0x7f0d357f;
        }
        return R.layout.__res_0x7f0d357f;
    }

    private final void setPadCorners(GradientDrawable gradientDrawable) {
        float fDip2Px = CastSourceUIUtilsKt.dip2Px(getContext(), 8.0f);
        gradientDrawable.setCornerRadii(new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px});
    }

    public static boolean com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LiveCastSourcePluginLoadingView liveCastSourcePluginLoadingView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(liveCastSourcePluginLoadingView.com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, liveCastSourcePluginLoadingView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.plu.v.LiveCastSourcePluginLoadingView", "com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LiveCastSourcePluginLoadingView(Context context, ICastPluginLoader iCastPluginLoader, LiveScreenMode liveScreenMode) {
        this(context, null, 0, null, iCastPluginLoader, liveScreenMode);
    }

    public LiveCastSourcePluginLoadingView(Context context, AttributeSet attributeSet, ICastPluginLoader iCastPluginLoader, LiveScreenMode liveScreenMode) {
        this(context, attributeSet, 0, null, iCastPluginLoader, liveScreenMode);
    }

    public LiveCastSourcePluginLoadingView(Context context, AttributeSet attributeSet, int i, ICastPluginLoader iCastPluginLoader, LiveScreenMode liveScreenMode) {
        this(context, attributeSet, i, null, iCastPluginLoader, liveScreenMode);
    }

    public LiveCastSourcePluginLoadingView(Context context, AttributeSet attributeSet, int i, ICastSourceUIDepend iCastSourceUIDepend, ICastPluginLoader iCastPluginLoader, LiveScreenMode liveScreenMode) {
        super(context, attributeSet, i, iCastSourceUIDepend, iCastPluginLoader);
        this.liveScreenMode = liveScreenMode;
        this.searchViewOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(28));
        this.darkMode$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(iCastSourceUIDepend, 38));
        if (isPad()) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            setPadCorners(gradientDrawable);
            if (getDarkMode()) {
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#121212"));
            } else {
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F8F8F8"));
            }
            View contentView = getContentView();
            if (contentView != null) {
                contentView.setBackground(gradientDrawable);
            }
        }
    }
}
