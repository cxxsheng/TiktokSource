package com.tt.miniapp.ad.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AdModel implements Parcelable {
    public static final Parcelable.Creator<AdModel> CREATOR = new Parcelable.Creator<AdModel>() { // from class: com.tt.miniapp.ad.model.AdModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdModel[] newArray(int i) {
            return new AdModel[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdModel createFromParcel(Parcel parcel) {
            return new AdModel(parcel);
        }
    };
    public String adid;
    public boolean isAllowedInLive;
    public boolean newUserProtectFlag;
    public int status;
    public String type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AdModel() {
    }

    public AdModel(Parcel parcel) {
        boolean z;
        this.adid = parcel.readString();
        this.type = parcel.readString();
        this.status = parcel.readInt();
        if (parcel.readByte() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.newUserProtectFlag = z;
        this.isAllowedInLive = parcel.readByte() == 1;
    }

    public static AdModel parseAd(JSONObject jSONObject) {
        boolean z;
        AdModel adModel = null;
        try {
            AdModel adModel2 = new AdModel();
            try {
                adModel2.adid = jSONObject.optString("adid");
                adModel2.type = jSONObject.optString("type");
                adModel2.status = jSONObject.optInt("status");
                if (jSONObject.optInt("is_allowed_in_live") == 1) {
                    z = true;
                } else {
                    z = false;
                }
                adModel2.isAllowedInLive = z;
                return adModel2;
            } catch (Exception e) {
                e = e;
                adModel = adModel2;
                CatcherTrace.reportThrowable(e, "c.tt.m.ad.mo.adm2", "paad", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AdModel", e);
                return adModel;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.adid);
        parcel.writeString(this.type);
        parcel.writeInt(this.status);
        parcel.writeByte(this.newUserProtectFlag ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAllowedInLive ? (byte) 1 : (byte) 0);
    }
}
