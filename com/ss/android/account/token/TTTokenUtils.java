package com.ss.android.account.token;

import X.C0VXG;
import android.text.TextUtils;
import com.bytedance.retrofit2.client.Header;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes13.dex */
public class TTTokenUtils {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void addTokenInterceptor() {
        /*
            java.util.concurrent.atomic.AtomicBoolean r2 = com.ss.android.account.token.TTTokenUtils.LIZ
            r1 = 0
            r0 = 1
            boolean r0 = r2.compareAndSet(r1, r0)
            if (r0 == 0) goto L2f
            com.ss.android.account.token.TTTokenInterceptor r0 = new com.ss.android.account.token.TTTokenInterceptor
            r0.<init>()
            com.bytedance.ttnet.utils.RetrofitUtils.addInterceptor(r0)
            X.C0VRX.LIZ()
            boolean r0 = X.C0VRX.LJIILJJIL
            if (r0 != 0) goto L20
            X.C0VRX.LIZ()
            boolean r0 = X.C0VRX.LJIILL
            if (r0 == 0) goto L28
        L20:
            X.0VRp r0 = new X.0VRp
            r0.<init>()
            com.bytedance.frameworks.baselib.network.http.NetworkParams.setRetryForAccountRequestCallback(r0)
        L28:
            java.lang.String r1 = "TTTokenUtils"
            java.lang.String r0 = "call addTokenInterceptor"
            X.C0VYC.LIZ(r1, r0)
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.account.token.TTTokenUtils.addTokenInterceptor():void");
    }

    public static List<C0VXG> LIZ(List<Header> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Header header : list) {
                if (header != null && !TextUtils.isEmpty(header.getName()) && !TextUtils.isEmpty(header.getValue())) {
                    arrayList.add(new C0VXG(header.getName(), header.getValue()));
                }
            }
            return arrayList;
        }
        return null;
    }
}
