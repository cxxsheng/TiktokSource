package com.bytedance.android.shopping.anchorv4.helper;

import X.C0D1T;
import X.C0D1U;
import Y.AUListenerS163S0300000_7;
import Y.AUListenerS189S0100000_1;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.View;
import android.view.WindowManager;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.AnimatorUtilsKt;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.util.ScreenUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpAddCartAnimationV1 extends BasePdpAddCartAnimation {
    public final int LJFF;

    @Override // com.bytedance.android.shopping.anchorv4.helper.BasePdpAddCartAnimation
    public final ECDraweeView LIZ() {
        ECDraweeView eCDraweeView = new ECDraweeView(this.LIZ, null, 0);
        String str = this.LIZLLL;
        if (str != null) {
            ImageExtensionsKt.LJIIZILJ(eCDraweeView, str, null, null, null, null, null, null, null, true, null, null, null);
        }
        eCDraweeView.setCornerRadius(this.LJFF / 2);
        return eCDraweeView;
    }

    @Override // com.bytedance.android.shopping.anchorv4.helper.BasePdpAddCartAnimation
    public final WindowManager.LayoutParams LIZIZ() {
        Point point = this.LIZIZ;
        int i = point.x;
        int i2 = this.LJFF / 2;
        int i3 = point.y - i2;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.flags = 664;
        layoutParams.format = -3;
        layoutParams.type = 99;
        layoutParams.gravity = 8388659;
        layoutParams.x = i - i2;
        layoutParams.y = i3;
        int i4 = this.LJFF;
        layoutParams.width = i4;
        layoutParams.height = i4;
        return layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdpAddCartAnimationV1(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJFF = ScreenUtil.INSTANCE.getScreenWidth();
    }

    @Override // com.bytedance.android.shopping.anchorv4.helper.BasePdpAddCartAnimation
    public final void LIZLLL(View view, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "view");
        Float[] fArr = {Float.valueOf(0.24f), Float.valueOf(0.3f)};
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C0D1U(), new PointF(1.0f, 0.0f), new PointF(fArr[0].floatValue(), 1.0f), new PointF(fArr[1].floatValue(), 1.0f));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS189S0100000_1(view, 56));
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(this.LIZIZ.x - (this.LJFF / 2)), Integer.valueOf(this.LIZIZ.y - (this.LJFF / 2))});
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(this.LIZJ.x - (this.LJFF / 2)), Integer.valueOf(this.LIZJ.y - (this.LJFF / 2))});
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new C0D1T(new Point(((Number) listListOf2.get(0)).intValue(), (((Number) listListOf.get(1)).intValue() + ((Number) listListOf2.get(1)).intValue()) / 2)), new Point(((Number) listListOf.get(0)).intValue(), ((Number) listListOf.get(1)).intValue()), new Point(((Number) listListOf2.get(0)).intValue(), ((Number) listListOf2.get(1)).intValue()));
        valueAnimatorOfObject2.addUpdateListener(new AUListenerS163S0300000_7(valueAnimatorOfObject2, this, view, 1));
        valueAnimatorOfObject2.setDuration(400L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfObject, valueAnimatorOfObject2);
        AnimatorUtilsKt.doOnEnd(animatorSet, new ALambdaS888S0100000_4(function0, (Function0<Unit>) 70));
        animatorSet.start();
    }
}
