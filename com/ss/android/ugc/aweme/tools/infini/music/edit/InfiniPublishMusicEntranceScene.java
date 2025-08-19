package com.ss.android.ugc.aweme.tools.infini.music.edit;

import X.C0QTZ;
import X.C0RSX;
import X.C1072340du1;
import X.C1373670lk2;
import X.C2268221DjV;
import X.C691690Qxw;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordMusicScroll;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes9.dex */
public final class InfiniPublishMusicEntranceScene extends UIScene<C691690Qxw, C0QTZ> {
    public ViewGroup a;
    public ConstraintLayout b;
    public TextView c;
    public ImageView d;
    public View e;
    public ImageView f;
    public View g;
    public View h;
    public LinearLayout i;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1059));

    public final void LLJJIJIIJIL(boolean z) {
        int i;
        int i2;
        View view = this.e;
        LinearLayout linearLayout = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteMusicUiView");
            view = null;
        }
        int iRoundToInt = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        boolean z2 = !z;
        if (StudioCreateCameraSpecificationsRecordMusicScroll.LIZ()) {
            LinearLayout linearLayout2 = this.i;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicContentContainer");
                linearLayout2 = null;
            }
            if (z2) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            C1072340du1.LIZLLL(linearLayout2, iRoundToInt);
        }
        LinearLayout linearLayout3 = this.i;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicContentContainer");
        } else {
            linearLayout = linearLayout3;
        }
        if (z) {
            i2 = 8388627;
        } else {
            i2 = 17;
        }
        linearLayout.setGravity(i2);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id._1xi_res_0x7f0ab575);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        TextView textView = (TextView) viewRequireViewById;
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.TextPrimary));
        textView.setVisibility(0);
        this.c = textView;
        View viewRequireViewById2 = requireViewById(R.id.mqo);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        ImageView imageView = (ImageView) viewRequireViewById2;
        imageView.setVisibility(0);
        this.d = imageView;
        View viewRequireViewById3 = requireViewById(R.id._36x_res_0x7f0ac38b);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.e = viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.mut);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.f = (ImageView) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id._357_res_0x7f0ac36d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.i = (LinearLayout) viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.hgb);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.g = viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id._39a_res_0x7f0ac3ed);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.b = (ConstraintLayout) viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.h = viewRequireViewById8;
        View viewRequireViewById9 = requireViewById(R.id.wcp);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        this.a = (ViewGroup) viewRequireViewById9;
        ViewGroup viewGroup = null;
        if (TiktokSkinHelper.isNightMode()) {
            ImageView imageView2 = this.f;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deleteMusicImageView");
                imageView2 = null;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f082730);
            ImageView imageView3 = this.d;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
                imageView3 = null;
            }
            imageView3.setImageResource(R.drawable.__res_0x7f0833ff);
            ConstraintLayout constraintLayout = this.b;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicItem");
                constraintLayout = null;
            }
            constraintLayout.setBackgroundResource(R.drawable.__res_0x7f08057f);
            View view2 = this.h;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("line");
                view2 = null;
            }
            view2.setBackgroundResource(R.color.__res_0x7f06165a);
        } else {
            ImageView imageView4 = this.f;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deleteMusicImageView");
                imageView4 = null;
            }
            imageView4.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f0828a2));
            ImageView imageView5 = this.d;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
                imageView5 = null;
            }
            imageView5.setImageResource(R.drawable.__res_0x7f0833fe);
            ConstraintLayout constraintLayout2 = this.b;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicItem");
                constraintLayout2 = null;
            }
            constraintLayout2.setBackgroundResource(R.drawable.__res_0x7f08057e);
            View view3 = this.h;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("line");
                view3 = null;
            }
            view3.setBackgroundResource(R.color.__res_0x7f061659);
        }
        if (StudioCreateCameraSpecificationsRecordMusicScroll.LIZ()) {
            ConstraintSet constraintSet = new ConstraintSet();
            ConstraintLayout constraintLayout3 = this.b;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicItem");
                constraintLayout3 = null;
            }
            constraintSet.clone(constraintLayout3);
            LinearLayout linearLayout = this.i;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicContentContainer");
                linearLayout = null;
            }
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.width = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
            constraintSet.setHorizontalChainStyle(linearLayout.getId(), 1);
            constraintSet.LJII(linearLayout.getId(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 106, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet.LJFF(linearLayout.getId(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 210, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            ConstraintLayout constraintLayout4 = this.b;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicItem");
                constraintLayout4 = null;
            }
            constraintSet.applyTo(constraintLayout4);
            View view4 = this.h;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("line");
                view4 = null;
            }
            view4.setVisibility(8);
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvChooseMusic");
                textView2 = null;
            }
            textView2.setHorizontalFadingEdgeEnabled(true);
            TextView textView3 = this.c;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvChooseMusic");
                textView3 = null;
            }
            textView3.setFadingEdgeLength(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        ConstraintLayout constraintLayout5 = this.b;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicItem");
            constraintLayout5 = null;
        }
        C1373670lk2.LIZLLL(constraintLayout5, new ALambdaS847S0100000_16(this, 1057));
        View view5 = this.e;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteMusicUiView");
            view5 = null;
        }
        C1373670lk2.LIZLLL(view5, new ALambdaS847S0100000_16(this, 1058));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniPublishMusicEntranceScene.onViewCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LIZIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1104), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniPublishMusicEntranceScene.onViewCreated.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LIZJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1105), 2, null);
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
            C0RSX c0rsxLJJLIIIJLJLI = C2268221DjV.LIZ().LJJLIIIJLJLI();
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
            } else {
                viewGroup = viewGroup2;
            }
            c0rsxLJJLIIIJLJLI.zoomView(viewGroup, true);
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e34, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
