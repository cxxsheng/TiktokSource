package com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget;

import X.C0XNL;
import X.C332840CuV;
import X.C338060D6z;
import X.C357840Dtj;
import X.RunnableC333030Cuo;
import X.RunnableC333100Cuv;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryLayerItemStateManager;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryViewModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget.NextVideoIndicator;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class NextVideoIndicator extends FrameLayout {
    public final TextView a;
    public final Set<Integer> b;
    public final View c;
    public boolean d;
    public final RunnableC333100Cuv e;
    public RunnableC333030Cuo f;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.gal.w.NextVideoIndicator", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_gallery_widget_NextVideoIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setVideoLabel(java.lang.String r4) {
        /*
            r3 = this;
            android.widget.TextView r2 = r3.a
            java.lang.String r0 = com.bytedance.android.ec.core.utils.StringUtilsKt.takeIfNotEmpty(r4)
            if (r0 == 0) goto L1a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 183(0xb7, float:2.56E-43)
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r1 != 0) goto L1c
        L1a:
            java.lang.String r1 = ""
        L1c:
            java.lang.String r0 = "下一个视频"
            java.lang.String r0 = r0.concat(r1)
            r2.setText(r0)
            X.0Cv8 r0 = new X.0Cv8
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget.NextVideoIndicator.setVideoLabel(java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Cuv] */
    public NextVideoIndicator(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new LinkedHashSet();
        this.e = new Runnable() { // from class: X.0Cuv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final NextVideoIndicator nextVideoIndicator = this.a;
                nextVideoIndicator.c.animate().alpha(0.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: X.0Cv2
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        nextVideoIndicator.c.setVisibility(4);
                    }
                }).start();
            }
        };
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setPadding(0, C357840Dtj.LIZ(10), 0, C357840Dtj.LIZ(10));
        BackgroundDrawable backgroundDrawable = new BackgroundDrawable(context, null, true);
        backgroundDrawable.setBgColor(872415231);
        backgroundDrawable.setStrokeColor(-1996488705);
        backgroundDrawable.setStrokeWidth(C357840Dtj.LIZ(Double.valueOf(0.2d)));
        backgroundDrawable.setCornerRadiusTL(DimensUtilKt.getDpFloat(12));
        backgroundDrawable.setCornerRadiusBL(DimensUtilKt.getDpFloat(12));
        backgroundDrawable.invalidate();
        linearLayout.setBackground(backgroundDrawable);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.__res_0x7f080432);
        linearLayout.addView(imageView, C357840Dtj.LIZ(10), C357840Dtj.LIZ(10));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setGravity(1);
        textView.setTextColor(ResourceHelper.Companion.getColor(context, R.color.__res_0x7f060880));
        textView.setTextSize(1, 12.0f);
        textView.setEms(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = C357840Dtj.LIZ(8);
        linearLayout.addView(textView, layoutParams);
        addView(linearLayout, new FrameLayout.LayoutParams(C357840Dtj.LIZ(23), -2));
        linearLayout.setVisibility(4);
    }

    public final void LIZ(FrameLayout container, GalleryContext galleryContext) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(container, "container");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388629;
        container.addView(this, layoutParams);
        if (galleryContext != null) {
            GalleryViewModel galleryViewModel = galleryContext.LJ;
            if (galleryViewModel != null && (mutableLiveData = galleryViewModel.e) != null) {
                mutableLiveData.observe(galleryContext.LIZLLL, new C338060D6z(new ALambdaS480S0200000_7(this, galleryContext, 82)));
            }
            GalleryLayerItemStateManager galleryLayerItemStateManager = galleryContext.LJII;
            if (galleryLayerItemStateManager != null) {
                galleryLayerItemStateManager.LIZ(new C332840CuV() { // from class: X.0Cuy
                    {
                        super(this.LIZJ, true, false, true, 8);
                    }

                    @Override // X.AbstractC333320CvH
                    public final void LIZJ(boolean z) {
                        NextVideoIndicator nextVideoIndicator = this.LIZJ;
                        nextVideoIndicator.d = z;
                        if (!z) {
                            RunnableC333030Cuo runnableC333030Cuo = nextVideoIndicator.f;
                            if (runnableC333030Cuo != null) {
                                runnableC333030Cuo.run();
                            } else {
                                nextVideoIndicator.c.setVisibility(4);
                            }
                        }
                    }
                });
            }
        }
    }
}
