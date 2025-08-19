package com.ss.android.ugc.aweme.closefriends.browse;

import X.C8284035j;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("enable_new_moment_browse_record")
/* loaded from: classes24.dex */
public final class EnableMomentBrowseRecord {
    public static final EnableMomentBrowseRecord LIZ = new EnableMomentBrowseRecord();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(180));

    public static boolean LIZ() {
        if (((Boolean) LIZIZ.getValue()).booleanValue() && C8284035j.LIZ()) {
            return true;
        }
        return false;
    }
}
