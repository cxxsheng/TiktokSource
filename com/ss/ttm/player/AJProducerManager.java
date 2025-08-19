package com.ss.ttm.player;

import X.C0IQJ;
import X.C1783100wOP;
import X.C1783110wOQ;
import android.media.ImageReader;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes30.dex */
public class AJProducerManager {
    public static final HashMap<Long, C1783110wOQ> LIZ = new HashMap<>();
    public static final ArrayList<C1783100wOP> LIZIZ = new ArrayList<>();
    public static final ArrayList<C1783100wOP> LIZJ = new ArrayList<>();

    public static void LIZ(ImageReader.OnImageAvailableListener onImageAvailableListener, int i) {
        if (onImageAvailableListener != null) {
            try {
                Class<?> cls = onImageAvailableListener.getClass();
                Class<?> cls2 = Integer.TYPE;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("setIntOption", cls2, cls2), onImageAvailableListener, new Object[]{1, Integer.valueOf(i)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJProducerManager", "notifyImageReaderStatus", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static synchronized void releaseSurface(long j, int i) {
        C1783100wOP c1783100wOPRemove;
        ImageReader imageReader;
        Iterator<C1783100wOP> it = LIZJ.iterator();
        while (it.hasNext()) {
            C1783100wOP next = it.next();
            if (next.LIZJ == j && next.LIZIZ == i) {
                it.remove();
                next.LIZ(null, null);
                next.LIZJ = 0L;
                ArrayList<C1783100wOP> arrayList = LIZIZ;
                if (arrayList.size() >= 2 && (imageReader = (c1783100wOPRemove = arrayList.remove(0)).LIZ) != null) {
                    imageReader.close();
                    c1783100wOPRemove.LIZ = null;
                }
                arrayList.add(next);
            }
        }
    }

    public static synchronized Surface getAvailableSurface(long j, int i, int i2) {
        Surface surface = null;
        if (j == 0) {
            return null;
        }
        C1783110wOQ c1783110wOQ = LIZ.get(Long.valueOf(j));
        if (c1783110wOQ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no listener,playerId:");
            sb.append(j);
            C0IQJ.LIZLLL(null, "AJProducerManager", StringBuilderCache.release(sb));
            return null;
        }
        Iterator<C1783100wOP> it = LIZJ.iterator();
        while (it.hasNext()) {
            C1783100wOP next = it.next();
            if (next.LIZJ == j && next.LIZIZ == i) {
                ImageReader imageReader = next.LIZ;
                if (imageReader != null) {
                    surface = imageReader.getSurface();
                }
                return surface;
            }
        }
        Iterator<C1783100wOP> it2 = LIZIZ.iterator();
        while (it2.hasNext()) {
            C1783100wOP next2 = it2.next();
            if ((i == 2 && next2.LIZIZ == 2) || (i != 2 && next2.LIZIZ != 2)) {
                it2.remove();
                next2.LIZJ = j;
                LIZJ.add(next2);
                next2.LIZ(c1783110wOQ.LIZ, c1783110wOQ.LIZIZ);
                ImageReader imageReader2 = next2.LIZ;
                if (imageReader2 != null) {
                    surface = imageReader2.getSurface();
                }
                return surface;
            }
        }
        C1783100wOP c1783100wOP = new C1783100wOP(j, i);
        LIZJ.add(c1783100wOP);
        c1783100wOP.LIZ(c1783110wOQ.LIZ, c1783110wOQ.LIZIZ);
        ImageReader imageReader3 = c1783100wOP.LIZ;
        if (imageReader3 != null) {
            surface = imageReader3.getSurface();
        }
        return surface;
    }
}
