package com.bytedance.notification.extra;

import X.C0HZA;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.notification.PushNotificationButtonInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.notification.extra.PushNotificationExtra;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushNotificationExtra implements Parcelable {
    public static final Parcelable.Creator<PushNotificationExtra> CREATOR = new Parcelable.Creator<PushNotificationExtra>() { // from class: X.0HgU
        @Override // android.os.Parcelable.Creator
        public final PushNotificationExtra[] newArray(int i) {
            return new PushNotificationExtra[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PushNotificationExtra createFromParcel(Parcel parcel) {
            return new PushNotificationExtra(parcel);
        }
    };
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public JSONArray E;
    public List<PushNotificationButtonInfo> F;
    public int G;
    public String H;
    public int I;
    public final String a;
    public final JSONObject b;
    public boolean c;
    public int d;
    public String e;
    public Bitmap f;
    public String g;
    public Bitmap h;
    public int i;
    public int j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8078m;
    public int n;
    public boolean o;
    public int p;
    public boolean q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f8079t;
    public int u;
    public double v;
    public boolean w;
    public boolean x;
    public JSONObject y;
    public ProxyNotificationExtra z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean LIZJ() {
        if (!this.B && !this.C && !this.D) {
            return false;
        }
        return true;
    }

    public final void LIZ() {
        JSONObject jSONObject = this.b;
        if (jSONObject == null) {
            this.A = true;
            return;
        }
        try {
            this.c = jSONObject.optBoolean("enable_notification_highlight", false);
            this.d = LIZIZ(-1, "notification_color", this.b);
            this.e = this.b.optString("notification_background_image");
            this.g = this.b.optString("banner_background_image");
            this.i = LIZIZ(0, "notification_header_color", this.b);
            this.j = LIZIZ(0, "notification_title_color", this.b);
            this.k = LIZIZ(0, "notification_content_color", this.b);
            this.w = this.b.optBoolean("reset_all_text_to_black", false);
            this.o = this.b.optBoolean("enable_banner_show", false);
            this.q = this.b.optBoolean("enable_banner_highlight", false);
            this.p = this.b.optInt("banner_type", 0);
            this.r = LIZIZ(-1, "banner_color", this.b);
            this.s = LIZIZ(0, "banner_header_color", this.b);
            this.f8079t = LIZIZ(0, "banner_title_color", this.b);
            this.u = LIZIZ(0, "banner_content_color", this.b);
            this.v = this.b.optDouble("banner_show_duration", 1.0d);
            this.l = this.b.optBoolean("enable_sticky", false);
            this.f8078m = this.b.optBoolean("enable_on_top", false);
            this.n = this.b.optInt("on_top_time", 2);
            this.x = this.b.optBoolean("handle_by_sdk", true);
            if (this.b.optBoolean("handle_by_business", false)) {
                this.x = false;
            }
            JSONObject jSONObjectOptJSONObject = this.b.optJSONObject("proxy_notification_info");
            if (jSONObjectOptJSONObject != null) {
                this.z = new ProxyNotificationExtra(jSONObjectOptJSONObject);
            }
            this.E = this.b.optJSONArray("notification_button_info");
            this.F = new ArrayList();
            if (this.E != null) {
                for (int i = 0; i < this.E.length(); i++) {
                    try {
                        ((ArrayList) this.F).add(new PushNotificationButtonInfo(JSONArrayProtectorUtils.getJSONObject(this.E, i)));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.no.ext15.PushNotificationExtra", "incon", "java/lang/Exception", ProfileManager.VERSION);
                        C0HZA.LJ(getClass().getSimpleName(), e.getMessage());
                    }
                }
            }
            this.G = this.b.optInt("notification_red_badge_number", 0);
            this.H = this.b.optString("notification_video_url");
            this.I = this.b.optInt("flags", -1);
            JSONObject jSONObjectOptJSONObject2 = this.b.optJSONObject("extras");
            this.y = jSONObjectOptJSONObject2;
            if (jSONObjectOptJSONObject2 == null) {
                this.y = new JSONObject();
            }
            this.B = this.b.optBoolean("use_sound", false);
            this.C = this.b.optBoolean("use_vibration", false);
            this.D = this.b.optBoolean("bright_screen", false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.no.ext15.PushNotificationExtra", "incon", "java/lang/Throwable", ProfileManager.VERSION);
            this.A = true;
        }
    }

    public PushNotificationExtra(String str) {
        this.d = -1;
        this.n = 2;
        this.r = -1;
        this.v = 1.0d;
        this.I = -1;
        if (TextUtils.isEmpty(str)) {
            this.A = true;
            return;
        }
        this.a = str;
        try {
            this.b = new JSONObject(str);
            LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.no.ext15.PushNotificationExtra", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            this.A = true;
        }
    }

    public PushNotificationExtra(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        this.d = -1;
        this.n = 2;
        this.r = -1;
        this.v = 1.0d;
        this.I = -1;
        this.a = parcel.readString();
        try {
            this.b = new JSONObject(parcel.readString());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.no.ext15.PushNotificationExtra", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        this.d = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f8078m = z3;
        this.n = parcel.readInt();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.o = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.q = z5;
        this.r = parcel.readInt();
        this.v = parcel.readDouble();
        try {
            this.y = new JSONObject(parcel.readString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.no.ext15.PushNotificationExtra", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.B = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.C = z7;
        this.D = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        parcel.writeString(this.a);
        JSONObject jSONObject = this.b;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
        if (jSONObject == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        parcel.writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.d);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f8078m ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.n);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.q ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.r);
        parcel.writeDouble(this.v);
        JSONObject jSONObject2 = this.y;
        if (jSONObject2 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        }
        parcel.writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        parcel.writeByte(this.B ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.C ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.D ? (byte) 1 : (byte) 0);
    }

    public static int LIZIZ(int i, String str, JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString(str);
            if (!TextUtils.isEmpty(strOptString)) {
                i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strOptString);
                return i;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.no.ext15.PushNotificationExtra", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return i;
    }
}
