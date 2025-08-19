package com.ss.android.ugc.aweme.bullet.api;

import X.AbstractC1559250qZM;
import X.C0JYA;
import X.C0KYJ;
import X.C1532520psF;
import X.C404430Fmg;
import X.InterfaceC1526750piw;
import X.InterfaceC964560b6B;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.sdk.GlobalSchemaConfig;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.xbridge.XReadableMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IBulletService {
    public static final C1532520psF Companion = new Object() { // from class: X.0psF
    };

    Uri appendOptimizeParams(Uri uri, Bundle bundle);

    String checkNeedCutOutParam(String str);

    boolean close(Context context, String str);

    boolean close(Context context, String str, String str2);

    void directOpen(Context context, String str, Bundle bundle);

    boolean enableOptimizeJsonParsing();

    void ensureInitialized(Class<?> cls);

    void ensureVmSdkInitialized();

    void executePreloadTask();

    boolean fixOpenSSLocalLynxViewIssue();

    boolean fixOpenSSLocalWebViewPopupIssue();

    boolean fixWebcastRedirectScanIssue();

    boolean fixWebcastRedirectSmartRouterIssue();

    Activity getActivityById(String str);

    String getBulletBid();

    Class<? extends Activity> getBulletContainerActivityClass();

    String getBulletContianerActivityClassName();

    View getBulletLoadingView(Context context);

    List<AbstractC1559250qZM> getDefaultBehaviorWrapper(ContextProviderFactory contextProviderFactory);

    Map<String, Object> getDefaultCommonProps(ContextProviderFactory contextProviderFactory);

    GlobalSchemaConfig getDefaultSchemaConfig();

    String getDefaultUA(Context context, WebView webView);

    C404430Fmg getLynxBridgeHookOpt();

    boolean hitJsbMemoryOptimization();

    boolean isCloseJsbAuth(String str);

    void open(Context context, String str);

    void open(Context context, String str, Bundle bundle);

    void open(Context context, String str, String str2);

    void open(Context context, String str, String str2, Bundle bundle);

    void open(Context context, String str, String str2, Bundle bundle, InterfaceC1526750piw interfaceC1526750piw);

    void open(Context context, String str, String str2, Bundle bundle, InterfaceC1526750piw interfaceC1526750piw, IBulletUILifecycleListener iBulletUILifecycleListener);

    void open(Context context, String str, String str2, Bundle bundle, Bundle bundle2, InterfaceC1526750piw interfaceC1526750piw);

    boolean open(Context context, String str, String str2, Bundle bundle, Bundle bundle2, Map<String, Object> map, IBulletUILifecycleListener iBulletUILifecycleListener, InterfaceC1526750piw interfaceC1526750piw);

    void sendJsRequest(C0KYJ c0kyj, XReadableMap xReadableMap, IESJsBridge iESJsBridge, C0JYA c0jya, InterfaceC964560b6B interfaceC964560b6B);
}
