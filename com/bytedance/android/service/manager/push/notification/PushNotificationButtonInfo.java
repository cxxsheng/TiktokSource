package com.bytedance.android.service.manager.push.notification;

import X.C0HZA;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushNotificationButtonInfo implements Parcelable {
    public static final Parcelable.Creator<PushNotificationButtonInfo> CREATOR = new Parcelable.Creator<PushNotificationButtonInfo>() { // from class: com.bytedance.android.service.manager.push.notification.PushNotificationButtonInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PushNotificationButtonInfo[] newArray(int i) {
            return new PushNotificationButtonInfo[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PushNotificationButtonInfo createFromParcel(Parcel parcel) {
            return new PushNotificationButtonInfo(parcel);
        }
    };
    public String mButtonAction;
    public String mButtonOpenUrl;
    public String mButtonRawText;
    public String mButtonToast;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JSONObject toJsonForEventV3() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("text", this.mButtonRawText);
            jSONObject.put("action", this.mButtonAction);
            jSONObject.put("toast", this.mButtonToast);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.se.man.pus.no.PushNotificationButtonInfo", "toJsonForEventV3", "org/json/JSONException", ProfileManager.VERSION);
            C0HZA.LJ(getClass().getSimpleName(), e.getMessage());
            return jSONObject;
        }
    }

    public PushNotificationButtonInfo(Parcel parcel) {
        this.mButtonRawText = parcel.readString();
        this.mButtonAction = parcel.readString();
        this.mButtonToast = parcel.readString();
        this.mButtonOpenUrl = parcel.readString();
    }

    public PushNotificationButtonInfo(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.mButtonRawText = jSONObject.optString("text");
            this.mButtonAction = jSONObject.optString("action");
            this.mButtonToast = jSONObject.optString("toast");
            this.mButtonOpenUrl = jSONObject.optString("open_url");
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mButtonRawText);
        parcel.writeString(this.mButtonAction);
        parcel.writeString(this.mButtonToast);
        parcel.writeString(this.mButtonOpenUrl);
    }
}
