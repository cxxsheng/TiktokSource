package com.bytedance.bdp.app.miniapp.pkg.base;

import X.C472050IWi;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TTAPkgFile {
    public final int LIZ;
    public final C472050IWi LIZIZ;
    public final String fileName;
    public final int size;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTAPkgFile{fileName='");
        sb.append(this.fileName);
        sb.append("', offset=");
        sb.append(this.LIZ);
        sb.append(", size=");
        sb.append(this.size);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public TTAPkgFile(String fileName, int i, int i2) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.fileName = fileName;
        this.LIZ = i;
        this.size = i2;
        this.LIZIZ = new C472050IWi(fileName);
    }
}
