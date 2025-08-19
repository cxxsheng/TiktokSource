package com.huawei.hms.opendevice;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.Util;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class m {

    public enum b {
        MOBILE(ProfileManager.VERSION),
        PC("2"),
        TABLET("3"),
        TV("4"),
        SOUNDBOX("5"),
        GLASS("6"),
        WATCH("7"),
        VEHICLE("8"),
        OFFICE_DEVICE(GeckoXAdapter.DEFAULT_BUCKET_ID),
        IOT_DEVICES("10"),
        HEALTHY("11"),
        ENTERTAINMENT("12"),
        TRANSPORT_DEVICES("13");

        public String a;

        public String a() {
            return this.a;
        }

        b(String str) {
            this.a = str;
        }
    }

    /* loaded from: classes37.dex */
    public enum c {
        IOS("ios"),
        ANDROID("android"),
        HARMONY("harmony"),
        WINDOWS("windows"),
        EMBED("embed"),
        OTHERS("others");

        public String a;

        public String a() {
            return this.a;
        }

        c(String str) {
            this.a = str;
        }
    }

    public class a extends TransmitThread {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_huawei_hms_opendevice_m$a_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void com_huawei_hms_opendevice_m$a_fork_by_async_run() throws Throwable {
            if (!d.b()) {
                HMSLog.d("ReportAaidToken", "Not HW Phone.");
                return;
            }
            if (m.b(this.a)) {
                return;
            }
            String strA = com.huawei.hms.opendevice.b.a(this.a);
            if (TextUtils.isEmpty(strA)) {
                HMSLog.w("ReportAaidToken", "AAID is empty.");
                return;
            }
            if (!m.d(this.a, strA, this.b)) {
                HMSLog.d("ReportAaidToken", "This time need not report.");
                return;
            }
            String string = AGConnectServicesConfig.fromContext(this.a).getString("region");
            if (TextUtils.isEmpty(string)) {
                HMSLog.i("ReportAaidToken", "The data storage region is empty.");
                return;
            }
            String strA2 = k.a(this.a, "com.huawei.hms.opendevicesdk", "ROOT", null, string);
            if (TextUtils.isEmpty(strA2)) {
                return;
            }
            String strC = m.c(this.a, strA, this.b);
            Context context = this.a;
            new StringBuilder();
            m.b(this.a, g.a(context, O.C(strA2, "/rest/appdata/v1/aaid/report"), strC, (Map<String, String>) null), strA, this.b);
        }

        public a(Context context, String str) {
            this.a = context;
            this.b = str;
        }
    }

    public static boolean b(Context context) {
        int packageVersionCode = new PackageManagerHelper(context).getPackageVersionCode("com.huawei.android.pushagent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NC version code: ");
        sb.append(packageVersionCode);
        HMSLog.d("ReportAaidToken", StringBuilderCache.release(sb));
        if (90101400 <= packageVersionCode) {
            if (packageVersionCode < 100000000 || packageVersionCode >= 100001301) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void a(Context context, String str) {
        new a(context, str).start();
    }

    public static boolean d(Context context, String str, String str2) {
        i iVarA = i.a(context);
        if (!iVarA.containsKey("reportAaidAndToken")) {
            HMSLog.d("ReportAaidToken", "It hasn't been reported, this time needs report.");
            return true;
        }
        if (TextUtils.isEmpty(iVarA.getString("reportAaidAndToken"))) {
            HMSLog.w("ReportAaidToken", "It has been reported, but report value is empty, this time needs report.");
            return true;
        }
        new StringBuilder();
        return !r2.equals(n.a(O.C(str2, str), "SHA-256"));
    }

    public static String c(Context context, String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("timezone", TimeZone.getDefault().getID());
            jSONObject2.put("country", SystemUtils.getLocalCountry());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("agent_version", new PackageManagerHelper(context).getPackageVersionName("com.huawei.android.pushagent"));
            jSONObject3.put("hms_version", String.valueOf(Util.getHmsVersion(context)));
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("dev_type", b.MOBILE.a());
            jSONObject4.put("dev_sub_type", "phone");
            jSONObject4.put("os_type", c.ANDROID.a());
            jSONObject4.put("os_version", String.valueOf(HwBuildEx.VERSION.EMUI_SDK_INT));
            jSONObject.put("id", UUID.randomUUID().toString());
            jSONObject.put("global", jSONObject2);
            jSONObject.put("push_agent", jSONObject3);
            jSONObject.put("hardware", jSONObject4);
            jSONObject.put("aaid", str);
            jSONObject.put("token", str2);
            jSONObject.put(Constants.APP_ID, AGConnectServicesConfig.fromContext(context).getString("client/app_id"));
            jSONObject.put("region", AGConnectServicesConfig.fromContext(context).getString("region"));
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException unused) {
            HMSLog.e("ReportAaidToken", "Catch JSONException.");
            return null;
        }
    }

    public static void b(Context context, String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            HMSLog.e("ReportAaidToken", "Https response is empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("ret", 256);
            if (iOptInt == 0) {
                if (i.a(context).saveString("reportAaidAndToken", n.a(str3 + str2, "SHA-256"))) {
                    str4 = "and save success.";
                } else {
                    str4 = "but save failure.";
                }
                HMSLog.d("ReportAaidToken", "Report success ".concat(str4));
                return;
            }
            HMSLog.e("ReportAaidToken", "Https response body's ret code: " + iOptInt + ", error message: " + jSONObject.optString("msg"));
        } catch (JSONException unused) {
            HMSLog.e("ReportAaidToken", "Has JSONException.");
        } catch (Exception unused2) {
            HMSLog.e("ReportAaidToken", "Exception occur.");
        }
    }
}
