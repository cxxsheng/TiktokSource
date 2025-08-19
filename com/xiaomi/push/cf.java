package com.xiaomi.push;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class cf {
    public static Context a;

    /* renamed from: a, reason: collision with other field name */
    public static a f287a;

    /* renamed from: a, reason: collision with other field name */
    public static cf f288a;
    public static String c;
    public static String d;

    /* renamed from: a, reason: collision with other field name */
    public long f290a;

    /* renamed from: a, reason: collision with other field name */
    public ce f291a;

    /* renamed from: a, reason: collision with other field name */
    public b f292a;

    /* renamed from: a, reason: collision with other field name */
    public String f293a;

    /* renamed from: a, reason: collision with other field name */
    public final Map<String, cc> f294a;

    /* renamed from: b, reason: collision with other field name */
    public final long f295b;

    /* renamed from: b, reason: collision with other field name */
    public String f296b;

    /* renamed from: c, reason: collision with other field name */
    public long f297c;
    public static final Map<String, cb> b = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    public static boolean f289a = false;

    public interface a {
        cf a(Context context, ce ceVar, b bVar, String str);
    }

    public interface b {
        String a(String str);
    }

    private String f() {
        return "host_fallbacks";
    }

    public String b() {
        return "resolver.msg.xiaomi.net";
    }

    public static synchronized cf a() {
        cf cfVar;
        cfVar = f288a;
        if (cfVar == null) {
            throw new IllegalStateException("the host manager is not initialized yet.");
        }
        return cfVar;
    }

    public static synchronized void a(Context context, ce ceVar, b bVar, String str, String str2, String str3) {
        Context applicationContext = context.getApplicationContext();
        a = applicationContext;
        if (applicationContext == null) {
            a = context;
        }
        if (f288a == null) {
            a aVar = f287a;
            if (aVar == null) {
                f288a = new cf(context, ceVar, bVar, str, str2, str3);
            } else {
                f288a = aVar.a(context, ceVar, bVar, str);
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m1301a() {
        if (a == null) {
            return "unknown";
        }
        try {
            au auVarM1218a = at.m1218a();
            if (auVarM1218a == null) {
                return "unknown";
            }
            if (auVarM1218a.a() == 1) {
                return "WIFI-UNKNOWN";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(auVarM1218a.m1228a());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(auVarM1218a.m1230b());
            return StringBuilderCache.release(sb);
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public cb a(String str, boolean z) {
        cb cbVarE;
        com.xiaomi.channel.commonutils.logger.b.b("HostManager", "-->getFallbacksByHost(): host=", str, ", fetchRemoteIfNeed=", Boolean.valueOf(z));
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        if (!this.f291a.a(str)) {
            return null;
        }
        cb cbVarC = c(str);
        return (cbVarC == null || !cbVarC.b()) ? (z && at.m1225a(a) && (cbVarE = e(str)) != null) ? cbVarE : new cb(str, cbVarC) { // from class: com.xiaomi.push.cf.2
            public cb a;
            public final /* synthetic */ cb b;

            @Override // com.xiaomi.push.cb
            public boolean b() {
                return false;
            }

            @Override // com.xiaomi.push.cb
            public synchronized ArrayList<String> a(boolean z2) {
                ArrayList<String> arrayList;
                arrayList = new ArrayList<>();
                cb cbVar = this.a;
                if (cbVar != null) {
                    arrayList.addAll(cbVar.a(true));
                }
                Map<String, cb> map = cf.b;
                synchronized (map) {
                    cb cbVar2 = map.get(((cb) this).f284b);
                    if (cbVar2 != null) {
                        Iterator<String> it = cbVar2.a(true).iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            if (arrayList.indexOf(next) == -1) {
                                arrayList.add(next);
                            }
                        }
                        arrayList.remove(((cb) this).f284b);
                        arrayList.add(((cb) this).f284b);
                    }
                }
                return arrayList;
            }

            @Override // com.xiaomi.push.cb
            public synchronized void a(String str2, ca caVar) {
                cb cbVar = this.a;
                if (cbVar != null) {
                    cbVar.a(str2, caVar);
                }
            }

            {
                this.b = cbVarC;
                this.a = cbVarC;
                ((cb) this).f284b = ((cb) this).f284b;
                if (cbVarC != null) {
                    this.f = cbVarC.f;
                }
            }
        } : cbVarC;
    }

    public static void a(String str, String str2) {
        Map<String, cb> map = b;
        cb cbVar = map.get(str);
        synchronized (map) {
            if (cbVar == null) {
                cb cbVar2 = new cb(str);
                cbVar2.a(604800000L);
                cbVar2.m1294a(str2);
                map.put(str, cbVar2);
            } else {
                cbVar.m1294a(str2);
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private byte[] m1302a() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(a.getPackageName());
        sb.append("_key_salt");
        return az.m1236a(StringBuilderCache.release(sb));
    }

    public static String a(String str) throws UnsupportedEncodingException {
        try {
            int length = str.length();
            byte[] bytes = str.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                byte b2 = bytes[i];
                int i2 = b2 & 240;
                if (i2 != 240) {
                    bytes[i] = (byte) (((b2 & 15) ^ ((byte) (((b2 >> 4) + length) & 15))) | i2);
                }
            }
            return new String(bytes);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1305a() {
        synchronized (this.f294a) {
            this.f294a.clear();
        }
    }

    private String g() {
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(a.getPackageManager(), a.getPackageName(), 16384);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName;
            }
            return "0";
        } catch (Exception unused) {
            return "0";
        }
    }

    public String e() {
        if ("com.xiaomi.xmsf".equals(c)) {
            return c;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c);
        sb.append(":pushservice");
        return StringBuilderCache.release(sb);
    }

    /* renamed from: a, reason: collision with other method in class */
    public JSONObject m1304a() {
        JSONObject jSONObject;
        synchronized (this.f294a) {
            jSONObject = new JSONObject();
            jSONObject.put(MicroConstants.Key.VERSION, 2);
            JSONArray jSONArray = new JSONArray();
            Iterator<cc> it = this.f294a.values().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m1298a());
            }
            jSONObject.put("data", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator<cb> it2 = b.values().iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next().m1293a());
            }
            jSONObject.put("reserved", jSONArray2);
        }
        return jSONObject;
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m1308b() {
        ArrayList<String> arrayList;
        synchronized (this.f294a) {
            m1307a();
            arrayList = new ArrayList<>(this.f294a.keySet());
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                cc ccVar = this.f294a.get(arrayList.get(size));
                if (ccVar != null && ccVar.a() != null) {
                    arrayList.remove(size);
                }
            }
        }
        ArrayList<cb> arrayListA = a(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayListA.get(i) != null) {
                a(arrayList.get(i), arrayListA.get(i));
            }
        }
    }

    public String c() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f294a) {
            for (Map.Entry<String, cc> entry : this.f294a.entrySet()) {
                sb.append(entry.getKey());
                sb.append(":\n");
                sb.append(entry.getValue().toString());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    /* renamed from: d, reason: collision with other method in class */
    public void m1311d() {
        String str;
        String strE = e();
        try {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(a), strE);
            if (file.exists()) {
                boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Delete old host fallbacks file ");
                sb.append(strE);
                if (!zCom_ss_android_ugc_aweme_lancet_FileLancet_delete) {
                    str = " failed.";
                } else {
                    str = " successful.";
                }
                sb.append(str);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Old host fallbacks file ");
            sb2.append(strE);
            sb2.append(" does not exist.");
            com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb2));
        } catch (Exception e) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Delete old host fallbacks file ");
            sb3.append(strE);
            sb3.append(" error: ");
            sb3.append(e.getMessage());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb3));
        }
    }

    /* renamed from: e, reason: collision with other method in class */
    public void m1312e() {
        String next;
        synchronized (this.f294a) {
            Iterator<cc> it = this.f294a.values().iterator();
            while (it.hasNext()) {
                it.next().a(true);
            }
            while (true) {
                Iterator<String> it2 = this.f294a.keySet().iterator();
                while (it2.hasNext()) {
                    next = it2.next();
                    if (this.f294a.get(next).m1297a().isEmpty()) {
                        break;
                    }
                }
                this.f294a.remove(next);
            }
        }
    }

    /* renamed from: c, reason: collision with other method in class */
    public void m1310c() {
        FileOutputStream fileOutputStreamOpenFileOutput;
        Closeable closeable;
        BufferedOutputStream bufferedOutputStream;
        synchronized (this.f294a) {
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                try {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(m1304a());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("persist host fallbacks = ");
                    sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb));
                    if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                        fileOutputStreamOpenFileOutput = a.openFileOutput(f(), 0);
                        try {
                            bufferedOutputStream = new BufferedOutputStream(fileOutputStreamOpenFileOutput);
                            try {
                                bufferedOutputStream.write(h.b(m1302a(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(StandardCharsets.UTF_8)));
                                bufferedOutputStream.flush();
                                bufferedOutputStream2 = bufferedOutputStream;
                            } catch (Exception e) {
                                e = e;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("persist bucket failure: ");
                                sb2.append(e.getMessage());
                                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
                                v.a(bufferedOutputStream);
                                v.a(fileOutputStreamOpenFileOutput);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            bufferedOutputStream = null;
                        } catch (Throwable th) {
                            th = th;
                            closeable = null;
                            v.a(closeable);
                            v.a(fileOutputStreamOpenFileOutput);
                            throw th;
                        }
                    } else {
                        fileOutputStreamOpenFileOutput = null;
                    }
                    v.a(bufferedOutputStream2);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
                fileOutputStreamOpenFileOutput = null;
                bufferedOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStreamOpenFileOutput = null;
                closeable = null;
            }
            v.a(fileOutputStreamOpenFileOutput);
        }
    }

    public String d() {
        BufferedInputStream bufferedInputStream;
        FileInputStream fileInputStream;
        try {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(a), f());
            if (file.isFile()) {
                fileInputStream = new FileInputStream(file);
                try {
                    bufferedInputStream = new BufferedInputStream(fileInputStream);
                    try {
                        String str = new String(h.a(m1302a(), v.a((InputStream) bufferedInputStream)), StandardCharsets.UTF_8);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load host fallbacks = ");
                        sb.append(str);
                        com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb));
                        return str;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("load host exception ");
                            sb2.append(th.getMessage());
                            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
                            return null;
                        } finally {
                            v.a((Closeable) bufferedInputStream);
                            v.a((Closeable) fileInputStream);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = null;
                }
            } else {
                v.a((Closeable) null);
                v.a((Closeable) null);
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream = null;
            fileInputStream = null;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1307a() {
        synchronized (this.f294a) {
            if (f289a) {
                return true;
            }
            f289a = true;
            this.f294a.clear();
            try {
                String strD = d();
                if (!TextUtils.isEmpty(strD)) {
                    m1309b(strD);
                    com.xiaomi.channel.commonutils.logger.b.b("loading the new hosts succeed");
                    return true;
                }
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load bucket failure: ");
                sb.append(th.getMessage());
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            }
            return false;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1306a(String str) {
        this.f296b = str;
    }

    public cb b(String str) {
        return a(str, true);
    }

    public cb d(String str) {
        cb cbVar;
        Map<String, cb> map = b;
        synchronized (map) {
            cbVar = map.get(str);
        }
        return cbVar;
    }

    public static synchronized void a(a aVar) {
        f287a = aVar;
        f288a = null;
    }

    public cb c(String str) {
        cc ccVar;
        cb cbVarA;
        synchronized (this.f294a) {
            m1307a();
            ccVar = this.f294a.get(str);
        }
        if (ccVar != null && (cbVarA = ccVar.a()) != null) {
            return cbVarA;
        }
        return null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public cb m1303a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return a(new URL(str).getHost(), true);
        }
        throw new IllegalArgumentException("the url is empty");
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m1309b(String str) {
        synchronized (this.f294a) {
            this.f294a.clear();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(MicroConstants.Key.VERSION) == 2) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        cc ccVar = new cc();
                        ccVar.a(jSONArrayOptJSONArray.getJSONObject(i));
                        this.f294a.put(ccVar.m1296a(), ccVar);
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("reserved");
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i2);
                        String strOptString = jSONObject2.optString("host");
                        if (!TextUtils.isEmpty(strOptString)) {
                            try {
                                cb cbVar = new cb(strOptString);
                                cbVar.a(jSONObject2);
                                b.put(cbVar.f284b, cbVar);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("load local reserved host for ");
                                sb.append(cbVar.f284b);
                                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                            } catch (JSONException unused) {
                                com.xiaomi.channel.commonutils.logger.b.m1119a("parse reserved host fail.");
                            }
                        }
                    }
                }
            } else {
                throw new JSONException("Bad version");
            }
        }
    }

    public cb e(String str) {
        if (System.currentTimeMillis() - this.f297c > this.f290a * 60 * 1000) {
            this.f297c = System.currentTimeMillis();
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(str);
            cb cbVar = a(arrayList).get(0);
            if (cbVar != null) {
                this.f290a = 0L;
                return cbVar;
            }
            long j = this.f290a;
            if (j < 15) {
                this.f290a = j + 1;
                return null;
            }
            return null;
        }
        return null;
    }

    private ArrayList<cb> a(ArrayList<String> arrayList) {
        String str;
        long j;
        m1312e();
        synchronized (this.f294a) {
            m1307a();
            for (String str2 : this.f294a.keySet()) {
                if (!arrayList.contains(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        Map<String, cb> map = b;
        synchronized (map) {
            for (Object obj : map.values().toArray()) {
                cb cbVar = (cb) obj;
                if (!cbVar.b()) {
                    b.remove(cbVar.f284b);
                }
            }
        }
        if (!arrayList.contains(b())) {
            arrayList.add(b());
        }
        ArrayList<cb> arrayList2 = new ArrayList<>(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(null);
        }
        try {
            if (at.d(a)) {
                str = "wifi";
            } else {
                str = "wap";
            }
            String strA = a(arrayList, str, this.f293a, true);
            if (!TextUtils.isEmpty(strA)) {
                JSONObject jSONObject = new JSONObject(strA);
                com.xiaomi.channel.commonutils.logger.b.b(strA);
                if ("OK".equalsIgnoreCase(JSONObjectProtectorUtils.getString(jSONObject, "S"))) {
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "R");
                    String string = JSONObjectProtectorUtils.getString(jSONObject2, "province");
                    String string2 = JSONObjectProtectorUtils.getString(jSONObject2, "city");
                    String string3 = JSONObjectProtectorUtils.getString(jSONObject2, "isp");
                    String string4 = JSONObjectProtectorUtils.getString(jSONObject2, "ip");
                    String string5 = JSONObjectProtectorUtils.getString(jSONObject2, "country");
                    JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get bucket: net=");
                    sb.append(string3);
                    sb.append(", hosts=");
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                    com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        String str3 = arrayList.get(i2);
                        JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray(str3);
                        if (jSONArrayOptJSONArray == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("no bucket found for ");
                            sb2.append(str3);
                            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
                        } else {
                            cb cbVar2 = new cb(str3);
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                                String string6 = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i3);
                                if (!TextUtils.isEmpty(string6)) {
                                    cbVar2.a(new ci(string6, jSONArrayOptJSONArray.length() - i3));
                                }
                            }
                            arrayList2.set(i2, cbVar2);
                            cbVar2.g = string5;
                            cbVar2.c = string;
                            cbVar2.e = string3;
                            cbVar2.f = string4;
                            cbVar2.d = string2;
                            if (jSONObject2.has("stat-percent")) {
                                cbVar2.a(JSONObjectProtectorUtils.getDouble(jSONObject2, "stat-percent"));
                            }
                            if (jSONObject2.has("stat-domain")) {
                                cbVar2.b(JSONObjectProtectorUtils.getString(jSONObject2, "stat-domain"));
                            }
                            if (jSONObject2.has("ttl")) {
                                cbVar2.a(JSONObjectProtectorUtils.getInt(jSONObject2, "ttl") * 1000);
                            }
                            m1306a(cbVar2.a());
                        }
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("reserved");
                    if (jSONObjectOptJSONObject != null) {
                        if (jSONObject2.has("reserved-ttl")) {
                            j = JSONObjectProtectorUtils.getInt(jSONObject2, "reserved-ttl") * 1000;
                        } else {
                            j = 604800000;
                        }
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(next);
                            if (jSONArrayOptJSONArray2 == null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("no bucket found for ");
                                sb3.append(next);
                                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb3));
                            } else {
                                cb cbVar3 = new cb(next);
                                cbVar3.a(j);
                                for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                                    String string7 = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i4);
                                    if (!TextUtils.isEmpty(string7)) {
                                        cbVar3.a(new ci(string7, jSONArrayOptJSONArray2.length() - i4));
                                    }
                                }
                                Map<String, cb> map2 = b;
                                synchronized (map2) {
                                    if (this.f291a.a(next)) {
                                        map2.put(next, cbVar3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("failed to get bucket " + e.getMessage());
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            cb cbVar4 = arrayList2.get(i5);
            if (cbVar4 != null) {
                a(arrayList.get(i5), cbVar4);
            }
        }
        m1310c();
        return arrayList2;
    }

    public void a(String str, cb cbVar) {
        if (!TextUtils.isEmpty(str) && cbVar != null) {
            if (this.f291a.a(str)) {
                synchronized (this.f294a) {
                    m1307a();
                    if (this.f294a.containsKey(str)) {
                        this.f294a.get(str).a(cbVar);
                    } else {
                        cc ccVar = new cc(str);
                        ccVar.a(cbVar);
                        this.f294a.put(str, ccVar);
                    }
                }
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the argument is invalid ");
        sb.append(str);
        sb.append(", ");
        sb.append(cbVar);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public cf(Context context, ce ceVar, b bVar, String str) {
        this(context, ceVar, bVar, str, null, null);
    }

    public String a(ArrayList<String> arrayList, String str, String str2, boolean z) throws IOException {
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new aq("type", str));
        if (str.equals("wap")) {
            arrayList3.add(new aq("conpt", a(at.m1221a(a))));
        }
        if (z) {
            arrayList3.add(new aq("reserved", ProfileManager.VERSION));
        }
        arrayList3.add(new aq(UserBox.TYPE, str2));
        arrayList3.add(new aq("list", ba.a(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP)));
        arrayList3.add(new aq("countrycode", com.xiaomi.push.service.b.a(a).b()));
        arrayList3.add(new aq("push_sdk_vc", String.valueOf(BuildConfig.VERSION_CODE)));
        String strB = b();
        cb cbVarC = c(strB);
        String str3 = String.format(Locale.US, "https://%1$s/gslb/?ver=5.0", strB);
        if (cbVarC == null) {
            arrayList2.add(str3);
            Map<String, cb> map = b;
            synchronized (map) {
                cb cbVar = map.get(strB);
                if (cbVar != null) {
                    Iterator<String> it = cbVar.a(true).iterator();
                    while (it.hasNext()) {
                        arrayList2.add(String.format(Locale.US, "https://%1$s/gslb/?ver=5.0", it.next()));
                    }
                }
            }
        } else {
            arrayList2 = cbVarC.a(str3);
        }
        Iterator<String> it2 = arrayList2.iterator();
        IOException e = null;
        while (it2.hasNext()) {
            Uri.Builder builderBuildUpon = Uri.parse(it2.next()).buildUpon();
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                as asVar = (as) it3.next();
                builderBuildUpon.appendQueryParameter(asVar.a(), asVar.b());
            }
            try {
                b bVar = this.f292a;
                if (bVar == null) {
                    return at.a(a, new URL(builderBuildUpon.toString()));
                }
                return bVar.a(builderBuildUpon.toString());
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (e == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network exception: ");
        sb.append(e.getMessage());
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        throw e;
    }

    public cf(Context context, ce ceVar, b bVar, String str, String str2, String str3) {
        this.f294a = new HashMap();
        this.f293a = "0";
        this.f290a = 0L;
        this.f295b = 15L;
        this.f297c = 0L;
        this.f296b = "isp_prov_city_country_ip";
        this.f292a = bVar;
        if (ceVar == null) {
            this.f291a = new ce() { // from class: com.xiaomi.push.cf.1
                @Override // com.xiaomi.push.ce
                public boolean a(String str4) {
                    return true;
                }
            };
        } else {
            this.f291a = ceVar;
        }
        this.f293a = str;
        c = str2 == null ? context.getPackageName() : str2;
        d = str3 == null ? g() : str3;
    }
}
