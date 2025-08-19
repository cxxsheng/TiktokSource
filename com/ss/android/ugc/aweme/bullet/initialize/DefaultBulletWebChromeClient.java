package com.ss.android.ugc.aweme.bullet.initialize;

import X.C1545090qCW;
import X.C1781390wLe;
import X.InterfaceC1545140qCb;
import Y.ACListenerS24S1300000_31;
import Y.ACListenerS3S0600000_31;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.secure.WebViewPermissionKeva;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.web.IPermissionRequest;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultBulletWebChromeClient;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class DefaultBulletWebChromeClient extends BulletWebChromeClient {
    public final ContextProviderFactory a;
    public final BulletWebChromeClient b;
    public WeakReference<AlertDialog> c;
    public WeakReference<AlertDialog> d;
    public C1781390wLe e;

    public static void LJIIIZ(GeolocationPermissions.Callback callback, String str, boolean z) {
        if (HeliosOptimize.shouldSkip(100012, callback)) {
            callback.invoke(str, false, z);
            return;
        }
        Object[] objArr = {str, Boolean.FALSE, Boolean.valueOf(z)};
        if (HeliosOptimize.shouldSkip(100012, callback, objArr)) {
            callback.invoke(str, false, z);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
        extraInfo.setHashTokenValue(39258910);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        callback.invoke(str, false, z);
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            bulletWebChromeClient.onHideCustomView();
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        Activity activity;
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.onGeolocationPermissionsHidePrompt();
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "ogeoper4hipro13", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        Object objProvideInstance = this.a.provideInstance(Context.class);
        if ((objProvideInstance instanceof AppCompatActivity) && (activity = (Activity) objProvideInstance) != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0qCZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AlertDialog alertDialog;
                    WeakReference<AlertDialog> weakReference = this.a.c;
                    if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
                        alertDialog.dismiss();
                    }
                }
            });
        }
        super.onGeolocationPermissionsHidePrompt();
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        Activity activity;
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.onPermissionRequestCanceled(permissionRequest);
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "onPermissionRequestCanceled", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        Object objProvideInstance = this.a.provideInstance(Context.class);
        if ((objProvideInstance instanceof AppCompatActivity) && (activity = (Activity) objProvideInstance) != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0qCa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AlertDialog alertDialog;
                    WeakReference<AlertDialog> weakReference = this.a.d;
                    if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
                        alertDialog.dismiss();
                    }
                }
            });
        }
        super.onPermissionRequestCanceled(permissionRequest);
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient
    public final void setWebKitViewService(IWebKitViewService iWebKitViewService) {
        FragmentActivity fragmentActivity;
        super.setWebKitViewService(iWebKitViewService);
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            bulletWebChromeClient.setWebKitViewService(iWebKitViewService);
        }
        Object objProvideInstance = this.a.provideInstance(Context.class);
        if ((objProvideInstance instanceof AppCompatActivity) && (fragmentActivity = (FragmentActivity) objProvideInstance) != null) {
            C1781390wLe c1781390wLe = new C1781390wLe();
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(c1781390wLe, "web_view_upload_file");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.e = c1781390wLe;
            BulletLogger.INSTANCE.printLog("init upload file fragment", LogLevel.D, "DefaultBulletWebChromeClient");
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void openFileChooser(ValueCallback<Uri> uploadMsg) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.openFileChooser(uploadMsg);
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "opficho1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        C1781390wLe c1781390wLe = this.e;
        if (c1781390wLe != null) {
            c1781390wLe.wV(new ALambdaS915S0100000_31(uploadMsg, (ValueCallback<Uri[]>) 129), null, false, false);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void onPermissionRequest(final IPermissionRequest iPermissionRequest) {
        final AppCompatActivity appCompatActivity;
        Object[] objArr = {iPermissionRequest};
        if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/bytedance/ies/bullet/service/base/web/IPermissionRequest;)V");
            extraInfo.setHashTokenValue(372552097);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(102604, "com/ss/android/ugc/aweme/bullet/initialize/DefaultBulletWebChromeClient", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.onPermissionRequest(iPermissionRequest);
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "opere", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        if (iPermissionRequest != null) {
            final Uri origin = iPermissionRequest.getOrigin();
            if (origin == null) {
                iPermissionRequest.deny();
                return;
            }
            final ArrayList arrayList = new ArrayList();
            for (String str : iPermissionRequest.getResources()) {
                if (Intrinsics.areEqual(str, "android.webkit.resource.AUDIO_CAPTURE")) {
                    arrayList.add(str);
                } else if (Intrinsics.areEqual(str, "android.webkit.resource.VIDEO_CAPTURE")) {
                    arrayList.add(str);
                }
            }
            if (arrayList.isEmpty()) {
                iPermissionRequest.deny();
                return;
            }
            final ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String resource = (String) it.next();
                Lazy lazy = WebViewPermissionKeva.LIZ;
                Intrinsics.checkNotNullParameter(resource, "resource");
                String string = origin.toString();
                Intrinsics.checkNotNullExpressionValue(string, "origin.toString()");
                C1545090qCW c1545090qCWLIZIZ = WebViewPermissionKeva.LIZIZ(string, resource);
                if (c1545090qCWLIZIZ == null) {
                    arrayList2.add(resource);
                } else if (c1545090qCWLIZIZ.LIZ) {
                    arrayList3.add(resource);
                } else {
                    arrayList4.add(resource);
                }
            }
            if (!arrayList4.isEmpty()) {
                iPermissionRequest.deny();
                return;
            }
            Object objProvideInstance = this.a.provideInstance(Context.class);
            if ((objProvideInstance instanceof AppCompatActivity) && (appCompatActivity = (AppCompatActivity) objProvideInstance) != null) {
                if (arrayList3.size() == arrayList.size()) {
                    LJII(appCompatActivity, arrayList, iPermissionRequest);
                } else {
                    TimonTransmit.android_app_Activity_runOnUiThread(appCompatActivity, new Runnable() { // from class: X.0qCP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Pair pair;
                            AlertDialog alertDialog;
                            BulletLogger.INSTANCE.printLog("show dialog when request permission", LogLevel.D, "DefaultBulletWebChromeClient");
                            WeakReference<AlertDialog> weakReference = this.d;
                            if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
                                alertDialog.dismiss();
                            }
                            AlertDialog.Builder builder = new AlertDialog.Builder(appCompatActivity);
                            DefaultBulletWebChromeClient defaultBulletWebChromeClient = this;
                            Uri uri = origin;
                            List<String> list = arrayList2;
                            defaultBulletWebChromeClient.getClass();
                            String string2 = uri.toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            if (list.size() == 1 && list.contains("android.webkit.resource.AUDIO_CAPTURE")) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("是否允许 ");
                                sb.append(string2);
                                sb.append(" 访问你当前设备的麦克风?");
                                pair = new Pair("麦克风授权", StringBuilderCache.release(sb));
                            } else if (list.size() == 1 && list.contains("android.webkit.resource.VIDEO_CAPTURE")) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("是否允许 ");
                                sb2.append(string2);
                                sb2.append(" 访问你当前设备的摄像头?");
                                pair = new Pair("摄像头授权", StringBuilderCache.release(sb2));
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("是否允许 ");
                                sb3.append(string2);
                                sb3.append(" 访问你当前设备的摄像头和麦克风?");
                                pair = new Pair("麦克风和摄像头授权", StringBuilderCache.release(sb3));
                            }
                            String str2 = (String) pair.getFirst();
                            String str3 = (String) pair.getSecond();
                            builder.setTitle(str2);
                            builder.setMessage(str3);
                            Uri uri2 = origin;
                            List<String> list2 = arrayList2;
                            ACListenerS3S0600000_31 aCListenerS3S0600000_31 = new ACListenerS3S0600000_31(uri2, appCompatActivity, this, iPermissionRequest, list2, arrayList, 1);
                            builder.setNegativeButton(R.string.__res_0x7f1166b4, aCListenerS3S0600000_31);
                            builder.setPositiveButton(R.string.__res_0x7f1166b3, aCListenerS3S0600000_31);
                            builder.setNeutralButton(R.string.__res_0x7f1166b5, aCListenerS3S0600000_31);
                            builder.setCancelable(false);
                            this.d = new WeakReference<>(builder.show());
                        }
                    });
                }
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            bulletWebChromeClient.onReceivedTitle(webView, str);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            bulletWebChromeClient.onShowCustomView(view, customViewCallback);
        }
    }

    public DefaultBulletWebChromeClient(ContextProviderFactory providerFactory, BulletWebChromeClient bulletWebChromeClient) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.a = providerFactory;
        this.b = bulletWebChromeClient;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.onProgressChanged(webView, i);
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "opro2cha1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        WebChromeClient webChromeClient = (WebChromeClient) this.a.provideInstance(BulletWebChromeClient.class);
        if (webChromeClient != null) {
            webChromeClient.onProgressChanged(webView, i);
        }
        super.onProgressChanged(webView, i);
    }

    public final void LJIIJ(final String str, final GeolocationPermissions.Callback callback) throws JSONException {
        final AppCompatActivity appCompatActivity;
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.onGeolocationPermissionsShowPrompt(str, callback);
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "com_ss_android_ugc_aweme_bullet_initialize_DefaultBulletWebChromeClient__onGeolocationPermissionsShowPrompt$___twin___", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        if (str != null && str.length() != 0) {
            if (callback != null) {
                Object objProvideInstance = this.a.provideInstance(Context.class);
                if ((objProvideInstance instanceof AppCompatActivity) && (appCompatActivity = (AppCompatActivity) objProvideInstance) != null) {
                    C1545090qCW c1545090qCWLIZIZ = WebViewPermissionKeva.LIZIZ(str, "location");
                    if (c1545090qCWLIZIZ == null) {
                        TimonTransmit.android_app_Activity_runOnUiThread(appCompatActivity, new Runnable() { // from class: X.0qCO
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AlertDialog alertDialog;
                                BulletLogger.INSTANCE.printLog("show dialog when use geolocation", LogLevel.D, "DefaultBulletWebChromeClient");
                                WeakReference<AlertDialog> weakReference = this.c;
                                if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
                                    alertDialog.dismiss();
                                }
                                AlertDialog.Builder builder = new AlertDialog.Builder(appCompatActivity);
                                builder.setTitle(R.string.__res_0x7f1135f6);
                                builder.setMessage(appCompatActivity.getString(R.string.__res_0x7f1135f5, str));
                                ACListenerS24S1300000_31 aCListenerS24S1300000_31 = new ACListenerS24S1300000_31(callback, appCompatActivity, this, str, 1);
                                builder.setNegativeButton(R.string.__res_0x7f1166b4, aCListenerS24S1300000_31);
                                builder.setPositiveButton(R.string.__res_0x7f1166b3, aCListenerS24S1300000_31);
                                builder.setNeutralButton(R.string.__res_0x7f1166b5, aCListenerS24S1300000_31);
                                builder.setCancelable(false);
                                this.c = new WeakReference<>(builder.show());
                            }
                        });
                    } else if (c1545090qCWLIZIZ.LIZ) {
                        LJIIIIZZ(appCompatActivity, callback, str, c1545090qCWLIZIZ.LIZIZ);
                        return;
                    } else {
                        LJIIIZ(callback, str, true);
                        return;
                    }
                }
                super.onGeolocationPermissionsShowPrompt(str, callback);
                return;
            }
            return;
        }
        if (callback != null) {
            LJIIIZ(callback, str, false);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
        Object[] objArr = {str, callback};
        if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
            extraInfo.setHashTokenValue(260165789);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100003, "com/ss/android/ugc/aweme/bullet/initialize/DefaultBulletWebChromeClient", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            LJIIJ(str, callback);
        } else {
            WebLancet.reportMonitor(str);
            LJIIJ(str, callback);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.openFileChooser(uploadMsg, acceptType);
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "opficho1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        C1781390wLe c1781390wLe = this.e;
        if (c1781390wLe != null) {
            c1781390wLe.wV(new ALambdaS915S0100000_31(uploadMsg, (ValueCallback<Uri[]>) 130), null, false, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onConsoleMessage(String str, int i, String str2) {
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.onConsoleMessage(str, i, str2);
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "ocon39me", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        super.onConsoleMessage(str, i, str2);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.onShowCustomView(view, i, customViewCallback);
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "oscusv", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        super.onShowCustomView(view, i, customViewCallback);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType, String capture) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
        Intrinsics.checkNotNullParameter(capture, "capture");
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.openFileChooser(uploadMsg, acceptType, capture);
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "opficho1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        C1781390wLe c1781390wLe = this.e;
        if (c1781390wLe != null) {
            c1781390wLe.wV(new ALambdaS915S0100000_31(uploadMsg, (ValueCallback<Uri[]>) 131), null, true, false);
        }
    }

    public final void LJII(AppCompatActivity appCompatActivity, final List<String> list, final IPermissionRequest iPermissionRequest) {
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(appCompatActivity, TokenCert.Companion.with("bpea-hybrid_web_request_audio_video"));
        List<String>[] listArr = new List[1];
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(obj, "android.webkit.resource.AUDIO_CAPTURE")) {
                arrayList.add("android.permission.RECORD_AUDIO");
            } else if (Intrinsics.areEqual(obj, "android.webkit.resource.VIDEO_CAPTURE")) {
                arrayList.add("android.permission.CAMERA");
            }
        }
        listArr[0] = arrayList;
        ezPermissionRequestBuilderWith.permissions(listArr);
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0qCV
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list2, List<String> list3) {
                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                Intrinsics.checkNotNullParameter(list3, "<unused var>");
                if (z) {
                    iPermissionRequest.grant((String[]) list.toArray(new String[0]));
                } else {
                    iPermissionRequest.deny();
                }
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, InterfaceC1545140qCb interfaceC1545140qCb) {
        C1781390wLe c1781390wLe;
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                return bulletWebChromeClient.onShowFileChooser(webView, valueCallback, interfaceC1545140qCb);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "osficho1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        if (interfaceC1545140qCb != null && webView != null && webView.getContext() != null && (c1781390wLe = this.e) != null) {
            c1781390wLe.wV(new ALambdaS915S0100000_31(valueCallback, (ValueCallback<Uri[]>) 128), interfaceC1545140qCb.LIZIZ(), interfaceC1545140qCb.LIZ(), interfaceC1545140qCb.LIZJ());
            Boolean bool = Boolean.TRUE;
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return super.onShowFileChooser(webView, valueCallback, interfaceC1545140qCb);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                return bulletWebChromeClient.onJsBeforeUnload(webView, str, str2, jsResult);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "ojsbeunl", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.onJsBeforeUnload(webView, str, str2, jsResult);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                return bulletWebChromeClient.onJsConfirm(webView, str, str2, jsResult);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "ojscon13", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.onJsConfirm(webView, str, str2, jsResult);
    }

    public final void LJIIIIZZ(AppCompatActivity appCompatActivity, final GeolocationPermissions.Callback callback, final String str, final boolean z) {
        if (EzPermission.isAllGranted(appCompatActivity, "android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION")) {
            if (!HeliosOptimize.shouldSkip(100012, callback)) {
                Object[] objArr = {str, Boolean.TRUE, Boolean.valueOf(z)};
                if (!HeliosOptimize.shouldSkip(100012, callback, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
                    extraInfo.setHashTokenValue(1760675079);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            callback.invoke(str, true, z);
            return;
        }
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-hybrid_web_request_location");
        tokenCertWith.auth("iikc");
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(appCompatActivity, tokenCertWith);
        ezPermissionRequestBuilderWith.permissions("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION");
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0qCT
            public static void LIZ(GeolocationPermissions.Callback callback2, String str2, boolean z2, boolean z3) {
                if (HeliosOptimize.shouldSkip(100012, callback2)) {
                    callback2.invoke(str2, z2, z3);
                    return;
                }
                Object[] objArr2 = {str2, Boolean.valueOf(z2), Boolean.valueOf(z3)};
                if (HeliosOptimize.shouldSkip(100012, callback2, objArr2)) {
                    callback2.invoke(str2, z2, z3);
                    return;
                }
                HeliosApiHook heliosApiHook2 = new HeliosApiHook();
                ExtraInfo extraInfo2 = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
                extraInfo2.setHashTokenValue(-225430362);
                extraInfo2.psm = 0;
                if (heliosApiHook2.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback2, objArr2, "void", extraInfo2).isIntercept()) {
                    return;
                }
                callback2.invoke(str2, z2, z3);
            }

            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z2, List<String> list, List<String> list2) {
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                if (z2) {
                    LIZ(callback, str, true, z);
                } else {
                    LIZ(callback, str, false, false);
                }
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        BulletWebChromeClient bulletWebChromeClient = this.b;
        if (bulletWebChromeClient != null) {
            try {
                return bulletWebChromeClient.onJsPrompt(webView, str, str2, str3, jsPromptResult);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def1", "ojspro13", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }
}
