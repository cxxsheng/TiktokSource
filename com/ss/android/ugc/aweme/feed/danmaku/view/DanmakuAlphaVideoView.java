package com.ss.android.ugc.aweme.feed.danmaku.view;

import X.AbstractC2310311FOo;
import X.C0XNL;
import X.C2354571GzU;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes45.dex */
public final class DanmakuAlphaVideoView extends AlphaVideoView {
    public final boolean c;
    public Integer d;

    @Override // com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.v.DanmakuAlphaVideoView", "com_ss_android_ugc_aweme_feed_danmaku_view_DanmakuAlphaVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuAlphaVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
    }

    @Override // com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView
    public final void LIZIZ(Context context, LifecycleOwner lifecycleOwner) {
        LifecycleCoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZIZ(context, null);
        if (lifecycleOwner == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new DanmakuAlphaVideoView$initPlayerController$1(lifecycleOwner, this, null), 3, null);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        Integer num = this.d;
        if (num != null && i == num.intValue()) {
            return;
        }
        this.d = Integer.valueOf(i);
        if (i != 0 && this.c) {
            C2354571GzU c2354571GzU = this.a;
            if (c2354571GzU != null) {
                c2354571GzU.stop();
            }
            AbstractC2310311FOo listener = getListener();
            if (listener != null) {
                listener.LIZ();
            }
        }
    }
}
