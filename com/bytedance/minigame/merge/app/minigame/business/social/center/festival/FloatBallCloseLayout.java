package com.bytedance.minigame.merge.app.minigame.business.social.center.festival;

import X.C0XNL;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IVibrateManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FloatBallCloseLayout extends FrameLayout {
    public static final Companion Companion = new Companion();
    public Map<Integer, View> _$_findViewCache;
    public BdpAppContext appContext;
    public final Lazy hideAnimatorSet$delegate;
    public final Lazy showAnimatorSet$delegate;
    public final Lazy zoomInAnimatorSet$delegate;
    public final Lazy zoomOutAnimatorSet$delegate;

    public static final class Companion {
    }

    public boolean com_bytedance_minigame_merge_app_minigame_business_social_center_festival_FloatBallCloseLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_app_minigame_business_social_center_festival_FloatBallCloseLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    private final AnimatorSet getHideAnimatorSet() {
        return (AnimatorSet) this.hideAnimatorSet$delegate.getValue();
    }

    private final AnimatorSet getShowAnimatorSet() {
        return (AnimatorSet) this.showAnimatorSet$delegate.getValue();
    }

    private final AnimatorSet getZoomInAnimatorSet() {
        return (AnimatorSet) this.zoomInAnimatorSet$delegate.getValue();
    }

    private final AnimatorSet getZoomOutAnimatorSet() {
        return (AnimatorSet) this.zoomOutAnimatorSet$delegate.getValue();
    }

    public final void hide() {
        resetCloseArea();
        playAnimation("hide");
    }

    public final void outCloseArea() {
        resetCloseArea();
        playAnimation("zoomOut");
    }

    public final void show() {
        resetCloseArea();
        playAnimation("show");
    }

    private final void resetCloseArea() {
        ((ImageView) _$_findCachedViewById(R.id.cy4)).setImageResource(R.drawable.__res_0x7f084822);
        ((TextView) _$_findCachedViewById(R.id.czo)).setText(ResUtils.getString(R.string.__res_0x7f1157ee));
    }

    public final void enterCloseArea() {
        DeviceService deviceService;
        IVibrateManager vibrateManager;
        ((ImageView) _$_findCachedViewById(R.id.cy4)).setImageResource(R.drawable.__res_0x7f084821);
        ((TextView) _$_findCachedViewById(R.id.czo)).setText(ResUtils.getString(R.string.__res_0x7f115845));
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext != null && (deviceService = (DeviceService) bdpAppContext.getService(DeviceService.class)) != null && (vibrateManager = deviceService.getVibrateManager()) != null) {
            vibrateManager.vibrate(30L);
        }
        playAnimation("zoomIn");
    }

    public final void setAppContext(BdpAppContext bdpAppContext) {
        this.appContext = bdpAppContext;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final void setBackgroundFocus(boolean z) {
        if (z) {
            _$_findCachedViewById(R.id.dw3).setPivotX(_$_findCachedViewById(R.id.dw3).getWidth() / 2.0f);
            _$_findCachedViewById(R.id.dw3).setPivotY(_$_findCachedViewById(R.id.dw3).getHeight() / 2.0f);
        } else {
            _$_findCachedViewById(R.id.dw3).setPivotX(0.0f);
            _$_findCachedViewById(R.id.dw3).setPivotY(_$_findCachedViewById(R.id.dw3).getHeight());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallCloseLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext().getApplicationContext()).inflate(R.layout.__res_0x7f0d2484, this);
        setVisibility(8);
        this.showAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 193));
        this.hideAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 192));
        this.zoomInAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 194));
        this.zoomOutAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 195));
        this._$_findViewCache = new LinkedHashMap();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void playAnimation(String str) {
        switch (str.hashCode()) {
            case -696286120:
                if (str.equals("zoomIn") && !getZoomInAnimatorSet().isRunning()) {
                    setBackgroundFocus(true);
                    getZoomInAnimatorSet().start();
                    break;
                }
                break;
            case -110027141:
                if (str.equals("zoomOut") && !getZoomOutAnimatorSet().isRunning()) {
                    setBackgroundFocus(false);
                    getZoomOutAnimatorSet().start();
                    break;
                }
                break;
            case 3202370:
                if (str.equals("hide") && !getHideAnimatorSet().isRunning()) {
                    setBackgroundFocus(false);
                    getHideAnimatorSet().start();
                    break;
                }
                break;
            case 3529469:
                if (str.equals("show") && !getShowAnimatorSet().isRunning()) {
                    setBackgroundFocus(false);
                    getShowAnimatorSet().start();
                    break;
                }
                break;
        }
    }

    public static boolean com_bytedance_minigame_merge_app_minigame_business_social_center_festival_FloatBallCloseLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FloatBallCloseLayout floatBallCloseLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(floatBallCloseLayout.com_bytedance_minigame_merge_app_minigame_business_social_center_festival_FloatBallCloseLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, floatBallCloseLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.cen.fes.FloatBallCloseLayout", "com_bytedance_minigame_merge_app_minigame_business_social_center_festival_FloatBallCloseLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallCloseLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext().getApplicationContext()).inflate(R.layout.__res_0x7f0d2484, this);
        setVisibility(8);
        this.showAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 193));
        this.hideAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 192));
        this.zoomInAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 194));
        this.zoomOutAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 195));
        this._$_findViewCache = new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallCloseLayout(BdpAppContext appContext, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext().getApplicationContext()).inflate(R.layout.__res_0x7f0d2484, this);
        setVisibility(8);
        this.showAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 193));
        this.hideAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 192));
        this.zoomInAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 194));
        this.zoomOutAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 195));
        this._$_findViewCache = new LinkedHashMap();
        this.appContext = appContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallCloseLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext().getApplicationContext()).inflate(R.layout.__res_0x7f0d2484, this);
        setVisibility(8);
        this.showAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 193));
        this.hideAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 192));
        this.zoomInAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 194));
        this.zoomOutAnimatorSet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 195));
        this._$_findViewCache = new LinkedHashMap();
    }
}
