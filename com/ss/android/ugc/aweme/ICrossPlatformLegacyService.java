package com.ss.android.ugc.aweme;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebView;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface ICrossPlatformLegacyService {
    boolean directlyShare(WeakReference<Context> weakReference, JSONObject jSONObject);

    HashMap<String, BaseCommonJavaMethod> getCJPayHostJsbMethod(Activity activity, WebView webView, IESJsBridge iESJsBridge);

    String getSettingsString();

    int getWebViewDestroyMode();

    User queryUser(String str, String str2);
}
