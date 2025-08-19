package com.bytedance.android.livesdk.player.extrarender;

import X.C0XNL;
import X.C903580ZQb;
import X.InterfaceC1927207Zz;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ExtraRenderShadowInteractView extends FrameLayout {
    public InterfaceC1927207Zz a;
    public final Lazy b;
    public final Lazy c;
    public C903580ZQb d;

    public final InterfaceC1927207Zz getOuterClickListener() {
        return this.a;
    }

    public final View getDescView() {
        return (View) this.b.getValue();
    }

    public final FrameLayout getRenderView() {
        return (FrameLayout) this.c.getValue();
    }

    public final void setOuterClickListener(InterfaceC1927207Zz interfaceC1927207Zz) {
        this.a = interfaceC1927207Zz;
    }

    public final void setDescInfo(C903580ZQb info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.d = info;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ext7.ExtraRenderShadowInteractView", "com_bytedance_android_livesdk_player_extrarender_ExtraRenderShadowInteractView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraRenderShadowInteractView(Context context, ExtraRenderController renderController) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderController, "renderController");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 364));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 365));
        setId(R.id._1bl_res_0x7f0ab201);
        SceneContextHookUtil.setViewInvokePoint(this, "com.bytedance.android.livesdk.player.extrarender.ExtraRenderShadowInteractView.<init>()");
        setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#06000000")));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getDescView(), new ACListenerS41S0100000_3(this, 209));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getRenderView(), new ACListenerS17S0200000_3(renderController, this, 47));
    }
}
