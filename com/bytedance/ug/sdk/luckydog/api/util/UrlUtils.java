package com.bytedance.ug.sdk.luckydog.api.util;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;

/* loaded from: classes.dex */
public class UrlUtils {
    public static String replaceBoeHost(String str) {
        LuckyDogApiConfigManager.INSTANCE.getClass();
        if (!LuckyDogApiConfigManager.LJIIZILJ) {
            return str;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Uri uri = Uri.parse(str.trim());
            Uri.Builder builder = new Uri.Builder();
            builder.scheme("http");
            builder.encodedPath(uri.getPath());
            builder.encodedAuthority("boe.i.snssdk.com");
            builder.encodedQuery(uri.getEncodedQuery());
            return builder.build().toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.uti.url6", "replaceBoeHost", "java/lang/Throwable", ProfileManager.VERSION);
            return str;
        }
    }

    public static String LIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty("aid")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("(");
            sb.append("aid");
            sb.append("=[^&]*)");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aid");
            sb2.append("=");
            sb2.append(str2);
            return str.replaceAll(strRelease, StringBuilderCache.release(sb2));
        }
        return str;
    }
}
