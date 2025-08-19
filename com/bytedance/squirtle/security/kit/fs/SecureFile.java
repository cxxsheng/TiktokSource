package com.bytedance.squirtle.security.kit.fs;

import X.C1241040iI7;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.net.URI;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class SecureFile extends File {
    public static final C1241040iI7 Companion = new C1241040iI7();

    public SecureFile(URI uri) {
        super(uri);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureFile(String str) {
        super(C1241040iI7.LIZ(str));
        Companion.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureFile(String str, String str2) {
        super(C1241040iI7.LIZ(str), C1241040iI7.LIZ(str2));
        Companion.getClass();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SecureFile(File file, String str) {
        Companion.getClass();
        if (file != null) {
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("..");
                sb.append(File.separator);
                if (StringsKt__StringsKt.contains$default((CharSequence) absolutePath, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null)) {
                    throw new FileIllegalArgumentException("file risk");
                }
            }
        } else {
            file = new File("");
        }
        super(file, C1241040iI7.LIZ(str));
    }
}
