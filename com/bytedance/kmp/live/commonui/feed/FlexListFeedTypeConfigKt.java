package com.bytedance.kmp.live.commonui.feed;

import X.C0F5S;
import X.C1IOV;
import X.C385680ExX;
import X.InterfaceC385710Exa;
import androidx.compose.runtime.ComposerImpl;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS6S0302000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class FlexListFeedTypeConfigKt {
    public static final Object LIZIZ(Object obj, List list) {
        Object next;
        KClass kClassLIZLLL;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC385710Exa) next).LIZIZ(obj)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC385710Exa interfaceC385710Exa = (InterfaceC385710Exa) next;
        if (interfaceC385710Exa != null && (kClassLIZLLL = interfaceC385710Exa.LIZLLL(obj)) != null) {
            return kClassLIZLLL;
        }
        return 0;
    }

    public static final Object LIZJ(int i, Object obj, List list) {
        Object next;
        Object objLJ;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC385710Exa) next).LIZIZ(obj)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC385710Exa interfaceC385710Exa = (InterfaceC385710Exa) next;
        if (interfaceC385710Exa != null && (objLJ = interfaceC385710Exa.LJ(i, obj)) != null) {
            return objLJ;
        }
        return 0;
    }

    public static final <T> void LIZ(List<? extends InterfaceC385710Exa<T>> list, T t2, int i, C385680ExX eventState, C0F5S c0f5s, int i2) {
        int i3;
        T next;
        int i4;
        int i5;
        boolean zLIZLLL;
        int i6;
        int i7;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(eventState, "eventState");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-2139899783);
        if ((i2 & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(list)) {
                i7 = 4;
            } else {
                i7 = 2;
            }
            i3 = i7 | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i2 & 64) == 0) {
                zLIZLLL = composerImplLJIJJLI.LJIIJJI(t2);
            } else {
                zLIZLLL = composerImplLJIJJLI.LIZLLL(t2);
            }
            if (zLIZLLL) {
                i6 = 32;
            } else {
                i6 = 16;
            }
            i3 |= i6;
        }
        if ((i2 & 384) == 0) {
            if (composerImplLJIJJLI.LJJIIJ(i)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        if ((i2 & 3072) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(eventState)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) == 1170 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InterfaceC385710Exa) next).LIZIZ(t2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC385710Exa interfaceC385710Exa = (InterfaceC385710Exa) next;
            if (interfaceC385710Exa != null) {
                int i8 = i3 >> 3;
                interfaceC385710Exa.LIZJ(t2, i, eventState, composerImplLJIJJLI, (i8 & 8) | (i8 & 14) | (i8 & 112) | (i8 & 896));
                interfaceC385710Exa.LJII(i, t2);
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS6S0302000_8((List) list, (List<? extends InterfaceC385710Exa<int>>) t2, i, (int) eventState, (C385680ExX) i2, 5);
        }
    }
}
