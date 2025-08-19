package com.bytedance.android.livesdkapi.jsb;

import X.InterfaceC945740abp;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import java.lang.ref.WeakReference;
import java.util.Map;

@ServiceLookup("com.bytedance.android.livesdk.jsbridge.JsMethodsProvideServiceImpl")
/* loaded from: classes16.dex */
public interface IJsMethodsProvideService extends IService {
    Map<String, IJavaMethod> provideIJavaMethods(WeakReference<Context> weakReference, IESJsBridge iESJsBridge);

    void registerFactory(InterfaceC945740abp interfaceC945740abp);

    void unregisterAllFactory();

    void unregisterFactory(InterfaceC945740abp interfaceC945740abp);
}
