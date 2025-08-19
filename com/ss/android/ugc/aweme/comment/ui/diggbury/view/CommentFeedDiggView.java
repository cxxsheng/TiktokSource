package com.ss.android.ugc.aweme.comment.ui.diggbury.view;

import X.C0XNL;
import X.C1037620d01;
import X.C1ERC;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.CommentFeedDiggView;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedDiggView extends BaseDiggBuryView {
    public C1ERC g;
    public boolean h;
    public TextView i;
    public ImageView j;
    public LinearLayout k;

    public CommentFeedDiggView() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryView
    public int getRootViewId() {
        return R.layout.__res_0x7f0d0431;
    }

    public final C1ERC getKeyFrameDrawable() {
        return this.g;
    }

    public final TextView getMCountView() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryView
    public final void D1() {
        super.D1();
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f6k);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f6g);
        this.k = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f6f);
        ImageView imageView = this.j;
        if (imageView != null) {
            imageView.setImageDrawable(L1(true));
        }
        TextView textView = this.i;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        }
        TextView textView2 = this.i;
        if (textView2 != null) {
            textView2.setTextSize(2, 12.0f);
        }
    }

    public final void setKeyFrameDrawable(C1ERC c1erc) {
        this.g = c1erc;
    }

    public final void setSupportInteractiveModule(boolean z) {
        this.h = z;
    }

    public final Drawable L1(boolean z) {
        if (z) {
            if (this.h) {
                return ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f084217);
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return C1037620d01.LIZJ(R.drawable.__res_0x7f080828, R.color.__res_0x7f06001c, context);
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return C1037620d01.LIZJ(R.drawable.__res_0x7f080828, R.color.ConstTextInverse, context2);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.dig18.v.CommentFeedDiggView", "com_ss_android_ugc_aweme_comment_ui_diggbury_view_CommentFeedDiggView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CommentFeedDiggView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryView
    public final void E1(long j, boolean z, boolean z2) {
        TextView textView;
        CharSequence charSequenceLIZIZ;
        String string;
        if (this.j != null && (textView = this.i) != null) {
            if (j == 0) {
                charSequenceLIZIZ = "赞";
            } else {
                charSequenceLIZIZ = CommentHelper.LIZIZ(j);
            }
            textView.setText(charSequenceLIZIZ);
            ImageView imageView = this.j;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            ImageView imageView2 = this.j;
            if (imageView2 != null) {
                imageView2.setImageDrawable(L1(z));
            }
            ImageView imageView3 = this.j;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            if (z2) {
                if (this.h && z) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    callScope.getCallResult().value = "anim_likes_explode_target_douyin";
                    callScope.setHasMatched(true);
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = "anim_likes_explode";
                    }
                    final String str = (String) callScope.getCallResult().value;
                    final ImageView imageView4 = this.j;
                    if (imageView4 != null) {
                        imageView4.animate().scaleY(0.0f).scaleX(0.0f).setDuration(120L).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(new Runnable() { // from class: X.1E7n
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C2280451E7s c2280451E7s = C2280431E7q.LIZ;
                                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                String str2 = str;
                                final CommentFeedDiggView commentFeedDiggView = this;
                                final ImageView imageView5 = imageView4;
                                c2280451E7s.LIZ(applicationContext, str2, new InterfaceC2280441E7r() { // from class: X.1E7e
                                    @Override // X.InterfaceC2280441E7r
                                    public final void LIZ(C2285481ERb c2285481ERb) {
                                        Drawable drawableL1 = commentFeedDiggView.L1(imageView5.isSelected());
                                        if (drawableL1 != null) {
                                            CommentFeedDiggView commentFeedDiggView2 = commentFeedDiggView;
                                            drawableL1.setBounds(0, 0, 120, 120);
                                            C2280321E7f c2280321E7f = new C2280321E7f();
                                            c2280321E7f.LIZ = c2285481ERb;
                                            C2280361E7j c2280361E7j = c2280321E7f.LIZIZ;
                                            c2280361E7j.LIZIZ(Pair.create("keyframes", Pair.create(drawableL1, new Matrix())));
                                            commentFeedDiggView2.setKeyFrameDrawable(c2280361E7j.LIZ());
                                        }
                                        imageView5.animate().scaleX(1.25f).scaleY(1.25f).setDuration(1L).start();
                                        imageView5.setLayerType(1, null);
                                        imageView5.setImageDrawable(commentFeedDiggView.getKeyFrameDrawable());
                                        C1ERC keyFrameDrawable = commentFeedDiggView.getKeyFrameDrawable();
                                        if (keyFrameDrawable != null) {
                                            keyFrameDrawable.LIZIZ();
                                        }
                                        C1ERC keyFrameDrawable2 = commentFeedDiggView.getKeyFrameDrawable();
                                        if (keyFrameDrawable2 != null) {
                                            keyFrameDrawable2.e.e = true;
                                        }
                                        C1ERC keyFrameDrawable3 = commentFeedDiggView.getKeyFrameDrawable();
                                        if (keyFrameDrawable3 != null) {
                                            final ImageView imageView6 = imageView5;
                                            final CommentFeedDiggView commentFeedDiggView3 = commentFeedDiggView;
                                            keyFrameDrawable3.n = new WeakReference<>(new InterfaceC880280YYl() { // from class: X.0dot
                                                @Override // X.InterfaceC880280YYl
                                                public final void onAnimationEnd() {
                                                    imageView6.setScaleX(1.0f);
                                                    imageView6.setScaleY(1.0f);
                                                    ImageView imageView7 = imageView6;
                                                    imageView7.setImageDrawable(commentFeedDiggView3.L1(imageView7.isSelected()));
                                                }
                                            });
                                        }
                                    }
                                }, false);
                            }
                        });
                    }
                } else {
                    final ImageView imageView5 = this.j;
                    if (imageView5 != null) {
                        imageView5.animate().scaleX(0.8f).scaleY(0.8f).setDuration(80L).withEndAction(new Runnable() { // from class: X.03pc
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                imageView5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                            }
                        }).start();
                    }
                }
            }
            setActive(z);
            LinearLayout linearLayout = this.k;
            if (linearLayout != null) {
                if (z) {
                    string = getContext().getString(R.string.__res_0x7f110955, Long.valueOf(j));
                } else {
                    string = getContext().getString(R.string.__res_0x7f110aa2, Long.valueOf(j));
                }
                linearLayout.setContentDescription(string);
            }
        }
    }
}
