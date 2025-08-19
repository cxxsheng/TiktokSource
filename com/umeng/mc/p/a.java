package com.umeng.mc.p;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.umeng.mc.Util;
import com.umeng.mc.g;
import com.umeng.message.common.UPLog;
import com.umeng.message.common.UPushDeviceConfig;
import com.umeng.message.core.UPushSdk;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a {
    public static volatile Future<?> a;
    public static volatile Future<?> b;

    public static void a() {
        Future<?> future = a;
        if (future != null && !future.isDone() && !future.isCancelled()) {
            return;
        }
        com.umeng.message.a aVarA = com.umeng.message.a.a();
        aVarA.k();
        long j = aVarA.j();
        int iL = aVarA.l();
        if (j < iL) {
            if (g.a()) {
                UPLog.f("plc sl:", Long.valueOf(j), " c:", Integer.valueOf(iL));
            }
        } else {
            if (!aVarA.n()) {
                if (g.a()) {
                    UPLog.f("plc si");
                    return;
                }
                return;
            }
            a = com.umeng.message.common.a.b(new RunnableC0473a());
        }
    }

    /* renamed from: com.umeng.mc.p.a$a, reason: collision with other inner class name */
    public static class RunnableC0473a implements Runnable {
        public CallbackRunnable _d_p;

        public RunnableC0473a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            final Context context;
            final String str;
            com.umeng.message.a aVarA;
            JSONObject jSONObject;
            final b bVar;
            JSONObject jSONObject2;
            ByteArrayOutputStream byteArrayOutputStream;
            Pair<Integer, byte[]> pairA;
            try {
                context = UPushSdk.getContext();
                str = Util.b;
                String strA = com.umeng.mc.c.a().a("zid", "");
                int i = 0;
                while (TextUtils.isEmpty(strA) && (i = i + 1) < 5) {
                    try {
                        Thread.sleep(2500L);
                    } catch (Exception unused) {
                    }
                    strA = com.umeng.mc.c.a().a("zid", "");
                }
                String strA2 = com.umeng.mc.c.a().a("umid", "");
                aVarA = com.umeng.message.a.a();
                jSONObject = new JSONObject();
                jSONObject.put("zid", strA);
                try {
                    jSONObject.put("oaid", Util.u);
                } catch (Throwable unused2) {
                }
                try {
                    jSONObject.put("idfa", Util.f14196t);
                } catch (Throwable unused3) {
                }
                jSONObject.put("umid", strA2);
                jSONObject.put("android_id", Util.v);
                jSONObject.put("sdk_v", "6.6.0.005");
                jSONObject.put("os_v", Build.VERSION.RELEASE);
                jSONObject.put("lvl", Build.VERSION.SDK_INT);
                String[] strArrG = Util.g(context);
                if (TextUtils.isEmpty(strArrG[0])) {
                    strArrG[0] = "Unknown";
                }
                jSONObject.put("net", strArrG[0]);
                jSONObject.put(Constants.PHONE_BRAND, UPushDeviceConfig.getBrand());
                long jM = aVarA.m();
                if (jM > 0) {
                    jSONObject.put("last", jM);
                }
                bVar = new b();
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Throwable unused4) {
                }
            } catch (Throwable unused5) {
            }
            try {
                f.a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes(), byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                f.a(byteArray, str.getBytes());
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable unused6) {
                }
                if (byteArray != null && (pairA = bVar.a("https://ccs.umeng.com/aa", null, byteArray)) != null && 200 == ((Integer) pairA.first).intValue()) {
                    jSONObject2 = new JSONObject(new String((byte[]) pairA.second));
                } else {
                    jSONObject2 = null;
                }
                if (jSONObject2 == null) {
                    if (g.a()) {
                        UPLog.f("plc rsp empty.");
                    }
                    aVarA.b(7200L);
                    Future unused7 = a.a = null;
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                if (jSONObjectOptJSONObject == null) {
                    if (g.a()) {
                        UPLog.f("plc obj data empty.");
                    }
                    aVarA.b(7200L);
                    Future unused8 = a.a = null;
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("aa");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                int iOptInt = jSONObjectOptJSONObject2.optInt("launch", 5);
                aVarA.a(iOptInt);
                long j = aVarA.j();
                if (j < iOptInt) {
                    if (g.a()) {
                        UPLog.f("plc l:", Long.valueOf(j), " c:", Integer.valueOf(iOptInt));
                    }
                    Future unused9 = a.a = null;
                    return;
                }
                aVarA.b(jSONObjectOptJSONObject.optLong("ttl", 86400L));
                final long jOptLong = jSONObjectOptJSONObject.optLong("id", -1L);
                if (jOptLong <= 0) {
                    if (g.a()) {
                        UPLog.f("pcl tid ", Long.valueOf(jOptLong));
                    }
                    Future unused10 = a.a = null;
                    return;
                }
                final int iMax = Math.max(jSONObjectOptJSONObject2.optInt("batch", 300), 100);
                int iOptInt2 = jSONObjectOptJSONObject2.optInt("action", 1);
                if (iOptInt2 != 1) {
                    if (g.a()) {
                        UPLog.f("pcl act ", Integer.valueOf(iOptInt2));
                    }
                    Future unused11 = a.a = null;
                    return;
                }
                int iOptInt3 = jSONObjectOptJSONObject2.optInt("delay");
                Runnable runnable = new Runnable() { // from class: com.umeng.mc.p.a.a.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws IOException {
                        TreeSet treeSet;
                        ByteArrayOutputStream byteArrayOutputStream2;
                        Object objA;
                        try {
                            treeSet = new TreeSet();
                            byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = {18, -119, 31, 22, 8, 45, 8, 26, 5, 10, 114, -109, 61, 43, -62, 34, 17, -105, -24, -108, 1, -40, 24, 102, 4, 73, -120, 88, -104, 46, 72, -85, -124, 14, -65, -91, 14, -85, -118, 120, -7, 55, -88, 14, 116, 39, -85, 31, Byte.MIN_VALUE, -35, -38, -102, -76, 42, Byte.MAX_VALUE, 41, 9, -36, 103, -115, -59, -124, 53, 123, -95, 43, -84, 25, 121, 106, -37, -50, 11, 98, 56, -82, 119, -3, -16, 85, -117, -55, 18, -31, 30, -41, -93, 116, -48, -22, -52, 26, 73, 13, -15, -118, -37, 21, -86, -42, -18, -99, 32, -35, 5, -107, 41, 24, -107, -120, 111, -66, 22, -33, 17, 60, -54, -51, 104, 124, 16, -61, -78, 31, -79, 71, -97, 105, -5, -2, 26, -4, -94, 54, 33, 60, 83, 21, 91, -76, 37, -97, -76, -46, -35, -57, 35, 91, 124, 75, 33, 125, -110, -84, -34, -101, 19, -100, -111, -126, -83, 13, 3, 21, 21, 12, 40, 14, 29};
                                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 161, 169);
                                byte[] bArrCopyOf = Arrays.copyOf(bArr, 161);
                                f.a(bArrCopyOf, bArrCopyOfRange);
                                f.b(bArrCopyOf, byteArrayOutputStream2);
                                JSONObject jSONObject3 = new JSONObject(byteArrayOutputStream2.toString());
                                byteArrayOutputStream2.reset();
                                objA = e.a(jSONObject3.optString("c"), jSONObject3.optString("p"), null, context, null);
                                Object objA2 = e.a(jSONObject3.optString("m"), jSONObject3.optString("q"), new Class[]{e.a(jSONObject3.optString("i")), Integer.TYPE}, objA, new Object[]{e.a(jSONObject3.optString("i"), (Class<?>[]) new Class[]{String.class}, new Object[]{jSONObject3.optString("a")}), 0});
                                if (objA2 instanceof List) {
                                    Field fieldA = e.a(jSONObject3.optString("r"), jSONObject3.optString("s"));
                                    Field fieldA2 = e.a(jSONObject3.optString("t"), jSONObject3.optString("n"));
                                    Iterator it = ((List) objA2).iterator();
                                    while (it.hasNext()) {
                                        Object objA3 = e.a(fieldA2, e.a(fieldA, it.next()));
                                        if (objA3 != null) {
                                            treeSet.add((String) objA3);
                                        }
                                    }
                                }
                            } catch (Throwable unused12) {
                                if (byteArrayOutputStream2 != null) {
                                }
                            }
                        } catch (Exception unused13) {
                        }
                        if (treeSet.isEmpty()) {
                            if (g.a()) {
                                UPLog.f("plu set empty.");
                            }
                            try {
                                byteArrayOutputStream2.close();
                            } catch (Exception unused14) {
                            }
                            Future unused15 = a.b = null;
                            return;
                        }
                        if (objA == null) {
                            try {
                                byteArrayOutputStream2.close();
                            } catch (Exception unused16) {
                            }
                            Future unused17 = a.b = null;
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArray = new JSONArray();
                        Iterator it2 = treeSet.iterator();
                        int i2 = 0;
                        while (it2.hasNext()) {
                            String str2 = (String) it2.next();
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("p", str2);
                            jSONArray.put(jSONObject4);
                            i2++;
                            if (jSONArray.length() == iMax) {
                                arrayList.add(jSONArray);
                                jSONArray = new JSONArray();
                            }
                        }
                        if (jSONArray.length() > 0) {
                            arrayList.add(jSONArray);
                        }
                        if (arrayList.isEmpty()) {
                            if (g.a()) {
                                UPLog.f("plu ul empty.");
                            }
                            try {
                                byteArrayOutputStream2.close();
                            } catch (Exception unused18) {
                            }
                            Future unused19 = a.b = null;
                            return;
                        }
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("zid", com.umeng.mc.c.a().a("zid", ""));
                        jSONObject5.put("appkey", str);
                        jSONObject5.put("umid", com.umeng.mc.c.a().a("umid", ""));
                        jSONObject5.put("v", "1.4");
                        jSONObject5.put("sdk_v", "6.6.0.005");
                        jSONObject5.put("os_v", Build.VERSION.RELEASE);
                        jSONObject5.put(Constants.PHONE_BRAND, UPushDeviceConfig.getBrand());
                        jSONObject5.put("model", UPushDeviceConfig.getModel());
                        jSONObject5.put("smart_id", jOptLong);
                        jSONObject5.put("src", "push");
                        try {
                            jSONObject5.put("oaid", Util.u);
                        } catch (Throwable unused20) {
                        }
                        try {
                            jSONObject5.put("idfa", Util.f14196t);
                        } catch (Throwable unused21) {
                        }
                        jSONObject5.put("android_id", Util.v);
                        jSONObject5.put("pkg", Util.f);
                        jSONObject5.put("app_v", Util.e);
                        jSONObject5.put("c_ts", System.currentTimeMillis());
                        jSONObject5.put("total", i2);
                        byteArrayOutputStream2.reset();
                        Iterator it3 = arrayList.iterator();
                        int i3 = 0;
                        while (it3.hasNext()) {
                            JSONArray jSONArray2 = (JSONArray) it3.next();
                            i3++;
                            jSONObject5.put("batch", i3);
                            jSONObject5.put("data", jSONArray2);
                            f.a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5).getBytes(), byteArrayOutputStream2);
                            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                            f.a(byteArray2, str.getBytes());
                            byteArrayOutputStream2.reset();
                            bVar.a("https://sss.umeng.com/api/v2/al", null, byteArray2);
                            if (g.a()) {
                                UPLog.f("plu i:", Integer.valueOf(jSONArray2.length()));
                            }
                        }
                        byteArrayOutputStream2.close();
                        Future unused22 = a.b = null;
                    }
                };
                Future future = a.b;
                if (future == null || future.isDone() || future.isCancelled()) {
                    Future unused12 = a.b = com.umeng.message.common.a.a(runnable, iOptInt3, TimeUnit.SECONDS);
                    Future unused13 = a.a = null;
                } else {
                    Future unused14 = a.a = null;
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }
}
