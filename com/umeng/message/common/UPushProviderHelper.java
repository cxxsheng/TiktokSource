package com.umeng.message.common;

import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes3.dex */
public class UPushProviderHelper {
    public static String a;

    public static String getAuthority(Context context) {
        if (a == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getPackageName());
            sb.append(".umeng.message");
            a = StringBuilderCache.release(sb);
        }
        return a;
    }

    public static Uri getSpUri(Context context) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(MiPushMessage.KEY_CONTENT);
        builder.authority(getAuthority(context));
        builder.path("sp");
        return builder.build();
    }
}
