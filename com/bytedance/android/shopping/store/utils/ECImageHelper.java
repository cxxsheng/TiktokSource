package com.bytedance.android.shopping.store.utils;

import X.C0DU9;
import X.C0NV7;
import X.C1886380z4z;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECImageHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(441));

    public static void LIZ(SimpleDraweeView draweeView, ECUrlModel eCUrlModel) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        ImageHelper.LIZIZ(draweeView, eCUrlModel, (C1886380z4z) LIZ.getValue(), null, null, null, null);
    }

    public static void LIZIZ(ECDraweeView draweeView, ECUrlModel eCUrlModel) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        if (eCUrlModel != null && eCUrlModel.getHeight() > 0 && eCUrlModel.getWidth() > 0) {
            C0DU9.LJIIIIZZ(draweeView, C0NV7.LIZ(Integer.valueOf(eCUrlModel.getWidth())));
            C0DU9.LIZLLL(draweeView, C0NV7.LIZ(Integer.valueOf(eCUrlModel.getHeight())));
        }
        ImageHelper.LIZIZ(draweeView, eCUrlModel, (C1886380z4z) LIZ.getValue(), null, null, null, null);
    }
}
