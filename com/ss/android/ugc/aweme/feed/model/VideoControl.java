package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.ugc.aweme.AllowRecordTimeScope;
import com.ss.ugc.aweme.PrivacyInfoStruct;
import com.ss.ugc.aweme.TimerInfoStruct;
import java.io.Serializable;

/* loaded from: classes49.dex */
public class VideoControl implements Serializable, Parcelable {

    @SerializedName("allow_douplus")
    public Boolean allowDouplus;

    @SerializedName("allow_download")
    public Boolean allowDownload;

    @SerializedName("allow_project_screen")
    public Boolean allowProjectScreen;

    @SerializedName("allow_record")
    public boolean allowRecord;

    @SerializedName("allow_record_time_scope")
    public AllowRecordTimeScope allowRecordTimeScope;

    @SerializedName("allow_share")
    public Boolean allowShare;

    @SerializedName("allow_stitch")
    public Boolean allowStitch;

    @SerializedName("allow_transcribe")
    public int allowTranscribe;

    @SerializedName("disable_project_screen_reason")
    public String disableProjectScreenReason;

    @SerializedName("disable_record_reason")
    public String disableRecordReason;

    @SerializedName("download_ignore_visibility")
    public Boolean downloadIgnoreVisibility;

    @SerializedName("download_info")
    public PrivacyInfoStruct downloadInfo;

    @SerializedName("download_setting")
    public int downloadSetting;

    @SerializedName("draft_progress_bar")
    public int draftProgressBar;

    @SerializedName("duet_ignore_visibility")
    public Boolean duetIgnoreVisibility;

    @SerializedName("duet_info")
    public PrivacyInfoStruct duetInfo;

    @SerializedName("allow_duet")
    public boolean isAllowDuet;

    @SerializedName("allow_dynamic_wallpaper")
    public boolean isAllowDynamicWallpaper;

    @SerializedName("allow_music")
    public boolean isAllowMusic;

    @SerializedName("allow_react")
    public boolean isAllowReact;

    @SerializedName("prevent_download_type")
    public int preventDownloadType;

    @SerializedName("screencast_only")
    public int screencastOnly;

    @SerializedName("share_grayed")
    public Boolean shareGrayed;

    @SerializedName("share_ignore_visibility")
    public Boolean shareIgnoreVisibility;

    @SerializedName("share_type")
    public int shareType;

    @SerializedName("show_progress_bar")
    public int showProgressBar;

    @SerializedName("timer_info")
    public TimerInfoStruct timerInfo;

    @SerializedName("timer_status")
    public int timerStatus;
    public static final Parcelable.Creator<VideoControl> CREATOR = new C445510HSg(VideoControl.class);
    public static final ProtoAdapter<VideoControl> ADAPTER = new ProtobufVideoControlV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.allowDownload == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.allowDownload.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeInt(this.shareType);
        parcel.writeInt(this.showProgressBar);
        parcel.writeInt(this.draftProgressBar);
        parcel.writeByte(this.isAllowDuet ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAllowReact ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAllowDynamicWallpaper ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.preventDownloadType);
        parcel.writeInt(this.timerStatus);
        parcel.writeInt(this.downloadSetting);
        parcel.writeByte(this.isAllowMusic ? (byte) 1 : (byte) 0);
        if (this.allowStitch == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.allowStitch.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.allowDouplus == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.allowDouplus.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.allowShare == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.allowShare.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.allowProjectScreen == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.allowProjectScreen.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.shareGrayed == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.shareGrayed.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.downloadIgnoreVisibility == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.downloadIgnoreVisibility.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.duetIgnoreVisibility == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.duetIgnoreVisibility.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.shareIgnoreVisibility == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.shareIgnoreVisibility.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.downloadInfo, i);
        parcel.writeParcelable(this.duetInfo, i);
        parcel.writeInt(this.allowTranscribe);
        parcel.writeString(this.disableProjectScreenReason);
        parcel.writeInt(this.screencastOnly);
        parcel.writeByte(this.allowRecord ? (byte) 1 : (byte) 0);
        parcel.writeString(this.disableRecordReason);
        parcel.writeParcelable(this.timerInfo, i);
        parcel.writeParcelable(this.allowRecordTimeScope, i);
    }

    public VideoControl() {
        this.timerStatus = 1;
        this.isAllowMusic = true;
    }

    public VideoControl(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        this.timerStatus = 1;
        this.isAllowMusic = true;
        if (parcel.readByte() == 0) {
            this.allowDownload = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.allowDownload = Boolean.valueOf(z);
        }
        this.shareType = parcel.readInt();
        this.showProgressBar = parcel.readInt();
        this.draftProgressBar = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isAllowDuet = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isAllowReact = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isAllowDynamicWallpaper = z4;
        this.preventDownloadType = parcel.readInt();
        this.timerStatus = parcel.readInt();
        this.downloadSetting = parcel.readInt();
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isAllowMusic = z5;
        if (parcel.readByte() == 0) {
            this.allowStitch = null;
        } else {
            if (parcel.readByte() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.allowStitch = Boolean.valueOf(z6);
        }
        if (parcel.readByte() == 0) {
            this.allowDouplus = null;
        } else {
            if (parcel.readByte() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.allowDouplus = Boolean.valueOf(z7);
        }
        if (parcel.readByte() == 0) {
            this.allowShare = null;
        } else {
            if (parcel.readByte() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.allowShare = Boolean.valueOf(z8);
        }
        if (parcel.readByte() == 0) {
            this.allowProjectScreen = null;
        } else {
            if (parcel.readByte() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.allowProjectScreen = Boolean.valueOf(z9);
        }
        if (parcel.readByte() == 0) {
            this.shareGrayed = null;
        } else {
            if (parcel.readByte() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.shareGrayed = Boolean.valueOf(z10);
        }
        if (parcel.readByte() == 0) {
            this.downloadIgnoreVisibility = null;
        } else {
            if (parcel.readByte() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.downloadIgnoreVisibility = Boolean.valueOf(z11);
        }
        if (parcel.readByte() == 0) {
            this.duetIgnoreVisibility = null;
        } else {
            if (parcel.readByte() != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.duetIgnoreVisibility = Boolean.valueOf(z12);
        }
        if (parcel.readByte() == 0) {
            this.shareIgnoreVisibility = null;
        } else {
            if (parcel.readByte() != 0) {
                z13 = true;
            } else {
                z13 = false;
            }
            this.shareIgnoreVisibility = Boolean.valueOf(z13);
        }
        this.downloadInfo = (PrivacyInfoStruct) parcel.readParcelable(PrivacyInfoStruct.class.getClassLoader());
        this.duetInfo = (PrivacyInfoStruct) parcel.readParcelable(PrivacyInfoStruct.class.getClassLoader());
        this.allowTranscribe = parcel.readInt();
        this.disableProjectScreenReason = parcel.readString();
        this.screencastOnly = parcel.readInt();
        this.allowRecord = parcel.readByte() != 0;
        this.disableRecordReason = parcel.readString();
        this.timerInfo = (TimerInfoStruct) parcel.readParcelable(TimerInfoStruct.class.getClassLoader());
        this.allowRecordTimeScope = (AllowRecordTimeScope) parcel.readParcelable(AllowRecordTimeScope.class.getClassLoader());
    }
}
