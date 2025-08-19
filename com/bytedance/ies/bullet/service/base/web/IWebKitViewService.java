package com.bytedance.ies.bullet.service.base.web;

import X.InterfaceC1526460piT;
import android.net.Uri;
import com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IWebKitViewService extends InterfaceC1526460piT {
    Map<String, String> getAdditionalHttpHeaders();

    Uri getCurrentUri();

    String getCurrentUrl();

    IWebJsBridge getMWebJsBridge();

    boolean invokeJavaMethod(String str);

    void setAdditionalHttpHeaders(Map<String, String> map);

    void setCurrentUri(Uri uri);

    void setMWebJsBridge(IWebJsBridge iWebJsBridge);
}
