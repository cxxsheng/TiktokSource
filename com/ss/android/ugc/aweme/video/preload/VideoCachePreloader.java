package com.ss.android.ugc.aweme.video.preload;

import X.C1241740iJF;
import X.C1326720kWJ;
import X.C13S6;
import X.C13SJ;
import X.C13T6;
import X.C13TS;
import X.C13UU;
import X.C13UV;
import X.C13V2;
import X.C13VI;
import X.C13VT;
import X.C13VU;
import X.C19842712da;
import X.C19843112de;
import X.C20048813Pv;
import X.C20059013Tt;
import X.C20059413Tx;
import X.C20061513Us;
import X.C20061613Ut;
import X.C20061813Uv;
import X.C20063913Vq;
import X.C20117813gr;
import X.C20141413kf;
import X.InterfaceC1326710kWI;
import X.InterfaceC20053613Rr;
import X.InterfaceC20054213Rx;
import X.InterfaceC20069313Xs;
import X.InterfaceC791210Uu4;
import X.RunnableC20061713Uu;
import Y.ARunnableS163S0000000_40;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.preload.IPreloader;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTaskInfo;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.model.ExCacheDir;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.toutiao.proxyserver.Preloader;
import com.toutiao.proxyserver.Proxy;
import java.io.File;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class VideoCachePreloader implements IPreloader {
    public static File LJIILLIIL;
    public static final String LJIIZILJ = IVideoPreloadManager.Type.VideoCache.getCacheDirName();
    public static File LJIJ;
    public C13TS LIZ;
    public boolean LIZIZ;
    public long LIZLLL;
    public final IVideoPreloadConfig LJ;
    public WeakReference<C13VI> LJIIL;
    public C20061513Us LJIILIIL;
    public boolean LJIILJJIL;
    public double LIZJ = -1.0d;
    public Runnable LJFF = new ARunnableS163S0000000_40(7);
    public final Map<String, C20117813gr> LJI = Collections.synchronizedMap(new LinkedHashMap<String, C20117813gr>() { // from class: com.ss.android.ugc.aweme.video.preload.VideoCachePreloader.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, C20117813gr> entry) {
            if (size() > 10) {
                return true;
            }
            return false;
        }
    });
    public final Map<String, List<C20117813gr>> LJII = Collections.synchronizedMap(new LinkedHashMap<String, List<C20117813gr>>() { // from class: com.ss.android.ugc.aweme.video.preload.VideoCachePreloader.2
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, List<C20117813gr>> entry) {
            if (size() > 10) {
                return true;
            }
            return false;
        }
    });
    public final Map<String, List<C13UV>> LJIIIIZZ = Collections.synchronizedMap(new LinkedHashMap<String, List<C13UV>>() { // from class: com.ss.android.ugc.aweme.video.preload.VideoCachePreloader.3
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, List<C13UV>> entry) {
            if (size() > 10) {
                return true;
            }
            return false;
        }
    });
    public final HashMap<String, List<C13UU>> LJIIIZ = new LinkedHashMap<String, List<C13UU>>() { // from class: com.ss.android.ugc.aweme.video.preload.VideoCachePreloader.4
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, List<C13UU>> entry) {
            if (size() > 10) {
                return true;
            }
            return false;
        }
    };
    public final HashMap<String, C13V2> LJIIJ = new LinkedHashMap<String, C13V2>() { // from class: com.ss.android.ugc.aweme.video.preload.VideoCachePreloader.5
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, C13V2> entry) {
            if (size() > 10) {
                return true;
            }
            return false;
        }
    };
    public final List<WeakReference<InterfaceC20053613Rr>> LJIIJJI = new CopyOnWriteArrayList();
    public C13UU LJIILL = null;

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LIZIZ(SimVideoUrlModel simVideoUrlModel, PreloadTaskInfo preloadTaskInfo) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LIZJ(int i, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LIZLLL(InterfaceC20054213Rx interfaceC20054213Rx) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJ(String str, int i, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJIIIIZZ(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJIIIZ(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJIIJJI(ExCacheDir exCacheDir, int i) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJIILIIL(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJIILJJIL(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIILL(InterfaceC1326710kWI interfaceC1326710kWI) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIILLIIL(Map<String, String> map) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJIJ(String str, String str2) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJIJJ(SimVideoUrlModel simVideoUrlModel) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final String LJIJJLI(SimVideoUrlModel simVideoUrlModel) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJIL(String str, int i, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJ(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJI(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ int LJJIII() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJIIJ(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJIIJZLJL(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJIIZ(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJIJIIJIL(int i) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJIJIL(String str, InterfaceC791210Uu4 interfaceC791210Uu4) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJIJL(String str, boolean z, boolean z2, List list) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJJ(int i, int i2, String str, List list) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJJIL(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJJ(C1326720kWJ c1326720kWJ) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJJJI() {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJJJIZL(InterfaceC20054213Rx interfaceC20054213Rx) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJJJJ() {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJJJJL(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJJJLI(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJJJLL(String str, C13SJ c13sj) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJJLIIL(String str, String str2, String str3) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJJLL(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ boolean LJJJZ(SimVideoUrlModel simVideoUrlModel, long j, PreloadType preloadType, IPreloader.TaskConfig taskConfig, InterfaceC20069313Xs interfaceC20069313Xs) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJLI(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJLIIIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ long LJJLIIIJJIZ(String str) {
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ long LJJLIIIJL(SimVideoUrlModel simVideoUrlModel) {
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJLIIIJLJLI(String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJLIIJ(int i) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJLIL(int i, String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ int LJJLJ(int i) {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void LJJLJLI(int i, String str) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ boolean isCacheAboveOrComplete(SimVideoUrlModel simVideoUrlModel, int i) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final /* synthetic */ void updateAppState(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final long LJJLIIIJ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final File LJJLIIIJJI() {
        return LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final double LJJLIIIJLLLLLLLZ() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final String LJJJJZ() {
        if (Proxy.LJIIJJI) {
            return "ttnet";
        }
        return "okhttp";
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void cancelAll() {
        if (LJII()) {
            this.LJIILIIL.LJ(2);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void clearCache() {
        if (LJII()) {
            this.LJIILIIL.LJ(3);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final boolean LJII() {
        SimRadar.keyScan("VideoCachePreloader", "checkInit-start", new Object[0]);
        if (this.LJIILIIL != null) {
            return true;
        }
        LJJIJ();
        try {
            C20061513Us c20061513Us = new C20061513Us(this);
            this.LJIILIIL = c20061513Us;
            ThreadMethodProxy.start(c20061513Us);
            SimRadar.keyScan("VideoCachePreloader", "checkInit-end", new Object[0]);
            this.LJFF.run();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.vid39", "chin", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public VideoCachePreloader() {
        C1241740iJF.LIZ.getClass();
        this.LJ = C20048813Pv.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ() {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.preload.VideoCachePreloader.LJJIJ():void");
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJLZIJ(C13S6 c13s6) {
        this.LJFF = c13s6;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJLIIIJILLIZJL(int i) {
        cancelAll();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final boolean LJJIIZI(SimVideoUrlModel simVideoUrlModel) {
        if (simVideoUrlModel == null) {
            return false;
        }
        return isCache(simVideoUrlModel);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final List<C13UU> LJJJI(SimVideoUrlModel simVideoUrlModel) {
        return this.LJIIIZ.get(simVideoUrlModel.getBitRatedRatioUri());
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final int LJJJJZI(SimVideoUrlModel simVideoUrlModel) {
        if (simVideoUrlModel != null) {
            return (int) C13VT.LIZ.LIZ(simVideoUrlModel.getBitRatedRatioUri());
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final List<C20117813gr> LIZ(SimVideoUrlModel simVideoUrlModel) {
        List<C20117813gr> list = this.LJII.get(simVideoUrlModel.getBitRatedRatioUri());
        if (list == null) {
            return null;
        }
        return new ArrayList(list);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJIFFI(SimVideoUrlModel simVideoUrlModel) {
        if (LJII()) {
            C20061513Us c20061513Us = this.LJIILIIL;
            C20061813Uv c20061813UvLJII = c20061513Us.LJII(1, simVideoUrlModel, -1L);
            C20061613Ut c20061613Ut = c20061513Us.y;
            c20061613Ut.LIZ.post(new RunnableC20061713Uu(c20061613Ut.LIZIZ, c20061813UvLJII));
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final C20117813gr LJJII(SimVideoUrlModel simVideoUrlModel) {
        try {
            return this.LJI.get(simVideoUrlModel.getBitRatedRatioUri());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.vid39", "grei", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final long LJJIZ(String str) {
        C19843112de c19843112deLIZIZ;
        C19842712da c19842712da = Preloader.LIZIZ().LIZLLL;
        if (c19842712da != null && !TextUtils.isEmpty(str) && (c19843112deLIZIZ = c19842712da.LIZIZ(0, C20063913Vq.LIZ(str))) != null) {
            return c19843112deLIZIZ.LIZJ;
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final boolean isCache(SimVideoUrlModel simVideoUrlModel) {
        if (simVideoUrlModel == null || C13VT.LIZ.LIZ(simVideoUrlModel.getBitRatedRatioUri()) <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJFF(InterfaceC20053613Rr interfaceC20053613Rr) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((CopyOnWriteArrayList) this.LJIIJJI).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference.get() == interfaceC20053613Rr) {
                arrayList.add(reference);
            }
        }
        ((CopyOnWriteArrayList) this.LJIIJJI).removeAll(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final long LJJIJIIJI(String str) {
        File fileLJ;
        C13VU c13vu = Preloader.LIZIZ().LJ;
        if (c13vu != null && !TextUtils.isEmpty(str) && (fileLJ = c13vu.LJ(C20063913Vq.LIZ(str))) != null) {
            long length = fileLJ.length();
            if (length > 0) {
                return length;
            }
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJIJLIJ(InterfaceC20053613Rr interfaceC20053613Rr) {
        Iterator it = ((CopyOnWriteArrayList) this.LJIIJJI).iterator();
        if (it.hasNext() && ((Reference) it.next()).get() == interfaceC20053613Rr) {
            return;
        }
        ((CopyOnWriteArrayList) this.LJIIJJI).add(new WeakReference(interfaceC20053613Rr));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final C20059013Tt LJJL(SimVideoUrlModel simVideoUrlModel) {
        try {
            List<C13UV> list = this.LJIIIIZZ.get(simVideoUrlModel.getBitRatedRatioUri());
            if (list != null && list.size() > 0) {
                C20059013Tt c20059013Tt = new C20059013Tt();
                c20059013Tt.LIZJ = list.size();
                for (C13UV c13uv : list) {
                    if (c13uv != null) {
                        c20059013Tt.LIZ += c13uv.LIZJ;
                        c20059013Tt.LIZIZ += c13uv.LIZIZ;
                    }
                }
                return c20059013Tt;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.vid39", "reatii", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final long LJIJI(SimBitRate simBitRate, boolean z) {
        if (simBitRate != null) {
            return LJJIZ(simBitRate.getUrlKey());
        }
        return -1L;
    }

    public static JSONObject LJIIZILJ(String str, String str2, String str3) {
        if (!C20059413Tx.LIZ().isEnabled()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                jSONObject.put("tag", str);
                jSONObject.put("msg", str2);
                jSONObject.put("vid", str3);
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.vid39", "gen1alojson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return jSONObject;
            }
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final String LJIIJ(SimVideoUrlModel simVideoUrlModel, String str, String[] strArr) {
        if (this.LJ.getCacheHelper().isEnabled()) {
            String strLIZIZ = this.LJ.getCacheHelper().LIZIZ(simVideoUrlModel.getSourceId());
            if (this.LJ.getCacheHelper().LIZ(strLIZIZ)) {
                return strLIZIZ;
            }
        }
        return C20141413kf.LIZIZ().LIZLLL(str, false, strArr);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final boolean LJI(SimVideoUrlModel simVideoUrlModel, long j, PreloadType preloadType, IPreloader.TaskConfig taskConfig) {
        if (!LJII()) {
            return false;
        }
        SimRadar.keyScan("VideoCachePreloader", "preload-1", simVideoUrlModel.getLogLabel());
        C20061513Us c20061513Us = this.LJIILIIL;
        C20061813Uv c20061813UvLJII = c20061513Us.LJII(0, simVideoUrlModel, j);
        C20061613Ut c20061613Ut = c20061513Us.y;
        c20061613Ut.LIZ.post(new RunnableC20061713Uu(c20061613Ut.LIZIZ, c20061813UvLJII));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIIL(SimVideoUrlModel simVideoUrlModel, String str, boolean z, boolean z2, C13T6 c13t6) {
        if (c13t6 != null) {
            c13t6.LIZ(1);
        }
    }
}
