package kotlin.io;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ExceptionsKt {
    public static final String constructMessage(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" -> ");
            sb2.append(file2);
            sb.append(StringBuilderCache.release(sb2));
        }
        if (str != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(": ");
            sb3.append(str);
            sb.append(StringBuilderCache.release(sb3));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
