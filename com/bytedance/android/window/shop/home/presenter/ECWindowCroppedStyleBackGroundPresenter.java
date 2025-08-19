package com.bytedance.android.window.shop.home.presenter;

import X.C0NP7;
import X.C597630NPi;
import X.C609660Nov;
import X.C612320NtD;
import X.C612510NtW;
import Y.AObjectS152S0100000_14;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowCroppedStyleBackGroundPresenter extends AbsECWindowPresenter {
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 649));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 650));

    public final FrameLayout k0() {
        return (FrameLayout) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        k0().setVisibility(8);
        a0().k.LIZIZ(d0(), new AObjectS152S0100000_14(this, 324), false);
        a0().k.LIZIZ(d0(), new AObjectS152S0100000_14(this, 323), false);
    }

    public final View n0(C0NP7 c0np7) {
        View viewInflate;
        String str;
        boolean z = true;
        if (C597630NPi.LJII() != 1) {
            z = false;
        }
        if (z) {
            viewInflate = LayoutInflater.from(getQContext().context()).inflate(R.layout.__res_0x7f0d0f08, (ViewGroup) null);
        } else {
            viewInflate = LayoutInflater.from(getQContext().context()).inflate(R.layout.__res_0x7f0d0f07, (ViewGroup) null);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hbo);
        DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hay);
        if (z) {
            ECLogService.INSTANCE.tag("window_first_frame_opt").i("window_big_image_decode");
            ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithResourceId(R.drawable.__res_0x7f081b4c).build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(draweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
            draweeView.setController(abstractDraweeControllerBuild);
        }
        C609660Nov c609660Nov = c0np7.LIZJ;
        if (c609660Nov != null && (str = c609660Nov.LJIIIIZZ) != null) {
            int[] iArrLIZ = C612320NtD.LIZ(str);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            GradientDrawable gradientDrawable = new GradientDrawable();
            C612510NtW.LJ(gradientDrawable, (int[]) iArrLIZ.clone());
            C612510NtW.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, gradientDrawable);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            Intrinsics.checkNotNull(draweeView);
            draweeView.setVisibility(0);
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public final View m0(ECUrlModel eCUrlModel, int i) {
        View viewInflate = LayoutInflater.from(getQContext().context()).inflate(R.layout.__res_0x7f0d0f03, (ViewGroup) null);
        GenericDraweeView genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hbq);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hbs);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hbv);
        Intrinsics.checkNotNull(genericDraweeView);
        ImageHelper.LIZIZ(genericDraweeView, eCUrlModel, a0().bl1(), null, null, null, null);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(i);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb(71, Color.red(i), Color.green(i), Color.blue(i)), i}));
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }
}
