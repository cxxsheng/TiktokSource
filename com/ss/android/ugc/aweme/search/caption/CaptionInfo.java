package com.ss.android.ugc.aweme.search.caption;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes20.dex */
public class CaptionInfo implements Serializable, Parcelable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;
    public ExtraStruct extraStruct;
    public UrlModel icon;

    @SerializedName("keyword")
    public String keyword;

    @SerializedName("link")
    public String link;
    public static final Parcelable.Creator<CaptionInfo> CREATOR = new C445510HSg(CaptionInfo.class);
    public static final ProtoAdapter<CaptionInfo> ADAPTER = new ProtobufCaptionInfoStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.keyword);
        parcel.writeString(this.link);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.extra);
        parcel.writeParcelable(this.extraStruct, i);
    }

    public class ExtraStruct implements Serializable, Parcelable {
        public static final Parcelable.Creator<ExtraStruct> CREATOR = new C445510HSg(ExtraStruct.class);

        @SerializedName("dismiss_after_video")
        public boolean dismissAfterVideo;

        @SerializedName("end_time")
        public long endTime;

        @SerializedName("icon_url")
        public UrlModel icon;

        @SerializedName("logpb")
        public String logPb;

        @SerializedName("msg_id")
        public String msgId;

        @SerializedName("priority")
        public int priority;
        public long receiveTimeStamp;

        @SerializedName("show_style")
        public int showStyle;

        @SerializedName("sync_type")
        public String syncType;

        @SerializedName("toast_msg")
        public ToastMsg toastMsg;

        public ExtraStruct(Parcel parcel) {
            this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
            this.msgId = parcel.readString();
            this.syncType = parcel.readString();
            this.logPb = parcel.readString();
            this.receiveTimeStamp = parcel.readLong();
            this.endTime = parcel.readLong();
            this.priority = parcel.readInt();
            this.showStyle = parcel.readInt();
            this.dismissAfterVideo = parcel.readByte() != 0;
            this.toastMsg = (ToastMsg) parcel.readParcelable(ToastMsg.class.getClassLoader());
            CaptionInfo.this = (CaptionInfo) parcel.readParcelable(CaptionInfo.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.icon, i);
            parcel.writeString(this.msgId);
            parcel.writeString(this.syncType);
            parcel.writeString(this.logPb);
            parcel.writeLong(this.receiveTimeStamp);
            parcel.writeLong(this.endTime);
            parcel.writeInt(this.priority);
            parcel.writeInt(this.showStyle);
            parcel.writeByte(this.dismissAfterVideo ? (byte) 1 : (byte) 0);
            parcel.writeParcelable(this.toastMsg, i);
            parcel.writeParcelable(CaptionInfo.this, i);
        }

        public long getEndTime() {
            return this.endTime;
        }

        public UrlModel getIcon() {
            return this.icon;
        }

        public String getLogPb() {
            return this.logPb;
        }

        public String getMsgId() {
            return this.msgId;
        }

        public int getPriority() {
            return this.priority;
        }

        public int getShowStyle() {
            return this.showStyle;
        }

        public String getSyncType() {
            return this.syncType;
        }

        public ToastMsg getToastMsg() {
            return this.toastMsg;
        }

        public boolean isDismissAfterVideo() {
            return this.dismissAfterVideo;
        }

        public ExtraStruct() {
            this.msgId = "";
            this.syncType = "";
            this.logPb = "";
        }
    }

    public String getExtra() {
        return this.extra;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getLink() {
        return this.link;
    }

    public CaptionInfo() {
        this.keyword = "";
        this.link = "";
        this.extra = "";
    }

    public UrlModel getIcon() {
        if (this.icon == null) {
            ExtraStruct extraStruct = getExtraStruct();
            this.extraStruct = extraStruct;
            if (extraStruct != null) {
                this.icon = extraStruct.getIcon();
            }
        }
        return this.icon;
    }

    public ExtraStruct getExtraStruct() {
        if (this.extraStruct == null) {
            try {
                this.extraStruct = (ExtraStruct) new Gson().fromJson(this.extra, new TypeToken<ExtraStruct>() { // from class: X.0hgQ
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.cap1.CaptionInfo", "getExtraStruct", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return this.extraStruct;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public CaptionInfo(Parcel parcel) {
        this.keyword = "";
        this.link = "";
        this.extra = "";
        this.keyword = parcel.readString();
        this.link = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.extra = parcel.readString();
        this.extraStruct = (ExtraStruct) parcel.readParcelable(ExtraStruct.class.getClassLoader());
    }
}
