package com.ss.android.ugc.aweme.poi.player;

import X.C0XNL;
import X.C20577015Wz;
import X.InterfaceC20575915Wo;
import Y.ACListenerS79S0100000_42;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.player.api.PlayState;
import com.ss.android.ugc.aweme.poi.player.entity.PoiPlayActionType;
import com.ss.android.ugc.aweme.poi.player.video.PoiVideoView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiVideoPlayer extends FrameLayout implements InterfaceC20575915Wo {
    public final List<InterfaceC20575915Wo> a;
    public Drawable b;
    public Drawable c;
    public final Lazy d;
    public PoiVideoView e;

    @Override // X.InterfaceC20575915Wo
    public final void onRenderStart() {
    }

    public final ImageView getControllerImg() {
        return (ImageView) this.d.getValue();
    }

    public final int getCurrentPosition() {
        PoiVideoView poiVideoView = this.e;
        if (poiVideoView != null) {
            return poiVideoView.LJ().getCurrentPosition();
        }
        return 0;
    }

    @Override // X.InterfaceC20575915Wo
    public final void onPlayCompleted() {
        Iterator<InterfaceC20575915Wo> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompleted();
        }
    }

    public final void setPauseDrawable(Drawable pauseDrawable) {
        Intrinsics.checkNotNullParameter(pauseDrawable, "pauseDrawable");
        this.c = pauseDrawable;
    }

    public final void setPlayDrawable(Drawable playDrawable) {
        Intrinsics.checkNotNullParameter(playDrawable, "playDrawable");
        this.b = playDrawable;
    }

    public void setLoop(boolean z) {
        PoiVideoView poiVideoView = this.e;
        if (poiVideoView != null) {
            poiVideoView.LJ().setLoop(z);
        }
    }

    public void setMute(boolean z) {
        PoiVideoView poiVideoView = this.e;
        if (poiVideoView != null) {
            poiVideoView.LJ().setMute(z);
        }
    }

    public final void setPauseDrawable(int i) {
        this.c = ContextCompat.getDrawable(getContext(), i);
    }

    public final void setPlayDrawable(int i) {
        this.b = ContextCompat.getDrawable(getContext(), i);
    }

    @Override // X.InterfaceC20575915Wo
    public final void LIZJ(PlayState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator<InterfaceC20575915Wo> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(state);
        }
    }

    @Override // X.InterfaceC20575915Wo
    public final void onError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC20575915Wo) it.next()).onError(throwable);
        }
    }

    public final void LJ(C20577015Wz c20577015Wz) {
        if (this.e == null) {
            PoiVideoView poiVideoView = new PoiVideoView(this);
            poiVideoView.b = this;
            this.e = poiVideoView;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS79S0100000_42(this, 53));
        PoiVideoView poiVideoView2 = this.e;
        if (poiVideoView2 != null) {
            poiVideoView2.LIZ(0, new ViewGroup.LayoutParams(-1, -1));
        }
        PoiVideoView poiVideoView3 = this.e;
        if (poiVideoView3 != null) {
            poiVideoView3.LIZLLL(c20577015Wz);
        }
    }

    public final void LJIIIZ(PoiPlayActionType actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        PoiVideoView poiVideoView = this.e;
        if (poiVideoView != null) {
            poiVideoView.LJ().play();
        }
        getControllerImg().setImageDrawable(this.c);
        getControllerImg().setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pl.PoiVideoPlayer", "com_ss_android_ugc_aweme_poi_player_PoiVideoPlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC20575915Wo
    public final void onProgressUpdate(int i, int i2) {
        Iterator<InterfaceC20575915Wo> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onProgressUpdate(i, i2);
        }
    }

    @Override // X.InterfaceC20575915Wo
    public final void onVideoSizeChanged(int i, int i2) {
        Iterator<InterfaceC20575915Wo> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(i, i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        PoiPlayActionType poiPlayActionType = PoiPlayActionType.AUTO_PLAY;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 529));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0409d6, R.attr.__res_0x7f0409d7, R.attr.__res_0x7f0409d8});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        this.b = drawable;
        if (drawable == null) {
            this.b = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084d65);
        }
        this.c = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        addView(getControllerImg());
    }
}
