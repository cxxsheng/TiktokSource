package com.bytedance.ies.ugc.aweme.poi.toolkit.btm.bcm;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BcmStandTrackModel implements Serializable {

    @SerializedName("bcm_param")
    public final List<BcmNode> bcmParam;

    @SerializedName("btm_general_param")
    public final Map<String, String> btmGeneralParam;

    public final BcmStandTrackModel copy(List<BcmNode> list, Map<String, String> btmGeneralParam) {
        Intrinsics.checkNotNullParameter(btmGeneralParam, "btmGeneralParam");
        return new BcmStandTrackModel(list, btmGeneralParam);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BcmStandTrackModel)) {
            return false;
        }
        BcmStandTrackModel bcmStandTrackModel = (BcmStandTrackModel) obj;
        return Intrinsics.areEqual(this.bcmParam, bcmStandTrackModel.bcmParam) && Intrinsics.areEqual(this.btmGeneralParam, bcmStandTrackModel.btmGeneralParam);
    }

    public int hashCode() {
        List<BcmNode> list = this.bcmParam;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.btmGeneralParam.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BcmStandTrackModel(bcmParam=");
        sb.append(this.bcmParam);
        sb.append(", btmGeneralParam=");
        sb.append(this.btmGeneralParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<BcmNode> getBcmParam() {
        return this.bcmParam;
    }

    public final Map<String, String> getBtmGeneralParam() {
        return this.btmGeneralParam;
    }

    public BcmStandTrackModel() {
        this(CollectionsKt__CollectionsKt.emptyList(), new LinkedHashMap());
    }

    public BcmStandTrackModel(List<BcmNode> list, Map<String, String> btmGeneralParam) {
        Intrinsics.checkNotNullParameter(btmGeneralParam, "btmGeneralParam");
        this.bcmParam = list;
        this.btmGeneralParam = btmGeneralParam;
    }
}
