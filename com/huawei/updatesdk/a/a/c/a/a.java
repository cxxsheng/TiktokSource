package com.huawei.updatesdk.a.a.c.a;

import android.content.Context;
import com.huawei.updatesdk.a.a.c.e;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes3.dex */
public class a extends com.huawei.updatesdk.a.b.d.a.b {
    public String abis_;
    public String deviceFeatures_;
    public int dpi_;
    public String preferLan_;

    /* renamed from: com.huawei.updatesdk.a.a.c.a.a$a, reason: collision with other inner class name */
    public static class C0160a {
        public final Context a;
        public boolean b;
        public Set<String> c;
        public String[] d;
        public boolean e;

        public C0160a(Context context) {
            this.a = context;
        }

        private String b() {
            ArrayList arrayList = new ArrayList(b.c(this.a));
            Set<String> set = this.c;
            if (set != null) {
                for (String str : set) {
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
            return this.e ? e.a(b.a(arrayList, this.d), Constants.ACCEPT_TIME_SEPARATOR_SP) : e.a(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP);
        }

        public C0160a a(boolean z) {
            this.b = z;
            return this;
        }

        public a a() {
            a aVar = new a();
            aVar.abis_ = e.a(b.c(), Constants.ACCEPT_TIME_SEPARATOR_SP);
            aVar.dpi_ = Integer.parseInt(b.a(this.a));
            aVar.preferLan_ = b();
            if (this.b) {
                aVar.deviceFeatures_ = b.b(this.a);
            }
            return aVar;
        }
    }

    public a() {
    }
}
