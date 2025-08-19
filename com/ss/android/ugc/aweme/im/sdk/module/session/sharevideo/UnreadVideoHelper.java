package com.ss.android.ugc.aweme.im.sdk.module.session.sharevideo;

import X.C1740710vI2;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public final class UnreadVideoHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(707));
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(710));
        LIZIZ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(708));
        LIZJ = lazy2;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(709));
        new HashMap();
        HashSet hashSet = new HashSet();
        hashSet.add(0);
        hashSet.add(20);
        hashSet.add(1);
        hashSet.add(2);
        Drawable drawable = ContextCompat.getDrawable(C1740710vI2.LIZJ(), R.drawable.im_ic_video_play);
        int iIntValue = (((Number) lazy.getValue()).intValue() - ((Number) lazy2.getValue()).intValue()) / 2;
        if (drawable != null) {
            drawable.setBounds(iIntValue, iIntValue, ((Number) lazy2.getValue()).intValue() + iIntValue, ((Number) lazy2.getValue()).intValue() + iIntValue);
        }
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(706));
    }
}
