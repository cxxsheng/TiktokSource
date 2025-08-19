package com.lynx.animax.ability;

import X.C1139470feI;
import X.C1139500feL;
import X.C1139520feN;
import X.C1139530feO;
import X.C1139540feP;
import X.C1783410wOu;
import X.C1795420wiH;
import X.C1IOL;
import X.C2338781Ga1;
import X.InterfaceC1139450feG;
import X.InterfaceC1139550feQ;
import X.RunnableC1139510feM;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.animax.base.bridge.ReadableMap;
import com.lynx.animax.player.IVideoPlayer;
import com.lynx.animax.player.VideoPlayerImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes19.dex */
public class BaseAbility {
    public final TransmitHandler LIZ;
    public final List<InterfaceC1139450feG> LIZIZ;
    public WeakReference<InterfaceC1139550feQ> LIZJ;
    public final C1783410wOu LIZLLL;
    public final C1139530feO LJ;
    public final C2338781Ga1 LJFF;

    public String LJIIJJI(String str) {
        return str;
    }

    public C1139520feN LJIIJ() {
        return C1139520feN.LIZIZ;
    }

    public BaseAbility() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseAbility_<init>_mMainThreadHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new CopyOnWriteArrayList();
        C1783410wOu c1783410wOu = new C1783410wOu(LJIIJ());
        this.LIZLLL = c1783410wOu;
        this.LJ = new C1139530feO(c1783410wOu);
        this.LJFF = new C2338781Ga1(c1783410wOu);
    }

    public IVideoPlayer createVideoPlayer(long j) {
        C1139530feO c1139530feO = this.LJ;
        if (C1139540feP.LIZ[c1139530feO.LIZIZ.ordinal()] != 1) {
            return new VideoPlayerImpl(j, c1139530feO);
        }
        return new C1795420wiH(j, c1139530feO);
    }

    public void sendEvent(int i, ReadableMap readableMap) {
        HashMap<String, Object> mapAsHashMap = readableMap.asHashMap();
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            onEvent(i, mapAsHashMap);
        } else {
            this.LIZ.post(new RunnableC1139510feM(this, i, mapAsHashMap));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0feK] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0feJ] */
    public void onEvent(int i, final Map<String, Object> map) {
        InterfaceC1139550feQ interfaceC1139550feQ;
        if (((CopyOnWriteArrayList) this.LIZIZ).isEmpty()) {
        }
        switch (C1IOL.LIZ[Event.values()[i].ordinal()]) {
            case 1:
                C1139500feL c1139500feL = new C1139500feL(map);
                Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1139450feG) it.next()).LIZIZ(c1139500feL);
                }
                break;
            case 2:
                C1139500feL c1139500feL2 = new C1139500feL(map);
                Iterator it2 = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1139450feG) it2.next()).LJI(c1139500feL2);
                }
                break;
            case 3:
                C1139500feL c1139500feL3 = new C1139500feL(map);
                Iterator it3 = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                while (it3.hasNext()) {
                    ((InterfaceC1139450feG) it3.next()).LIZ(c1139500feL3);
                }
                break;
            case 4:
                C1139500feL c1139500feL4 = new C1139500feL(map);
                Iterator it4 = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                while (it4.hasNext()) {
                    ((InterfaceC1139450feG) it4.next()).LJFF(c1139500feL4);
                }
                break;
            case 5:
                C1139500feL c1139500feL5 = new C1139500feL(map);
                Iterator it5 = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                while (it5.hasNext()) {
                    ((InterfaceC1139450feG) it5.next()).LJ(c1139500feL5);
                }
                break;
            case 6:
                C1139470feI c1139470feI = new C1139470feI(map);
                Iterator it6 = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                while (it6.hasNext()) {
                    ((InterfaceC1139450feG) it6.next()).LIZJ(c1139470feI);
                }
                break;
            case 7:
                C1139500feL c1139500feL6 = new C1139500feL(map);
                Iterator it7 = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                while (it7.hasNext()) {
                    ((InterfaceC1139450feG) it7.next()).LJII(c1139500feL6);
                }
                break;
            case 8:
                ?? r2 = new C1139500feL(map) { // from class: X.0feJ
                };
                Iterator it8 = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                while (it8.hasNext()) {
                    ((InterfaceC1139450feG) it8.next()).LJIIIIZZ(r2);
                }
                break;
            case 9:
                WeakReference<InterfaceC1139550feQ> weakReference = this.LIZJ;
                if (weakReference != null && (interfaceC1139550feQ = weakReference.get()) != null) {
                    interfaceC1139550feQ.LIZ();
                    break;
                }
                break;
            case 10:
                ?? r22 = new C1139500feL(map) { // from class: X.0feK
                };
                Iterator it9 = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                while (it9.hasNext()) {
                    ((InterfaceC1139450feG) it9.next()).LIZLLL(r22);
                }
                break;
            case 11:
                C1139500feL c1139500feL7 = new C1139500feL(map);
                Iterator it10 = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                while (it10.hasNext()) {
                    ((InterfaceC1139450feG) it10.next()).LJIIIZ(c1139500feL7);
                }
                break;
        }
    }
}
