package com.ss.ugc.android.davinciresource;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes14.dex */
public final class BuildInModelFinderKt {
    public static final String joinFileSeperator(String str) {
        String str2 = File.separator;
        Intrinsics.checkExpressionValueIsNotNull(str2, "File.separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(str, str2, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
