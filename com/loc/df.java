package com.loc;

import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.charset.StandardCharsets;

/* loaded from: classes41.dex */
public final class df {
    public static boolean a(byte[] bArr) {
        String strRelease;
        byte[] bArr2;
        if (bArr == null) {
            return false;
        }
        try {
            em emVar = new em();
            emVar.b.put("Content-Type", "application/octet-stream");
            emVar.b.put("aps_c_src", Base64.encodeToString(em.a().getBytes(), 2));
            emVar.b.put("aps_c_key", Base64.encodeToString(em.b().getBytes(), 2));
            emVar.d = bArr;
            if (cw.a) {
                strRelease = "http://cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&";
            } else {
                String str = cw.b ? "https://" : "http://";
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&");
                strRelease = StringBuilderCache.release(sb);
            }
            emVar.a = strRelease;
            en enVarA = ea.b().a(emVar);
            if (enVarA == null || enVarA.a != 200 || (bArr2 = enVarA.c) == null) {
                return false;
            }
            return "true".equals(new String(bArr2, StandardCharsets.UTF_8));
        } catch (Exception e) {
            el.a(e);
            return false;
        }
    }
}
