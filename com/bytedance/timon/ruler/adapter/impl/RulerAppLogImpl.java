package com.bytedance.timon.ruler.adapter.impl;

import X.InterfaceC721702l2;
import com.bytedance.timonbase.report.TMDataCollector;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class RulerAppLogImpl implements InterfaceC721702l2 {
    @Override // X.InterfaceC721702l2
    public void log(String str, JSONObject jSONObject) {
        TMDataCollector.INSTANCE.reportAppLog(str, jSONObject, false, null);
    }
}
