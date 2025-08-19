package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.model.ECV2PopupInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ECFlashPermissionInfoResponse extends ECApiData implements Serializable {

    @SerializedName("popup_info")
    public final ECV2PopupInfo popupInfo;

    @SerializedName("log_id")
    public final String requestId;

    @SerializedName("status")
    public final Integer status;

    public final ECFlashPermissionInfoResponse copy(Integer num, ECV2PopupInfo eCV2PopupInfo, String str) {
        return new ECFlashPermissionInfoResponse(num, eCV2PopupInfo, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECFlashPermissionInfoResponse)) {
            return false;
        }
        ECFlashPermissionInfoResponse eCFlashPermissionInfoResponse = (ECFlashPermissionInfoResponse) obj;
        return Intrinsics.areEqual(this.status, eCFlashPermissionInfoResponse.status) && Intrinsics.areEqual(this.popupInfo, eCFlashPermissionInfoResponse.popupInfo) && Intrinsics.areEqual(this.requestId, eCFlashPermissionInfoResponse.requestId);
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        ECV2PopupInfo eCV2PopupInfo = this.popupInfo;
        int iHashCode2 = (iHashCode + (eCV2PopupInfo == null ? 0 : eCV2PopupInfo.hashCode())) * 31;
        String str = this.requestId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECFlashPermissionInfoResponse(status=");
        sb.append(this.status);
        sb.append(", popupInfo=");
        sb.append(this.popupInfo);
        sb.append(", requestId=");
        sb.append(this.requestId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECV2PopupInfo getPopupInfo() {
        return this.popupInfo;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public ECFlashPermissionInfoResponse() {
        this(null, null, null);
    }

    public ECFlashPermissionInfoResponse(Integer num, ECV2PopupInfo eCV2PopupInfo, String str) {
        this.status = num;
        this.popupInfo = eCV2PopupInfo;
        this.requestId = str;
    }
}
