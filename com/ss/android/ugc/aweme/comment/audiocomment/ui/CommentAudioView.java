package com.ss.android.ugc.aweme.comment.audiocomment.ui;

import X.C0XNL;
import X.InterfaceC1076560e0p;
import X.InterfaceC1076570e0q;
import X.InterfaceC1076580e0r;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.audiocomment.CommentAudioWaveProgress;
import com.ss.android.ugc.aweme.comment.audiocomment.ui.CommentAudioView;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentAudioView extends FrameLayout implements WeakHandler.IHandler {
    public final WeakHandler a;
    public LinearLayout b;
    public ConstraintLayout c;
    public DuxImageView d;
    public CommentAudioWaveProgress e;
    public DuxTextView f;
    public DuxImageView g;
    public DuxImageView h;
    public ObjectAnimator i;
    public long j;
    public boolean k;
    public InterfaceC1076560e0p l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1076580e0r f8966m;
    public InterfaceC1076570e0q n;

    public final void LIZLLL() {
        setPlayStatus(1.0f);
    }

    public final void LIZJ() {
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0e0l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ObjectAnimator objectAnimator = this.a.i;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                DuxImageView duxImageView = this.a.h;
                DuxTextView duxTextView = null;
                if (duxImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioLoading");
                    duxImageView = null;
                }
                duxImageView.setVisibility(8);
                DuxTextView duxTextView2 = this.a.f;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioTime");
                } else {
                    duxTextView = duxTextView2;
                }
                duxTextView.setVisibility(0);
            }
        });
    }

    public final void LJ() {
        InterfaceC1076560e0p interfaceC1076560e0p = this.l;
        if (interfaceC1076560e0p != null && interfaceC1076560e0p.LJ()) {
            this.a.sendEmptyMessage(99);
        }
    }

    public final void LIZIZ() {
        InterfaceC1076560e0p interfaceC1076560e0p = this.l;
        if (interfaceC1076560e0p != null) {
            if (interfaceC1076560e0p.LJ()) {
                interfaceC1076560e0p.LJIIIIZZ(true, true);
                InterfaceC1076580e0r interfaceC1076580e0r = this.f8966m;
                if (interfaceC1076580e0r != null) {
                    interfaceC1076580e0r.LIZ();
                    return;
                }
                return;
            }
            if (interfaceC1076560e0p.LJIILL()) {
                interfaceC1076560e0p.LJIIZILJ();
                InterfaceC1076580e0r interfaceC1076580e0r2 = this.f8966m;
                if (interfaceC1076580e0r2 == null) {
                    return;
                }
                interfaceC1076580e0r2.LIZJ(true);
                return;
            }
            interfaceC1076560e0p.LJIIZILJ();
            InterfaceC1076580e0r interfaceC1076580e0r3 = this.f8966m;
            if (interfaceC1076580e0r3 == null) {
                return;
            }
            interfaceC1076580e0r3.LIZJ(false);
        }
    }

    public final void setPlayStatus(final float f) {
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0e0n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                Drawable drawableMutate;
                CommentAudioView commentAudioView = this.a;
                InterfaceC1076560e0p interfaceC1076560e0p = commentAudioView.l;
                int iLIZJ = 0;
                if (interfaceC1076560e0p != null && interfaceC1076560e0p.LJ()) {
                    i = R.drawable.__res_0x7f082de3;
                } else {
                    i = R.drawable.__res_0x7f082d0e;
                }
                DuxImageView duxImageView = commentAudioView.d;
                Drawable drawable = null;
                if (duxImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioOperation");
                    duxImageView = null;
                }
                Drawable drawable2 = ContextCompat.getDrawable(commentAudioView.getContext(), i);
                if (drawable2 != null && (drawableMutate = drawable2.mutate()) != null) {
                    InterfaceC1076570e0q interfaceC1076570e0q = commentAudioView.n;
                    if (interfaceC1076570e0q != null) {
                        iLIZJ = interfaceC1076570e0q.LIZJ();
                    }
                    DrawableCompat.setTint(drawableMutate, iLIZJ);
                    drawable = drawableMutate;
                }
                duxImageView.setImageDrawable(drawable);
                commentAudioView.LIZJ();
                this.a.setPlayProgress(f);
            }
        });
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        InterfaceC1076560e0p interfaceC1076560e0p;
        float fLJIJ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 99 && (interfaceC1076560e0p = this.l) != null && interfaceC1076560e0p.LJ()) {
            InterfaceC1076560e0p interfaceC1076560e0p2 = this.l;
            if (interfaceC1076560e0p2 != null) {
                fLJIJ = interfaceC1076560e0p2.LJIJ();
            } else {
                fLJIJ = 0.0f;
            }
            setPlayStatus(fLJIJ);
            InterfaceC1076560e0p interfaceC1076560e0p3 = this.l;
            if (interfaceC1076560e0p3 != null) {
                interfaceC1076560e0p3.LJIILJJIL();
            }
            this.a.post(new Runnable() { // from class: X.0e0m
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ();
                }
            });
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aud5.ui.CommentAudioView", "com_ss_android_ugc_aweme_comment_audiocomment_ui_CommentAudioView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPlayProgress(float f) {
        CommentAudioWaveProgress commentAudioWaveProgress = this.e;
        DuxTextView duxTextView = null;
        if (commentAudioWaveProgress == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioWaveProgress");
            commentAudioWaveProgress = null;
        }
        commentAudioWaveProgress.setPlayProgress(f);
        DuxTextView duxTextView2 = this.f;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioTime");
        } else {
            duxTextView = duxTextView2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FeedDescExternalKt.LJ((this.j * f) / 1000.0d));
        sb.append('\"');
        duxTextView.setText(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentAudioView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "CommentAudioView_<init>_handler");
        this.a = weakHandler;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d0474, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0458  */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.InterfaceC1068970doa r29, X.InterfaceC1076570e0q r30, X.InterfaceC1076560e0p r31, X.InterfaceC1076580e0r r32) {
        /*
            Method dump skipped, instructions count: 1235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.audiocomment.ui.CommentAudioView.LIZ(X.0doa, X.0e0q, X.0e0p, X.0e0r):void");
    }
}
