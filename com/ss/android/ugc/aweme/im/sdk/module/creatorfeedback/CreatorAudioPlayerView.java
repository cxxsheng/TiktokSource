package com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback;

import X.C0XNL;
import X.C20602215cn;
import X.InterfaceC2351151Gty;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CreatorAudioPlayerView extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final C20602215cn d;
    public final Lazy e;

    public final void LIZLLL() {
        getPlayManager().LJIILJJIL();
    }

    private final DuxTextView getDtvPlayTime() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final TTVideoPlayerManager getPlayManager() {
        return (TTVideoPlayerManager) this.e.getValue();
    }

    public final boolean LIZ() {
        return getPlayManager().LJIIIZ();
    }

    public final void LIZIZ() {
        getPlayManager().LJIIJ();
        this.d.LIZ();
    }

    public final AppCompatImageButton getBtnAudioSwitch() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AppCompatImageButton) value;
    }

    public final AppCompatSeekBar getSeekBarAudioProgress() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AppCompatSeekBar) value;
    }

    public final void setAudioSwitchSelected(boolean z) {
        getBtnAudioSwitch().setSelected(z);
    }

    public final void setPlayTimeText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        getDtvPlayTime().setText(text);
    }

    public final void LIZJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.d.LIZIZ();
        getPlayManager().LJIL(null, path);
        getPlayManager().LJIIJJI();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.CreatorAudioPlayerView", "com_ss_android_ugc_aweme_im_sdk_module_creatorfeedback_CreatorAudioPlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreatorAudioPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 343));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 346));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 344));
        this.d = new C20602215cn();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(context, 345));
        LinearLayout.inflate(context, R.layout.__res_0x7f0d1cb6, this);
        getPlayManager().d = new InterfaceC2351151Gty() { // from class: X.15aX
            @Override // X.InterfaceC2351151Gty
            public final void LLD(boolean z) {
            }

            @Override // X.InterfaceC2351151Gty
            public final void m(boolean z) {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onPrepare() {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onPrepared() {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onVideoSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onPlayComplete() {
                this.a.getBtnAudioSwitch().setSelected(false);
                this.a.getSeekBarAudioProgress().setProgress(0);
                this.a.d.LIZ();
            }

            @Override // X.InterfaceC2351151Gty
            public final void onError(String str) {
                IMLog.LIZJ("creator audio play error");
            }

            @Override // X.InterfaceC2351151Gty
            public final void onProgressUpdate(int i, int i2) {
                this.a.getSeekBarAudioProgress().setMax(i2);
                this.a.getSeekBarAudioProgress().setProgress(i);
            }
        };
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getSeekBarAudioProgress(), new View.OnTouchListener() { // from class: X.15aY
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
    }
}
