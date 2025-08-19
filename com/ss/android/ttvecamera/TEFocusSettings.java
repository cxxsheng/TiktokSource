package com.ss.android.ttvecamera;

import X.InterfaceC1768140w0H;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public final class TEFocusSettings {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public long LJFF;
    public boolean LJIIIIZZ;
    public boolean LJI = true;
    public boolean LJII = true;
    public boolean LJIIIZ = true;
    public CoordinatesMode LJIIJ = CoordinatesMode.VIEW;
    public InterfaceC1768140w0H LJIIJJI = new InterfaceC1768140w0H() { // from class: X.0w0l
        @Override // X.InterfaceC1768140w0H
        public final void LIZ(int i, int i2, String str) {
            if (i > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Focus done, cost: ");
                sb.append(i);
                sb.append("ms");
                C1766350vxO.LIZ("TEFocusNullCallback", StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Focus failed, error code: ");
                sb2.append(i);
                sb2.append(", msg: ");
                sb2.append(str);
                C1766350vxO.LIZLLL("TEFocusNullCallback", StringBuilderCache.release(sb2));
            }
            C1766350vxO.LIZ("Debug", Log.getStackTraceString(new Throwable()));
        }
    };

    public enum CoordinatesMode {
        VIEW,
        ORIGINAL_FRAME
    }

    public final int LIZ() {
        return (int) (System.currentTimeMillis() - this.LJFF);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TEFocusSettings{width =");
        sb.append(this.LIZ);
        sb.append(", height =");
        sb.append(this.LIZIZ);
        sb.append(", x =");
        sb.append(this.LIZJ);
        sb.append(", y =");
        sb.append(this.LIZLLL);
        sb.append(", need focus =");
        sb.append(this.LJI);
        sb.append(", need meter =");
        sb.append(this.LJII);
        sb.append(", lock =");
        sb.append(this.LJIIIIZZ);
        sb.append(", from user=");
        sb.append(this.LJIIIZ);
        sb.append(", CoordinatesMode");
        sb.append(this.LJIIJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public TEFocusSettings(int i, int i2, int i3, int i4, float f) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = f;
    }
}
