package pl.droidsonroids.relinker;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes4.dex */
public class MissingLibraryException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public MissingLibraryException(String str, String[] strArr, String[] strArr2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Could not find '");
        sb.append(str);
        sb.append("'. Looked for: ");
        sb.append(Arrays.toString(strArr));
        sb.append(", but only found: ");
        sb.append(Arrays.toString(strArr2));
        sb.append(".");
        super(StringBuilderCache.release(sb));
    }
}
