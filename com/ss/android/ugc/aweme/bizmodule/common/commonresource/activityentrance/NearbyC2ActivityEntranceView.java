package com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance;

import X.C0XNL;
import X.C1003610c7A;
import X.C1008860cFd;
import X.C547560LSt;
import X.C980110bVG;
import X.C982030bYM;
import X.C990460blx;
import X.C990750bmQ;
import X.InterfaceC980140bVJ;
import X.InterfaceC987320bgt;
import X.InterfaceC990790bmU;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.DialogUiConfig;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.GravityConfig;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.LayoutConfig;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.MarginConfig;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes17.dex */
public final class NearbyC2ActivityEntranceView extends FrameLayout implements InterfaceC990790bmU {
    public static final Keva k = Keva.getRepo("groupon_top_activity_entrance_repo");
    public DuxImageView a;
    public SmartImageView b;
    public C980110bVG c;
    public final Lazy d;
    public boolean e;
    public InterfaceC980140bVJ f;
    public boolean g;
    public Boolean h;
    public boolean i;
    public C990460blx j;

    private final C990750bmQ getWebpPlayer() {
        return (C990750bmQ) this.d.getValue();
    }

    @Override // X.InterfaceC990790bmU
    public final void LIZIZ() {
        this.g = true;
        DuxImageView duxImageView = this.a;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
    }

    public final void LJFF() {
        C990750bmQ webpPlayer = getWebpPlayer();
        SmartImageView smartImageView = webpPlayer.a;
        if (smartImageView != null) {
            smartImageView.stopAnimation();
        }
        webpPlayer.f = false;
        SmartImageView smartImageView2 = this.b;
        if (smartImageView2 != null) {
            smartImageView2.setVisibility(8);
        }
    }

    private final FrequencyData getClickFrequencyData() {
        ExtraData extraData;
        List<FrequencyData> freqRuleConfig;
        C980110bVG c980110bVG = this.c;
        Object obj = null;
        if (c980110bVG == null || (extraData = c980110bVG.LIZJ) == null || (freqRuleConfig = extraData.getFreqRuleConfig()) == null) {
            return null;
        }
        Iterator<T> it = freqRuleConfig.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (StringsKt__StringsJVMKt.equals(((FrequencyData) next).getAction(), "CLICK", true)) {
                obj = next;
                break;
            }
        }
        return (FrequencyData) obj;
    }

    public final void LJII() {
        AnimatedDrawable2 animatedDrawable2;
        DraweeController controller;
        C990750bmQ webpPlayer = getWebpPlayer();
        webpPlayer.f = true;
        SmartImageView smartImageView = webpPlayer.a;
        Animatable animatable = null;
        if (smartImageView != null && (controller = smartImageView.getController()) != null) {
            animatable = controller.getAnimatable();
        }
        if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null && animatedDrawable2.isRunning()) {
            animatedDrawable2.pause();
        }
        this.h = Boolean.TRUE;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kyi);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mkh);
        DuxImageView duxImageView = this.a;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS40S0100000_2(this, 1486));
        }
        SmartImageView smartImageView = this.b;
        if (smartImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS40S0100000_2(this, 1487));
        }
    }

    public final void LJIIIIZZ() {
        AnimatedDrawable2 animatedDrawable2;
        DraweeController controller;
        C980110bVG c980110bVG;
        InterfaceC980140bVJ interfaceC980140bVJ;
        Map<Object, Object> trackParam;
        Animatable animatable = null;
        if (this.g && Intrinsics.areEqual(this.h, Boolean.TRUE) && (c980110bVG = this.c) != null && (interfaceC980140bVJ = this.f) != null) {
            boolean z = this.e;
            ExtraData extraData = c980110bVG.LIZJ;
            if (extraData != null) {
                trackParam = extraData.getTrackParam();
            } else {
                trackParam = null;
            }
            interfaceC980140bVJ.LIZIZ(trackParam, z);
        }
        this.h = Boolean.FALSE;
        C990750bmQ webpPlayer = getWebpPlayer();
        webpPlayer.f = false;
        SmartImageView smartImageView = webpPlayer.a;
        if (smartImageView != null && (controller = smartImageView.getController()) != null) {
            animatable = controller.getAnimatable();
        }
        if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null && animatedDrawable2.isPaused()) {
            animatedDrawable2.start();
        }
    }

    @Override // X.InterfaceC990790bmU
    public final void LIZ(boolean z) {
        InterfaceC980140bVJ interfaceC980140bVJ;
        if (!z && (interfaceC980140bVJ = this.f) != null) {
            interfaceC980140bVJ.LJ();
        }
    }

    @Override // X.InterfaceC990790bmU
    public final void LIZJ(C980110bVG entranceData) {
        Map<Object, Object> trackParam;
        Intrinsics.checkNotNullParameter(entranceData, "entranceData");
        if (!this.i) {
            this.i = true;
            LJ(entranceData.LIZLLL);
        }
        InterfaceC980140bVJ interfaceC980140bVJ = this.f;
        if (interfaceC980140bVJ != null) {
            boolean z = this.e;
            ExtraData extraData = entranceData.LIZJ;
            if (extraData != null) {
                trackParam = extraData.getTrackParam();
            } else {
                trackParam = null;
            }
            interfaceC980140bVJ.LIZIZ(trackParam, z);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.com16.act28.NearbyC2ActivityEntranceView", "com_ss_android_ugc_aweme_bizmodule_common_commonresource_activityentrance_NearbyC2ActivityEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(boolean z) {
        FrequencyData clickFrequencyData;
        ExtraData extraData;
        String str;
        C980110bVG c980110bVG = this.c;
        Map<Object, Object> trackParam = null;
        if (c980110bVG != null && (str = c980110bVG.LIZIZ) != null) {
            SmartRouter.buildRoute(getContext(), C1008860cFd.LIZ(this, str, "c77925.d584727", null)).open();
        }
        InterfaceC980140bVJ interfaceC980140bVJ = this.f;
        if (interfaceC980140bVJ != null) {
            boolean z2 = this.e;
            C980110bVG c980110bVG2 = this.c;
            if (c980110bVG2 != null && (extraData = c980110bVG2.LIZJ) != null) {
                trackParam = extraData.getTrackParam();
            }
            interfaceC980140bVJ.LJFF(z2, trackParam, this);
        }
        if (z && (clickFrequencyData = getClickFrequencyData()) != null) {
            Keva KEVA = k;
            Intrinsics.checkNotNullExpressionValue(KEVA, "KEVA");
            String baseKey = clickFrequencyData.getBaseKey();
            if (baseKey == null) {
                baseKey = "";
            }
            C1003610c7A.LIZIZ(KEVA, baseKey, C547560LSt.LIZIZ(0, clickFrequencyData.getFrequencyX()), true);
        }
    }

    public final void LJ(DialogUiConfig dialogUiConfig) {
        Integer mode;
        Integer mode2;
        InterfaceC987320bgt interfaceC987320bgtLIZ;
        C990460blx c990460blx = this.j;
        FrameLayout.LayoutParams layoutParams = null;
        if (c990460blx != null && (interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(c990460blx)) != null) {
            interfaceC987320bgtLIZ.zn0(null, null, 0, null);
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            layoutParams = (FrameLayout.LayoutParams) layoutParams2;
        }
        if (dialogUiConfig != null) {
            MarginConfig marginConfig = dialogUiConfig.getMarginConfig();
            if (marginConfig != null) {
                int i = 16;
                if (marginConfig.getLeft() != null && layoutParams != null) {
                    layoutParams.setMarginStart(DimensUtilKt.LIZIZ(marginConfig.getLeft()));
                    layoutParams.gravity = 16;
                }
                if (marginConfig.getRight() != null && layoutParams != null) {
                    layoutParams.setMarginEnd(DimensUtilKt.LIZIZ(marginConfig.getRight()));
                    Integer right = marginConfig.getRight();
                    if (right != null && right.intValue() == 0) {
                        i = 8388629;
                    }
                    layoutParams.gravity = i;
                }
            }
            if (dialogUiConfig != null) {
                LayoutConfig widthConfig = dialogUiConfig.getWidthConfig();
                if (widthConfig != null && (mode2 = widthConfig.getMode()) != null && mode2.intValue() == 2 && layoutParams != null) {
                    layoutParams.width = DimensUtilKt.LIZIZ(Integer.valueOf(C547560LSt.LIZIZ(0, widthConfig.getValue())));
                }
                LayoutConfig heightConfig = dialogUiConfig.getHeightConfig();
                if (heightConfig != null && (mode = heightConfig.getMode()) != null && mode.intValue() == 2 && layoutParams != null) {
                    layoutParams.height = DimensUtilKt.LIZIZ(Integer.valueOf(C547560LSt.LIZIZ(0, heightConfig.getValue())));
                }
                GravityConfig gravityConfig = dialogUiConfig.getGravityConfig();
                if (gravityConfig != null && gravityConfig.getRight() != null && layoutParams != null) {
                    layoutParams.gravity = 8388629;
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2ActivityEntranceView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS548S0200000_23(this, context, 21));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d266e, this, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final X.C980110bVG r16, X.C990460blx r17, final X.InterfaceC980140bVJ r18) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.NearbyC2ActivityEntranceView.LIZLLL(X.0bVG, X.0blx, X.0bVJ):void");
    }
}
