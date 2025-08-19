package com.ss.android.ugc.aweme.sdk;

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
public interface IWalletService {
    void auth(Context context, String str, String str2, InterfaceC19857112fu interfaceC19857112fu);

    Map<String, IJavaMethod> buildJavaMethods(WeakReference<Context> weakReference, IESJsBridge iESJsBridge);

    void clearWallet();

    void onWxIntent(Context context, Intent intent);

    void openWallet(Activity activity, String str);

    boolean pay(String str, JSONObject jSONObject, InterfaceC19857112fu interfaceC19857112fu);

    Task<Long> syncWallet();
}
