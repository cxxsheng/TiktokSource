package com.bytedance.lottie;

import X.C1900200zRH;
import X.C1900210zRI;
import X.C1900240zRL;
import X.C2366671Hdu;
import X.C2367571HfM;
import X.C2367621HfR;
import Y.ACallableS22S1100000_37;
import android.graphics.Rect;
import androidx.collection.RenamedLongSparseArray;
import androidx.collection.RenamedSparseArrayCompat;
import com.bytedance.lottie.model.layer.Layer;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes49.dex */
public final class LottieComposition {
    public Map<String, List<Layer>> LIZJ;
    public Map<String, C1900200zRH> LIZLLL;
    public Map<String, C2367621HfR> LJ;
    public RenamedSparseArrayCompat<C2367571HfM> LJFF;
    public RenamedLongSparseArray<Layer> LJI;
    public List<Layer> LJII;
    public Rect LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public boolean LJIILIIL;
    public final C2366671Hdu LIZ = new C2366671Hdu();
    public final HashSet<String> LIZIZ = new HashSet<>();
    public final Set<String> LJIIL = new HashSet();
    public int LJIILJJIL = 0;

    public final float LIZIZ() {
        return (long) (((this.LJIIJ - this.LJIIIZ) / this.LJIIJJI) * 1000.0f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<Layer> it = this.LJII.iterator();
        while (it.hasNext()) {
            sb.append(it.next().LIZ("\t"));
        }
        return sb.toString();
    }

    public final void LIZ(String str) {
        this.LIZIZ.add(str);
    }

    /* loaded from: classes32.dex */
    public static class Factory {
        public static Cancellable fromInputStream(InputStream inputStream, OnCompositionLoadedListener onCompositionLoadedListener) {
            C1900240zRL c1900240zRL = new C1900240zRL(onCompositionLoadedListener);
            C1900210zRI.LIZ(null, new ACallableS22S1100000_37(inputStream, null, 6)).LIZIZ(c1900240zRL);
            return c1900240zRL;
        }
    }
}
