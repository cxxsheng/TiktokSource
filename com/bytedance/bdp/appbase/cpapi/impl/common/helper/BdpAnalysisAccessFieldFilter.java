package com.bytedance.bdp.appbase.cpapi.impl.common.helper;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class BdpAnalysisAccessFieldFilter {
    public static final BdpAnalysisAccessFieldFilter INSTANCE = new BdpAnalysisAccessFieldFilter();

    public final SandboxJsonObject filterAnalysisAccessField(MetaInfo metaInfo, SandboxJsonObject oriData) {
        Intrinsics.checkNotNullParameter(oriData, "oriData");
        if (metaInfo == null) {
            return oriData;
        }
        String[] strArr = metaInfo.isAnalysisAccessCode;
        if (strArr.length <= 0) {
            return oriData;
        }
        if (!StringsKt__StringsKt.isBlank(oriData.getString("query"))) {
            String strSubstring = "";
            String string = oriData.getString("query", "");
            ArrayList arrayList = new ArrayList();
            if (string != null) {
                Iterator<String> it = new Regex("&").split(string, 0).iterator();
                while (it.hasNext()) {
                    List<String> listSplit = new Regex("=").split(it.next(), 0);
                    if (listSplit.size() == 2) {
                        arrayList.add(TuplesKt.to(listSplit.get(0), listSplit.get(1)));
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                if (!ArraysKt___ArraysKt.contains(strArr, pair.getFirst())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((String) pair.getFirst());
                    sb2.append('=');
                    sb2.append((String) pair.getSecond());
                    sb2.append('&');
                    sb.append(StringBuilderCache.release(sb2));
                }
            }
            if (sb.length() > 0) {
                strSubstring = sb.substring(0, sb.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "{\n            strBuilder…der.length - 1)\n        }");
            }
            oriData.put("query", strSubstring);
        }
        Iterator<String> itKeys = oriData.keys();
        ArrayList arrayList2 = new ArrayList();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (ArraysKt___ArraysKt.contains(strArr, next)) {
                arrayList2.add(next);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            oriData.remove((String) it3.next());
        }
        return oriData;
    }
}
