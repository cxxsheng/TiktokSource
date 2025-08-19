package com.ss.android.ugc.aweme.bullet.transcode;

import com.bytedance.keva.Keva;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;

/* loaded from: classes43.dex */
public final class TranscodeBlackList$Novel {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(74));

    public static Set LIZ() {
        Set<String> stringSet = ((Keva) LIZ.getValue()).getStringSet("server_transcode_black_list_novel", SetsKt__SetsKt.emptySet());
        if (stringSet == null) {
            return SetsKt__SetsKt.emptySet();
        }
        return stringSet;
    }
}
