package com.ss.android.ugc.aweme.dsp.playerservice.api;

import X.C2194521Anv;
import X.C2195311ApC;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class AbsLunaPlaylist extends DspPlaylist {
    public final int LJIIJ = 30;

    public static void filterAndAddLunaSourceAt$default(AbsLunaPlaylist absLunaPlaylist, List infoList, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = -1;
            }
            absLunaPlaylist.getClass();
            Intrinsics.checkNotNullParameter(infoList, "infoList");
            ArrayList arrayList = new ArrayList();
            CopyOnWriteArrayList<C2194521Anv> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            Iterator it = infoList.iterator();
            while (it.hasNext()) {
                C2194521Anv c2194521Anv = (C2194521Anv) it.next();
                C2195311ApC c2195311ApC = CopyrightStatus.Companion;
                Long dspStatus = c2194521Anv.getDspStatus();
                c2195311ApC.getClass();
                CopyrightStatus copyrightStatusLIZ = C2195311ApC.LIZ(dspStatus);
                if (copyrightStatusLIZ != null && copyrightStatusLIZ.canPlay()) {
                    String str = c2194521Anv.LJFF;
                    if (str != null) {
                        if (absLunaPlaylist.LJFF.contains(str)) {
                            arrayList.add(c2194521Anv);
                        } else {
                            absLunaPlaylist.LJFF.add(str);
                            copyOnWriteArrayList.add(c2194521Anv);
                        }
                    }
                    absLunaPlaylist.LJIILLIIL(c2194521Anv);
                } else {
                    arrayList.add(c2194521Anv);
                }
            }
            infoList.removeAll(arrayList);
            if (i == -1) {
                absLunaPlaylist.LIZIZ.addAll(infoList);
            } else {
                absLunaPlaylist.LIZIZ.addAll(i, infoList);
            }
            absLunaPlaylist.LIZLLL(copyOnWriteArrayList);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: filterAndAddLunaSourceAt");
    }
}
