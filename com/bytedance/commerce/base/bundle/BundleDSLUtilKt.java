package com.bytedance.commerce.base.bundle;

import X.C163O;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS12S1001000_11;
import kotlin.jvm.internal.ALambdaS149S1100000_24;

/* loaded from: classes38.dex */
public final class BundleDSLUtilKt {
    public static final C163O LIZJ(PoiFeedParam poiFeedParam) {
        return new C163O(new ALambdaS149S1100000_24("poi_feed_param", poiFeedParam, 0));
    }

    public static final Bundle LIZ(C163O... c163oArr) {
        Bundle bundle = new Bundle();
        for (C163O c163o : c163oArr) {
            c163o.LIZ.invoke(bundle);
        }
        return bundle;
    }

    public static final C163O LIZIZ(int i, String str) {
        return new C163O(new ALambdaS12S1001000_11(str, i, 1));
    }

    public static final C163O LIZLLL(final String str, final String str2) {
        return new C163O(new Function1<Bundle, Unit>() { // from class: com.bytedance.commerce.base.bundle.BundleDSLUtilKt$bundleTo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                bundle.putString(str, str2);
                return Unit.INSTANCE;
            }
        });
    }
}
