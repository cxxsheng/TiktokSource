package com.bytedance.sdk.account.adapter.bpea;

import X.C0H6T;
import X.C0VYC;
import X.C454660HlV;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class OnekeyBpeaAdapter implements C0H6T {
    @Override // X.C0H6T
    public Object invokeDeviceInfoApi(Context context, String str, String str2, String str3, Object... objArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invokeDeviceInfoApi: systemServiceName=");
        sb.append(str);
        sb.append(", methodName=");
        sb.append(str2);
        sb.append(", certName=");
        sb.append(str3);
        C0VYC.LIZ("OnekeyBpeaAdapter", StringBuilderCache.release(sb));
        return C454660HlV.LIZ(context, str, str2, str3, objArr);
    }
}
