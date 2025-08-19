package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes3.dex */
public class fk implements fo {
    public String a;

    /* renamed from: a, reason: collision with other field name */
    public List<fk> f554a;

    /* renamed from: a, reason: collision with other field name */
    public String[] f555a;
    public String b;

    /* renamed from: b, reason: collision with other field name */
    public String[] f556b;
    public String c;

    /* renamed from: a, reason: collision with other method in class */
    public String m1502a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    /* renamed from: a, reason: collision with other method in class */
    public Parcelable m1501a() {
        return a();
    }

    public String toString() {
        return d();
    }

    public String c() {
        if (!TextUtils.isEmpty(this.c)) {
            return fw.b(this.c);
        }
        return this.c;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("ext_ele_name", this.a);
        bundle.putString("ext_ns", this.b);
        bundle.putString("ext_text", this.c);
        Bundle bundle2 = new Bundle();
        String[] strArr = this.f555a;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            while (true) {
                String[] strArr2 = this.f555a;
                if (i >= strArr2.length) {
                    break;
                }
                bundle2.putString(strArr2[i], this.f556b[i]);
                i++;
            }
        }
        bundle.putBundle("attributes", bundle2);
        List<fk> list = this.f554a;
        if (list != null && list.size() > 0) {
            bundle.putParcelableArray("children", a(this.f554a));
        }
        return bundle;
    }

    @Override // com.xiaomi.push.fo
    public String d() {
        StringBuilder sb = new StringBuilder("<");
        sb.append(this.a);
        if (!TextUtils.isEmpty(this.b)) {
            sb.append(" xmlns=\"");
            sb.append(this.b);
            sb.append("\"");
        }
        String[] strArr = this.f555a;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < this.f555a.length; i++) {
                if (!TextUtils.isEmpty(this.f556b[i])) {
                    sb.append(" ");
                    sb.append(this.f555a[i]);
                    sb.append("=\"");
                    sb.append(fw.a(this.f556b[i]));
                    sb.append("\"");
                }
            }
        }
        if (!TextUtils.isEmpty(this.c)) {
            sb.append(">");
            sb.append(this.c);
            sb.append("</");
            sb.append(this.a);
            sb.append(">");
        } else {
            List<fk> list = this.f554a;
            if (list != null && list.size() > 0) {
                sb.append(">");
                Iterator<fk> it = this.f554a.iterator();
                while (it.hasNext()) {
                    sb.append(it.next().d());
                }
                sb.append("</");
                sb.append(this.a);
                sb.append(">");
            } else {
                sb.append("/>");
            }
        }
        return sb.toString();
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1503a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.c = fw.a(str);
        } else {
            this.c = str;
        }
    }

    public static Parcelable[] a(List<fk> list) {
        return a((fk[]) list.toArray(new fk[list.size()]));
    }

    public void a(fk fkVar) {
        if (this.f554a == null) {
            this.f554a = new ArrayList();
        }
        if (!this.f554a.contains(fkVar)) {
            this.f554a.add(fkVar);
        }
    }

    public static fk a(Bundle bundle) {
        ArrayList arrayList;
        String string = bundle.getString("ext_ele_name");
        String string2 = bundle.getString("ext_ns");
        String string3 = bundle.getString("ext_text");
        Bundle bundle2 = bundle.getBundle("attributes");
        Set<String> setKeySet = bundle2.keySet();
        String[] strArr = new String[setKeySet.size()];
        String[] strArr2 = new String[setKeySet.size()];
        int i = 0;
        for (String str : setKeySet) {
            strArr[i] = str;
            strArr2[i] = bundle2.getString(str);
            i++;
        }
        if (bundle.containsKey("children")) {
            Parcelable[] parcelableArray = bundle.getParcelableArray("children");
            arrayList = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add(a((Bundle) parcelable));
            }
        } else {
            arrayList = null;
        }
        return new fk(string, string2, strArr, strArr2, string3, arrayList);
    }

    public String a(String str) {
        if (str != null) {
            if (this.f555a != null) {
                int i = 0;
                while (true) {
                    String[] strArr = this.f555a;
                    if (i < strArr.length) {
                        if (str.equals(strArr[i])) {
                            return this.f556b[i];
                        }
                        i++;
                    } else {
                        return null;
                    }
                }
            } else {
                return null;
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    public static Parcelable[] a(fk[] fkVarArr) {
        if (fkVarArr == null) {
            return null;
        }
        Parcelable[] parcelableArr = new Parcelable[fkVarArr.length];
        for (int i = 0; i < fkVarArr.length; i++) {
            parcelableArr[i] = fkVarArr[i].m1501a();
        }
        return parcelableArr;
    }

    public fk(String str, String str2, String[] strArr, String[] strArr2) {
        this.a = str;
        this.b = str2;
        this.f555a = strArr;
        this.f556b = strArr2;
    }

    public fk(String str, String str2, String[] strArr, String[] strArr2, String str3, List<fk> list) {
        this.a = str;
        this.b = str2;
        this.f555a = strArr;
        this.f556b = strArr2;
        this.c = str3;
        this.f554a = list;
    }
}
