package com.bytedance.api_control.impl;

import X.C1243840iMd;
import X.InterfaceC1243850iMe;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.timon.bpea.impl.util.AppLogReportUtil;
import com.bytedance.timonbase.utils.TMThreadUtils;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ApiControlPerfMonitor implements InterfaceC1243850iMe {
    public long LIZ;

    @Override // X.InterfaceC1243850iMe
    public final void LIZIZ(CertContext certContext) {
        this.LIZ = System.nanoTime();
    }

    @Override // X.InterfaceC1243850iMe
    public final C1243840iMd LIZ(CertContext certContext) throws JSONException {
        long jNanoTime = System.nanoTime();
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS552S0200000_27(this, certContext, 3));
        ThreadLocal<JSONObject> threadLocal = AppLogReportUtil.LIZ;
        AppLogReportUtil.LIZIZ(false, false, (System.nanoTime() - this.LIZ) / 1000000.0f, (System.nanoTime() - jNanoTime) / 1000000.0f, certContext);
        return new C1243840iMd(0, "ignore");
    }

    @Override // X.InterfaceC1243850iMe
    public final C1243840iMd LIZJ(CertContext certContext) throws JSONException {
        boolean zContains;
        String[] entryDataTypes = certContext.getEntryDataTypes();
        String str = "appjump";
        if (entryDataTypes != null) {
            zContains = ArraysKt___ArraysKt.contains(entryDataTypes, "appjump");
        } else {
            zContains = false;
        }
        ThreadLocal<JSONObject> threadLocal = AppLogReportUtil.LIZ;
        float fNanoTime = (System.nanoTime() - this.LIZ) / 1000000.0f;
        if (!zContains) {
            str = "bpea";
        }
        AppLogReportUtil.LIZJ(false, str, 0.0f, fNanoTime);
        return new C1243840iMd(0, "ignore");
    }
}
