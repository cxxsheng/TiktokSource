package com.ss.android.ugc.aweme.bullet.module.base;

import X.C1033090csi;
import X.C1544990qCM;
import X.C1545770qDc;
import X.C1548470qHy;
import X.C1549160qJ5;
import X.C1549510qJe;
import X.InterfaceC1544980qCL;
import X.InterfaceC1545140qCb;
import X.InterfaceC1549070qIw;
import Y.ACListenerS69S1100000_11;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import com.ss.android.ugc.aweme.bullet.business.AdWebStatBusiness;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.ALambdaS30S2000000_31;
import kotlin.jvm.internal.ALambdaS82S1000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CommonBizWebChromeDelegate extends BulletWebChromeClient implements WeakHandler.IHandler {
    public static final C1544990qCM Companion = new Object() { // from class: X.0qCM
    };
    public final IBulletBusiness bulletBusiness;
    public final ContextProviderFactory ctx;
    public WeakReference<AlertDialog> mGeoDlg;
    public final WeakHandler mHandler;

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
        Object[] objArr = {str, callback};
        if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
            extraInfo.setHashTokenValue(-1100168198);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100003, "com/ss/android/ugc/aweme/bullet/module/base/CommonBizWebChromeDelegate", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        com_ss_android_ugc_aweme_bullet_module_base_CommonBizWebChromeDelegate_com_ss_android_ugc_aweme_net_lancet_WebLancet_onGeolocationPermissionsShowPrompt(this, str, callback);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
    }

    public final ContextProviderFactory getCtx() {
        return this.ctx;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onGeolocationPermissionsHidePrompt() {
        AlertDialog alertDialog;
        WeakReference<AlertDialog> weakReference = this.mGeoDlg;
        if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
            alertDialog.dismiss();
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        BDXWebKitModel bDXWebKitModel;
        Boolean value;
        ISchemaModel kitModel = this.bulletBusiness.getKitModel();
        if ((kitModel instanceof C1548470qHy) && (bDXWebKitModel = (BDXWebKitModel) kitModel) != null && (value = bDXWebKitModel.getHideSystemVideoPoster().getValue()) != null && value.booleanValue()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }
        return super.getDefaultVideoPoster();
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        Activity activity = this.bulletBusiness.getActivity();
        if (!(activity instanceof AppCompatActivity) || activity == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        ProgressBar progressBar = new ProgressBar(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        frameLayout.addView(progressBar, layoutParams);
        return frameLayout;
    }

    private final boolean reportLocalEvent(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (!Intrinsics.areEqual("log_event", uri.getHost())) {
                return false;
            }
            z = true;
            Message messageObtainMessage = this.mHandler.obtainMessage(1);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            messageObtainMessage.obj = uri;
            this.mHandler.sendMessage(messageObtainMessage);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.ba.com52", "rloce", "java/lang/Exception", ProfileManager.VERSION);
            return z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.Fragment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final X.InterfaceC1544980qCL getFileFragmentWithCallback(kotlin.jvm.functions.Function1<? super X.InterfaceC1544980qCL, kotlin.Unit> r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.zhima.IBulletBusiness r0 = r5.bulletBusiness
            android.app.Activity r4 = r0.getActivity()
            boolean r0 = r4 instanceof androidx.appcompat.app.AppCompatActivity
            r3 = 0
            if (r0 == 0) goto L51
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            if (r4 != 0) goto L14
        Lf:
            java.lang.String r0 = "activity is null, file upload failed!"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
        L14:
            java.lang.String r2 = "web_view_upload_file"
            if (r4 == 0) goto L4f
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            if (r0 == 0) goto L4f
            androidx.fragment.app.Fragment r1 = r0.findFragmentByTag(r2)
        L22:
            boolean r0 = r1 instanceof X.InterfaceC1544980qCL
            if (r0 != 0) goto L54
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.ad.container.api.IAdCommonUtil r0 = (com.ss.android.ugc.aweme.ad.container.api.IAdCommonUtil) r0
            if (r0 == 0) goto L4d
            X.0wLs r1 = r0.LIZ(r6)
        L34:
            boolean r0 = r1 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L53
            if (r4 == 0) goto L4c
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            if (r0 == 0) goto L4c
            androidx.fragment.app.FragmentTransaction r0 = r0.beginTransaction()
            if (r0 == 0) goto L4c
            r0.add(r1, r2)
            r0.commitAllowingStateLoss()
        L4c:
            return r1
        L4d:
            r1 = r3
            goto L34
        L4f:
            r1 = r3
            goto L22
        L51:
            r4 = r3
            goto Lf
        L53:
            return r3
        L54:
            boolean r0 = r1.isAdded()
            if (r0 == 0) goto L62
            if (r6 == 0) goto L5f
            r6.invoke(r1)
        L5f:
            X.0qCL r1 = (X.InterfaceC1544980qCL) r1
            return r1
        L62:
            r0 = r1
            X.0qCL r0 = (X.InterfaceC1544980qCL) r0
            r0.setCallback(r6)
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.module.base.CommonBizWebChromeDelegate.getFileFragmentWithCallback(kotlin.jvm.functions.Function1):X.0qCL");
    }

    private final boolean isEnablePopup(String str) {
        Boolean boolValueOf;
        int iIntValue;
        boolean z;
        List<String> listLJ;
        Integer numLIZIZ;
        if (str == null) {
            return false;
        }
        C1549510qJe c1549510qJe = C1033090csi.LIZ;
        InterfaceC1549070qIw interfaceC1549070qIwLIZJ = c1549510qJe.LIZJ();
        if (interfaceC1549070qIwLIZJ != null && (boolValueOf = Boolean.valueOf(interfaceC1549070qIwLIZJ.LJII())) != null) {
            boolValueOf.booleanValue();
            InterfaceC1549070qIw interfaceC1549070qIwLIZJ2 = c1549510qJe.LIZJ();
            if (interfaceC1549070qIwLIZJ2 != null && (numLIZIZ = interfaceC1549070qIwLIZJ2.LIZIZ()) != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 1;
            }
            InterfaceC1549070qIw interfaceC1549070qIwLIZJ3 = c1549510qJe.LIZJ();
            if (interfaceC1549070qIwLIZJ3 == null || (listLJ = interfaceC1549070qIwLIZJ3.LJ()) == null || ((listLJ instanceof Collection) && listLJ.isEmpty())) {
                z = false;
            } else {
                Iterator<T> it = listLJ.iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) it.next(), false)) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            if (!this.bulletBusiness.getPopupEnable() || iIntValue == 0 || iIntValue != 1 || z) {
                return false;
            }
            return true;
        }
        return this.bulletBusiness.getPopupEnable();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0091 A[Catch: Exception -> 0x00b8, TryCatch #2 {Exception -> 0x00b8, blocks: (B:36:0x0089, B:38:0x0091, B:40:0x0095, B:42:0x00a3), top: B:54:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a3 A[Catch: Exception -> 0x00b8, TryCatch #2 {Exception -> 0x00b8, blocks: (B:36:0x0089, B:38:0x0091, B:40:0x0095, B:42:0x00a3), top: B:54:0x0089 }] */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleMsg(android.os.Message r24) throws java.lang.NumberFormatException {
        /*
            r23 = this;
            java.lang.String r3 = "1"
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "hms"
            java.lang.String r0 = "c.s.a.u.aw.bul.mod.ba.com52"
            r6 = r24
            if (r6 != 0) goto Ld
            return
        Ld:
            int r5 = r6.what
            r4 = 1
            if (r5 != r4) goto Lbd
            java.lang.Object r5 = r6.obj
            boolean r4 = r5 instanceof android.net.Uri
            if (r4 == 0) goto Lbd
            java.lang.String r4 = "null cannot be cast to non-null type android.net.Uri"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r4)     // Catch: java.lang.Exception -> Lb6
            android.net.Uri r5 = (android.net.Uri) r5     // Catch: java.lang.Exception -> Lb6
            java.lang.String r6 = "log_event"
            java.lang.String r4 = r5.getHost()     // Catch: java.lang.Exception -> Lb6
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)     // Catch: java.lang.Exception -> Lb6
            if (r4 != 0) goto L2c
            return
        L2c:
            java.lang.String r4 = "category"
            java.lang.String r8 = r5.getQueryParameter(r4)     // Catch: java.lang.Exception -> Lb6
            if (r8 != 0) goto L36
            java.lang.String r8 = "umeng"
        L36:
            java.lang.String r4 = "tag"
            java.lang.String r7 = r5.getQueryParameter(r4)     // Catch: java.lang.Exception -> Lb6
            if (r7 != 0) goto L40
            java.lang.String r7 = ""
        L40:
            java.lang.String r4 = "label"
            java.lang.String r9 = r5.getQueryParameter(r4)     // Catch: java.lang.Exception -> Lb6
            java.lang.String r4 = "is_ad_event"
            java.lang.String r6 = r5.getQueryParameter(r4)     // Catch: java.lang.Exception -> Lb6
            r11 = 0
            java.lang.String r4 = "value"
            java.lang.String r4 = r5.getQueryParameter(r4)     // Catch: java.lang.Exception -> L5b
            if (r4 == 0) goto L5f
            long r18 = java.lang.Long.parseLong(r4)     // Catch: java.lang.Exception -> L5b
            goto L61
        L5b:
            r4 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r0, r1, r2, r3)     // Catch: java.lang.Exception -> Lb6
        L5f:
            r18 = 0
        L61:
            java.lang.String r4 = "ext_value"
            java.lang.String r4 = r5.getQueryParameter(r4)     // Catch: java.lang.Exception -> L6e
            if (r4 == 0) goto L72
            long r11 = java.lang.Long.parseLong(r4)     // Catch: java.lang.Exception -> L6e
            goto L72
        L6e:
            r4 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r0, r1, r2, r3)     // Catch: java.lang.Exception -> Lb6
        L72:
            java.lang.String r4 = "extra"
            java.lang.String r5 = r5.getQueryParameter(r4)     // Catch: java.lang.Exception -> Lb6
            boolean r4 = com.bytedance.common.utility.StringUtils.isEmpty(r5)     // Catch: java.lang.Exception -> Lb6
            if (r4 != 0) goto L88
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch: java.lang.Exception -> L84
            r13.<init>(r5)     // Catch: java.lang.Exception -> L84
            goto L89
        L84:
            r4 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r0, r1, r2, r3)     // Catch: java.lang.Exception -> Lb6
        L88:
            r13 = 0
        L89:
            r4 = r23
            boolean r4 = r4.supportV1V3ForConsoleLog(r9, r6)     // Catch: java.lang.Exception -> Lb8
            if (r4 == 0) goto La3
            com.bytedance.ies.android.base.runtime.depend.IAppLogDepend r5 = X.C1544500qBZ.LIZIZ     // Catch: java.lang.Exception -> Lb8
            if (r5 == 0) goto Lbc
            com.bytedance.ies.ugc.appcontext.AppContextManager r4 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Exception -> Lb8
            android.content.Context r6 = r4.getApplicationContext()     // Catch: java.lang.Exception -> Lb8
            java.lang.String r10 = java.lang.String.valueOf(r18)     // Catch: java.lang.Exception -> Lb8
            r5.onEventV1(r6, r7, r8, r9, r10, r11, r13)     // Catch: java.lang.Exception -> Lb8
            return
        La3:
            com.bytedance.ies.ugc.appcontext.AppContextManager r4 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Exception -> Lb8
            android.content.Context r14 = r4.getApplicationContext()     // Catch: java.lang.Exception -> Lb8
            r15 = r8
            r16 = r7
            r17 = r9
            r20 = r11
            r22 = r13
            com.ss.android.common.lib.MobClickCombiner.onEvent(r14, r15, r16, r17, r18, r20, r22)     // Catch: java.lang.Exception -> Lb8
            return
        Lb6:
            r4 = move-exception
            goto Lb9
        Lb8:
            r4 = move-exception
        Lb9:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r0, r1, r2, r3)
        Lbc:
            return
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.module.base.CommonBizWebChromeDelegate.handleMsg(android.os.Message):void");
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public void openFileChooser(ValueCallback<Uri> uploadMsg) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        InterfaceC1544980qCL fileFragmentWithCallback = getFileFragmentWithCallback(AFLambdaS389S0000000_31.get$arr$(92));
        if (fileFragmentWithCallback != null) {
            fileFragmentWithCallback.BU(uploadMsg);
        }
        getFileFragmentWithCallback(AFLambdaS389S0000000_31.get$arr$(93));
    }

    public CommonBizWebChromeDelegate(ContextProviderFactory ctx, IBulletBusiness bulletBusiness) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
        this.ctx = ctx;
        this.bulletBusiness = bulletBusiness;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "CommonBizWebChromeDelegate_<init>_mHandler");
        this.mHandler = weakHandler;
    }

    private final boolean supportV1V3ForConsoleLog(String str, String str2) {
        if (TextUtils.equals(str, "convert")) {
            return true;
        }
        return TextUtils.equals(str2, ProfileManager.VERSION);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
        InterfaceC1544980qCL fileFragmentWithCallback = getFileFragmentWithCallback(AFLambdaS389S0000000_31.get$arr$(91));
        if (fileFragmentWithCallback != null) {
            fileFragmentWithCallback.BU(uploadMsg);
        }
        getFileFragmentWithCallback(new ALambdaS82S1000000_31(acceptType, 8));
    }

    public void com_ss_android_ugc_aweme_bullet_module_base_CommonBizWebChromeDelegate__onGeolocationPermissionsShowPrompt$___twin___(String str, GeolocationPermissions.Callback callback) {
        AlertDialog alertDialog;
        if (!StringUtils.isEmpty(str) && callback != null) {
            Activity activity = this.bulletBusiness.getActivity();
            AdExtraParamsBundle extraParams = this.bulletBusiness.getExtraParams();
            String string = null;
            if (extraParams != null) {
                BooleanParam booleanParam = extraParams.LJJIIJZLJL;
                if (booleanParam != null) {
                    if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                        this.ctx.registerHolder(C1545770qDc.class, new C1545770qDc(str, callback));
                        return;
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("disableGeoPrompt");
                }
            }
            WeakReference<AlertDialog> weakReference = this.mGeoDlg;
            if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
                alertDialog.dismiss();
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle(R.string.__res_0x7f1135f6);
            if (activity != null) {
                string = activity.getString(R.string.__res_0x7f1135f5, str);
            }
            builder.setMessage(string);
            ACListenerS69S1100000_11 aCListenerS69S1100000_11 = new ACListenerS69S1100000_11(callback, str, 3);
            builder.setNegativeButton(R.string.__res_0x7f1135f4, aCListenerS69S1100000_11);
            builder.setPositiveButton(R.string.__res_0x7f1135f3, aCListenerS69S1100000_11);
            builder.setCancelable(false);
            this.mGeoDlg = new WeakReference<>(builder.show());
        }
    }

    public static void com_ss_android_ugc_aweme_bullet_module_base_CommonBizWebChromeDelegate_com_ss_android_ugc_aweme_net_lancet_WebLancet_onGeolocationPermissionsShowPrompt(CommonBizWebChromeDelegate commonBizWebChromeDelegate, String str, GeolocationPermissions.Callback callback) throws JSONException {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            commonBizWebChromeDelegate.com_ss_android_ugc_aweme_bullet_module_base_CommonBizWebChromeDelegate__onGeolocationPermissionsShowPrompt$___twin___(str, callback);
        } else {
            WebLancet.reportMonitor(str);
            commonBizWebChromeDelegate.com_ss_android_ugc_aweme_bullet_module_base_CommonBizWebChromeDelegate__onGeolocationPermissionsShowPrompt$___twin___(str, callback);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, InterfaceC1545140qCb interfaceC1545140qCb) {
        AppCompatActivity appCompatActivity;
        if (interfaceC1545140qCb == null) {
            return false;
        }
        Activity activity = this.bulletBusiness.getActivity();
        if (!(activity instanceof AppCompatActivity) || (appCompatActivity = (AppCompatActivity) activity) == null) {
            return false;
        }
        getFileFragmentWithCallback(new ALambdaS254S0300000_31(appCompatActivity, (AppCompatActivity) valueCallback, (ValueCallback<Uri[]>) interfaceC1545140qCb, (InterfaceC1545140qCb) 27));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i, String str2) {
        ISchemaModel kitModel;
        Logger.debug();
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "bytedance://", false, 2, null)) {
            reportLocalEvent(str);
            AdWebStatBusiness adWebStatBusiness = (AdWebStatBusiness) this.bulletBusiness.get(AdWebStatBusiness.class);
            if (adWebStatBusiness != null && !TextUtils.isEmpty(str)) {
                if ((str != null && !StringsKt__StringsJVMKt.startsWith$default(str, "bytedance://log_event_v3", false, 2, null)) || (kitModel = adWebStatBusiness.LIZ.getKitModel()) == null || !(kitModel instanceof C1549160qJ5)) {
                    return;
                }
                try {
                    Uri uri = Uri.parse(str);
                    if (!Intrinsics.areEqual("log_event_v3", uri.getHost()) || adWebStatBusiness.LJ) {
                        return;
                    }
                    TrackerAttributionWrapper.LJ(uri.getQueryParameter("event"), "com.ss.android.ugc.aweme.bullet.business.AdWebStatBusiness", "com.ss.android.ugc.aweme.bullet.business.AdWebStatBusiness", "checkV3LogMsg", "(Ljava/lang/String;)V", "0", new JSONObject(uri.getQueryParameter("params")));
                    adWebStatBusiness.LJ = true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.adw", "chv3lms", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType, String capture) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
        Intrinsics.checkNotNullParameter(capture, "capture");
        InterfaceC1544980qCL fileFragmentWithCallback = getFileFragmentWithCallback(AFLambdaS389S0000000_31.get$arr$(90));
        if (fileFragmentWithCallback != null) {
            fileFragmentWithCallback.BU(uploadMsg);
        }
        getFileFragmentWithCallback(new ALambdaS30S2000000_31(acceptType, capture, 3));
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (isEnablePopup(str)) {
            return false;
        }
        if (jsResult != null) {
            jsResult.cancel();
            return true;
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        if (isEnablePopup(str)) {
            return false;
        }
        if (jsResult != null) {
            jsResult.confirm();
            return true;
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (isEnablePopup(str)) {
            return false;
        }
        if (jsResult != null) {
            jsResult.cancel();
            return true;
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (isEnablePopup(str)) {
            return false;
        }
        if (jsPromptResult != null) {
            jsPromptResult.cancel();
            return true;
        }
        return true;
    }
}
