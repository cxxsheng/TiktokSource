package com.vivo.push.restructure.a.a;

import O.O;
import android.text.TextUtils;
import com.vivo.push.util.t;

/* loaded from: classes43.dex */
public final class m {
    public String a;
    public String b;

    public final com.vivo.push.b.h a() {
        if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(this.b)) {
            return new com.vivo.push.b.h(this.a, this.b);
        }
        t.a(O.C("convertOffLineMsg() error, mMessageID = ", this.a, ", mNodeArrayInfo = ", this.b));
        return null;
    }

    public m(com.vivo.push.restructure.a.a aVar, String str) {
        if (aVar != null) {
            this.a = aVar.a();
        }
        this.b = str;
    }
}
