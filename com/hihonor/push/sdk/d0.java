package com.hihonor.push.sdk;

import android.os.Looper;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.sdk.b0;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.hihonor.push.sdk.z;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class d0 implements b0 {
    public final AtomicInteger a = new AtomicInteger(1);
    public volatile IPushInvoke b;
    public final b0.a c;
    public f0 d;

    public boolean a() {
        if (this.a.get() != 3 && this.a.get() != 4) {
            return false;
        }
        return true;
    }

    public d0(b0.a aVar) {
        this.c = aVar;
    }

    public final void a(int i) {
        b0.a aVar = this.c;
        if (aVar != null) {
            z.a aVar2 = (z.a) aVar;
            if (Looper.myLooper() == z.this.a.getLooper()) {
                aVar2.a(HonorPushErrorEnum.fromCode(i));
            } else {
                z.this.a.post(new y(aVar2, i));
            }
        }
    }
}
