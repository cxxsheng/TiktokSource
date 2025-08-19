package com.ss.android.ugc.aweme.search.view;

import X.AbstractC870450Xya;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoPlayerProgressbarWithAddenda extends VideoPlayerProgressbar {
    public final List<AbstractC870450Xya> l;

    public final List<AbstractC870450Xya> getDrawers() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Iterator it = ((ArrayList) this.l).iterator();
        while (it.hasNext()) {
            AbstractC870450Xya abstractC870450Xya = (AbstractC870450Xya) it.next();
            abstractC870450Xya.LIZ();
            canvas.save();
            abstractC870450Xya.LIZIZ(canvas);
            canvas.restore();
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.v.VideoPlayerProgressbarWithAddenda", "com_ss_android_ugc_aweme_search_view_VideoPlayerProgressbarWithAddenda_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerProgressbarWithAddenda(Context context, AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.l = new ArrayList();
    }
}
