package com.ss.android.ugc.aweme.comment.ui.diggbury.view;

import X.C0XNL;
import X.C1037620d01;
import X.C1038510d1S;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BuryView2 extends BaseDiggBuryFrameLayout {
    public View g;
    public ImageView h;

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryFrameLayout
    public int getRootViewId() {
        return R.layout.__res_0x7f0d040b;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryFrameLayout
    public final void LIZ() {
        int iDp2px;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        super.LIZ();
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cs3);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cs6);
        this.h = imageView;
        if (imageView != null) {
            CommentColorMode colorMode = getColorMode();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(C1037620d01.LIZ(false, colorMode, context));
        }
        View view = this.g;
        if (view != null) {
            view.setContentDescription(getContext().getString(R.string.__res_0x7f110aa1));
        }
        if (C1038510d1S.LIZJ()) {
            iDp2px = (int) DuxUnitExtensionKt.dp2px(C1038510d1S.LIZIZ(18, 1.15f));
        } else {
            iDp2px = DuxUnitExtensionKt.dp2px(18);
        }
        ImageView imageView2 = this.h;
        if (imageView2 != null && (layoutParams2 = imageView2.getLayoutParams()) != null) {
            layoutParams2.width = iDp2px;
        }
        ImageView imageView3 = this.h;
        if (imageView3 != null && (layoutParams = imageView3.getLayoutParams()) != null) {
            layoutParams.height = iDp2px;
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.dig18.v.BuryView2", "com_ss_android_ugc_aweme_comment_ui_diggbury_view_BuryView2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuryView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryFrameLayout
    public final void LIZIZ(long j, boolean z, boolean z2) {
        final ImageView imageView;
        String string;
        if (this.h != null) {
            Context context = getContext();
            if (this.d != z) {
                ImageView imageView2 = this.h;
                if (imageView2 != null) {
                    CommentColorMode colorMode = getColorMode();
                    Intrinsics.checkNotNull(context);
                    imageView2.setImageDrawable(C1037620d01.LIZ(z, colorMode, context));
                }
                View view = this.g;
                if (view != null) {
                    if (z) {
                        string = context.getString(R.string.__res_0x7f110936);
                    } else {
                        string = context.getString(R.string.__res_0x7f110aa1);
                    }
                    view.setContentDescription(string);
                }
            }
            ImageView imageView3 = this.h;
            if (imageView3 != null) {
                imageView3.setSelected(z);
            }
            ImageView imageView4 = this.h;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
            if (z2 && (imageView = this.h) != null) {
                imageView.animate().scaleX(0.8f).scaleY(0.8f).setDuration(80L).withEndAction(new Runnable() { // from class: X.03pb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                    }
                }).start();
            }
            setActive(z);
        }
    }
}
