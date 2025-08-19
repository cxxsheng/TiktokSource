package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public abstract class fn {

    /* renamed from: a, reason: collision with other field name */
    public static final DateFormat f560a;
    public static long b;
    public static String c;

    /* renamed from: a, reason: collision with other field name */
    public long f562a;

    /* renamed from: a, reason: collision with other field name */
    public fr f563a;

    /* renamed from: a, reason: collision with other field name */
    public List<fk> f564a;

    /* renamed from: a, reason: collision with other field name */
    public final Map<String, Object> f565a;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public static final String a = Locale.getDefault().getLanguage().toLowerCase();

    /* renamed from: b, reason: collision with other field name */
    public static String f561b = null;

    /* renamed from: a */
    public abstract String mo1505a();

    public static String q() {
        return a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public fr m1506a() {
        return this.f563a;
    }

    public String k() {
        return this.h;
    }

    public String l() {
        return this.f;
    }

    public String m() {
        return this.g;
    }

    public String n() {
        return this.i;
    }

    public String p() {
        return this.d;
    }

    public fn() {
        this.d = f561b;
        this.f564a = new CopyOnWriteArrayList();
        this.f565a = new HashMap();
        this.f563a = null;
    }

    public synchronized Collection<String> b() {
        if (this.f565a == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(new HashSet(this.f565a.keySet()));
    }

    public String j() {
        if ("ID_NOT_AVAILABLE".equals(this.e)) {
            return null;
        }
        if (this.e == null) {
            this.e = i();
        }
        return this.e;
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        f560a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fw.a(5));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        c = StringBuilderCache.release(sb);
        b = 0L;
    }

    public static synchronized String i() {
        StringBuilder sb;
        sb = StringBuilderCache.get();
        sb.append(c);
        long j = b;
        b = 1 + j;
        sb.append(Long.toString(j));
        return StringBuilderCache.release(sb);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        String str = this.d;
        int iHashCode6 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.e;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.f;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str4 = this.g;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str5 = this.h;
        if (str5 != null) {
            iHashCode5 = str5.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int iHashCode7 = (((((i4 + iHashCode5) * 31) + this.f564a.hashCode()) * 31) + this.f565a.hashCode()) * 31;
        fr frVar = this.f563a;
        if (frVar != null) {
            iHashCode6 = frVar.hashCode();
        }
        return iHashCode7 + iHashCode6;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.d)) {
            bundle.putString("ext_ns", this.d);
        }
        if (!TextUtils.isEmpty(this.g)) {
            bundle.putString("ext_from", this.g);
        }
        if (!TextUtils.isEmpty(this.f)) {
            bundle.putString("ext_to", this.f);
        }
        if (!TextUtils.isEmpty(this.e)) {
            bundle.putString("ext_pkt_id", this.e);
        }
        if (!TextUtils.isEmpty(this.h)) {
            bundle.putString("ext_chid", this.h);
        }
        fr frVar = this.f563a;
        if (frVar != null) {
            bundle.putBundle("ext_ERROR", frVar.a());
        }
        List<fk> list = this.f564a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            Iterator<fk> it = this.f564a.iterator();
            int i = 0;
            while (it.hasNext()) {
                Bundle bundleA = it.next().a();
                if (bundleA != null) {
                    bundleArr[i] = bundleA;
                    i++;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized Collection<fk> m1508a() {
        if (this.f564a == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList(this.f564a));
    }

    public synchronized String o() {
        StringBuilder sb;
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        sb = new StringBuilder();
        Iterator<fk> it = m1508a().iterator();
        while (it.hasNext()) {
            sb.append(it.next().d());
        }
        Map<String, Object> map = this.f565a;
        if (map != null && !map.isEmpty()) {
            sb.append(ax.b("PHByb3BlcnRpZXMgeG1sbnM9Imh0dHA6Ly93d3cuaml2ZXNvZnR3YXJlLmNvbS94bWxucy94bXBwL3Byb3BlcnRpZXMiPg=="));
            for (String str : b()) {
                Object objM1507a = m1507a(str);
                sb.append("<property>");
                sb.append("<name>");
                sb.append(fw.a(str));
                sb.append("</name>");
                sb.append("<value type=\"");
                if (objM1507a instanceof Integer) {
                    sb.append("integer\">");
                    sb.append(objM1507a);
                    sb.append("</value>");
                } else if (objM1507a instanceof Long) {
                    sb.append("long\">");
                    sb.append(objM1507a);
                    sb.append("</value>");
                } else if (objM1507a instanceof Float) {
                    sb.append("float\">");
                    sb.append(objM1507a);
                    sb.append("</value>");
                } else if (objM1507a instanceof Double) {
                    sb.append("double\">");
                    sb.append(objM1507a);
                    sb.append("</value>");
                } else if (objM1507a instanceof Boolean) {
                    sb.append("boolean\">");
                    sb.append(objM1507a);
                    sb.append("</value>");
                } else if (objM1507a instanceof String) {
                    sb.append("string\">");
                    sb.append(fw.a((String) objM1507a));
                    sb.append("</value>");
                } else {
                    ObjectOutputStream objectOutputStream2 = null;
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                            try {
                                try {
                                    objectOutputStream.writeObject(objM1507a);
                                    sb.append("java-object\">");
                                    sb.append(fw.a(byteArrayOutputStream.toByteArray()));
                                    sb.append("</value>");
                                    try {
                                        objectOutputStream.close();
                                    } catch (Exception unused) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    objectOutputStream2 = objectOutputStream;
                                    if (objectOutputStream2 != null) {
                                        try {
                                            objectOutputStream2.close();
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                            throw th;
                                        } catch (Exception unused3) {
                                            throw th;
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Exception e) {
                                e = e;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                if (objectOutputStream != null) {
                                    try {
                                        objectOutputStream.close();
                                    } catch (Exception unused4) {
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                sb.append("</property>");
                            }
                        } catch (Exception e2) {
                            e = e2;
                            objectOutputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        byteArrayOutputStream = null;
                        objectOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        byteArrayOutputStream = null;
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused5) {
                    }
                }
                sb.append("</property>");
            }
            sb.append("</properties>");
        }
        return sb.toString();
    }

    public void o(String str) {
        this.i = str;
    }

    public void a(fr frVar) {
        this.f563a = frVar;
    }

    public void k(String str) {
        this.e = str;
    }

    public void l(String str) {
        this.h = str;
    }

    public void m(String str) {
        this.f = str;
    }

    public void n(String str) {
        this.g = str;
    }

    public fk a(String str) {
        return a(str, null);
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized Object m1507a(String str) {
        Map<String, Object> map = this.f565a;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public void a(fk fkVar) {
        this.f564a.add(fkVar);
    }

    public fn(Bundle bundle) {
        this.d = f561b;
        this.f564a = new CopyOnWriteArrayList();
        this.f565a = new HashMap();
        this.f563a = null;
        this.f = bundle.getString("ext_to");
        this.g = bundle.getString("ext_from");
        this.h = bundle.getString("ext_chid");
        this.e = bundle.getString("ext_pkt_id");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f564a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                fk fkVarA = fk.a((Bundle) parcelable);
                if (fkVarA != null) {
                    this.f564a.add(fkVarA);
                }
            }
        }
        Bundle bundle2 = bundle.getBundle("ext_ERROR");
        if (bundle2 != null) {
            this.f563a = new fr(bundle2);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        fn fnVar = (fn) obj;
        fr frVar = this.f563a;
        if (frVar != null) {
            if (!frVar.equals(fnVar.f563a)) {
                return false;
            }
        } else if (fnVar.f563a != null) {
            return false;
        }
        String str = this.g;
        if (str != null) {
            if (!str.equals(fnVar.g)) {
                return false;
            }
        } else if (fnVar.g != null) {
            return false;
        }
        if (!this.f564a.equals(fnVar.f564a)) {
            return false;
        }
        String str2 = this.e;
        if (str2 != null) {
            if (!str2.equals(fnVar.e)) {
                return false;
            }
        } else if (fnVar.e != null) {
            return false;
        }
        String str3 = this.h;
        if (str3 != null) {
            if (!str3.equals(fnVar.h)) {
                return false;
            }
        } else if (fnVar.h != null) {
            return false;
        }
        Map<String, Object> map = this.f565a;
        if (map != null) {
            if (!map.equals(fnVar.f565a)) {
                return false;
            }
        } else if (fnVar.f565a != null) {
            return false;
        }
        String str4 = this.f;
        if (str4 != null) {
            if (!str4.equals(fnVar.f)) {
                return false;
            }
        } else if (fnVar.f != null) {
            return false;
        }
        String str5 = this.d;
        String str6 = fnVar.d;
        if (str5 != null) {
            if (str5.equals(str6)) {
                return true;
            }
        } else if (str6 == null) {
            return true;
        }
        return false;
    }

    public fk a(String str, String str2) {
        for (fk fkVar : this.f564a) {
            if (str2 == null || str2.equals(fkVar.b())) {
                if (str.equals(fkVar.m1502a())) {
                    return fkVar;
                }
            }
        }
        return null;
    }
}
