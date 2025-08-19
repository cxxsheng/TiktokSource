package com.ss.android.ugc.aweme.applet.publish;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AppletEditInfoResponse extends BaseResponse implements Serializable {

    @SerializedName("permission")
    public final AuthorPermission authorPermission;

    @SerializedName("extra_param")
    public final ExtraParam extra_param;

    @SerializedName("msg")
    public final String msg;

    public final AppletEditInfoResponse copy(String msg, ExtraParam extraParam, AuthorPermission authorPermission) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new AppletEditInfoResponse(msg, extraParam, authorPermission);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppletEditInfoResponse)) {
            return false;
        }
        AppletEditInfoResponse appletEditInfoResponse = (AppletEditInfoResponse) obj;
        return Intrinsics.areEqual(this.msg, appletEditInfoResponse.msg) && Intrinsics.areEqual(this.extra_param, appletEditInfoResponse.extra_param) && Intrinsics.areEqual(this.authorPermission, appletEditInfoResponse.authorPermission);
    }

    public int hashCode() {
        int iHashCode = this.msg.hashCode() * 31;
        ExtraParam extraParam = this.extra_param;
        int iHashCode2 = (iHashCode + (extraParam == null ? 0 : extraParam.hashCode())) * 31;
        AuthorPermission authorPermission = this.authorPermission;
        return iHashCode2 + (authorPermission != null ? authorPermission.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppletEditInfoResponse(msg=");
        sb.append(this.msg);
        sb.append(", extra_param=");
        sb.append(this.extra_param);
        sb.append(", authorPermission=");
        sb.append(this.authorPermission);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AuthorPermission getAuthorPermission() {
        return this.authorPermission;
    }

    public final ExtraParam getExtra_param() {
        return this.extra_param;
    }

    public final String getMsg() {
        return this.msg;
    }

    public AppletEditInfoResponse() {
        this("", null, null);
    }

    public AppletEditInfoResponse(String msg, ExtraParam extraParam, AuthorPermission authorPermission) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.msg = msg;
        this.extra_param = extraParam;
        this.authorPermission = authorPermission;
    }
}
