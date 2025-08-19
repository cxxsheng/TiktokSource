package com.bytedance.notification.extra;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.notification.extra.ProxyNotificationExtra;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ProxyNotificationExtra implements Parcelable {
    public static final Parcelable.Creator<ProxyNotificationExtra> CREATOR = new Parcelable.Creator<ProxyNotificationExtra>() { // from class: X.0HgK
        @Override // android.os.Parcelable.Creator
        public final ProxyNotificationExtra[] newArray(int i) {
            return new ProxyNotificationExtra[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ProxyNotificationExtra createFromParcel(Parcel parcel) {
            return new ProxyNotificationExtra(parcel);
        }
    };
    public final String a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public String f;
    public JSONObject g;
    public String h;
    public String i;
    public String j;
    public String k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public JSONObject f8077m;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public ProxyNotificationExtra(JSONObject jSONObject) {
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        this.e = jSONObject.optBoolean("force_update_icon");
        this.b = jSONObject.optInt("origin_app", -1);
        this.c = jSONObject.optInt("target_app", -1);
        this.d = jSONObject.optInt("sender", -1);
        this.f = jSONObject.optString("icon_url");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extras");
        this.g = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject == null) {
            this.g = new JSONObject();
        }
        this.h = jSONObject.optString("target_pkg");
        this.i = jSONObject.optString("target_app_name");
        this.j = jSONObject.optString("pkg");
        this.k = jSONObject.optString("op_pkg");
        this.l = jSONObject.optInt("proxy_type", 0);
        this.f8077m = jSONObject.optJSONObject("partner");
    }

    public ProxyNotificationExtra(Parcel parcel) {
        this.a = parcel.readString();
        this.e = parcel.readInt() == 1;
        this.f = parcel.readString();
        try {
            this.g = new JSONObject(parcel.readString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.no.ext15.ProxyNotificationExtra", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeString(this.f);
        parcel.writeString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.g));
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
    }
}
