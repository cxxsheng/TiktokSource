package com.ss.android.ugc.aweme.xtab.newtab.helper;

import X.C932260aG5;
import X.C932290aG8;
import X.C932530aGW;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RevisitManualOpenEventController {
    public final String LIZ = "RevisitOpenEventController";
    public final int LIZIZ = 5;
    public final LinkedList<C932290aG8> LIZJ = new LinkedList<>();
    public final Function1<C932290aG8, Unit> LIZLLL = new ALambdaS906S0100000_22(this, 722);

    public final void LIZIZ() {
        Iterator<C932290aG8> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            MainThreadPostUtils.LIZLLL(it.next().LIZJ);
        }
        this.LIZJ.clear();
    }

    public final void LIZ(C932290aG8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZJ.size() >= this.LIZIZ) {
            C932530aGW.LIZIZ(this.LIZ, "event queue is full, disable add new event!");
        } else {
            this.LIZJ.add(event);
            MainThreadPostUtils.LIZJ(event.LIZJ, 5000L);
        }
    }

    public final void LIZJ(int i) {
        if (i < 0) {
            return;
        }
        Iterator<C932290aG8> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            C932260aG5 c932260aG5 = it.next().LIZ;
            if (c932260aG5.LJII < 0 && c932260aG5.LIZ > 0) {
                c932260aG5.LJII = i;
            }
        }
    }

    public final void LIZLLL(int i) {
        if (i < 0) {
            return;
        }
        Iterator<C932290aG8> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            C932260aG5 c932260aG5 = it.next().LIZ;
            if (c932260aG5.LJI < 0 && i != c932260aG5.LJFF) {
                c932260aG5.LJI = i;
            }
        }
    }
}
