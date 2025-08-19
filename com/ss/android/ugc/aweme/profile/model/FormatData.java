package com.ss.android.ugc.aweme.profile.model;

import X.C09E0;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* loaded from: classes33.dex */
public final class FormatData implements Serializable, Parcelable {
    public static final Parcelable.Creator<FormatData> CREATOR = new C445510HSg(FormatData.class);
    public static final Companion Companion = new Companion();

    @SerializedName("im_bot_id")
    public final long botId;

    @SerializedName("destination_type")
    public final int destType;

    @SerializedName("digital_id")
    public final long digitalId;

    @SerializedName("format_png")
    public final Map<String, String> formatAvatarIcons;

    @SerializedName("format_id")
    public final long formatId;

    @SerializedName("format_status")
    public int formatStatus;

    @SerializedName("is_show")
    public final boolean isShow;

    @SerializedName("owner_user_id")
    public final long ownerUid;

    @SerializedName("team_type")
    public final int teamType;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.formatId);
        parcel.writeLong(this.ownerUid);
        parcel.writeByte(this.isShow ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.digitalId);
        parcel.writeLong(this.botId);
        parcel.writeInt(this.formatStatus);
        parcel.writeMap(this.formatAvatarIcons);
        parcel.writeInt(this.teamType);
        parcel.writeInt(this.destType);
    }

    public FormatData() {
    }

    public final long getBotId() {
        return this.botId;
    }

    public final int getDestType() {
        return this.destType;
    }

    public final long getDigitalId() {
        return this.digitalId;
    }

    public final Map<String, String> getFormatAvatarIcons() {
        return this.formatAvatarIcons;
    }

    public final long getFormatId() {
        return this.formatId;
    }

    public final int getFormatStatus() {
        return this.formatStatus;
    }

    public final long getOwnerUid() {
        return this.ownerUid;
    }

    public final int getTeamType() {
        return this.teamType;
    }

    public final boolean isShow() {
        return this.isShow;
    }

    public final void setFormatStatus(int i) {
        this.formatStatus = i;
    }

    @JvmStatic
    public static final FormatData transformStrToFormatData(String str) {
        Companion.getClass();
        if (str != null) {
            try {
                return (FormatData) C09E0.LIZ().fromJson(str, FormatData.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.mo.for52", "tra2str2tford", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public FormatData(Parcel parcel) {
        boolean z;
        this.formatId = parcel.readLong();
        this.ownerUid = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isShow = z;
        this.digitalId = parcel.readLong();
        this.botId = parcel.readLong();
        this.formatStatus = parcel.readInt();
        this.formatAvatarIcons = parcel.readHashMap(FormatData.class.getClassLoader());
        this.teamType = parcel.readInt();
        this.destType = parcel.readInt();
    }
}
