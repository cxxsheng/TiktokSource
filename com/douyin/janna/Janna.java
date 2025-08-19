package com.douyin.janna;

import X.AbstractC20163113oA;
import X.C1282260jMb;
import X.C20164113oK;
import X.InterfaceC20165613oZ;
import android.content.Context;
import com.douyin.janna.api.CapabilityType;
import java.util.List;

/* loaded from: classes36.dex */
public class Janna {
    public boolean LIZ;
    public final C20164113oK LIZIZ;
    public boolean LIZJ;
    public Context LIZLLL;

    public final int LIZ() {
        C20164113oK c20164113oK = this.LIZIZ;
        AbstractC20163113oA abstractC20163113oA = c20164113oK.LIZIZ;
        if (abstractC20163113oA != null) {
            if (abstractC20163113oA.LJI(CapabilityType.GET_THERMAL_STATUS_INFO)) {
                return c20164113oK.LIZIZ.LIZLLL();
            }
            C1282260jMb.LIZ("PlatformAdapter", "get current thermal status, not has this capability");
            return -1;
        }
        return -1;
    }

    public Janna() {
        C20164113oK c20164113oK;
        if (C20164113oK.LIZJ == null) {
            synchronized (C20164113oK.class) {
                if (C20164113oK.LIZJ == null) {
                    C20164113oK.LIZJ = new C20164113oK();
                    c20164113oK = C20164113oK.LIZJ;
                } else {
                    c20164113oK = C20164113oK.LIZJ;
                }
            }
        } else {
            c20164113oK = C20164113oK.LIZJ;
        }
        this.LIZIZ = c20164113oK;
    }

    public final synchronized void LIZIZ(Context context) {
        if (!this.LIZ) {
            this.LIZ = true;
            Context applicationContext = context.getApplicationContext();
            this.LIZLLL = applicationContext;
            this.LIZIZ.LIZ(applicationContext);
        }
    }

    public final boolean LIZJ(CapabilityType capabilityType) {
        AbstractC20163113oA abstractC20163113oA;
        if (!this.LIZ || (abstractC20163113oA = this.LIZIZ.LIZIZ) == null) {
            return false;
        }
        return abstractC20163113oA.LJI(capabilityType);
    }

    public final void LJFF(String str) {
        if (!this.LIZ) {
            C1282260jMb.LIZ("", "specificAction, janna not init");
            return;
        }
        AbstractC20163113oA abstractC20163113oA = this.LIZIZ.LIZIZ;
        if (abstractC20163113oA == null) {
            C1282260jMb.LIZ("PlatformAdapter", "specificAction, processer null");
        } else {
            abstractC20163113oA.LJIILLIIL(str);
        }
    }

    public int cancelSetAppFps(String str) {
        C20164113oK c20164113oK = this.LIZIZ;
        AbstractC20163113oA abstractC20163113oA = c20164113oK.LIZIZ;
        if (abstractC20163113oA != null) {
            if (abstractC20163113oA.LJI(CapabilityType.CANCEL_FPS)) {
                return c20164113oK.LIZIZ.LIZ(str);
            }
            C1282260jMb.LIZ("PlatformAdapter", "cancelSetAppFps fail, not has this capability");
            return -1;
        }
        return -1;
    }

    public final void LIZLLL(InterfaceC20165613oZ interfaceC20165613oZ, List<Integer> list) {
        AbstractC20163113oA abstractC20163113oA;
        if (this.LIZ && (abstractC20163113oA = this.LIZIZ.LIZIZ) != null && list != null) {
            abstractC20163113oA.LJIIL(interfaceC20165613oZ, list);
        }
    }

    public int requestSetAppFps(String str, int i) {
        C20164113oK c20164113oK = this.LIZIZ;
        AbstractC20163113oA abstractC20163113oA = c20164113oK.LIZIZ;
        if (abstractC20163113oA != null) {
            if (abstractC20163113oA.LJI(CapabilityType.SET_FPS)) {
                return c20164113oK.LIZIZ.LJIILIIL(str, i);
            }
            C1282260jMb.LIZ("PlatformAdapter", "requestSetAppFps fail, not has this capability");
            return -1;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.app.Activity r14, float r15) {
        /*
            Method dump skipped, instructions count: 711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.douyin.janna.Janna.LJ(android.app.Activity, float):void");
    }
}
