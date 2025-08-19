package com.ss.android.ugc.aweme.lancet.dialog;

import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Dialog;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public final class GlobalDialogLancet {
    public final void show() {
        Dialog dialog;
        Dialog dialog2;
        Dialog dialog3;
        Dialog dialog4;
        Origin.callVoid();
        if (GlobalDialogMonitorOpt.LIZ()) {
            Object obj = This.get();
            if ((obj instanceof Dialog) && (dialog4 = (Dialog) obj) != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog4);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ()) {
                Object obj2 = This.get();
                if ((obj2 instanceof Dialog) && (dialog = (Dialog) obj2) != null) {
                    c2252541CzJ.LJIIIIZZ(dialog);
                }
            }
        }
        if (DialogTraceMonitorExp.LIZ()) {
            Object obj3 = This.get();
            if ((obj3 instanceof Dialog) && (dialog3 = (Dialog) obj3) != null) {
                C2252541CzJ.LIZIZ.LJIIJJI(dialog3);
            }
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable()) {
            Object obj4 = This.get();
            if ((obj4 instanceof Dialog) && (dialog2 = (Dialog) obj4) != null) {
                c2252511CzG.LIZIZ(new C1865307Ce(dialog2));
            }
        }
    }
}
