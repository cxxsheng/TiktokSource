package com.ss.android.ugc.aweme.video.preload;

import X.C1326720kWJ;
import X.C13S6;
import X.C13SJ;
import X.C13T6;
import X.C13UU;
import X.C20059013Tt;
import X.C20117813gr;
import X.InterfaceC1326710kWI;
import X.InterfaceC20053613Rr;
import X.InterfaceC20054213Rx;
import X.InterfaceC20069313Xs;
import X.InterfaceC791210Uu4;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTaskInfo;
import com.ss.android.ugc.playerkit.model.ExCacheDir;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.io.File;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public interface IPreloader {
    List<C20117813gr> LIZ(SimVideoUrlModel simVideoUrlModel);

    void LIZIZ(SimVideoUrlModel simVideoUrlModel, PreloadTaskInfo preloadTaskInfo);

    void LIZJ(int i, int i2);

    void LIZLLL(InterfaceC20054213Rx interfaceC20054213Rx);

    void LJ(String str, int i, int i2);

    void LJFF(InterfaceC20053613Rr interfaceC20053613Rr);

    boolean LJI(SimVideoUrlModel simVideoUrlModel, long j, PreloadType preloadType, TaskConfig taskConfig);

    boolean LJII();

    void LJIIIIZZ(String str);

    void LJIIIZ(String str);

    String LJIIJ(SimVideoUrlModel simVideoUrlModel, String str, String[] strArr);

    void LJIIJJI(ExCacheDir exCacheDir, int i);

    void LJIIL(SimVideoUrlModel simVideoUrlModel, String str, boolean z, boolean z2, C13T6 c13t6);

    void LJIILIIL(String str);

    void LJIILJJIL(String str);

    void LJIILL(InterfaceC1326710kWI interfaceC1326710kWI);

    void LJIILLIIL(Map<String, String> map);

    void LJIJ(String str, String str2);

    long LJIJI(SimBitRate simBitRate, boolean z);

    void LJIJJ(SimVideoUrlModel simVideoUrlModel);

    String LJIJJLI(SimVideoUrlModel simVideoUrlModel);

    void LJIL(String str, int i, int i2);

    void LJJ(String str);

    void LJJI(String str);

    void LJJIFFI(SimVideoUrlModel simVideoUrlModel);

    C20117813gr LJJII(SimVideoUrlModel simVideoUrlModel);

    int LJJIII();

    void LJJIIJ(String str);

    void LJJIIJZLJL(String str);

    void LJJIIZ(String str);

    boolean LJJIIZI(SimVideoUrlModel simVideoUrlModel);

    long LJJIJIIJI(String str);

    void LJJIJIIJIL(int i);

    void LJJIJIL(String str, InterfaceC791210Uu4<String> interfaceC791210Uu4);

    void LJJIJL(String str, boolean z, boolean z2, List list);

    void LJJIJLIJ(InterfaceC20053613Rr interfaceC20053613Rr);

    void LJJIL();

    long LJJIZ(String str);

    void LJJJ(int i, int i2, String str, List list);

    List<C13UU> LJJJI(SimVideoUrlModel simVideoUrlModel);

    void LJJJIL(String str);

    void LJJJJ(C1326720kWJ c1326720kWJ);

    void LJJJJI();

    void LJJJJIZL(InterfaceC20054213Rx interfaceC20054213Rx);

    void LJJJJJ();

    void LJJJJJL(String str);

    void LJJJJLI(String str);

    void LJJJJLL(String str, C13SJ c13sj);

    String LJJJJZ();

    int LJJJJZI(SimVideoUrlModel simVideoUrlModel);

    void LJJJLIIL(String str, String str2, String str3);

    void LJJJLL(String str, boolean z);

    void LJJJLZIJ(C13S6 c13s6);

    boolean LJJJZ(SimVideoUrlModel simVideoUrlModel, long j, PreloadType preloadType, TaskConfig taskConfig, InterfaceC20069313Xs interfaceC20069313Xs);

    C20059013Tt LJJL(SimVideoUrlModel simVideoUrlModel);

    void LJJLI(String str);

    void LJJLIIIIJ();

    long LJJLIIIJ();

    void LJJLIIIJILLIZJL(int i);

    File LJJLIIIJJI();

    long LJJLIIIJJIZ(String str);

    long LJJLIIIJL(SimVideoUrlModel simVideoUrlModel);

    void LJJLIIIJLJLI(String str);

    double LJJLIIIJLLLLLLLZ();

    void LJJLIIJ(int i);

    void LJJLIL(int i, String str);

    int LJJLJ(int i);

    void LJJLJLI(int i, String str);

    void cancelAll();

    void clearCache();

    boolean isCache(SimVideoUrlModel simVideoUrlModel);

    boolean isCacheAboveOrComplete(SimVideoUrlModel simVideoUrlModel, int i);

    void updateAppState(boolean z);

    public static class TaskConfig {
        public int LIZ;
        public final boolean LIZIZ;

        public TaskConfig(boolean z) {
            this.LIZIZ = z;
        }
    }
}
