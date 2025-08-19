package com.bytedance.forest.pollyfill;

import X.AbstractC1531060ppt;
import com.bytedance.forest.utils.OfflineUtil;
import com.vivo.push.BuildConfig;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public abstract class ForestNetAPI {

    public static abstract class HttpResponse {
        public static final List<Integer> LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{408, 503, Integer.valueOf(BuildConfig.VERSION_CODE)});
        public final int LIZ;
        public final String LIZIZ;
        public final Map<String, String> LIZJ;
        public AbstractC1531060ppt LIZLLL;
        public final long LJ;

        public static final class Companion {

            public static final class ForestNetException extends Exception {
                public final String message;

                @Override // java.lang.Throwable
                public String getMessage() {
                    return this.message;
                }

                public ForestNetException(String str) {
                    this.message = str;
                }
            }
        }

        public abstract InputStream LIZ();

        public final boolean LIZIZ() {
            List<String> list = OfflineUtil.LIZ;
            int i = this.LIZ;
            if (200 <= i) {
                if (300 < i && i != 304) {
                    return false;
                }
                Map<String, String> map = this.LIZJ;
                if (i == 206 || Intrinsics.areEqual(map.get("vary"), "*")) {
                    return false;
                }
                String str = map.get("cache-control");
                if (str != null) {
                    Iterator<String> it = OfflineUtil.LIZ.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                            return false;
                        }
                    }
                }
                if (OfflineUtil.LIZLLL(this) != null) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public HttpResponse(int i, String str, Map<String, String> map, AbstractC1531060ppt abstractC1531060ppt, long j) {
            this.LIZ = i;
            this.LIZIZ = str;
            this.LIZJ = map;
            this.LIZLLL = abstractC1531060ppt;
            this.LJ = j;
        }
    }
}
