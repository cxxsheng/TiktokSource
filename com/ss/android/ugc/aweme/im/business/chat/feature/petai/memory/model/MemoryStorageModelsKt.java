package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model;

import X.C526470Ke2;
import X.C529500Kiv;
import X.C529510Kiw;
import X.C529550Kj0;
import X.C529560Kj1;
import X.C529570Kj2;
import X.C529580Kj3;
import X.C529610Kj6;
import X.C529900KjZ;
import X.C529910Kja;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MemoryStorageModelsKt {
    public static final C529510Kiw LIZIZ(C529510Kiw c529510Kiw, C529500Kiv genArchiveResponse) {
        Intrinsics.checkNotNullParameter(genArchiveResponse, "genArchiveResponse");
        if (c529510Kiw == null) {
            c529510Kiw = new C529510Kiw();
        }
        c529510Kiw.LJFF(genArchiveResponse.LIZ());
        C529610Kj6 c529610Kj6LIZIZ = c529510Kiw.LIZIZ();
        if (c529610Kj6LIZIZ != null) {
            c529610Kj6LIZIZ.LJFF(1);
        }
        return c529510Kiw;
    }

    public static final C529510Kiw LIZJ(C529510Kiw c529510Kiw, C529550Kj0 genTopicResponse) {
        Intrinsics.checkNotNullParameter(genTopicResponse, "genTopicResponse");
        if (c529510Kiw == null) {
            c529510Kiw = new C529510Kiw();
        }
        c529510Kiw.LJII(genTopicResponse.LIZLLL());
        C526470Ke2 c526470Ke2LJ = c529510Kiw.LJ();
        if (c526470Ke2LJ != null) {
            c526470Ke2LJ.LJFF(1);
        }
        return c529510Kiw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(X.C529510Kiw r11, X.C529400Kil r12) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.MemoryStorageModelsKt.LIZLLL(X.0Kiw, X.0Kil):void");
    }

    public static final void LIZ(C529510Kiw c529510Kiw, boolean z, String str, Long l) {
        ArrayList<C529570Kj2> arrayListLJIIIZ;
        C529580Kj3 c529580Kj3LIZJ;
        C529580Kj3 c529580Kj3LIZJ2;
        ArrayList<C529570Kj2> arrayListLJIIIZ2;
        Intrinsics.checkNotNullParameter(c529510Kiw, "<this>");
        if (z) {
            C526470Ke2 c526470Ke2LJ = c529510Kiw.LJ();
            if (c526470Ke2LJ != null && (arrayListLJIIIZ2 = c526470Ke2LJ.LJIIIZ()) != null) {
                arrayListLJIIIZ2.clear();
            }
        } else {
            C526470Ke2 c526470Ke2LJ2 = c529510Kiw.LJ();
            if (c526470Ke2LJ2 != null && (arrayListLJIIIZ = c526470Ke2LJ2.LJIIIZ()) != null) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) arrayListLJIIIZ, (Function1) new ALambdaS63S1000000_12(str, 89));
            }
        }
        C526470Ke2 c526470Ke2LJ3 = c529510Kiw.LJ();
        if (c526470Ke2LJ3 != null && (c529580Kj3LIZJ2 = c526470Ke2LJ3.LIZJ()) != null) {
            c529580Kj3LIZJ2.LJ(l);
        }
        C529610Kj6 c529610Kj6LIZIZ = c529510Kiw.LIZIZ();
        if (c529610Kj6LIZIZ != null && (c529580Kj3LIZJ = c529610Kj6LIZIZ.LIZJ()) != null) {
            c529580Kj3LIZJ.LJ(l);
        }
    }

    public static final void LJ(C529510Kiw c529510Kiw, String userId, boolean z, long j, String str, String str2) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(userId, "userId");
        C529900KjZ c529900KjZLIZJ = c529510Kiw.LIZJ();
        if (c529900KjZLIZJ == null) {
            c529900KjZLIZJ = C529910Kja.LIZ();
            c529510Kiw.LJI(c529900KjZLIZJ);
        }
        HashMap<String, C529560Kj1> mapLJII = c529900KjZLIZJ.LJII();
        if (mapLJII == null) {
            mapLJII = new HashMap<>();
            c529900KjZLIZJ.LJIIIIZZ(mapLJII);
        }
        C529560Kj1 c529560Kj1Remove = mapLJII.remove(userId);
        C529560Kj1 c529560Kj1 = new C529560Kj1();
        c529560Kj1.LJII(Boolean.valueOf(z));
        c529560Kj1.LIZJ(Long.valueOf(j));
        if (z) {
            c529560Kj1.LJI(str);
            c529560Kj1.LJIIIIZZ(str2);
        } else {
            c529560Kj1.LJI(str);
            if (str == null) {
                if (c529560Kj1Remove != null) {
                    strLIZLLL = c529560Kj1Remove.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                c529560Kj1.LJI(strLIZLLL);
            }
            c529560Kj1.LJIIIIZZ(null);
        }
        mapLJII.put(userId, c529560Kj1);
    }
}
