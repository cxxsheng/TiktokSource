package com.ss.android.ugc.aweme.sdk;

import X.C813790VpO;
import X.InterfaceC19857112fu;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import bolts.Task;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class Wallet$DEFAULT implements IWalletService {
    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public void auth(Context context, String str, String str2, InterfaceC19857112fu interfaceC19857112fu) {
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public Map<String, IJavaMethod> buildJavaMethods(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        return null;
    }

    public void cashOut(Context context, String str) {
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public void clearWallet() {
    }

    public long getAvailableCurrency() {
        return 0L;
    }

    public void init(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public void onWxIntent(Context context, Intent intent) {
    }

    public void openWallet(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public void openWallet(Activity activity, String str) {
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public boolean pay(String str, JSONObject jSONObject, InterfaceC19857112fu interfaceC19857112fu) {
        return false;
    }

    public void setSetting(C813790VpO c813790VpO) {
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public Task<Long> syncWallet() {
        return null;
    }

    public void syncWallet(long j) {
    }

    public Wallet$DEFAULT() {
    }
}
