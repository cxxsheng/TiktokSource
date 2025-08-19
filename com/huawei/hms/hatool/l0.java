package com.huawei.hms.hatool;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class l0 implements n0 {
    public CallbackRunnable _d_p;
    public String a;
    public String b;
    public String c;
    public List<q> d;

    public l0(List<q> list, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
    }

    public final void a() {
        g0.a(b.i(), "backup_event", u0.a(this.a, this.c, this.b));
    }

    @Override // java.lang.Runnable
    public void run() {
        List<q> list = this.d;
        if (list == null || list.size() == 0) {
            y.d("hmsSdk", "failed events is empty");
            return;
        }
        if (q0.a(b.i(), "cached_v2_1", b.k() * 1048576)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("The cacheFile is full,Can not writing data! reqID:");
            sb.append(this.b);
            y.e("hmsSdk", StringBuilderCache.release(sb));
            return;
        }
        String strA = u0.a(this.a, this.c);
        List<q> list2 = w.b(b.i(), "cached_v2_1", strA).get(strA);
        if (list2 != null && list2.size() != 0) {
            this.d.addAll(list2);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<q> it = this.d.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().d());
            } catch (JSONException unused) {
                y.e("hmsSdk", "event to json error");
            }
        }
        String string = jSONArray.toString();
        if (string.length() > b.h() * 1048576) {
            y.e("hmsSdk", "this failed data is too long,can not writing it");
            this.d = null;
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("data send failed, write to cache file...reqID:");
        sb2.append(this.b);
        y.d("hmsSdk", StringBuilderCache.release(sb2));
        g0.b(b.i(), "cached_v2_1", strA, string);
        a();
    }
}
