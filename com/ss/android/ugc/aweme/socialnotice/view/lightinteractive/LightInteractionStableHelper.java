package com.ss.android.ugc.aweme.socialnotice.view.lightinteractive;

import X.C1065250dia;
import X.C1095804Af;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.TextView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionStableHelper;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LightInteractionStableHelper {
    public static Bitmap LIZ;
    public static final Set<String> LIZIZ = new LinkedHashSet();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(636));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(635));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(634));

    public static int LIZ() {
        return ((Number) LIZLLL.getValue()).intValue();
    }

    @JvmStatic
    public static final void LIZJ(DuxTextView duxTextView, double d) {
        if (duxTextView == null) {
            return;
        }
        duxTextView.setPadding(UnitUtils.dp2px(6.0d), 0, UnitUtils.dp2px(d), 0);
        C1065250dia.LIZLLL(((Number) LJ.getValue()).intValue(), duxTextView);
    }

    @JvmStatic
    public static final void LIZIZ(final DuxTextView actionView, String iconUrl) {
        Intrinsics.checkNotNullParameter(actionView, "actionView");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Bitmap bitmap = LIZ;
        if (bitmap != null && !bitmap.isRecycled()) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(LIZ);
            bitmapDrawable.setBounds(0, 0, LIZ(), LIZ());
            actionView.setCompoundDrawables(bitmapDrawable, null, null, null);
        } else {
            C1095804Af c1095804Af = new C1095804Af(LIZ() / 2, null);
            c1095804Af.setBounds(0, 0, LIZ(), LIZ());
            actionView.setCompoundDrawables(c1095804Af, null, null, null);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(iconUrl);
            lightenImageRequestBuilderLoad.resize(LIZ(), LIZ());
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0e3e
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap2) {
                    if (bitmap2 == null) {
                        new Throwable();
                    }
                    LightInteractionStableHelper.LIZ = bitmap2;
                    TextView textView = actionView;
                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(bitmap2);
                    bitmapDrawable2.setBounds(0, 0, LightInteractionStableHelper.LIZ(), LightInteractionStableHelper.LIZ());
                    textView.setCompoundDrawables(bitmapDrawable2, null, null, null);
                }
            });
        }
    }
}
