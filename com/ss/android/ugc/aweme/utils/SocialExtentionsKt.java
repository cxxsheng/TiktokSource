package com.ss.android.ugc.aweme.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SocialExtentionsKt {
    public static final String LIZIZ(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static final String LIZ(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("class:");
        sb2.append(th.getClass().getSimpleName());
        sb2.append(',');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("status_code:");
        sb3.append(ObjectExtKt.getStatusCode(-1, th));
        sb3.append(',');
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("msg:");
        sb4.append(th.getMessage());
        sb4.append(',');
        sb.append(StringBuilderCache.release(sb4));
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LIZJ(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "default");
        if (StringExtKt.isNotNullOrEmpty(str) && str != null) {
            return str;
        }
        return str2;
    }
}
