package com.bytedance.ott.sourceui.api.common.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog;

/* loaded from: classes44.dex */
public final class CastSourceUILog implements ICastSourceUILog {
    public static final CastSourceUILog INSTANCE = new CastSourceUILog();
    public static ICastSourceUILog impl = new AndroidLogger();

    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public void dumpLog() {
        ICastSourceUILog.DefaultImpls.dumpLog(this);
    }

    public final ICastSourceUILog getImpl() {
        return impl;
    }

    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public boolean isDebugMode() {
        return ICastSourceUILog.DefaultImpls.isDebugMode(this);
    }

    public final void setImpl(ICastSourceUILog iCastSourceUILog) {
        impl = iCastSourceUILog;
    }

    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public void d(String str, String str2) {
        ICastSourceUILog iCastSourceUILog = impl;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        iCastSourceUILog.d("BDCastBiz", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public void e(String str, String str2) {
        ICastSourceUILog iCastSourceUILog = impl;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        iCastSourceUILog.e("BDCastBiz", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public void i(String str, String str2) {
        ICastSourceUILog iCastSourceUILog = impl;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        iCastSourceUILog.i("BDCastBiz", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public void v(String str, String str2) {
        ICastSourceUILog iCastSourceUILog = impl;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        iCastSourceUILog.v("BDCastBiz", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ott.sourceui.api.common.utils.ICastSourceUILog
    public void w(String str, String str2) {
        ICastSourceUILog iCastSourceUILog = impl;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        iCastSourceUILog.w("BDCastBiz", StringBuilderCache.release(sb));
    }
}
