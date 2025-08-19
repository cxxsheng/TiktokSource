package com.ss.android.ugc.aweme.lancet.jarvis;

import X.C1261570ipE;
import X.C818860VxZ;
import X.C824580WGf;
import android.app.Dialog;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class DialogVisibilityLancet {
    public void dialogHide() {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ((Dialog) This.get(), false);
        }
        Origin.callVoid();
    }

    public void onDialogFragmentStart() {
        if (C1261570ipE.LIZIZ()) {
            C824580WGf.LIZ.LIZ(This.get(), true);
        }
        Origin.callVoid();
    }

    public void onDialogFragmentStop() {
        if (C1261570ipE.LIZIZ()) {
            C824580WGf.LIZ.LIZ(This.get(), false);
        }
        Origin.callVoid();
    }

    public void onDialogStart() {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ((Dialog) This.get(), true);
        }
        Origin.callVoid();
    }

    public void onDialogStop() {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ((Dialog) This.get(), false);
        }
        Origin.callVoid();
    }
}
