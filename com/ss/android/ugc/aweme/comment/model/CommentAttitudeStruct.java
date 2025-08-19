package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes51.dex */
public final class CommentAttitudeStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommentAttitudeStruct> CREATOR = new C445510HSg(CommentAttitudeStruct.class);
    public static final Companion Companion = new Companion();

    @SerializedName("attitude_audit_map")
    public Map<String, Integer> attitudeAuditMap;

    @SerializedName("attitude_count_map")
    public Map<String, Long> attitudeCmtMap;

    @SerializedName("attitude_type")
    public String cmtShowAttitudeType;

    @SerializedName("has_attitude")
    public Boolean hasAuthorAttitude;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        if (this.hasAuthorAttitude == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.hasAuthorAttitude.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeString(this.cmtShowAttitudeType);
        parcel.writeMap(this.attitudeCmtMap);
        parcel.writeMap(this.attitudeAuditMap);
    }

    public final Map<String, Integer> getAttitudeAuditMap() {
        return this.attitudeAuditMap;
    }

    public final Map<String, Long> getAttitudeCmtMap() {
        return this.attitudeCmtMap;
    }

    public final String getCmtShowAttitudeType() {
        return this.cmtShowAttitudeType;
    }

    public final Boolean getHasAuthorAttitude() {
        return this.hasAuthorAttitude;
    }

    public final CommentAttitudeStruct clone() {
        Map<String, Long> mutableMap;
        CommentAttitudeStruct commentAttitudeStruct = new CommentAttitudeStruct();
        commentAttitudeStruct.hasAuthorAttitude = this.hasAuthorAttitude;
        commentAttitudeStruct.cmtShowAttitudeType = this.cmtShowAttitudeType;
        Map<String, Long> map = this.attitudeCmtMap;
        Map<String, Integer> mutableMap2 = null;
        if (map != null) {
            mutableMap = MapsKt__MapsKt.toMutableMap(map);
        } else {
            mutableMap = null;
        }
        commentAttitudeStruct.attitudeCmtMap = mutableMap;
        Map<String, Integer> map2 = this.attitudeAuditMap;
        if (map2 != null) {
            mutableMap2 = MapsKt__MapsKt.toMutableMap(map2);
        }
        commentAttitudeStruct.attitudeAuditMap = mutableMap2;
        return commentAttitudeStruct;
    }

    public CommentAttitudeStruct() {
        this.hasAuthorAttitude = Boolean.FALSE;
        this.cmtShowAttitudeType = "0";
        this.attitudeCmtMap = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(ProfileManager.VERSION, 0L), TuplesKt.to("2", 0L), TuplesKt.to("3", 0L));
        this.attitudeAuditMap = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(ProfileManager.VERSION, 0), TuplesKt.to("2", 0), TuplesKt.to("3", 0));
    }

    public final void setAttitudeAuditMap(Map<String, Integer> map) {
        this.attitudeAuditMap = map;
    }

    public final void setAttitudeCmtMap(Map<String, Long> map) {
        this.attitudeCmtMap = map;
    }

    public final void setCmtShowAttitudeType(String str) {
        this.cmtShowAttitudeType = str;
    }

    public final void setHasAuthorAttitude(Boolean bool) {
        this.hasAuthorAttitude = bool;
    }

    public CommentAttitudeStruct(Parcel parcel) {
        Boolean boolValueOf;
        this.hasAuthorAttitude = Boolean.FALSE;
        this.cmtShowAttitudeType = "0";
        this.attitudeCmtMap = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(ProfileManager.VERSION, 0L), TuplesKt.to("2", 0L), TuplesKt.to("3", 0L));
        this.attitudeAuditMap = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(ProfileManager.VERSION, 0), TuplesKt.to("2", 0), TuplesKt.to("3", 0));
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.hasAuthorAttitude = boolValueOf;
        this.cmtShowAttitudeType = parcel.readString();
        this.attitudeCmtMap = parcel.readHashMap(CommentAttitudeStruct.class.getClassLoader());
        this.attitudeAuditMap = parcel.readHashMap(CommentAttitudeStruct.class.getClassLoader());
    }
}
