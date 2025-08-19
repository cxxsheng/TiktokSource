package com.bytedance.push;

import X.C0HZA;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.notification.NotificationBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushBody implements Parcelable {
    public static final Parcelable.Creator<PushBody> CREATOR = new Parcelable.Creator<PushBody>() { // from class: X.0Hg0
        @Override // android.os.Parcelable.Creator
        public final PushBody[] newArray(int i) {
            return new PushBody[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PushBody createFromParcel(Parcel parcel) {
            return new PushBody(parcel);
        }
    };
    public final boolean A;
    public final long B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final boolean G;
    public final boolean H;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final String f8105J;
    public final int K;
    public final int L;
    public final boolean M;
    public final long N;
    public final String a;
    public final long b;
    public final long c;
    public final String d;
    public final boolean e;
    public final String f;
    public final boolean g;
    public final String h;
    public final String i;
    public final boolean j;
    public final JSONObject k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final int f8106m;
    public final String n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final JSONObject f8107t;
    public String text;
    public String title;
    public final long u;
    public final int v;
    public String voipParams;
    public final int w;
    public final String x;
    public final String y;
    public final int z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String LIZIZ() {
        JSONObject jSONObject = this.k;
        if (jSONObject != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return null;
    }

    public final int LIZJ() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = this.k;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("proxy_notification_info")) == null) {
            return -1;
        }
        return jSONObjectOptJSONObject.optInt("sender", -1);
    }

    public final NotificationBody LIZ() {
        NotificationBody.Builder builder = new NotificationBody.Builder();
        builder.msgData(this.k);
        builder.id(this.b);
        builder.showWhen(this.e);
        builder.title(this.title);
        builder.content(this.text);
        builder.groupId(this.d);
        builder.channelId(this.i);
        builder.redBadgeNum(this.v);
        builder.imageUrl(this.l);
        builder.imageType(this.f8106m);
        builder.useLED(this.o);
        builder.useSound(this.p);
        builder.useVibrator(this.q);
        builder.androidGroup(this.y);
        builder.groupFoldNum(this.z);
        builder.setBdPushStr(this.s);
        builder.setOpenUrl(this.n);
        builder.setEventExtra(this.f8107t);
        builder.setChannelImportance(this.K);
        builder.setNotificationCategory(this.f8105J);
        builder.setAvatarDisplayMode(this.L);
        builder.setForceSameWithIos(this.M);
        return builder.build();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushBody{groupId='");
        sb.append(this.d);
        sb.append('\'');
        sb.append(", extra='");
        sb.append(this.h);
        sb.append('\'');
        sb.append(", mNotificationChannelId='");
        sb.append(this.i);
        sb.append('\'');
        sb.append(", mIsPassThough=");
        sb.append(this.j);
        sb.append(", msgData=");
        sb.append(this.k);
        sb.append(", text='");
        sb.append(this.text);
        sb.append('\'');
        sb.append(", title='");
        sb.append(this.title);
        sb.append('\'');
        sb.append(", imageUrl='");
        sb.append(this.l);
        sb.append('\'');
        sb.append(", imageType=");
        sb.append(this.f8106m);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", open_url='");
        sb.append(this.n);
        sb.append('\'');
        sb.append(", useLED=");
        sb.append(this.o);
        sb.append(", useSound=");
        sb.append(this.p);
        sb.append(", useVibrator=");
        sb.append(this.q);
        sb.append(", messageType=");
        sb.append(this.r);
        sb.append(", androidGroup=");
        sb.append(this.y);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public PushBody(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        this.b = parcel.readLong();
        this.c = parcel.readLong();
        this.d = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = parcel.readString();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.g = z2;
        this.h = parcel.readString();
        this.s = parcel.readString();
        this.i = parcel.readString();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.j = z3;
        try {
            this.k = new JSONObject(parcel.readString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.PushBody", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        this.text = parcel.readString();
        this.title = parcel.readString();
        this.l = parcel.readString();
        this.f8106m = parcel.readInt();
        this.n = parcel.readString();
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
        this.p = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.q = z6;
        this.r = parcel.readInt();
        this.u = parcel.readLong();
        this.a = parcel.readString();
        this.M = parcel.readByte() != 0;
        try {
            this.f8107t = new JSONObject(parcel.readString());
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.pus.PushBody", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public PushBody(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3;
        this.k = jSONObject;
        this.n = jSONObject.optString("open_url");
        this.text = jSONObject.optString("text");
        this.title = jSONObject.optString(MiPushMessage.KEY_TITLE);
        this.l = jSONObject.optString("image_url");
        this.b = jSONObject.optLong("id", 0L);
        this.c = jSONObject.optLong("rid64", 0L);
        this.o = LIZLLL(jSONObject, "use_led");
        this.p = LIZLLL(jSONObject, "sound");
        this.q = LIZLLL(jSONObject, "use_vibrator");
        this.f8106m = jSONObject.optInt("image_type", 0);
        this.L = jSONObject.optInt("avatar_display_mode", 0);
        this.M = jSONObject.optBoolean("force_same_with_ios");
        if (jSONObject.optInt("pass_through", 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        this.i = jSONObject.optString("notify_channel");
        this.r = jSONObject.optInt("msg_from");
        this.d = jSONObject.optString("group_id_str");
        if (jSONObject.optInt("st", 1) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e = z2;
        this.f = jSONObject.optString("ttpush_sec_target_uid");
        if (jSONObject.optInt("ttpush_need_filter_uid", 0) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.g = z3;
        this.u = jSONObject.optLong("revoke_id");
        String strOptString = jSONObject.optString("extra_str");
        this.h = strOptString;
        this.s = jSONObject.optString("bdpush_str");
        this.a = jSONObject.optString("sign");
        this.f8107t = jSONObject.optJSONObject("ttpush_event_extra");
        this.w = jSONObject.optInt("push_show_type", 0);
        this.x = jSONObject.optString("business_type", "");
        this.v = jSONObject.optInt("badge");
        this.w = jSONObject.optInt("push_show_type", 0);
        this.x = jSONObject.optString("business_type", "");
        this.voipParams = jSONObject.optString("voip_params", "");
        String strOptString2 = jSONObject.optString("android_group", "");
        this.y = strOptString2;
        this.z = jSONObject.optInt("group_fold_num", 3);
        this.A = jSONObject.optBoolean("client_intelligent");
        long jOptLong = jSONObject.optLong("message_expire_time", -1L);
        this.B = jOptLong;
        if (jOptLong == -1) {
            this.B = jSONObject.optLong("expire_time", -1L);
        }
        this.C = jSONObject.optInt("client_intelligence_push_show_mode", 1);
        this.D = jSONObject.optInt("client_intelligence_push_show_sub_mode", 0);
        this.G = jSONObject.optBoolean("allow_intercept_in_black_time_window", true);
        this.f8105J = jSONObject.optString("category", "");
        this.K = jSONObject.optInt("importance", -1);
        long j = this.B;
        if (j == -1) {
            C0HZA.LJIIIZ("PushBody", "expiredTime is None so force set useClientIntelligenceShow and allowInterceptInBlackTimeWindow to false");
            this.A = false;
            this.G = false;
        } else {
            this.B = j * 1000;
        }
        if (PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIsDebugMode && !TextUtils.isEmpty(strOptString)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                if (TextUtils.isEmpty(strOptString2)) {
                    this.y = jSONObject2.optString("android_group");
                }
                int iOptInt = jSONObject2.optInt("image_type", -1);
                if (iOptInt > 0) {
                    this.f8106m = iOptInt;
                }
                if (jSONObject2.optBoolean("force_same_with_ios", false)) {
                    this.M = true;
                }
                int iOptInt2 = jSONObject2.optInt("avatar_display_mode", -1);
                if (iOptInt2 > 0) {
                    this.L = iOptInt2;
                }
                if (jSONObject2.optBoolean("client_intelligent", false)) {
                    this.A = true;
                    this.B = System.currentTimeMillis() + 28800000;
                }
                int iOptInt3 = jSONObject2.optInt("client_intelligence_push_show_mode", -1);
                if (iOptInt3 > -1) {
                    this.C = iOptInt3;
                }
                int iOptInt4 = jSONObject2.optInt("client_intelligence_push_show_sub_mode", -1);
                if (iOptInt4 > -1) {
                    this.D = iOptInt4;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.PushBody", "<i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.E = jSONObject.optInt("min_display_interval_from_last_msg", -1);
        this.F = jSONObject.optInt("min_display_interval_from_foreground", -1);
        this.H = jSONObject.optBoolean("additional_arrive_callback", false);
        this.I = jSONObject.optBoolean("additional_click_callback", false);
        this.N = jSONObject.optLong("delay_show_interval_in_second", 0L);
    }

    public static boolean LIZLLL(JSONObject jSONObject, String str) {
        if (jSONObject == null || jSONObject.isNull(str)) {
            return false;
        }
        int iOptInt = jSONObject.optInt(str, -1);
        if (iOptInt >= 1) {
            return true;
        }
        if (iOptInt == 0) {
            return false;
        }
        return jSONObject.optBoolean(str, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        parcel.writeLong(this.b);
        parcel.writeLong(this.c);
        parcel.writeString(this.d);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeString(this.h);
        parcel.writeString(this.s);
        parcel.writeString(this.i);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.k));
        parcel.writeString(this.text);
        parcel.writeString(this.title);
        parcel.writeString(this.l);
        parcel.writeInt(this.f8106m);
        parcel.writeString(this.n);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.q ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.r);
        parcel.writeLong(this.u);
        parcel.writeString(this.a);
        parcel.writeByte(this.M ? (byte) 1 : (byte) 0);
        JSONObject jSONObject = this.f8107t;
        if (jSONObject == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        parcel.writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
