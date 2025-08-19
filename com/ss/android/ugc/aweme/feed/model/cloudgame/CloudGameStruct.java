package com.ss.android.ugc.aweme.feed.model.cloudgame;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class CloudGameStruct implements Serializable, Parcelable {

    @SerializedName("cloud_game_id")
    public String cloudGameId;

    @SerializedName("download_url")
    public String downLoadUrl;

    @SerializedName("entrance_info")
    public CloudGameEntranceStruct entranceStruct;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;
    public transient JSONObject extraJsonReal;
    public static final Parcelable.Creator<CloudGameStruct> CREATOR = new C445510HSg(CloudGameStruct.class);
    public static final ProtoAdapter<CloudGameStruct> ADAPTER = new ProtobufCloudGameStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.cloudGameId);
        parcel.writeParcelable(this.entranceStruct, i);
        parcel.writeString(this.downLoadUrl);
        parcel.writeString(this.extra);
    }

    public String getCloudGameId() {
        return this.cloudGameId;
    }

    public String getDownLoadUrl() {
        return this.downLoadUrl;
    }

    public CloudGameEntranceStruct getEntranceStruct() {
        return this.entranceStruct;
    }

    public String getExtra() {
        return this.extra;
    }

    public JSONObject getExtraJsonReal() {
        return this.extraJsonReal;
    }

    public CloudGameStruct() {
        this.cloudGameId = "";
        this.entranceStruct = new CloudGameEntranceStruct();
    }

    public String getAddressTitle() {
        return getExtraJson().optString("address_title", "");
    }

    public String getAddressUrl() {
        return getExtraJson().optString("address_url", "");
    }

    public String getRealGameId() {
        return this.cloudGameId.split("###")[0];
    }

    public int getRotation() {
        return getExtraJson().optInt("orientation", 0);
    }

    public boolean isDownLoadType() {
        if (getExtraJson().optInt("address_type", -1) == 1) {
            return true;
        }
        return false;
    }

    public boolean isOrderType() {
        if (getExtraJson().optInt("address_type", -1) == 0) {
            return true;
        }
        return false;
    }

    public JSONObject getExtraJson() {
        if (this.extraJsonReal == null) {
            try {
                this.extraJsonReal = new JSONObject(this.extra);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.clo1.clo48", "gexj", "java/lang/Exception", ProfileManager.VERSION);
                this.extraJsonReal = new JSONObject();
            }
        }
        return this.extraJsonReal;
    }

    public void setExtraJsonReal(JSONObject jSONObject) {
        this.extraJsonReal = jSONObject;
    }

    public CloudGameStruct(Parcel parcel) {
        this.cloudGameId = "";
        this.entranceStruct = new CloudGameEntranceStruct();
        this.cloudGameId = parcel.readString();
        this.entranceStruct = (CloudGameEntranceStruct) parcel.readParcelable(CloudGameEntranceStruct.class.getClassLoader());
        this.downLoadUrl = parcel.readString();
        this.extra = parcel.readString();
    }
}
