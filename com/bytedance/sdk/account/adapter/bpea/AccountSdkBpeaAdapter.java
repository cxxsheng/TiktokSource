package com.bytedance.sdk.account.adapter.bpea;

import X.C0VYC;
import X.C454660HlV;
import X.InterfaceC454680HlX;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class AccountSdkBpeaAdapter implements InterfaceC454680HlX {
    @Override // X.InterfaceC454680HlX
    public void startActivityForResult(String str, Activity activity, Intent intent, int i) {
        AppJumpEntry.startActivityForResult(activity, intent, i, TokenCert.with(str));
    }

    @Override // X.InterfaceC454680HlX
    public Object invokeDeviceInfoApi(Context context, String str, String str2, String str3, Object... objArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invokeDeviceInfoApi: systemServiceName=");
        sb.append(str);
        sb.append(", methodName=");
        sb.append(str2);
        sb.append(", certName=");
        sb.append(str3);
        C0VYC.LIZ("AccountSdkBpeaAdapter", StringBuilderCache.release(sb));
        return C454660HlV.LIZ(context, str, str2, str3, objArr);
    }
}
