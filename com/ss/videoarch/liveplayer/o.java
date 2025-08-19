package com.ss.videoarch.liveplayer;

import X.C434240Gtf;
import X.C434260Gth;
import X.C434600GuF;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.videoarch.liveplayer.k;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.ss.videoarch.liveplayer.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class o implements Runnable {
    public CallbackRunnable _d_p;
    public String a;
    public a b;
    public m.a c;
    public m.b d;
    public C434240Gtf f;
    public C434600GuF i;
    public C434260Gth o;

    /* renamed from: t, reason: collision with root package name */
    public final TransmitHandler f14187t;
    public com.ss.videoarch.liveplayer.model.a e = new com.ss.videoarch.liveplayer.model.a();
    public String g = "tcp";
    public List<String> h = null;
    public List<String> j = null;
    public String k = "none";
    public String l = null;

    /* renamed from: m, reason: collision with root package name */
    public String f14186m = "none";
    public String n = "none";
    public String p = null;
    public String q = "";
    public boolean r = false;
    public JSONObject s = null;

    public interface a {
    }

    public class b {
        public String LIZ;
        public String LIZIZ = "none";
        public Boolean LIZJ = Boolean.FALSE;
    }

    public o() {
        TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
        QmiHandler.setName2(transmitHandler, "VLDNSParserImpl_<init>_mMyHandler");
        this.f14187t = transmitHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0396  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1076
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.liveplayer.o.run():void");
    }

    public final String LIZ(String str, boolean z) {
        List<String> list;
        String next;
        if (this.d.LJFF == 1) {
            if ((TextUtils.equals(this.g, "quic") || TextUtils.equals(this.g, "quicu") || TextUtils.equals(this.g, "h2q") || TextUtils.equals(this.g, "h2qu")) && !C434600GuF.LJII(str, false)) {
                if (z) {
                    list = this.h;
                } else {
                    list = this.j;
                }
                if (list != null && !list.isEmpty()) {
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (C434600GuF.LJII(next, false)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("quic not support ipv6: ");
                            sb.append(str);
                            sb.append(", fallback ipv4: ");
                            sb.append(next);
                            MyLog.i("VLDNSParser", StringBuilderCache.release(sb));
                            break;
                        }
                        it.remove();
                    }
                    next = str;
                } else {
                    next = str;
                }
                if (TextUtils.equals(next, str)) {
                    return "";
                }
                return next;
            }
            return str;
        }
        return str;
    }

    public final void LIZIZ(String str, String str2, String str3, String str4) {
        if (this.b != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("3. callback: ");
            sb.append(str3);
            MyLog.i("VLDNSParser", StringBuilderCache.release(sb));
            m.a aVar = this.c;
            aVar.LIZ = this.e;
            aVar.LIZIZ = this.f;
            aVar.LIZJ = this.g;
            aVar.LIZLLL = this.h;
            aVar.LJ = this.i;
            aVar.LJFF = this.j;
            aVar.LJI = this.k;
            aVar.LJII = this.l;
            aVar.LJIIIIZZ = this.f14186m;
            aVar.LJIIIZ = this.n;
            aVar.LJIIJ = this.o;
            aVar.LJIIJJI = this.p;
            aVar.LJIIL = this.q;
            aVar.LJIILIIL = this.r;
            l lVar = (l) this.b;
            if (!lVar.LIZ.LIZJ.containsKey(str4)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("No host record: ");
                sb2.append(str4);
                MyLog.e("VLDNSParse", StringBuilderCache.release(sb2));
                return;
            }
            List<k.b> list = lVar.LIZ.LIZJ.get(str4).LIZIZ;
            int i = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) list;
                if (i >= arrayList.size()) {
                    break;
                }
                k.b bVar = (k.b) arrayList.get(i);
                if (bVar != null) {
                    bVar.LIZ(str, str2, str3, str4, aVar);
                }
                i++;
            }
            k kVar = lVar.LIZ;
            if (!kVar.LIZJ.containsKey(str4)) {
                return;
            }
            ((ArrayList) kVar.LIZJ.get(str4).LIZIZ).clear();
        }
    }
}
