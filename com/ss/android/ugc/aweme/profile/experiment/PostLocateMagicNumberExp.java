package com.ss.android.ugc.aweme.profile.experiment;

import com.bytedance.android.ug.Log;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

@ABKey("post_locate_smart_magic_number_exp")
/* loaded from: classes44.dex */
public final class PostLocateMagicNumberExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(497));

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.d("PostLocateMagicNumberExp", msg);
    }
}
