package com.ss.android.ugc.aweme.lancet;

import X.C821950W6c;
import com.ss.android.ugc.aweme.experiment.ExecOptExperiment;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class ExecLancet {
    public Process exec(String str) {
        if (((Boolean) ExecOptExperiment.LIZ.getValue()).booleanValue()) {
            byte[] bArr = C821950W6c.LIZ;
            if (str != null && str.startsWith("getprop ro.")) {
                return C821950W6c.LIZ((Runtime) This.get(), str);
            }
        }
        return (Process) Origin.callThrowOne();
    }
}
