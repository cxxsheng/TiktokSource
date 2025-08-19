package com.ss.android.ugc.aweme.helper;

import X.C1009703qO;
import X.C560250LrQ;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.absettings.SearchDrawableCacheExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

/* loaded from: classes15.dex */
public final class DrawableCacheHelper {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(372));

    public final void LIZ(int i, int i2, ImageView imageView) {
        Drawable drawableLIZ;
        if (imageView == null) {
            return;
        }
        if (((Boolean) SearchDrawableCacheExperiment.LIZ.getValue()).booleanValue()) {
            Drawable drawable = (Drawable) ((SparseArray) this.LIZ.getValue()).get(i);
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                return;
            }
            Drawable drawable2 = ContextCompat.getDrawable(imageView.getContext(), i);
            if (drawable2 != null) {
                drawableLIZ = C560250LrQ.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), i2), drawable2);
            } else {
                drawableLIZ = null;
            }
            ((SparseArray) this.LIZ.getValue()).put(i, drawableLIZ);
            imageView.setImageDrawable(drawableLIZ);
            return;
        }
        C1009703qO.LIZ(i, i2, imageView);
    }
}
