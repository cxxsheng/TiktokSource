package com.bytedance.covode.number;

import X.C1016850cSW;
import X.C1016860cSX;
import X.C1I1K;
import X.C1I1M;
import X.C459300Hsz;
import X.C800702xm;
import X.InterfaceC1016870cSY;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.covode.number.CovodeNumberImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes49.dex */
public class CovodeNumberImpl extends Covode {
    public static final CovodeNumberImpl LIZIZ = new CovodeNumberImpl();
    public static C1I1K LIZJ = new C1I1K();
    public C1016850cSW LIZ;

    public static native void initRecorder(String str, int i, boolean z);

    public native void clearBitmap();

    public native void recordClassIndexToFile(int i);

    @Override // com.bytedance.covode.number.Covode
    public final synchronized boolean report(InterfaceC1016870cSY interfaceC1016870cSY) {
        if (MaxIndexGetter.getMaxIndex() == Integer.MIN_VALUE) {
            return false;
        }
        C1016850cSW c1016850cSW = this.LIZ;
        if (c1016850cSW == null) {
            return false;
        }
        C1016860cSX c1016860cSX = c1016850cSW.LIZ;
        if (!c1016860cSX.LIZIZ) {
            return false;
        }
        if (C459300Hsz.LIZLLL(c1016860cSX) == null) {
            return false;
        }
        File fileLJ = C459300Hsz.LJ(new C1I1M(this));
        if (fileLJ == null) {
            return false;
        }
        ((HashMap) C800702xm.LIZ).put("tag_upload", Long.valueOf(System.currentTimeMillis()));
        interfaceC1016870cSY.LIZ(fileLJ);
        return false;
    }

    @Override // com.bytedance.covode.number.Covode
    public final synchronized boolean start(C1016850cSW c1016850cSW) {
        if (MaxIndexGetter.getMaxIndex() == Integer.MIN_VALUE) {
            return false;
        }
        if (!c1016850cSW.LIZIZ) {
            this.LIZ = c1016850cSW;
            LIZJ.LIZ.clear();
            LIZJ.LIZIZ.clear();
            return false;
        }
        C1016860cSX c1016860cSX = c1016850cSW.LIZ;
        File fileLIZLLL = C459300Hsz.LIZLLL(c1016860cSX);
        if (fileLIZLLL == null) {
            return false;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("covode_number");
            initRecorder(new File(fileLIZLLL, "record").getPath(), MaxIndexGetter.getMaxIndex(), c1016860cSX.LIZIZ);
            this.LIZ = c1016850cSW;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1).execute(new Runnable() { // from class: X.1I1L
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1I1K c1i1k = CovodeNumberImpl.LIZJ;
                    if (c1i1k == null) {
                        return;
                    }
                    LinkedBlockingQueue<Integer> linkedBlockingQueue = c1i1k.LIZ;
                    LinkedBlockingQueue<Short> linkedBlockingQueue2 = c1i1k.LIZIZ;
                    if (linkedBlockingQueue != null) {
                        if (this.a.LIZ.LIZIZ) {
                            Iterator<Integer> it = linkedBlockingQueue.iterator();
                            while (it.hasNext()) {
                                this.a.recordClassIndexToFile(it.next().intValue());
                            }
                        }
                        linkedBlockingQueue.clear();
                    }
                    if (linkedBlockingQueue2 != null) {
                        if (this.a.LIZ.LIZIZ) {
                            Iterator<Short> it2 = linkedBlockingQueue2.iterator();
                            while (it2.hasNext()) {
                                this.a.recordClassIndexToFile(it2.next().shortValue());
                            }
                        }
                        linkedBlockingQueue2.clear();
                    }
                    CovodeNumberImpl.LIZJ = null;
                }
            });
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.covode.number.CovodeNumberImpl", "st", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return true;
    }
}
