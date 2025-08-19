package com.bytedance.android.marketing.sdk.impl.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MarketingResourceResponse {

    @SerializedName("data")
    public final Data data;

    public final MarketingResourceResponse copy(Data data) {
        return new MarketingResourceResponse(data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MarketingResourceResponse) && Intrinsics.areEqual(this.data, ((MarketingResourceResponse) obj).data);
    }

    public int hashCode() {
        Data data = this.data;
        if (data == null) {
            return 0;
        }
        return data.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarketingResourceResponse(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Data {

        @SerializedName("biz_params_map")
        public final Map<String, String> bizParamsMap;

        public final Data copy(Map<String, String> map) {
            return new Data(map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Data) && Intrinsics.areEqual(this.bizParamsMap, ((Data) obj).bizParamsMap);
        }

        public int hashCode() {
            Map<String, String> map = this.bizParamsMap;
            if (map == null) {
                return 0;
            }
            return map.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Data(bizParamsMap=");
            sb.append(this.bizParamsMap);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Map<String, String> getBizParamsMap() {
            return this.bizParamsMap;
        }

        public Data(Map<String, String> map) {
            this.bizParamsMap = map;
        }
    }

    public final Data getData() {
        return this.data;
    }

    public MarketingResourceResponse(Data data) {
        this.data = data;
    }
}
