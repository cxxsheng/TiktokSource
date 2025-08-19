package com.bytedance.android.shopping.anchorv4.dto.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Action implements Serializable {

    @SerializedName("check_params")
    public final String checkParams;

    @SerializedName("id")
    public final String id;

    @SerializedName(MetaBox.TYPE)
    public final String meta;

    @SerializedName("ref_id")
    public final String refId;

    @SerializedName("track_meta")
    public final String trackMeta;

    public final Action copy(String str, String str2, String str3, String str4, String str5) {
        return new Action(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Action)) {
            return false;
        }
        Action action = (Action) obj;
        return Intrinsics.areEqual(this.id, action.id) && Intrinsics.areEqual(this.meta, action.meta) && Intrinsics.areEqual(this.trackMeta, action.trackMeta) && Intrinsics.areEqual(this.refId, action.refId) && Intrinsics.areEqual(this.checkParams, action.checkParams);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.meta;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.trackMeta;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.refId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.checkParams;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Action(id=");
        sb.append(this.id);
        sb.append(", meta=");
        sb.append(this.meta);
        sb.append(", trackMeta=");
        sb.append(this.trackMeta);
        sb.append(", refId=");
        sb.append(this.refId);
        sb.append(", checkParams=");
        sb.append(this.checkParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCheckParams() {
        return this.checkParams;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMeta() {
        return this.meta;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final String getTrackMeta() {
        return this.trackMeta;
    }

    public Action() {
        this(null, null, null, null, null);
    }

    public Action(String str, String str2, String str3, String str4, String str5) {
        this.id = str;
        this.meta = str2;
        this.trackMeta = str3;
        this.refId = str4;
        this.checkParams = str5;
    }
}
