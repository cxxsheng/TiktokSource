package org.chromium;

import X.C02O4;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.Reflect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class CronetAppProviderManager {
    public static volatile CronetAppProviderManager LIZIZ;
    public Object LIZ;

    public static CronetAppProviderManager inst() {
        if (LIZIZ == null) {
            synchronized (CronetAppProviderManager.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CronetAppProviderManager();
                }
            }
        }
        return LIZIZ;
    }

    public final String LIZ(String str) {
        try {
            Object obj = this.LIZ;
            if (obj == null) {
                return "";
            }
            return (String) Reflect.on(obj).call(str).get();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public void setAdapter(Object obj) {
        if (obj != null) {
            try {
                List listLIZ = C02O4.LIZ(obj.getClass());
                if (listLIZ != null) {
                    ArrayList arrayList = (ArrayList) listLIZ;
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if ("com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider".equals(((Class) it.next()).getName())) {
                                if (CronetDependManager.inst().loggerDebug()) {
                                    CronetDependManager.inst().loggerD("CronetAppProviderManager", "inject CronetAppProviderManager success");
                                }
                                this.LIZ = obj;
                                return;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public final void LIZIZ(String str, String str2) {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Send monitor json = ");
            sb.append(str);
            sb.append(", log type =");
            sb.append(str2);
            cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
        }
        try {
            Object obj = this.LIZ;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("sendAppMonitorEvent", new Class[]{String.class, String.class}, str, str2);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
