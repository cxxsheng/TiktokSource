package com.bytedance.android.livesdk.player.extrarender;

import X.C0XNL;
import X.C0ZQH;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ExtraRenderView extends LinearLayout {
    public final ILivePlayerExtraRenderController a;
    public final Lazy b;
    public final Lazy c;

    public final ILivePlayerExtraRenderController getRenderController() {
        return this.a;
    }

    private final TextureRenderView getRenderView() {
        return (TextureRenderView) this.b.getValue();
    }

    public final FrameLayout getRenderViewWrapper() {
        return (FrameLayout) this.c.getValue();
    }

    public final void LIZ() {
        if (Intrinsics.areEqual(getRenderView().getParent(), getRenderViewWrapper())) {
            return;
        }
        getRenderViewWrapper().addView(getRenderView());
    }

    public final void setScaleType(int i) {
        getRenderView().setScaleType(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ext7.ExtraRenderView", "com_bytedance_android_livesdk_player_extrarender_ExtraRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setVideoSize(Pair<Integer, Integer> videoSize) {
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        getRenderView().setVideoSize(videoSize.getFirst().intValue(), videoSize.getSecond().intValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraRenderView(Context context, ILivePlayerExtraRenderController renderController) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderController, "renderController");
        this.a = renderController;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 417));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 45));
        setId(R.id._1bg_res_0x7f0ab1fc);
        SceneContextHookUtil.setViewInvokePoint(this, "com.bytedance.android.livesdk.player.extrarender.ExtraRenderView.<init>()");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 85;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setOrientation(!renderController.isGameRoom() ? 1 : 0);
        addView(getRenderViewWrapper());
        getRenderViewWrapper().addView(getRenderView());
        FrameLayout renderViewWrapper = getRenderViewWrapper();
        renderViewWrapper.setOutlineProvider(new C0ZQH(this));
        renderViewWrapper.setClipToOutline(true);
    }
}
