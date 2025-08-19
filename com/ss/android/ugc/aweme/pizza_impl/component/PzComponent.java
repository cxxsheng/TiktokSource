package com.ss.android.ugc.aweme.pizza_impl.component;

import X.C1790490waK;
import X.C1790680wad;
import X.C1790700waf;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes30.dex */
public final class PzComponent implements InterfaceC1790950wb4 {
    public static final Object LJI = new Object();
    public static PzComponent LJII;
    public static int LJIIIIZZ;
    public WeakReference<InterfaceC1791130wbM> LIZ;
    public C1790680wad LIZIZ;
    public C1790490waK LIZJ;
    public C1790700waf LIZLLL;
    public int LJ;
    public volatile PzComponent LJFF;

    public PzComponent() {
        this(null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PzComponent)) {
            return false;
        }
        PzComponent pzComponent = (PzComponent) obj;
        return Intrinsics.areEqual(this.LIZ, pzComponent.LIZ) && Intrinsics.areEqual(this.LIZIZ, pzComponent.LIZIZ) && Intrinsics.areEqual(this.LIZJ, pzComponent.LIZJ) && Intrinsics.areEqual(this.LIZLLL, pzComponent.LIZLLL);
    }

    public final int hashCode() {
        WeakReference<InterfaceC1791130wbM> weakReference = this.LIZ;
        int iHashCode = (weakReference == null ? 0 : weakReference.hashCode()) * 31;
        C1790680wad c1790680wad = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1790680wad == null ? 0 : c1790680wad.hashCode())) * 31;
        C1790490waK c1790490waK = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1790490waK == null ? 0 : c1790490waK.hashCode())) * 31;
        C1790700waf c1790700waf = this.LIZLLL;
        return iHashCode3 + (c1790700waf != null ? c1790700waf.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PzComponent(engine=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(", model=");
        sb.append(this.LIZJ);
        sb.append(", stateInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1790950wb4
    public final boolean LIZ() {
        C1790700waf c1790700waf = this.LIZLLL;
        if (c1790700waf == null || !c1790700waf.LIZIZ) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1790950wb4
    public final boolean LIZIZ() {
        C1790700waf c1790700waf = this.LIZLLL;
        if (c1790700waf == null || !c1790700waf.LJFF) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1790950wb4
    public final List<String> LIZJ() {
        C1790700waf c1790700waf = this.LIZLLL;
        if (c1790700waf != null) {
            return c1790700waf.LJIIIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1790950wb4
    public final String LIZLLL() {
        C1790700waf c1790700waf = this.LIZLLL;
        if (c1790700waf != null) {
            return c1790700waf.LJII;
        }
        return null;
    }

    @Override // X.InterfaceC1790950wb4
    public final String LJ() {
        C1790700waf c1790700waf = this.LIZLLL;
        if (c1790700waf != null) {
            return c1790700waf.LJIIIIZZ;
        }
        return null;
    }

    @Override // X.InterfaceC1790950wb4
    public final boolean LJFF() {
        C1790700waf c1790700waf = this.LIZLLL;
        if (c1790700waf != null) {
            return c1790700waf.LJI;
        }
        return false;
    }

    @Override // X.InterfaceC1790950wb4
    public final List<String> LJII() {
        C1790680wad c1790680wad = this.LIZIZ;
        if (c1790680wad != null) {
            return c1790680wad.LIZIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1790950wb4
    public final InterfaceC1791130wbM LJIIIIZZ() {
        WeakReference<InterfaceC1791130wbM> weakReference = this.LIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // X.InterfaceC1790950wb4
    public final Map<Object, Object> LJIIJ() {
        C1790490waK c1790490waK = this.LIZJ;
        if (c1790490waK != null) {
            return c1790490waK.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1790950wb4
    public final Map<Object, Object> getExtra() {
        C1790680wad c1790680wad = this.LIZIZ;
        if (c1790680wad != null) {
            return c1790680wad.LIZLLL;
        }
        return null;
    }

    @Override // X.InterfaceC1790950wb4
    public final long getShowTime() {
        C1790700waf c1790700waf = this.LIZLLL;
        if (c1790700waf != null) {
            return c1790700waf.LIZLLL;
        }
        return 0L;
    }

    @Override // X.InterfaceC1790950wb4
    public final String id() {
        String str;
        C1790680wad c1790680wad = this.LIZIZ;
        if (c1790680wad == null || (str = c1790680wad.LIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1790950wb4
    public final String state() {
        String str;
        C1790700waf c1790700waf = this.LIZLLL;
        if (c1790700waf == null || (str = c1790700waf.LIZ) == null) {
            return "none";
        }
        return str;
    }

    @Override // X.InterfaceC1790950wb4
    public final String type() {
        String strLJFF;
        C1790490waK c1790490waK = this.LIZJ;
        if (c1790490waK == null || (strLJFF = c1790490waK.LJFF()) == null) {
            return "";
        }
        return strLJFF;
    }

    @Override // X.InterfaceC1790950wb4
    public final String domain() {
        InterfaceC1791130wbM interfaceC1791130wbM;
        WeakReference<InterfaceC1791130wbM> weakReference = this.LIZ;
        if (weakReference != null && (interfaceC1791130wbM = weakReference.get()) != null) {
            return interfaceC1791130wbM.getDomain();
        }
        return null;
    }

    @Override // X.InterfaceC1790950wb4
    public final boolean valid() {
        if (!LIZ() || this.LJ == 2 || this.LIZJ == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1790950wb4
    public final void LJI(String str) {
        if (str != null && str.length() != 0) {
            C1790700waf c1790700waf = this.LIZLLL;
            List<String> arrayList = null;
            if (c1790700waf != null) {
                arrayList = c1790700waf.LJIIIZ;
            }
            if (!TypeIntrinsics.isMutableList(arrayList) || arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(str)) {
                arrayList.add(str);
                C1790700waf c1790700waf2 = this.LIZLLL;
                if (c1790700waf2 != null) {
                    c1790700waf2.LJIIIZ = arrayList;
                }
            }
        }
    }

    @Override // X.InterfaceC1790950wb4
    public final void LJIIIZ(String str) {
        if (str != null && str.length() != 0) {
            C1790700waf c1790700waf = this.LIZLLL;
            List<String> arrayList = null;
            if (c1790700waf != null) {
                arrayList = c1790700waf.LJIIIZ;
            }
            if (!TypeIntrinsics.isMutableList(arrayList) || arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.remove(str);
            C1790700waf c1790700waf2 = this.LIZLLL;
            if (c1790700waf2 != null) {
                c1790700waf2.LJIIIZ = arrayList;
            }
        }
    }

    public PzComponent(WeakReference weakReference, C1790680wad c1790680wad, C1790700waf c1790700waf, int i) {
        weakReference = (i & 1) != 0 ? null : weakReference;
        c1790680wad = (i & 2) != 0 ? null : c1790680wad;
        c1790700waf = (i & 8) != 0 ? null : c1790700waf;
        this.LIZ = weakReference;
        this.LIZIZ = c1790680wad;
        this.LIZJ = null;
        this.LIZLLL = c1790700waf;
    }
}
