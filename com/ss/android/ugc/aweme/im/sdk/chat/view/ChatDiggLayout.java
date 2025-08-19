package com.ss.android.ugc.aweme.im.sdk.chat.view;

import X.C0IF4;
import X.C0XNL;
import X.C1731720v3X;
import X.C1886080z4V;
import X.C21018085d;
import X.C559630LqQ;
import Y.ARunnableS168S0200000_37;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DiggAnimatorInfo;
import defpackage.v2;
import java.io.File;
import java.io.FileInputStream;
import java.util.LinkedList;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public class ChatDiggLayout extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public int a;
    public int b;
    public RemoteImageView c;
    public final List<View> d;

    public ChatDiggLayout(Context context) {
        this(context, null, 0);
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.cha.v.cha34", "com_ss_android_ugc_aweme_im_sdk_chat_view_ChatDiggLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ChatDiggLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void LIZ(float f, float f2) {
        RemoteImageView remoteImageView = this.c;
        if (remoteImageView == null) {
            return;
        }
        if (remoteImageView.getParent() == null) {
            addView(this.c);
        }
        C1886080z4V c1886080z4V = new C1886080z4V(this);
        C1731720v3X.LIZ.getClass();
        String strLJI = C1731720v3X.LIZJ.LIZJ().LJI();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(strLJI);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(c1886080z4V);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams.width = this.b;
        layoutParams.height = this.a;
        layoutParams.setMargins((int) (f / 2.0f), (int) (f2 - (r2 / 2)), 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
        this.c.setVisibility(0);
        this.c.setController(abstractDraweeControllerBuild);
    }

    public ChatDiggLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        new LinkedList();
        this.a = -1;
        this.b = -1;
        this.d = new LinkedList();
        TimonTransmit.android_view_View_post(this, new ARunnableS168S0200000_37(this, context, 8));
    }

    public final void LIZIZ(int i, int i2, DiggAnimatorInfo diggAnimatorInfo) {
        if (this.c == null) {
            return;
        }
        final LottieAnimationView lottieAnimationView = new LottieAnimationView(getContext());
        lottieAnimationView.setRepeatCount(0);
        try {
            File file = new File(diggAnimatorInfo.getLottiePath());
            if (!file.exists()) {
                return;
            }
            LottieCompositionFactory.fromJsonInputStream(new FileInputStream(file), C0IF4.LIZJ(file)).addListener(new LottieListener() { // from class: X.0ypg
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                    lottieAnimationView2.setComposition((LottieComposition) obj);
                    lottieAnimationView2.playAnimation();
                }
            });
            lottieAnimationView.addAnimatorListener(new C21018085d(this, lottieAnimationView));
            if (lottieAnimationView.getParent() == null) {
                addView(lottieAnimationView);
                ((LinkedList) this.d).add(lottieAnimationView);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lottieAnimationView.getLayoutParams();
            int i3 = this.a;
            layoutParams.width = i3;
            layoutParams.height = i3;
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
            int i4 = this.a / 2;
            layoutParams.setMargins((i - i4) - iArr[0], (i2 - i4) - iArr[1], 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, layoutParams);
            lottieAnimationView.setVisibility(0);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.cha.v.cha34", "slikvne", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e2);
        }
    }
}
