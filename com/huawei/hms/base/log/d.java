package com.huawei.hms.base.log;

import android.content.Context;
import com.huawei.hms.support.log.HMSExtLogger;

/* loaded from: classes3.dex */
public class d implements b {
    public final HMSExtLogger a;
    public b b;

    @Override // com.huawei.hms.base.log.b
    public void a(b bVar) {
        this.b = bVar;
    }

    public d(HMSExtLogger hMSExtLogger) {
        this.a = hMSExtLogger;
    }

    @Override // com.huawei.hms.base.log.b
    public void a(Context context, String str) {
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(context, str);
        }
    }

    @Override // com.huawei.hms.base.log.b
    public void a(String str, int i, String str2, String str3) {
        HMSExtLogger hMSExtLogger = this.a;
        if (hMSExtLogger != null) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        hMSExtLogger.e(str2, str3);
                    } else {
                        hMSExtLogger.w(str2, str3);
                    }
                } else {
                    hMSExtLogger.i(str2, str3);
                }
            } else {
                hMSExtLogger.d(str2, str3);
            }
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(str, i, str2, str3);
        }
    }
}
