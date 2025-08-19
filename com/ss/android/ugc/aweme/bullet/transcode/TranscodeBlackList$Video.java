package com.ss.android.ugc.aweme.bullet.transcode;

import com.bytedance.keva.Keva;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;

/* loaded from: classes43.dex */
public final class TranscodeBlackList$Video {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(75));

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static Set LIZIZ() {
        Set<String> stringSet = LIZ().getStringSet("local_transcode_black_list_video", SetsKt__SetsKt.emptySet());
        if (stringSet == null) {
            return SetsKt__SetsKt.emptySet();
        }
        return stringSet;
    }

    public static Set LIZJ() {
        Set<String> stringSet = LIZ().getStringSet("server_transcode_black_list_video", SetsKt__SetsKt.emptySet());
        if (stringSet == null) {
            return SetsKt__SetsKt.emptySet();
        }
        return stringSet;
    }
}
