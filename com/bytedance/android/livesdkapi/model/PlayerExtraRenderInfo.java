package com.bytedance.android.livesdkapi.model;

import X.C0ZP7;
import X.C0ZPO;
import X.C0ZQF;
import X.C903580ZQb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;

/* loaded from: classes16.dex */
public final class PlayerExtraRenderInfo {
    public final int LIZ;
    public C0ZP7 LIZIZ;
    public final C0ZP7 LIZJ;
    public C903580ZQb LIZLLL;
    public boolean LJ;
    public C0ZQF LJFF;
    public boolean LJI;
    public int LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;

    public PlayerExtraRenderInfo() {
        this(0);
    }

    public final boolean LIZJ() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        C0ZQF c0zqf;
        if (!LIZJ() || (c0zqf = this.LJFF) == null || c0zqf.LJII != 1) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerExtraRenderInfo(layoutType=");
        sb.append(this.LIZ);
        sb.append(", mainViewInfo=");
        sb.append(this.LIZIZ);
        sb.append(", extraViewInfo=");
        sb.append(this.LIZJ);
        sb.append(", descInfo=");
        sb.append(this.LIZLLL);
        sb.append(", extraAreaIsGame=");
        sb.append(this.LJ);
        sb.append(", initSeiInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PlayerExtraRenderInfo(int i) {
        this.LIZ = i;
        this.LIZIZ = new C0ZP7(NitaOptAB.OPEN_ALL);
        this.LIZJ = new C0ZP7(NitaOptAB.OPEN_ALL);
        this.LIZLLL = new C903580ZQb();
        this.LJI = true;
    }

    public final C0ZPO LIZ(boolean z) {
        C0ZPO c0zpo;
        C0ZQF c0zqf = this.LJFF;
        if (c0zqf != null && (c0zpo = c0zqf.LJIIJ) != null) {
            if (!c0zpo.LIZ()) {
                if (z) {
                    return new C0ZPO(0.0f, 0.0f, 0.25f, 0.25f);
                }
                return new C0ZPO(1.0f, 0.0f, 0.25f, 1.0f);
            }
            return c0zpo;
        }
        return new C0ZPO(0.0f, 0.0f, 0.25f, 0.25f);
    }
}
