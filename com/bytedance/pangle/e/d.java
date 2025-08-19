package com.bytedance.pangle.e;

import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.e.f;
import com.bytedance.pangle.log.ZeusLogger;
import java.io.File;

/* loaded from: classes3.dex */
public final class d implements f.a {
    public static boolean a(String str, String str2) {
        try {
            return a.a(b.a(str, str2, b.c));
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.pangle.e.f.a
    public final boolean a(String str, int i) {
        String str2;
        String strB = com.bytedance.pangle.d.c.b(str, i);
        ZeusLogger.d("Zeus/install_pangle", "full DexOpt:".concat(String.valueOf(strB)));
        String strC = com.bytedance.pangle.d.c.c(str, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strC);
        String str3 = File.separator;
        sb.append(str3);
        sb.append("compFully");
        sb.append(b.b(strB));
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strC);
        sb2.append(str3);
        sb2.append(b.a(strB));
        String strRelease2 = StringBuilderCache.release(sb2);
        if (!a(strB, strRelease)) {
            return false;
        }
        File file = new File(strRelease);
        if (file.exists()) {
            file.renameTo(new File(strRelease2));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            str2 = ".odex";
        } else {
            str2 = ".dex";
        }
        File file2 = new File(strRelease.replace(str2, ".vdex"));
        if (file2.exists()) {
            file2.renameTo(new File(strRelease2.replace(str2, ".vdex")));
        }
        boolean zA = b.a(strRelease2);
        ZeusLogger.i("Zeus/install_pangle", "full DexOpt result:".concat(String.valueOf(zA)));
        return zA;
    }
}
