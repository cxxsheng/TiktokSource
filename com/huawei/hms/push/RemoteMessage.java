package com.huawei.hms.push;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.push.utils.DateUtil;
import com.huawei.hms.push.utils.JsonUtil;
import com.huawei.hms.support.api.push.PushException;
import com.huawei.hms.support.log.HMSLog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.Serializable;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RemoteMessage implements Parcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR;
    public static final String[] c;
    public static final int[] d;
    public static final long[] e;
    public static final HashMap<String, Object> f;
    public static final HashMap<String, Object> g;
    public static final HashMap<String, Object> h;
    public static final HashMap<String, Object> i;
    public static final HashMap<String, Object> j;
    public Bundle a;
    public Notification b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static class Notification implements Serializable {
        public final long[] A;
        public final String B;
        public final String a;
        public final String b;
        public final String[] c;
        public final String d;
        public final String e;
        public final String[] f;
        public final String g;
        public final String h;
        public final String i;
        public final String j;
        public final String k;
        public final String l;

        /* renamed from: m, reason: collision with root package name */
        public final String f8197m;
        public final Uri n;
        public final int o;
        public final String p;
        public final int q;
        public final int r;
        public final int s;

        /* renamed from: t, reason: collision with root package name */
        public final int[] f8198t;
        public final String u;
        public final int v;
        public final String w;
        public final int x;
        public final String y;
        public final String z;

        public String getBody() {
            return this.d;
        }

        public String getBodyLocalizationKey() {
            return this.e;
        }

        public String getChannelId() {
            return this.f8197m;
        }

        public String getClickAction() {
            return this.k;
        }

        public String getColor() {
            return this.j;
        }

        public String getIcon() {
            return this.g;
        }

        public String getIntentUri() {
            return this.l;
        }

        public Uri getLink() {
            return this.n;
        }

        public int getNotifyId() {
            return this.o;
        }

        public String getSound() {
            return this.h;
        }

        public String getTag() {
            return this.i;
        }

        public String getTicker() {
            return this.z;
        }

        public String getTitle() {
            return this.a;
        }

        public String getTitleLocalizationKey() {
            return this.b;
        }

        public Integer getBadgeNumber() {
            return a(this.w);
        }

        public Integer getImportance() {
            return a(this.y);
        }

        public Integer getVisibility() {
            return a(this.B);
        }

        public boolean isAutoCancel() {
            if (this.x == 1) {
                return true;
            }
            return false;
        }

        public boolean isDefaultLight() {
            if (this.q == 1) {
                return true;
            }
            return false;
        }

        public boolean isDefaultSound() {
            if (this.r == 1) {
                return true;
            }
            return false;
        }

        public boolean isDefaultVibrate() {
            if (this.s == 1) {
                return true;
            }
            return false;
        }

        public boolean isLocalOnly() {
            if (this.v == 1) {
                return true;
            }
            return false;
        }

        public String[] getBodyLocalizationArgs() {
            String[] strArr = this.f;
            if (strArr == null) {
                return new String[0];
            }
            return (String[]) strArr.clone();
        }

        public Uri getImageUrl() {
            String str = this.p;
            if (str == null) {
                return null;
            }
            return Uri.parse(str);
        }

        public int[] getLightSettings() {
            int[] iArr = this.f8198t;
            if (iArr == null) {
                return new int[0];
            }
            return (int[]) iArr.clone();
        }

        public String[] getTitleLocalizationArgs() {
            String[] strArr = this.c;
            if (strArr == null) {
                return new String[0];
            }
            return (String[]) strArr.clone();
        }

        public long[] getVibrateConfig() {
            long[] jArr = this.A;
            if (jArr == null) {
                return new long[0];
            }
            return (long[]) jArr.clone();
        }

        public Long getWhen() {
            if (!TextUtils.isEmpty(this.u)) {
                try {
                    return Long.valueOf(DateUtil.parseUtcToMillisecond(this.u));
                } catch (StringIndexOutOfBoundsException unused) {
                    HMSLog.w("RemoteMessage", "StringIndexOutOfBoundsException: parse when failed.");
                    return null;
                } catch (ParseException unused2) {
                    HMSLog.w("RemoteMessage", "ParseException: parse when failed.");
                    return null;
                }
            }
            return null;
        }

        private Integer a(String str) {
            if (str != null) {
                try {
                    return Integer.valueOf(str);
                } catch (NumberFormatException unused) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("NumberFormatException: get ");
                    sb.append(str);
                    sb.append(" failed.");
                    HMSLog.w("RemoteMessage", StringBuilderCache.release(sb));
                    return null;
                }
            }
            return null;
        }

        public Notification(Bundle bundle) {
            Uri uri;
            this.a = bundle.getString("notifyTitle");
            this.d = bundle.getString(MiPushMessage.KEY_CONTENT);
            this.b = bundle.getString("title_loc_key");
            this.e = bundle.getString("body_loc_key");
            this.c = bundle.getStringArray("title_loc_args");
            this.f = bundle.getStringArray("body_loc_args");
            this.g = bundle.getString("icon");
            this.j = bundle.getString("color");
            this.h = bundle.getString("sound");
            this.i = bundle.getString("tag");
            this.f8197m = bundle.getString("channelId");
            this.k = bundle.getString("acn");
            this.l = bundle.getString("intentUri");
            this.o = bundle.getInt(MiPushMessage.KEY_NOTIFY_ID);
            String string = bundle.getString("url");
            if (!TextUtils.isEmpty(string)) {
                uri = Uri.parse(string);
            } else {
                uri = null;
            }
            this.n = uri;
            this.p = bundle.getString("notifyIcon");
            this.q = bundle.getInt("defaultLightSettings");
            this.r = bundle.getInt("defaultSound");
            this.s = bundle.getInt("defaultVibrateTimings");
            this.f8198t = bundle.getIntArray("lightSettings");
            this.u = bundle.getString("when");
            this.v = bundle.getInt("localOnly");
            this.w = bundle.getString("badgeSetNum", null);
            this.x = bundle.getInt("autoCancel");
            this.y = bundle.getString("priority", null);
            this.z = bundle.getString("ticker");
            this.A = bundle.getLongArray("vibrateTimings");
            this.B = bundle.getString("visibility", null);
        }

        public /* synthetic */ Notification(Bundle bundle, a aVar) {
            this(bundle);
        }
    }

    public static class Builder {
        public final Bundle a;
        public final Map<String, String> b;

        public Builder clearData() {
            this.b.clear();
            return this;
        }

        public RemoteMessage build() throws JSONException {
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, String> entry : this.b.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                try {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("collapseKey", this.a.getString("collapseKey"));
                    jSONObject2.put("ttl", this.a.getInt("ttl"));
                    jSONObject2.put("sendMode", this.a.getInt("sendMode"));
                    jSONObject2.put("receiptMode", this.a.getInt("receiptMode"));
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONObject.length() != 0) {
                        jSONObject3.put("data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                    jSONObject3.put("msgId", this.a.getString("msgId"));
                    jSONObject2.put("msgContent", jSONObject3);
                    bundle.putByteArray("message_body", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2).getBytes(k.a));
                    bundle.putString("to", this.a.getString("to"));
                    bundle.putString(PushMessageHelper.MESSAGE_TYPE, this.a.getString(PushMessageHelper.MESSAGE_TYPE));
                    return new RemoteMessage(bundle);
                } catch (JSONException unused) {
                    HMSLog.w("RemoteMessage", "JSONException: parse message body failed.");
                    throw new PushException("send message failed");
                }
            } catch (JSONException unused2) {
                HMSLog.w("RemoteMessage", "JSONException: parse data to json failed.");
                throw new PushException("send message failed");
            }
        }

        public Builder setCollapseKey(String str) {
            this.a.putString("collapseKey", str);
            return this;
        }

        public Builder setMessageId(String str) {
            this.a.putString("msgId", str);
            return this;
        }

        public Builder setMessageType(String str) {
            this.a.putString(PushMessageHelper.MESSAGE_TYPE, str);
            return this;
        }

        public Builder(String str) {
            Bundle bundle = new Bundle();
            this.a = bundle;
            this.b = new HashMap();
            bundle.putString("to", str);
        }

        public Builder setReceiptMode(int i) {
            if (i != 1 && i != 0) {
                throw new IllegalArgumentException("receipt mode can only be 0 or 1.");
            }
            this.a.putInt("receiptMode", i);
            return this;
        }

        public Builder setSendMode(int i) {
            if (i != 0 && i != 1) {
                throw new IllegalArgumentException("send mode can only be 0 or 1.");
            }
            this.a.putInt("sendMode", i);
            return this;
        }

        public Builder setTtl(int i) {
            if (i >= 1 && i <= 1296000) {
                this.a.putInt("ttl", i);
                return this;
            }
            throw new IllegalArgumentException("ttl must be greater than or equal to 1 and less than or equal to 1296000");
        }

        public Builder setData(Map<String, String> map) {
            this.b.clear();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.b.put(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public Builder addData(String str, String str2) {
            if (str != null) {
                this.b.put(str, str2);
                return this;
            }
            throw new IllegalArgumentException("add data failed, key is null.");
        }
    }

    public String getAnalyticInfo() {
        return this.a.getString("analyticInfo");
    }

    public String getCollapseKey() {
        return this.a.getString("collapseKey");
    }

    public String getData() {
        return this.a.getString("data");
    }

    public String getFrom() {
        return this.a.getString("from");
    }

    public String getMessageId() {
        return this.a.getString("msgId");
    }

    public String getMessageType() {
        return this.a.getString(PushMessageHelper.MESSAGE_TYPE);
    }

    public int getReceiptMode() {
        return this.a.getInt("receiptMode");
    }

    public int getSendMode() {
        return this.a.getInt("sendMode");
    }

    public String getTo() {
        return this.a.getString("to");
    }

    public String getToken() {
        return this.a.getString("device_token");
    }

    public int getTtl() {
        return this.a.getInt("ttl");
    }

    public int getOriginalUrgency() {
        int i2 = this.a.getInt("oriUrgency");
        if (i2 != 1 && i2 != 2) {
            return 0;
        }
        return i2;
    }

    public long getSentTime() throws NumberFormatException {
        long j2 = 0;
        try {
            String string = this.a.getString("sendTime");
            if (TextUtils.isEmpty(string)) {
                return 0L;
            }
            j2 = Long.parseLong(string);
            return j2;
        } catch (NumberFormatException unused) {
            HMSLog.w("RemoteMessage", "NumberFormatException: get sendTime error.");
            return j2;
        }
    }

    public int getUrgency() {
        int i2 = this.a.getInt("urgency");
        if (i2 != 1 && i2 != 2) {
            return 0;
        }
        return i2;
    }

    public Notification getNotification() {
        Bundle bundle = this.a.getBundle("notification");
        a aVar = null;
        if (this.b == null && bundle != null) {
            this.b = new Notification(bundle, aVar);
        }
        if (this.b == null) {
            this.b = new Notification(new Bundle(), aVar);
        }
        return this.b;
    }

    public Map<String, String> getAnalyticInfoMap() {
        HashMap map = new HashMap();
        String string = this.a.getString("analyticInfo");
        if (string != null && !string.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String strValueOf = String.valueOf(itKeys.next());
                    map.put(strValueOf, String.valueOf(jSONObject.get(strValueOf)));
                }
            } catch (JSONException unused) {
                HMSLog.w("RemoteMessage", "JSONException: get analyticInfo from map failed.");
            }
        }
        return map;
    }

    public Map<String, String> getDataOfMap() {
        HashMap map = new HashMap();
        String string = this.a.getString("data");
        if (string != null && !string.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String strValueOf = String.valueOf(itKeys.next());
                    map.put(strValueOf, String.valueOf(jSONObject.get(strValueOf)));
                }
            } catch (JSONException unused) {
                HMSLog.w("RemoteMessage", "JSONException: get data from map failed");
            }
        }
        return map;
    }

    static {
        String[] strArr = new String[0];
        c = strArr;
        int[] iArr = new int[0];
        d = iArr;
        long[] jArr = new long[0];
        e = jArr;
        HashMap<String, Object> map = new HashMap<>(8);
        f = map;
        map.put("from", "");
        map.put("collapseKey", "");
        map.put("sendTime", "");
        map.put("ttl", 86400);
        map.put("urgency", 2);
        map.put("oriUrgency", 2);
        map.put("sendMode", 0);
        map.put("receiptMode", 0);
        HashMap<String, Object> map2 = new HashMap<>(8);
        g = map2;
        map2.put("title_loc_key", "");
        map2.put("body_loc_key", "");
        map2.put("notifyIcon", "");
        map2.put("title_loc_args", strArr);
        map2.put("body_loc_args", strArr);
        map2.put("ticker", "");
        map2.put("notifyTitle", "");
        map2.put(MiPushMessage.KEY_CONTENT, "");
        HashMap<String, Object> map3 = new HashMap<>(8);
        h = map3;
        map3.put("icon", "");
        map3.put("color", "");
        map3.put("sound", "");
        map3.put("defaultLightSettings", 1);
        map3.put("lightSettings", iArr);
        map3.put("defaultSound", 1);
        map3.put("defaultVibrateTimings", 1);
        map3.put("vibrateTimings", jArr);
        HashMap<String, Object> map4 = new HashMap<>(8);
        i = map4;
        map4.put("tag", "");
        map4.put("when", "");
        map4.put("localOnly", 1);
        map4.put("badgeSetNum", "");
        map4.put("priority", "");
        map4.put("autoCancel", 1);
        map4.put("visibility", "");
        map4.put("channelId", "");
        HashMap<String, Object> map5 = new HashMap<>(3);
        j = map5;
        map5.put("acn", "");
        map5.put("intentUri", "");
        map5.put("url", "");
        CREATOR = new a();
    }

    public class a implements Parcelable.Creator<RemoteMessage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RemoteMessage[] newArray(int i) {
            return new RemoteMessage[i];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RemoteMessage createFromParcel(Parcel parcel) {
            return new RemoteMessage(parcel);
        }
    }

    public RemoteMessage(Bundle bundle) {
        this.a = a(bundle);
    }

    public static JSONObject a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject("msgContent");
        }
        return null;
    }

    public static JSONObject b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject("notifyDetail");
        }
        return null;
    }

    public static JSONObject c(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject("param");
        }
        return null;
    }

    public static JSONObject d(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject("psContent");
        }
        return null;
    }

    public RemoteMessage(Parcel parcel) {
        this.a = parcel.readBundle();
        this.b = (Notification) parcel.readSerializable();
    }

    public static JSONObject b(Bundle bundle) {
        try {
            return new JSONObject(com.huawei.hms.push.a.a(bundle.getByteArray("message_body")));
        } catch (JSONException unused) {
            HMSLog.w("RemoteMessage", "JSONException:parse message body failed.");
            return null;
        }
    }

    private Bundle a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        JSONObject jSONObjectB = b(bundle);
        JSONObject jSONObjectA = a(jSONObjectB);
        String string = JsonUtil.getString(jSONObjectA, "data", null);
        bundle2.putString("analyticInfo", JsonUtil.getString(jSONObjectA, "analyticInfo", null));
        bundle2.putString("device_token", bundle.getString("device_token"));
        JSONObject jSONObjectD = d(jSONObjectA);
        JSONObject jSONObjectB2 = b(jSONObjectD);
        JSONObject jSONObjectC = c(jSONObjectD);
        if (bundle.getInt("inputType") == 1 && c.a(jSONObjectA, jSONObjectD, string)) {
            bundle2.putString("data", com.huawei.hms.push.a.a(bundle.getByteArray("message_body")));
            return bundle2;
        }
        String string2 = bundle.getString("to");
        String string3 = bundle.getString(PushMessageHelper.MESSAGE_TYPE);
        String string4 = JsonUtil.getString(jSONObjectA, "msgId", null);
        bundle2.putString("to", string2);
        bundle2.putString("data", string);
        bundle2.putString("msgId", string4);
        bundle2.putString(PushMessageHelper.MESSAGE_TYPE, string3);
        JsonUtil.transferJsonObjectToBundle(jSONObjectB, bundle2, f);
        bundle2.putBundle("notification", a(jSONObjectB, jSONObjectA, jSONObjectD, jSONObjectB2, jSONObjectC));
        return bundle2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeBundle(this.a);
        parcel.writeSerializable(this.b);
    }

    private Bundle a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5) {
        Bundle bundle = new Bundle();
        JsonUtil.transferJsonObjectToBundle(jSONObject3, bundle, g);
        JsonUtil.transferJsonObjectToBundle(jSONObject4, bundle, h);
        JsonUtil.transferJsonObjectToBundle(jSONObject, bundle, i);
        JsonUtil.transferJsonObjectToBundle(jSONObject5, bundle, j);
        bundle.putInt(MiPushMessage.KEY_NOTIFY_ID, JsonUtil.getInt(jSONObject2, MiPushMessage.KEY_NOTIFY_ID, 0));
        return bundle;
    }
}
