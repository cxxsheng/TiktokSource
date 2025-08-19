package com.ss.android.ugc.aweme.music.network.bean;

import X.C2259071DNm;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class MusicCollection extends BaseResponse {

    @SerializedName("cursor")
    public long a;

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("mc_list")
    public List<C2259071DNm> c;

    public final long getCursor() {
        return this.a;
    }

    public final boolean isHasMore() {
        return this.b;
    }

    public final List<C2259071DNm> getItems() {
        List<C2259071DNm> list = this.c;
        if (list != null && !list.isEmpty()) {
            List<C2259071DNm> src = this.c;
            Intrinsics.checkNotNullParameter(src, "src");
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : src) {
                if (hashSet.add(((C2259071DNm) obj).LIZLLL())) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return this.c;
    }
}
