package com.minigame.merge.miniapp.game.live;

import X.C0J9U;
import android.view.View;
import android.view.animation.Animation;
import androidx.fragment.app.FragmentActivity;
import com.minigame.merge.miniapp.dialog.NoLeakDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AbsGLiveBottomDialog$onCreateDialog$dialog$1 extends NoLeakDialog {
    public final /* synthetic */ AbsGLiveBottomDialog this$0;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        View view = this.this$0.getView();
        if (view == null) {
            super.cancel();
            return;
        }
        view.clearAnimation();
        Animation animation = this.this$0.mAnimSlideOut;
        if (animation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAnimSlideOut");
            animation = null;
        }
        view.startAnimation(animation);
        C0J9U.LIZJ(new Runnable() { // from class: X.0JJU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*android.app.Dialog*/.cancel();
            }
        }, this.this$0.mDismissDelay);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsGLiveBottomDialog$onCreateDialog$dialog$1(AbsGLiveBottomDialog absGLiveBottomDialog, FragmentActivity fragmentActivity, int i) {
        super(fragmentActivity, i);
        this.this$0 = absGLiveBottomDialog;
    }
}
