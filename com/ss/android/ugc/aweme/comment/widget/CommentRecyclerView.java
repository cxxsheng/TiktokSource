package com.ss.android.ugc.aweme.comment.widget;

import X.C0XNL;
import X.InterfaceC1193000h2d;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.chunkstreamprediction.InterruptibleDrawingViewHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CommentRecyclerView extends FpsRecyclerView implements InterfaceC1193000h2d {
    public final InterruptibleDrawingViewHelper c;

    public final void setFullScreen$aweme_comment_release(boolean z) {
    }

    @Override // com.bytedance.android.chunkstreamprediction.SignalFeedViewReactor
    public final void removeStateChangedListener(String str) {
        this.c.removeStateChangedListener(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentRecyclerView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.views.FpsRecyclerView, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action == 2) {
                ev.getY();
                ev.getY();
            }
        } else {
            ev.getY();
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(final Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        this.c.LIZLLL(new Runnable() { // from class: X.0h2R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*androidx.recyclerview.widget.RecyclerView*/.draw(c);
            }
        }, false);
    }

    @Override // com.ss.android.ugc.aweme.views.FpsRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(e));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.w.CommentRecyclerView", "com_ss_android_ugc_aweme_comment_widget_CommentRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1193000h2d
    public final void LJIIZILJ(View itemView, Runnable mobTask) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mobTask, "mobTask");
        this.c.LJIIZILJ(itemView, mobTask);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new InterruptibleDrawingViewHelper(this);
    }
}
