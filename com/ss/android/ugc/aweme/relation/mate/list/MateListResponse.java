package com.ss.android.ugc.aweme.relation.mate.list;

import X.C382030Ere;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes54.dex */
public final class MateListResponse extends BaseResponse {

    @SerializedName("user_list")
    public final List<C382030Ere> a;

    public final List<C382030Ere> getUserList() {
        return this.a;
    }

    public final List<String> LJJLIIIJLJLI() {
        List<C382030Ere> list = this.a;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String strLIZ = ((C382030Ere) it.next()).LIZ();
                if (strLIZ != null) {
                    arrayList.add(strLIZ);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
