package com.bytedance.im.core.internal.db.splitdb.dao;

import com.bytedance.im.core.internal.db.splitdb.SplitDaoProvider;
import com.bytedance.im.core.mi.IMSdkContext;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class SplitDbBaseDao extends SplitDaoProvider {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDbBaseDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final String getBinderContent(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("?");
            if (i2 < i - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final Map<Integer, List<String>> w3(List<String> list) {
        if (list != null && !list.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : CollectionsKt___CollectionsKt.filterNotNull(list)) {
                int iZ3 = getIMMessageDBProxy().z3(str);
                List arrayList = (List) linkedHashMap.get(Integer.valueOf(iZ3));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(str);
                linkedHashMap.put(Integer.valueOf(iZ3), arrayList);
            }
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static List x3(int i, List paramList) {
        Intrinsics.checkNotNullParameter(paramList, "paramList");
        if (paramList.size() <= i) {
            return CollectionsKt__CollectionsJVMKt.listOf(paramList);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = paramList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next());
            if (arrayList2.size() >= i) {
                arrayList.add(arrayList2);
                arrayList2 = new ArrayList();
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(arrayList2);
        }
        return arrayList;
    }
}
