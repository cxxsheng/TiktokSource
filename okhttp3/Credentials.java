package okhttp3;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.charset.Charset;
import okhttp3.internal.Util;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class Credentials {
    public static String basic(String str, String str2) {
        return basic(str, str2, Util.ISO_8859_1);
    }

    public static String basic(String str, String str2, Charset charset) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str2);
        String strBase64 = ByteString.encodeString(StringBuilderCache.release(sb), charset).base64();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Basic ");
        sb2.append(strBase64);
        return StringBuilderCache.release(sb2);
    }
}
