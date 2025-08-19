package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class GetUserMsgHandlerV2MultiInstanceExt extends MultiInstanceBaseObject {
    public boolean a;
    public volatile Integer b;

    public GetUserMsgHandlerV2MultiInstanceExt(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final void g3(int i, Long l) {
        long jLongValue;
        long jD3 = getSPUtils().D3(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUnReadVersion force: ");
        sb.append(false);
        sb.append(" serverVersion:");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        sb.append(jLongValue);
        sb.append(", local:");
        sb.append(jD3);
        logi(StringBuilderCache.release(sb));
        if (l != null && l.longValue() > jD3) {
            getSPUtils().H4(i, l.longValue());
        } else {
            logi("version invalid");
        }
    }
}
