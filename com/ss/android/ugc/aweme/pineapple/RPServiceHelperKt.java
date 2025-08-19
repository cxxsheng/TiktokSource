package com.ss.android.ugc.aweme.pineapple;

import X.C1074300dxB;
import Y.ARunnableS360S0100000_24;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class RPServiceHelperKt {
    public static final C1074300dxB LIZ(Disposable disposable, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        if (lifecycleOwner == null) {
            return null;
        }
        C1074300dxB c1074300dxB = new C1074300dxB(lifecycleOwner, new ALambdaS879S0100000_48(disposable, 392));
        ThreadUtils.runOnUiThread(new ARunnableS360S0100000_24(c1074300dxB, 11));
        return c1074300dxB;
    }

    public static final void LIZIZ(String name, String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        if (name.length() > 0 && str != null && str.length() > 0) {
            map.put(name, str);
        }
    }
}
