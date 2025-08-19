package com.ss.android.ugc.aweme.applet.publish;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AppletEditInfo implements Serializable {

    @SerializedName("permission")
    public final AuthorPermission authorPermission;

    @SerializedName("extra_param")
    public final ExtraParam extra_param;

    @SerializedName("msg")
    public final String msg;

    public final AppletEditInfo copy(String msg, ExtraParam extraParam, AuthorPermission authorPermission) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new AppletEditInfo(msg, extraParam, authorPermission);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppletEditInfo)) {
            return false;
        }
        AppletEditInfo appletEditInfo = (AppletEditInfo) obj;
        return Intrinsics.areEqual(this.msg, appletEditInfo.msg) && Intrinsics.areEqual(this.extra_param, appletEditInfo.extra_param) && Intrinsics.areEqual(this.authorPermission, appletEditInfo.authorPermission);
    }

    public int hashCode() {
        int iHashCode = this.msg.hashCode() * 31;
        ExtraParam extraParam = this.extra_param;
        int iHashCode2 = (iHashCode + (extraParam == null ? 0 : extraParam.hashCode())) * 31;
        AuthorPermission authorPermission = this.authorPermission;
        return iHashCode2 + (authorPermission != null ? authorPermission.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppletEditInfo(msg=");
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

    public AppletEditInfo() {
        this("", null, null);
    }

    public AppletEditInfo(String msg, ExtraParam extraParam, AuthorPermission authorPermission) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.msg = msg;
        this.extra_param = extraParam;
        this.authorPermission = authorPermission;
    }
}
