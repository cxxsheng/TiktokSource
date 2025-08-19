package com.bytedance.android.shopping.deepfeed.weights;

import X.C0N46;
import X.C0XNL;
import X.C1108004Ex;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DeepFeedProductInfoView extends ConstraintLayout {
    public final DeepFeedProductTitleView a;
    public final DeepFeedProductInfoExtraView b;
    public final List<String> c;
    public SimpleDraweeView d;
    public final C1108004Ex e;

    public final SimpleDraweeView getDisplayImage() {
        return this.d;
    }

    public final DeepFeedProductInfoExtraView getExtraView() {
        return this.b;
    }

    public final DeepFeedProductTitleView getMaskTitle() {
        return this.a;
    }

    public final List<String> getRecReasonTagList() {
        return this.c;
    }

    public final void setDisplayImage(SimpleDraweeView simpleDraweeView) {
        this.d = simpleDraweeView;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.DeepFeedProductInfoView", "com_bytedance_android_shopping_deepfeed_weights_DeepFeedProductInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeepFeedProductInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepFeedProductInfoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new ArrayList();
        this.e = C1108004Ex.LIZJ;
        ViewGroup.inflate(context, R.layout.__res_0x7f0d341a, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lrm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DeepFeedProductTitleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lra);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DeepFeedProductInfoExtraView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f9b);
        Integer numLJ = C0N46.LJ("#00000008");
        if (numLJ != null) {
            simpleDraweeView.getHierarchy().setOverlayImage(new ColorDrawable(numLJ.intValue()));
        }
        this.d = simpleDraweeView;
    }
}
