package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareMergeItem implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("awe_type")
    public int aweType;

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("msg_id")
    public long msgId;

    @SerializedName("msg_type")
    public int msgType;

    @SerializedName("ref_msg_invisible")
    public int refMsgInvisible;

    @SerializedName("sec_uid")
    public String sec_uid;

    @SerializedName("show_flag")
    public boolean showFlag;

    @SerializedName("uid")
    public long uid;

    public static final class Companion {
    }

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.msgId), Integer.valueOf(this.msgType), Integer.valueOf(this.aweType), Boolean.valueOf(this.showFlag), Long.valueOf(this.uid), this.sec_uid, Long.valueOf(this.createTime), Integer.valueOf(this.refMsgInvisible)};
    }

    public final ShareMergeItem copy(long j, int i, int i2, boolean z, long j2, String sec_uid, long j3, int i3) {
        Intrinsics.checkNotNullParameter(sec_uid, "sec_uid");
        return new ShareMergeItem(j, i, i2, z, j2, sec_uid, j3, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShareMergeItem) {
            return CheckNpe.checkEqual(((ShareMergeItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShareMergeItem:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getAweType() {
        return this.aweType;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final int getMsgType() {
        return this.msgType;
    }

    public final int getRefMsgInvisible() {
        return this.refMsgInvisible;
    }

    public final String getSec_uid() {
        return this.sec_uid;
    }

    public final boolean getShowFlag() {
        return this.showFlag;
    }

    public final long getUid() {
        return this.uid;
    }

    public ShareMergeItem() {
        this(0L, 0, 0, false, 0L, "", 0L, 0);
    }

    public final void setAweType(int i) {
        this.aweType = i;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setMsgId(long j) {
        this.msgId = j;
    }

    public final void setMsgType(int i) {
        this.msgType = i;
    }

    public final void setRefMsgInvisible(int i) {
        this.refMsgInvisible = i;
    }

    public final void setShowFlag(boolean z) {
        this.showFlag = z;
    }

    public final void setUid(long j) {
        this.uid = j;
    }

    public final void setSec_uid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sec_uid = str;
    }

    public ShareMergeItem(long j, int i, int i2, boolean z, long j2, String sec_uid, long j3, int i3) {
        Intrinsics.checkNotNullParameter(sec_uid, "sec_uid");
        this.msgId = j;
        this.msgType = i;
        this.aweType = i2;
        this.showFlag = z;
        this.uid = j2;
        this.sec_uid = sec_uid;
        this.createTime = j3;
        this.refMsgInvisible = i3;
    }
}
