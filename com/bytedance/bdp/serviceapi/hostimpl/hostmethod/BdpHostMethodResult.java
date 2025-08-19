package com.bytedance.bdp.serviceapi.hostimpl.hostmethod;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.ParcelUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class BdpHostMethodResult implements Parcelable {
    public static final Parcelable.Creator<BdpHostMethodResult> CREATOR = new Parcelable.Creator<BdpHostMethodResult>() { // from class: com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BdpHostMethodResult[] newArray(int i) {
            return new BdpHostMethodResult[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BdpHostMethodResult createFromParcel(Parcel parcel) {
            return new BdpHostMethodResult(parcel);
        }
    };
    public final String extraInfo;
    public final JSONObject responseData;
    public final int status;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* loaded from: classes22.dex */
    public static class Builder {
        public String extraInfo;
        public JSONObject responseData;
        public int status;

        public static Builder createOk() {
            return new Builder(0);
        }

        public BdpHostMethodResult build() {
            return new BdpHostMethodResult(this.status, this.extraInfo, this.responseData);
        }

        public Builder extraInfo(String str) {
            this.extraInfo = str;
            return this;
        }

        public Builder responseData(JSONObject jSONObject) {
            this.responseData = jSONObject;
            return this;
        }

        public Builder(int i) {
            this.status = i;
        }

        public static Builder createFail(String str) {
            Builder builder = new Builder(-1);
            builder.extraInfo(str);
            return builder;
        }

        public static Builder createOk(JSONObject jSONObject) {
            Builder builder = new Builder(0);
            builder.responseData(jSONObject);
            return builder;
        }

        public static Builder createFail(String str, JSONObject jSONObject) {
            Builder builder = new Builder(-1);
            builder.extraInfo(str);
            builder.responseData(jSONObject);
            return builder;
        }

        public Builder appendResponseData(String str, Object obj) throws JSONException {
            if (this.responseData == null) {
                this.responseData = new JSONObject();
            }
            try {
                this.responseData.put(str, obj);
                return this;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.hos4.bdp122", "apres1d", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return this;
            }
        }
    }

    public BdpHostMethodResult(Parcel parcel) {
        this.status = parcel.readInt();
        this.extraInfo = parcel.readString();
        this.responseData = ParcelUtils.readJSONObject(parcel);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.status);
        parcel.writeString(this.extraInfo);
        ParcelUtils.writeJSONObject(parcel, this.responseData);
    }

    public BdpHostMethodResult(int i, String str, JSONObject jSONObject) {
        this.status = i;
        this.extraInfo = str;
        this.responseData = jSONObject;
    }
}
