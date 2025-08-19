package com.ss.android.ugc.aweme.applet.publish;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VideoInfo implements Serializable {

    @SerializedName("item_id")
    public long item_id;

    @SerializedName("vid")
    public String vid;

    @SerializedName("vname")
    public String vname;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.item_id), this.vid, this.vname};
    }

    public final VideoInfo copy(long j, String vid, String vname) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(vname, "vname");
        return new VideoInfo(j, vid, vname);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoInfo) {
            return CheckNpe.checkEqual(((VideoInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoInfo:%s,%s,%s", LIZ());
    }

    public final long getItem_id() {
        return this.item_id;
    }

    public final String getVid() {
        return this.vid;
    }

    public final String getVname() {
        return this.vname;
    }

    public VideoInfo() {
        this(0L, "", "");
    }

    public final void setItem_id(long j) {
        this.item_id = j;
    }

    public final void setVid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vid = str;
    }

    public final void setVname(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vname = str;
    }

    public VideoInfo(long j, String vid, String vname) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(vname, "vname");
        this.item_id = j;
        this.vid = vid;
        this.vname = vname;
    }
}
