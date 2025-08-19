package com.bytedance.ott.sourceui.api.common.utils;

import com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog;

/* loaded from: classes44.dex */
public final class AndroidLogger implements ICastSourceUILog {
    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public void d(String str, String str2) {
    }

    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public void e(String str, String str2) {
    }

    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public void i(String str, String str2) {
    }

    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public void v(String str, String str2) {
    }

    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public void w(String str, String str2) {
    }

    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public void dumpLog() {
        ICastSourceUILog.DefaultImpls.dumpLog(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public boolean isDebugMode() {
        return ICastSourceUILog.DefaultImpls.isDebugMode(this);
    }
}
