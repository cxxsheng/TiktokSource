package com.bytedance.android.livesdk.player.extrarender;

import X.C0XNL;
import X.C0ZP9;
import X.C903580ZQb;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ExtraRenderDescView extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    private final SimpleDraweeView getIvAvatar() {
        return (SimpleDraweeView) this.a.getValue();
    }

    private final TextView getTvDesc() {
        return (TextView) this.b.getValue();
    }

    private final LinearLayout getWrapperView() {
        return (LinearLayout) this.c.getValue();
    }

    public final void LIZJ() {
        getTvDesc().setText("");
        getIvAvatar().setActualImageResource(R.drawable.__res_0x7f087010);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ext7.ExtraRenderDescView", "com_bytedance_android_livesdk_player_extrarender_ExtraRenderDescView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraRenderDescView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(context, 4));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 24));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 44));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        getWrapperView().addView(getIvAvatar());
        getWrapperView().addView(getTvDesc());
        addView(getWrapperView());
    }

    public final void LIZ(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        if (z) {
            ViewGroup.LayoutParams layoutParams = getIvAvatar().getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams4.leftMargin = C0ZP9.LIZIZ(10.0f);
            }
            ViewGroup.LayoutParams layoutParams2 = getWrapperView().getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams3.bottomMargin = C0ZP9.LIZIZ(4.0f);
                marginLayoutParams3.topMargin = 0;
            }
            setBackground(C0ZP9.LIZJ(R.drawable.__res_0x7f08700c));
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = getIvAvatar().getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            marginLayoutParams2.leftMargin = C0ZP9.LIZIZ(16.0f);
        }
        ViewGroup.LayoutParams layoutParams4 = getWrapperView().getLayoutParams();
        if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
            marginLayoutParams.topMargin = C0ZP9.LIZIZ(8.0f);
        }
        setBackground(C0ZP9.LIZJ(R.drawable.__res_0x7f08700b));
    }

    public final boolean LIZIZ(C903580ZQb c903580ZQb) {
        if (c903580ZQb == null) {
            return false;
        }
        getTvDesc().setText(c903580ZQb.LIZJ);
        SimpleDraweeView ivAvatar = getIvAvatar();
        String str = c903580ZQb.LIZIZ;
        if (ivAvatar != null && !TextUtils.isEmpty(str)) {
            RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(5.0f);
            Intrinsics.checkNotNullExpressionValue(roundingParamsFromCornersRadius, "fromCornersRadius(...)");
            roundingParamsFromCornersRadius.setRoundAsCircle(true);
            ivAvatar.getHierarchy().setRoundingParams(roundingParamsFromCornersRadius);
            ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build();
            Intrinsics.checkNotNullExpressionValue(imageRequestBuild, "build(...)");
            ivAvatar.setImageURI(imageRequestBuild.getSourceUri());
        }
        return true;
    }
}
