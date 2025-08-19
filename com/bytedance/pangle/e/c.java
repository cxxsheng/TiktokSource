package com.bytedance.pangle.e;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.e.f;
import com.bytedance.pangle.log.ZeusLogger;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class c implements f.a {
    public static boolean a(String str, String str2) throws IOException {
        try {
            DexFile.loadDex(str, str2, 0);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.bytedance.pangle.e.f.a
    public final boolean a(String str, int i) {
        String strA = g.a(str, i);
        String strC = com.bytedance.pangle.d.c.c(str, i);
        String[] strArrSplit = strA.split(Constants.COLON_SEPARATOR);
        ZeusLogger.i("Zeus/install_pangle", "full DexOpt start:".concat(strA));
        long jCurrentTimeMillis = System.currentTimeMillis();
        int length = strArrSplit.length;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            if (i2 < length) {
                String str2 = strArrSplit[i2];
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strC);
                sb.append(File.separator);
                sb.append(b.a(str2));
                if (!a(str2, StringBuilderCache.release(sb))) {
                    break;
                }
                ZeusLogger.i("Zeus/install_pangle", "full DexOpt result:true");
                i2++;
                z2 = true;
            } else {
                z = z2;
                break;
            }
        }
        ZeusLogger.d("Zeus/load_pangle", "compile cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + " result:" + z);
        return z;
    }
}
