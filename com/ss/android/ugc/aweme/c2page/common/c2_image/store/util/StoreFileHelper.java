package com.ss.android.ugc.aweme.c2page.common.c2_image.store.util;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StoreFileHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(72));

    public static File LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) LIZ.getValue());
        String str = File.separator;
        sb.append(str);
        sb.append("c2_pic_cache");
        sb.append(str);
        sb.append(scene);
        return new File(StringBuilderCache.release(sb));
    }
}
