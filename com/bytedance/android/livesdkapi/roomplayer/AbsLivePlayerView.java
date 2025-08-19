package com.bytedance.android.livesdkapi.roomplayer;

import X.C0XNL;
import X.InterfaceC902100ZKj;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不要使用它作为播放器的外部引用，目前存在是为了兼容其他地方的调用，直接使用 LivePlayerView")
/* loaded from: classes16.dex */
public abstract class AbsLivePlayerView extends FrameLayout {
    public final InterfaceC902100ZKj liveStatusController;

    public abstract void attachSurfaceView();

    public boolean com_bytedance_android_livesdkapi_roomplayer_AbsLivePlayerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract void detachSurfaceView();

    public abstract ILivePlayerClient getClient();

    public abstract IRenderView getRenderView();

    public abstract int getScaleType();

    public boolean isCheckedRenderViewParent() {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_livesdkapi_roomplayer_AbsLivePlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public abstract void saveFrame(Function1<? super Bitmap, Unit> function1);

    public abstract void setRenderView(IRenderView iRenderView);

    public abstract void setScaleType(int i);

    public void shouldCheckRenderViewParent(boolean z) {
    }

    public void detachSurfaceViewNotCheck() {
        detachSurfaceView();
    }

    public final InterfaceC902100ZKj getLiveStatusController() {
        return this.liveStatusController;
    }

    public static boolean com_bytedance_android_livesdkapi_roomplayer_AbsLivePlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AbsLivePlayerView absLivePlayerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(absLivePlayerView.com_bytedance_android_livesdkapi_roomplayer_AbsLivePlayerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, absLivePlayerView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.roo6.AbsLivePlayerView", "com_bytedance_android_livesdkapi_roomplayer_AbsLivePlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsLivePlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.liveStatusController = LivePlayer.playerService().getPlayerLiveStatusController(this);
    }
}
