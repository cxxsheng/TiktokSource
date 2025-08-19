package com.ss.android.ugc.aweme.video.preload;

import X.C1326720kWJ;
import X.C13SD;
import X.C13SJ;
import X.C13T6;
import X.C13UU;
import X.C20059013Tt;
import X.C20117813gr;
import X.InterfaceC1326710kWI;
import X.InterfaceC20053613Rr;
import X.InterfaceC20054213Rx;
import X.InterfaceC20069313Xs;
import com.ss.android.ugc.aweme.video.preload.IPreloader;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTaskInfo;
import com.ss.android.ugc.playerkit.model.ExCacheDir;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.io.File;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public interface IVideoPreloadManager {
    List<C20117813gr> LIZ(SimVideoUrlModel simVideoUrlModel);

    void LIZIZ(SimVideoUrlModel simVideoUrlModel, PreloadTaskInfo preloadTaskInfo);

    void LIZJ(int i, int i2);

    void LIZLLL(InterfaceC20054213Rx interfaceC20054213Rx);

    void LJFF(InterfaceC20053613Rr interfaceC20053613Rr);

    boolean LJI(SimVideoUrlModel simVideoUrlModel, long j, PreloadType preloadType, IPreloader.TaskConfig taskConfig);

    void LJII();

    void LJIIIIZZ(String str);

    void LJIIIZ(String str);

    String LJIIJ(SimVideoUrlModel simVideoUrlModel, String str, String[] strArr);

    void LJIIJJI(ExCacheDir exCacheDir, int i);

    void LJIIL(SimVideoUrlModel simVideoUrlModel, String str, boolean z, boolean z2, C13T6 c13t6);

    void LJIILIIL(String str);

    void LJIILJJIL(String str);

    void LJIILL(InterfaceC1326710kWI interfaceC1326710kWI);

    void LJIILLIIL(Map<String, String> map);

    IPreloader LJIIZILJ();

    void LJIJ(String str, String str2);

    long LJIJI(SimBitRate simBitRate, boolean z);

    void LJIJJ(SimVideoUrlModel simVideoUrlModel);

    String LJIJJLI(SimVideoUrlModel simVideoUrlModel);

    void LJJ(String str);

    void LJJI(String str);

    void LJJIFFI(SimVideoUrlModel simVideoUrlModel);

    C20117813gr LJJII(SimVideoUrlModel simVideoUrlModel);

    int LJJIII();

    void LJJIIJ(String str);

    void LJJIIJZLJL(String str);

    void LJJIIZ(String str);

    boolean LJJIIZI(SimVideoUrlModel simVideoUrlModel);

    void LJJIJ(String str);

    long LJJIJIIJI(String str);

    void LJJIJIIJIL(int i);

    void LJJIJL(String str, boolean z, boolean z2, List list);

    void LJJIJLIJ(InterfaceC20053613Rr interfaceC20053613Rr);

    void LJJIL();

    long LJJIZ(String str);

    List<C13UU> LJJJI(SimVideoUrlModel simVideoUrlModel);

    void LJJJIL(String str);

    void LJJJJ(C1326720kWJ c1326720kWJ);

    void LJJJJI();

    void LJJJJIZL(InterfaceC20054213Rx interfaceC20054213Rx);

    void LJJJJJ();

    void LJJJJJL(String str);

    long LJJJJL(SimVideoUrlModel simVideoUrlModel);

    void LJJJJLI(String str);

    void LJJJJLL(String str, C13SJ c13sj);

    String LJJJJZ();

    int LJJJJZI(SimVideoUrlModel simVideoUrlModel);

    void LJJJLIIL(String str, String str2, String str3);

    boolean LJJJLL(SimVideoUrlModel simVideoUrlModel, long j);

    void LJJJLZIJ(String str);

    void LJJJZ(String str);

    void LJJL();

    boolean LJJLIIIIJ(SimVideoUrlModel simVideoUrlModel);

    boolean LJJLIIIJ(SimVideoUrlModel simVideoUrlModel, long j, PreloadType preloadType);

    boolean LJJLIIIJILLIZJL(SimVideoUrlModel simVideoUrlModel, long j, PreloadType preloadType, InterfaceC20069313Xs interfaceC20069313Xs);

    void LJJLIIIJJIZ();

    void LJJLIIIJL(String str);

    int LJJLIIIJLJLI(IODemandType iODemandType);

    void LJJLIIIJLLLLLLLZ(C13SD c13sd, boolean z, boolean z2, String str);

    int LJJLIIJ(SimVideoUrlModel simVideoUrlModel);

    void LJJLIL();

    void LJJLJ();

    C20059013Tt LJJLJLI(SimVideoUrlModel simVideoUrlModel);

    void LJJLL();

    void cancelAll();

    void clearCache();

    File getCacheDir();

    boolean isCache(SimVideoUrlModel simVideoUrlModel);

    boolean isCacheAboveOrComplete(SimVideoUrlModel simVideoUrlModel, int i);

    boolean isInited();

    void updateAppState(boolean z);

    public enum Type {
        VideoCache("com.ss.android.ugc.aweme.video.preload.VideoCachePreloader", "cache"),
        MediaLoader("com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader", "cachev2");

        public String cacheDir;
        public String type;

        public String getCacheDirName() {
            return this.cacheDir;
        }

        public String getType() {
            return this.type;
        }

        Type(String str, String str2) {
            this.type = str;
            this.cacheDir = str2;
        }
    }

    /* loaded from: classes13.dex */
    public enum IODemandType {
        Default(-1),
        Label(-2),
        Multi(-3);

        public int type;

        IODemandType(int i) {
            this.type = i;
        }
    }
}
