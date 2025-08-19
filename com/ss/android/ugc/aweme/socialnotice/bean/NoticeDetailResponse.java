package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* loaded from: classes45.dex */
public final class NoticeDetailResponse extends BaseResponse {

    @SerializedName("notice_list_v2")
    public List<? extends BaseNotice> a;

    public final List<BaseNotice> LJJLIIIJLJLI() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        ArrayList arrayList;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("multi:");
        List<? extends BaseNotice> list = this.a;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((BaseNotice) it.next()).nid);
            }
        } else {
            arrayList = null;
        }
        sb.append(arrayList);
        return sb.toString();
    }
}
