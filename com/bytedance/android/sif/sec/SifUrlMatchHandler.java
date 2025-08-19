package com.bytedance.android.sif.sec;

import X.C1544620qBl;
import android.net.Uri;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class SifUrlMatchHandler {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(92));

    public enum MatchType {
        AUTO_JUMP_TARGET("auto_jump"),
        CLICK_JUMP("click_jump"),
        JS_API("js_api"),
        SSL_ERROR("ssl_error"),
        AUTO_JUMP_HOST("auto_jump_host"),
        CLICK_AUTO_JUMP_TARGET("click_auto_jump_target");

        public final String key;

        public final String getKey() {
            return this.key;
        }

        MatchType(String str) {
            this.key = str;
        }
    }

    public static boolean LIZIZ(String url, MatchType type) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
        return LIZ(uri, type, url);
    }

    public static boolean LIZ(Uri uri, MatchType type, String url) {
        C1544620qBl c1544620qBl;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() == 0) {
            url = uri.toString();
            Intrinsics.checkNotNullExpressionValue(url, "uri.toString()");
        }
        Map map = (Map) LIZ.getValue();
        if (map != null && (c1544620qBl = (C1544620qBl) map.get(type.getKey())) != null) {
            List<String> listLIZLLL = c1544620qBl.LIZLLL();
            if (listLIZLLL != null) {
                Iterator<String> it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsJVMKt.startsWith$default(url, it.next(), false, 2, null)) {
                        return true;
                    }
                }
            }
            List<String> listLIZJ = c1544620qBl.LIZJ();
            if (listLIZJ != null && CollectionsKt___CollectionsKt.contains(listLIZJ, uri.getScheme())) {
                return true;
            }
            List<String> listLIZ = c1544620qBl.LIZ();
            if (listLIZ != null) {
                for (String str : listLIZ) {
                    String host = uri.getHost();
                    if (host != null && StringsKt__StringsJVMKt.endsWith$default(host, str, false, 2, null)) {
                        return true;
                    }
                }
            }
            List<String> listLIZIZ = c1544620qBl.LIZIZ();
            if (listLIZIZ != null && CollectionsKt___CollectionsKt.contains(listLIZIZ, uri.getPath())) {
                return true;
            }
        }
        return false;
    }
}
