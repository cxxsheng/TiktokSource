package com.bytedance.lighten.core;

import X.AbstractC1892140zEH;
import X.C1887070z66;
import X.C1890240zBD;
import X.C1890510zBe;
import X.C1890580zBl;
import X.C1891680zDX;
import X.InterfaceC1890590zBm;
import X.InterfaceC1890620zBp;
import X.InterfaceC1891220zCn;
import X.InterfaceC1894290zHk;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.lighten.core.executor.ExecutorSupplierConfig;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes32.dex */
public class LightenConfig {
    public static int LJLIIIL = -1;
    public final Context LIZ;
    public final Bitmap.Config LIZIZ;
    public final int LIZJ;
    public final InterfaceC1891220zCn LIZLLL;
    public final File LJ;
    public final HashMap<String, C1890510zBe> LJFF;
    public final long LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public final int LJIIIZ;
    public final long LJIIJ;
    public final int LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public final String[] LJIIZILJ;
    public final String[] LJIJ;
    public final boolean LJIJI;
    public final AbstractC1892140zEH LJIJJ;
    public final boolean LJIJJLI;
    public final boolean LJIL;
    public final int LJJ;
    public final int LJJI;
    public final int LJJIFFI;
    public final boolean LJJII;
    public final boolean LJJIII;
    public final InterfaceC1890590zBm LJJIIJ;
    public final InterfaceC1894290zHk LJJIIJZLJL;
    public final List<C1890240zBD> LJJIIZ;
    public final boolean LJJIIZI = true;
    public final InterfaceC1890620zBp LJJIJ;
    public final boolean LJJIJIIJI;
    public final int LJJIJIIJIL;
    public final int LJJIJIL;
    public boolean LJJIJL;
    public final boolean LJJIJLIJ;
    public final boolean LJJIL;
    public final int LJJIZ;
    public final boolean LJJJ;
    public final boolean LJJJI;
    public final boolean LJJJIL;
    public final float LJJJJ;
    public final boolean LJJJJI;
    public final long LJJJJIZL;
    public final long LJJJJJ;
    public final boolean LJJJJJL;
    public final boolean LJJJJL;
    public final boolean LJJJJLI;
    public final boolean LJJJJLL;
    public final boolean LJJJJZ;
    public final boolean LJJJJZI;
    public final boolean LJJJLIIL;
    public final boolean LJJJLL;
    public final int LJJJLZIJ;
    public final boolean LJJJZ;
    public final boolean LJJL;
    public final int LJJLI;
    public final int LJJLIIIIJ;
    public final int LJJLIIIJ;
    public final C1891680zDX LJJLIIIJILLIZJL;
    public final boolean LJJLIIIJJI;
    public final boolean LJJLIIIJJIZ;
    public final boolean LJJLIIIJL;
    public final boolean LJJLIIIJLJLI;
    public final boolean LJJLIIIJLLLLLLLZ;
    public final C1890580zBl LJJLIIJ;
    public final ExecutorSupplierConfig LJJLIL;
    public final ImagePiplinePriority LJJLJ;
    public final C1887070z66 LJJLJLI;
    public final boolean LJJLL;
    public final boolean LJJZ;
    public final boolean LJJZZI;
    public final boolean LJJZZIII;
    public final boolean LJL;
    public final boolean LJLI;

    public static final class Builder {
        public final Context LIZ;
        public InterfaceC1891220zCn LIZIZ;
        public File LIZJ;
        public HashMap<String, C1890510zBe> LIZLLL;
        public long LJ;
        public long LJFF;
        public long LJI;
        public long LJII;
        public int LJIIIIZZ;
        public AbstractC1892140zEH LJIIJ;
        public Bitmap.Config LJIIJJI;
        public boolean LJIILIIL;
        public boolean LJIILJJIL;
        public int LJIILL;
        public int LJIILLIIL;
        public int LJIIZILJ;
        public boolean LJIJ;
        public InterfaceC1890590zBm LJIJJ;
        public InterfaceC1894290zHk LJIJJLI;
        public boolean LJIL;
        public boolean LJJ;
        public boolean LJJI;
        public boolean LJJIFFI;
        public boolean LJJII;
        public String[] LJJIII;
        public String[] LJJIIJ;
        public boolean LJJIIJZLJL;
        public List<C1890240zBD> LJJIIZ;
        public InterfaceC1890620zBp LJJIIZI;
        public int LJJIJIIJI;
        public int LJJIJLIJ;
        public boolean LJJIL;
        public boolean LJJIZ;
        public boolean LJJJ;
        public boolean LJJJIL;
        public long LJJJJ;
        public long LJJJJI;
        public boolean LJJJJJ;
        public boolean LJJJJJL;
        public boolean LJJJJL;
        public boolean LJJJJLL;
        public boolean LJJJJZ;
        public boolean LJJJJZI;
        public int LJJJLIIL;
        public boolean LJJJLL;
        public boolean LJJJLZIJ;
        public int LJJJZ;
        public int LJJL;
        public int LJJLI;
        public C1891680zDX LJJLIIIIJ;
        public boolean LJJLIIIJ;
        public boolean LJJLIIIJILLIZJL;
        public boolean LJJLIIIJJI;
        public boolean LJJLIIIJJIZ;
        public C1890580zBl LJJLIIIJLJLI;
        public ExecutorSupplierConfig LJJLIIIJLLLLLLLZ;
        public ImagePiplinePriority LJJLIIJ;
        public C1887070z66 LJJLIL;
        public boolean LJJLJ;
        public boolean LJJLJLI;
        public boolean LJJLL;
        public boolean LJJZ;
        public boolean LJJZZI;
        public boolean LJJZZIII;
        public int LJIIIZ = 5;
        public int LJIIL = -1;
        public boolean LJIJI = true;
        public boolean LJJIJ = true;
        public int LJJIJIIJIL = -1;
        public boolean LJJIJIL = true;
        public boolean LJJIJL = true;
        public float LJJJI = 0.1f;
        public boolean LJJJJIZL = true;
        public boolean LJJJJLI = true;
        public boolean LJJLIIIJL = true;

        public LightenConfig build() {
            return new LightenConfig(this);
        }

        public Builder bitmapConfig(Bitmap.Config config) {
            this.LJIIJJI = config;
            return this;
        }

        public Builder debugLevel(int i) {
            this.LJIIIZ = i;
            return this;
        }

        public Builder forceInit(boolean z) {
            this.LJIL = z;
            return this;
        }

        public Builder preDecodeFrameCount(int i) {
            this.LJIIL = i;
            return this;
        }

        public Builder(Context context) {
            this.LIZ = context;
        }
    }

    public static Builder newBuilder(Context context) {
        return new Builder(context);
    }

    public LightenConfig(Builder builder) {
        this.LJJLIIIJLLLLLLLZ = true;
        this.LIZ = builder.LIZ;
        this.LIZLLL = builder.LIZIZ;
        this.LJ = builder.LIZJ;
        this.LJFF = builder.LIZLLL;
        this.LJIIJ = builder.LJ;
        this.LJI = builder.LJFF;
        this.LJII = builder.LJI;
        this.LJIIIIZZ = builder.LJII;
        this.LJIIIZ = builder.LJIIIIZZ;
        this.LJIIJJI = builder.LJIIIZ;
        this.LJIJJ = builder.LJIIJ;
        this.LIZIZ = builder.LJIIJJI;
        this.LIZJ = builder.LJIIL;
        this.LJIJJLI = builder.LJIILIIL;
        this.LJIL = builder.LJIILJJIL;
        this.LJJ = builder.LJIILL;
        this.LJJI = builder.LJIILLIIL;
        this.LJJIFFI = builder.LJIIZILJ;
        this.LJJIII = builder.LJIJI;
        this.LJJIIJ = builder.LJIJJ;
        this.LJIIL = builder.LJIL;
        this.LJJII = builder.LJIJ;
        this.LJJIIZ = builder.LJJIIZ;
        this.LJIJI = builder.LJJIIJZLJL;
        this.LJIILIIL = builder.LJJ;
        this.LJIILJJIL = builder.LJJI;
        this.LJIILL = builder.LJJIFFI;
        this.LJIILLIIL = builder.LJJII;
        this.LJIIZILJ = builder.LJJIII;
        this.LJIJ = builder.LJJIIJ;
        this.LJJIJ = builder.LJJIIZI;
        this.LJJIIJZLJL = builder.LJIJJLI;
        this.LJJIJIIJI = builder.LJJIJ;
        this.LJJIJIL = builder.LJJIJIIJI;
        this.LJJIJLIJ = builder.LJJIJIL;
        this.LJJIL = builder.LJJIJL;
        this.LJJIZ = builder.LJJIJLIJ;
        this.LJJJ = builder.LJJIL;
        this.LJJJI = builder.LJJIZ;
        this.LJJJIL = builder.LJJJ;
        this.LJJJJ = builder.LJJJI;
        this.LJJIJIIJIL = builder.LJJIJIIJIL;
        this.LJJJJI = builder.LJJJIL;
        this.LJJJJIZL = builder.LJJJJ;
        this.LJJJJJ = builder.LJJJJI;
        this.LJJJJJL = builder.LJJJJIZL;
        this.LJJJJL = builder.LJJJJJ;
        this.LJJJJLI = builder.LJJJJJL;
        this.LJJJJLL = builder.LJJJJL;
        this.LJJJLL = builder.LJJJJZI;
        this.LJJJLZIJ = builder.LJJJLIIL;
        this.LJJJJZ = builder.LJJJJLI;
        this.LJJJJZI = builder.LJJJJLL;
        this.LJJJLIIL = builder.LJJJJZ;
        this.LJJJZ = builder.LJJJLL;
        this.LJJL = builder.LJJJLZIJ;
        this.LJJLI = builder.LJJJZ;
        this.LJJLIIIIJ = builder.LJJL;
        this.LJJLIIIJ = builder.LJJLI;
        this.LJJLIIIJILLIZJL = builder.LJJLIIIIJ;
        this.LJJLIIIJJI = builder.LJJLIIIJ;
        this.LJJLIIIJJIZ = builder.LJJLIIIJILLIZJL;
        this.LJJLIIIJL = builder.LJJLIIIJJI;
        this.LJJLIIIJLJLI = builder.LJJLIIIJJIZ;
        this.LJJLIIIJLLLLLLLZ = builder.LJJLIIIJL;
        this.LJJLIIJ = builder.LJJLIIIJLJLI;
        this.LJJLIL = builder.LJJLIIIJLLLLLLLZ;
        this.LJJLJ = builder.LJJLIIJ;
        this.LJJLJLI = builder.LJJLIL;
        this.LJJLL = builder.LJJLJ;
        this.LJJZ = builder.LJJLJLI;
        this.LJJZZI = builder.LJJLL;
        this.LJJZZIII = builder.LJJZ;
        this.LJL = builder.LJJZZI;
        this.LJLI = builder.LJJZZIII;
    }
}
