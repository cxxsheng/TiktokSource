package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class c {
    public static String a(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getPackageName());
        sb.append(".permission.MIPUSH_RECEIVE");
        return StringBuilderCache.release(sb);
    }
}
