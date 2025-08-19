package com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker;

import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public /* synthetic */ class IncentiveRecGroupPicker$onGetStyleParams$bgParams$1 extends FunctionReferenceImpl implements Function1<Context, View> {
    public IncentiveRecGroupPicker$onGetStyleParams$bgParams$1(Object obj) {
        super(1, obj, IncentiveRecGroupPicker.class, "getTopGradientBg", "getTopGradientBg(Landroid/content/Context;)Landroid/view/View;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final View invoke(Context p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        FrameLayout frameLayout = new FrameLayout(p0);
        frameLayout.setBackground(ContextCompat.getDrawable(p0, R.drawable.im_bg_incentive_recommend_radius_20));
        final ImageView imageView = new ImageView(p0);
        imageView.setImageResource(R.drawable.im_bg_incentive_recommend_top_gradient_img);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        LayoutParamsExtKt.setLayoutGravity(imageView, 48);
        imageView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0MXn
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                float dp2px = UnitExtKt.getDp2px(20.0f);
                imageView.setClipToOutline(true);
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dp2px);
            }
        });
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, UnitExtKt.getDp2px(140.0f)));
        LayoutParamsExtKt.setLayoutGravity(imageView, 48);
        return frameLayout;
    }
}
