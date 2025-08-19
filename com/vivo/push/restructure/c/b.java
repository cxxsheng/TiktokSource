package com.vivo.push.restructure.c;

import android.text.TextUtils;
import com.vivo.push.b.x;
import com.vivo.push.m;
import com.vivo.push.util.t;
import java.util.HashMap;

/* loaded from: classes43.dex */
public final class b implements a {
    public com.vivo.push.restructure.b.a a;

    public b(com.vivo.push.restructure.b.a aVar) {
        this.a = aVar;
    }

    @Override // com.vivo.push.restructure.c.a
    public final void a(int i, String str) {
        t.d("ReportImpl", "reportIntercepted() , msgID = " + str + ", code = " + i);
        if (i > 0 && !TextUtils.isEmpty(str)) {
            x xVar = new x(i);
            HashMap<String, String> map = new HashMap<>();
            map.put("messageID", str);
            com.vivo.push.restructure.b.a aVar = this.a;
            if (aVar != null) {
                String strA = aVar.a();
                if (!TextUtils.isEmpty(strA)) {
                    map.put("remoteAppId", strA);
                }
            }
            xVar.a(map);
            m.a().a(xVar);
        }
    }
}
