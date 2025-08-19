package com.ss.android.ugc.playerkit.model;

import X.C13OG;
import X.C13R3;
import X.C20047413Ph;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;

/* loaded from: classes36.dex */
public class DashPlayInfo {
    public C20047413Ph LIZ;
    public C13R3 LIZIZ;
    public C13OG LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public IResolution LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public float LJIL;
    public float LJJ;
    public float LJJI;
    public final boolean LJIIIIZZ = true;
    public int LJJIFFI = 1;
    public ManualResolution LJJII = ManualResolution.Manual_Auto;

    public final C13OG LIZ() {
        C20047413Ph c20047413Ph;
        if (this.LIZJ == null && (c20047413Ph = this.LIZ) != null) {
            this.LIZJ = (C13OG) c20047413Ph.get();
        }
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        if (TextUtils.isEmpty(this.LJ)) {
            C13R3 c13r3 = this.LIZIZ;
            if (c13r3 != null && c13r3.getVideoId() != null) {
                return true;
            }
            return false;
        }
        return true;
    }
}
