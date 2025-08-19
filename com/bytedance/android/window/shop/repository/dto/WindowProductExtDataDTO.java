package com.bytedance.android.window.shop.repository.dto;

import X.C279760Ar5;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class WindowProductExtDataDTO extends CommerceBaseResponse {

    @SerializedName("refresh_info")
    public final Map<String, C279760Ar5> allRefreshInfo;

    public final WindowProductExtDataDTO copy(Map<String, C279760Ar5> map) {
        return new WindowProductExtDataDTO(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WindowProductExtDataDTO) && Intrinsics.areEqual(this.allRefreshInfo, ((WindowProductExtDataDTO) obj).allRefreshInfo);
    }

    public int hashCode() {
        Map<String, C279760Ar5> map = this.allRefreshInfo;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowProductExtDataDTO(allRefreshInfo=");
        sb.append(this.allRefreshInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C279760Ar5> getAllRefreshInfo() {
        return this.allRefreshInfo;
    }

    public WindowProductExtDataDTO(Map<String, C279760Ar5> map) {
        this.allRefreshInfo = map;
    }
}
