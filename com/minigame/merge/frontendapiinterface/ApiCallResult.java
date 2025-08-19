package com.minigame.merge.frontendapiinterface;

import X.C0JTV;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.frontendapiinterface.ApiCallResult;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ApiCallResult implements Parcelable {
    public static final Parcelable.Creator<ApiCallResult> CREATOR = new Parcelable.Creator<ApiCallResult>() { // from class: X.0JQq
        @Override // android.os.Parcelable.Creator
        public final ApiCallResult[] newArray(int i) {
            return new ApiCallResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ApiCallResult createFromParcel(Parcel parcel) {
            return new ApiCallResult(parcel);
        }
    };
    public final String a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return this.a;
    }

    public ApiCallResult(JSONObject jSONObject) {
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public ApiCallResult(Parcel parcel) {
        String string = parcel.readString();
        if (string == null) {
            C0JTV.LIZLLL("ApiCallResult", "Read to null Api Execution results");
            string = "";
        }
        try {
            new JSONObject(string);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.fro1.api30", "<i", "org/json/JSONException", ProfileManager.VERSION);
            new JSONObject();
            C0JTV.LIZLLL("ApiCallResult", "Resolve from execution result to JsonObject Time anomaly result：", string, e);
        }
        this.a = string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }
}
