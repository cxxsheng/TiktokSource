package com.ss.android.ugc.aweme.sticker.flash_mob;

import X.C1882970yzU;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* loaded from: classes.dex */
public final class FlashMobEffectBindResponse extends BaseResponse {

    @SerializedName("source_data")
    public C1882970yzU a;

    @SerializedName("dst_data_list")
    public List<C1882970yzU> b;

    public final List<C1882970yzU> LJJLIIIJLJLI() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        ArrayList arrayList;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("sourceData: ");
        sb.append(this.a);
        sb.append(" dstDataList:");
        List<C1882970yzU> list = this.b;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(obj);
                sb2.append(' ');
                arrayList.add(StringBuilderCache.release(sb2));
            }
        } else {
            arrayList = null;
        }
        sb.append(arrayList);
        return sb.toString();
    }
}
