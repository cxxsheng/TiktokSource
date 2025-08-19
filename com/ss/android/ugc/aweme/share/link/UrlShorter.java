package com.ss.android.ugc.aweme.share.link;

import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes45.dex */
public final class UrlShorter {
    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ(String str, String channel, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            if (str != null) {
                return str;
            }
            return "";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Object obj = null;
        BuildersKt__BuildersKt.runBlocking$default(null, new UrlShorter$fetchShortenUrl$1(str, channel, z, objectRef, null), 1, null);
        Object obj2 = objectRef.element;
        if (StringUtilsKt.isNonNullOrEmpty((String) obj2)) {
            obj = obj2;
        }
        String str2 = (String) obj;
        if (str2 == null) {
            return str;
        }
        return str2;
    }
}
