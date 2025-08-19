package com.minigame.merge.miniapp.ad.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.ad.model.AdModel;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AdModel implements Parcelable {
    public static final Parcelable.Creator<AdModel> CREATOR = new Parcelable.Creator<AdModel>() { // from class: X.0JIB
        @Override // android.os.Parcelable.Creator
        public final AdModel[] newArray(int i) {
            return new AdModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AdModel createFromParcel(Parcel parcel) {
            return new AdModel(parcel);
        }
    };
    public String a;
    public String b;
    public int c;
    public boolean d;
    public boolean e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public AdModel() {
    }

    public AdModel(Parcel parcel) {
        boolean z;
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readInt();
        if (parcel.readByte() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        this.e = parcel.readByte() == 1;
    }

    public static AdModel LIZ(JSONObject jSONObject) {
        boolean z;
        AdModel adModel = null;
        try {
            AdModel adModel2 = new AdModel();
            try {
                adModel2.a = jSONObject.optString("adid");
                adModel2.b = jSONObject.optString("type");
                adModel2.c = jSONObject.optInt("status");
                if (jSONObject.optInt("is_allowed_in_live") == 1) {
                    z = true;
                } else {
                    z = false;
                }
                adModel2.e = z;
                return adModel2;
            } catch (Exception e) {
                e = e;
                adModel = adModel2;
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ad.mo.adm2", "paad", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AdModel", e);
                return adModel;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
    }
}
