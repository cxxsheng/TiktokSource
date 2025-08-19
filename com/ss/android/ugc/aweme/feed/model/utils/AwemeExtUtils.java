package com.ss.android.ugc.aweme.feed.model.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.CompressedUrlList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class AwemeExtUtils {
    public static final AwemeExtUtils INSTANCE = new AwemeExtUtils();

    public static void LIZ(UrlModel urlModel) {
        CompressedUrlList compressedUrlList = urlModel.compressedUrlList;
        if (compressedUrlList != null) {
            Intrinsics.checkNotNull(compressedUrlList);
            if (compressedUrlList.enable) {
                CompressedUrlList compressedUrlList2 = urlModel.compressedUrlList;
                Intrinsics.checkNotNull(compressedUrlList2);
                List<String> listLIZIZ = LIZIZ(compressedUrlList2);
                if (!((ArrayList) listLIZIZ).isEmpty()) {
                    urlModel.setUrlList(listLIZIZ);
                }
            }
        }
    }

    public static List LIZIZ(CompressedUrlList compressedUrlList) {
        List<String> list = compressedUrlList.urlList;
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            String str2 = str;
            String str3 = compressedUrlList.uriCommon;
            if (str3 == null) {
                str3 = "";
            }
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(str2, "%s", str3, false, 4, (Object) null);
            String str4 = compressedUrlList.paramCommon;
            if (str4 != null && str4.length() != 0) {
                if (StringsKt__StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "?", false, 2, (Object) null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strReplace$default);
                    sb.append('&');
                    sb.append(compressedUrlList.paramCommon);
                    strReplace$default = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strReplace$default);
                    sb2.append('?');
                    sb2.append(compressedUrlList.paramCommon);
                    strReplace$default = StringBuilderCache.release(sb2);
                }
            }
            arrayList.add(strReplace$default);
        }
        return arrayList;
    }
}
