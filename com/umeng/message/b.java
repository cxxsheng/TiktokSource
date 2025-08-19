package com.umeng.message;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.umeng.mc.Util;
import com.umeng.mc.c;
import com.umeng.mc.e;
import com.umeng.mc.g;
import com.umeng.message.common.UPLog;
import com.umeng.message.common.UPushDeviceConfig;
import com.umeng.message.core.UPushSdk;
import com.umeng.ut.device.UTDevice;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b implements e.a {
    public static final b a = new b();
    public volatile boolean b;
    public volatile boolean c;

    public static b a() {
        return a;
    }

    private boolean c() {
        return !TextUtils.isEmpty(a.a().f());
    }

    public void b() {
        if (!c()) {
            return;
        }
        final Context context = UPushSdk.getContext();
        if (!Util.isMainProcess(context)) {
            return;
        }
        if (this.b) {
            UPLog.d("Trace", "launch sending, has ignored");
        } else {
            this.b = true;
            com.umeng.message.common.a.a(new Runnable() { // from class: com.umeng.message.b.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        a aVarA = a.a();
                        if (!aVarA.b()) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("p_sdk_v", "6.6.0.005");
                            jSONObject.put("push_switch", UPushDeviceConfig.isNotificationEnabled(context));
                            jSONObject.put("devicetoken", aVarA.f());
                            JSONArray jSONArray = new JSONArray();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("device_token", aVarA.f());
                            jSONArray.put(jSONObject2);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("h", jSONObject);
                            jSONObject3.put("b", jSONArray);
                            e.a(context, 302, b.this, jSONObject3);
                        }
                        com.umeng.message.common.a.a(this, 1L, TimeUnit.DAYS);
                    } catch (Exception unused) {
                        b.this.b = false;
                    }
                }
            }, 10L, TimeUnit.SECONDS);
        }
    }

    private void a(Object obj) {
        if (obj instanceof JSONObject) {
            try {
                boolean zA = com.umeng.mc.c.a().a(((JSONObject) obj).optJSONObject("h"), ((JSONObject) obj).opt("b"), c.b.PR);
                if (zA) {
                    a.a().a(true);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register sent ");
                sb.append(zA);
                String strRelease = StringBuilderCache.release(sb);
                if (g.a()) {
                    UPLog.f(strRelease);
                }
                UPLog.i("Trace", strRelease);
            } catch (Throwable th) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("register failed:");
                sb2.append(th.getMessage());
                UPLog.e("Trace", StringBuilderCache.release(sb2));
            }
        }
        this.c = false;
    }

    private void b(Object obj) {
        if (obj instanceof JSONObject) {
            try {
                boolean zA = com.umeng.mc.c.a().a(((JSONObject) obj).optJSONObject("h"), ((JSONObject) obj).opt("b"), c.b.PL);
                if (zA) {
                    a.a().a(System.currentTimeMillis());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("launch sent ");
                sb.append(zA);
                String strRelease = StringBuilderCache.release(sb);
                if (g.a()) {
                    UPLog.f(strRelease);
                }
                UPLog.i("Trace", strRelease);
            } catch (Throwable th) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("launch failed:");
                sb2.append(th.getMessage());
                UPLog.e("Trace", StringBuilderCache.release(sb2));
            }
        }
        this.b = false;
    }

    public void a(final String str) {
        try {
            if (c()) {
                if (!a.a().g() && !this.c) {
                    this.c = true;
                    final Context context = UPushSdk.getContext();
                    if (Util.isMainProcess(context)) {
                        com.umeng.message.common.a.a(new Runnable() { // from class: com.umeng.message.b.2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() throws JSONException {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("p_sdk_v", "6.6.0.005");
                                    jSONObject.put("push_switch", UPushDeviceConfig.isNotificationEnabled(context));
                                    jSONObject.put("devicetoken", a.a().f());
                                    JSONArray jSONArray = new JSONArray();
                                    JSONObject jSONObject2 = new JSONObject();
                                    try {
                                        if (UTDevice.isNewDid(context)) {
                                            jSONObject2.put("utdid_gen", 1);
                                            String tid = UTDevice.getTid(context);
                                            if (!TextUtils.isEmpty(tid)) {
                                                jSONObject2.put("utdid_rst_id", tid);
                                            }
                                            UTDevice.removeTid(context);
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    jSONObject2.put("old_device_token", str);
                                    jSONObject2.put("device_token", a.a().f());
                                    jSONArray.put(jSONObject2);
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("h", jSONObject);
                                    jSONObject3.put("b", jSONArray);
                                    e.a(context, 301, b.this, jSONObject3);
                                } catch (Exception unused2) {
                                    b.this.c = false;
                                }
                            }
                        });
                    }
                }
            }
        } finally {
            b();
            e.a(UPushSdk.getContext(), 303, this, null);
        }
    }

    @Override // com.umeng.mc.e.a
    public void a(Object obj, int i) {
        if (i == 302) {
            b(obj);
        } else if (i == 301) {
            a(obj);
        } else {
            if (i != 303) {
                return;
            }
            com.umeng.mc.p.a.a();
        }
    }
}
