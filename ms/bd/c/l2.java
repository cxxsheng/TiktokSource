package ms.bd.c;

import android.text.TextUtils;
import com.bytedance.mobsec.metasec.ml.MSManager;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class l2 extends t0 {
    public Interceptor a;
    public long b;

    public final void finalize() throws Throwable {
        RetrofitUtils.removeInterceptor(this.a);
        super.finalize();
    }

    @Override // ms.bd.c.t0
    public final Boolean b(long j) {
        this.b = j;
        a aVar = new a();
        this.a = aVar;
        RetrofitUtils.addInterceptor(aVar);
        return Boolean.TRUE;
    }

    public final class a implements Interceptor {
        public final Map<String, String> a = new C0492a();

        /* renamed from: ms.bd.c.l2$a$a, reason: collision with other inner class name */
        public class C0492a extends HashMap<String, String> {
            public C0492a() {
                put("cashloan", "caijing_apl_cashloan");
                put("transfer", "caijing_apl_transfer");
                put("redpacket", "caijing_apl_redpacket");
            }
        }

        public a() {
        }

        private void a(String str, String str2) {
            MSManager mSManager;
            try {
                String strA = a(str2);
                if (TextUtils.isEmpty(strA) || (mSManager = MSManagerUtils.get(strA)) == null) {
                    return;
                }
                for (String str3 : ((HashMap) this.a).keySet()) {
                    if (str.contains(str3)) {
                        mSManager.report((String) ((HashMap) this.a).get(str3));
                        return;
                    }
                }
            } catch (Exception unused) {
            }
        }

        public static String a(String str) {
            try {
                String query = new URL(str).getQuery();
                HashMap map = new HashMap();
                if (query != null) {
                    for (String str2 : query.split("&")) {
                        String[] strArrSplit = str2.split("=");
                        if (strArrSplit.length == 2) {
                            map.put(strArrSplit[0], strArrSplit[1]);
                        }
                    }
                }
                if (!map.isEmpty() && map.containsKey("aid")) {
                    return (String) map.get("aid");
                }
                return "";
            } catch (Exception unused) {
                return "";
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x01cb  */
        @Override // com.bytedance.retrofit2.intercept.Interceptor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.bytedance.retrofit2.SsResponse intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r15) throws java.lang.NumberFormatException {
            /*
                Method dump skipped, instructions count: 463
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.l2.a.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
        }
    }
}
