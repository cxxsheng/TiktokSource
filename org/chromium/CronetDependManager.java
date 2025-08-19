package org.chromium;

import com.bytedance.frameworks.baselib.network.http.cronet.ICronetDepend;

/* loaded from: classes41.dex */
public class CronetDependManager implements ICronetDepend {
    public static volatile CronetDependManager LIZIZ;
    public ICronetDepend LIZ;

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetDepend
    public final String getSsCookieKey() {
        ICronetDepend iCronetDepend = this.LIZ;
        if (iCronetDepend != null) {
            return iCronetDepend.getSsCookieKey();
        }
        return "X-SS-Cookie";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetDepend
    public final boolean loggerDebug() {
        ICronetDepend iCronetDepend = this.LIZ;
        if (iCronetDepend != null) {
            return iCronetDepend.loggerDebug();
        }
        return false;
    }

    public static CronetDependManager inst() {
        if (LIZIZ == null) {
            synchronized (CronetDependManager.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CronetDependManager();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetDepend
    public void setAdapter(ICronetDepend iCronetDepend) {
        this.LIZ = iCronetDepend;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetDepend
    public final void loggerD(String str, String str2) {
        ICronetDepend iCronetDepend = this.LIZ;
        if (iCronetDepend != null) {
            iCronetDepend.loggerD(str, str2);
        }
    }
}
