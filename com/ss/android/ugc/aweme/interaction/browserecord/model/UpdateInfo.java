package com.ss.android.ugc.aweme.interaction.browserecord.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UpdateInfo implements Serializable {

    @SerializedName("id")
    public final String aid;

    @SerializedName("diagnose_type")
    public final int diagnoseType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("source")
    public final int source;

    public final UpdateInfo copy(String str, int i, String str2) {
        return new UpdateInfo(str, i, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateInfo)) {
            return false;
        }
        UpdateInfo updateInfo = (UpdateInfo) obj;
        return Intrinsics.areEqual(this.aid, updateInfo.aid) && this.diagnoseType == updateInfo.diagnoseType && Intrinsics.areEqual(this.extra, updateInfo.extra);
    }

    public int hashCode() {
        String str = this.aid;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.diagnoseType) * 31;
        String str2 = this.extra;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateInfo(aid=");
        sb.append(this.aid);
        sb.append(", diagnoseType=");
        sb.append(this.diagnoseType);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAid() {
        return this.aid;
    }

    public final int getDiagnoseType() {
        return this.diagnoseType;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getSource() {
        return this.source;
    }

    public UpdateInfo() {
        this(null, 0, null);
    }

    public UpdateInfo(String str, int i, String str2) {
        this.aid = str;
        this.diagnoseType = i;
        this.extra = str2;
        this.source = 1;
    }
}
