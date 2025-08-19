package com.ss.android.ugc.aweme.tools.infini.core.window;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.settings.EnableNativeFrameSynchronize;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class InfiniWindowNativeFrameView extends View {
    public Bitmap a;
    public Boolean b;
    public boolean c;
    public String d;
    public Pair<Float, Integer> e;
    public final Lazy f;

    public final Pair<Float, Integer> getOffsetInfo() {
        return this.e;
    }

    private final Paint getDebugPaint() {
        return (Paint) this.f.getValue();
    }

    public final void setOffsetInfo(Pair<Float, Integer> pair) {
        this.e = pair;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowNativeFrameView", "com_ss_android_ugc_aweme_tools_infini_core_window_InfiniWindowNativeFrameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x010d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r10) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowNativeFrameView.onDraw(android.graphics.Canvas):void");
    }

    public InfiniWindowNativeFrameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(886));
    }

    public final void LIZ(Bitmap bitmap, Boolean bool) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (((Boolean) EnableNativeFrameSynchronize.LIZ.getValue()).booleanValue()) {
            synchronized (bitmap) {
                this.c = false;
                Bitmap bitmap2 = this.a;
                if (bitmap2 != null) {
                    Intrinsics.checkNotNull(bitmap2);
                    bitmap2.recycle();
                    this.a = null;
                }
                if (!bitmap.isRecycled()) {
                    this.a = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                }
                this.b = bool;
                invalidate();
            }
            return;
        }
        this.c = false;
        Bitmap bitmap3 = this.a;
        if (bitmap3 != null) {
            Intrinsics.checkNotNull(bitmap3);
            bitmap3.recycle();
            this.a = null;
        }
        if (!bitmap.isRecycled()) {
            this.a = bitmap.copy(Bitmap.Config.ARGB_8888, false);
        }
        this.b = bool;
        invalidate();
    }
}
