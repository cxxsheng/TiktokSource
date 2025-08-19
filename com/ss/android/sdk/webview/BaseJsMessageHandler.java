package com.ss.android.sdk.webview;

import X.C0VTO;
import X.C1544810qC4;
import X.C1544820qC5;
import X.C1544850qC8;
import X.C1546420qEf;
import X.C537890KwS;
import X.C811950VmQ;
import X.C815750VsY;
import X.C815760VsZ;
import X.C815770Vsa;
import X.InterfaceC1506280pBv;
import X.InterfaceC1519880pXr;
import X.InterfaceC1544830qC6;
import X.InterfaceC1544860qC9;
import X.InterfaceC1544870qCA;
import Y.ACListenerS69S1100000_11;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.GeolocationPermissions;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class BaseJsMessageHandler implements InterfaceC1519880pXr, InterfaceC1544860qC9, InterfaceC1544870qCA, WeakHandler.IHandler {
    public Boolean allowGeolocationPermissions = Boolean.TRUE;
    public String hasAdInfoJson;
    public long mAdCId;
    public String mAdInfoJson;
    public int mAdSystemOrigin;
    public String mAdType;
    public String mAppName;
    public WeakReference<Context> mContextRef;
    public String mDownloadUrl;
    public String mExtraAdType;
    public boolean mFeatureListInited;
    public WeakReference<AlertDialog> mGeoDlg;
    public long mGroupId;
    public Handler mHandler;
    public DMTJsBridge mIesJsBridge;
    public C1544820qC5 mLastConfigItem;
    public String mLogExtra;
    public C1544850qC8 mLoginMethod;
    public String mPackageName;
    public String mPendingConfigKey;
    public JsMsg mPendingConfigMsg;
    public InterfaceC1506280pBv mProtectedUpdateListener;
    public List<String> mPublicFunc;
    public List<String> mSafeHost;
    public List<String> mSecureFunc;
    public JSONArray mSupportList;
    public List<String> mSupportProtectedFunc;

    public boolean checkMiniAppEnable(Context context) {
        return false;
    }

    public boolean disableAllPermissionCheck() {
        return false;
    }

    public String getBridgeScheme() {
        return "bytedance";
    }

    public String getJSAppName() {
        return null;
    }

    public void onPause() {
    }

    public abstract void registerJavaMethod(DMTJsBridge dMTJsBridge, C1546420qEf c1546420qEf);

    public Boolean getAllowGeolocationPermissions() {
        return this.allowGeolocationPermissions;
    }

    public Activity getActivityCtx() {
        return C537890KwS.LIZ(this.mContextRef);
    }

    public List<String> addSecureFunc() {
        if (this.mSecureFunc == null) {
            this.mSecureFunc = new ArrayList();
        }
        return this.mSecureFunc;
    }

    public void onGeolocationPermissionsHidePrompt() {
        AlertDialog alertDialog;
        WeakReference<AlertDialog> weakReference = this.mGeoDlg;
        if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
            alertDialog.dismiss();
        }
    }

    public List<String> addSupportProtectedFunc() {
        if (this.mSupportProtectedFunc == null) {
            this.mSupportProtectedFunc = new ArrayList();
        }
        this.mSupportProtectedFunc.add("isAppInstalled");
        this.mSupportProtectedFunc.add("share");
        this.mSupportProtectedFunc.add("open");
        this.mSupportProtectedFunc.add("openThirdApp");
        this.mSupportProtectedFunc.add("copyToClipboard");
        return this.mSupportProtectedFunc;
    }

    public void onDestroy() {
        this.mContextRef = null;
        DMTJsBridge dMTJsBridge = this.mIesJsBridge;
        if (dMTJsBridge != null) {
            dMTJsBridge.onDestroy();
            this.mIesJsBridge = null;
        }
        C1544810qC4 c1544810qC4LIZIZ = C1544810qC4.LIZIZ();
        List<InterfaceC1544860qC9> list = c1544810qC4LIZIZ.LIZJ;
        if (list != null && !((ArrayList) list).isEmpty()) {
            ((ArrayList) c1544810qC4LIZIZ.LIZJ).remove(this);
        }
        this.mProtectedUpdateListener = null;
    }

    public List<String> addPublicFunc() {
        if (this.mPublicFunc == null) {
            this.mPublicFunc = new ArrayList();
        }
        this.mPublicFunc.add("openConfig");
        this.mPublicFunc.add("ext_openplatformdy_openConfig");
        this.mPublicFunc.add("config");
        this.mPublicFunc.add("appInfo");
        this.mPublicFunc.add("close");
        this.mPublicFunc.add("gallery");
        this.mPublicFunc.add("toggleGalleryBars");
        this.mPublicFunc.add("slideShow");
        this.mPublicFunc.add("relatedShow");
        this.mPublicFunc.add("toast");
        this.mPublicFunc.add("slideDownload");
        this.mPublicFunc.add("requestChangeOrientation");
        this.mPublicFunc.add("adInfo");
        return this.mPublicFunc;
    }

    public void onResume() {
        int i;
        C1544850qC8 c1544850qC8 = this.mLoginMethod;
        c1544850qC8.getClass();
        if (!TextUtils.isEmpty(null)) {
            if (!TextUtils.isEmpty(null) ? C811950VmQ.LIZ().isPlatformBinded(null) : !(!C811950VmQ.LIZ().hasPlatformBinded() && !C811950VmQ.LIZ().isPlatformBinded(C811950VmQ.LIZ().getPlayNameMobile()))) {
                i = 1;
            } else {
                i = 0;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", i);
                IESJsBridge iESJsBridge = c1544850qC8.a;
                if (iESJsBridge != null) {
                    iESJsBridge.invokeJsCallback(null, jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.sd.we.met.log54", "chpen1log", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void setAllowGeolocationPermissions(Boolean bool) {
        this.allowGeolocationPermissions = bool;
    }

    public void setAppName(String str) {
        this.mAppName = str;
    }

    public void setGroupId(long j) {
        this.mGroupId = j;
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
    }

    public boolean checkJsEventEnable(ValueCallback<Boolean> valueCallback) {
        DMTJsBridge dMTJsBridge = this.mIesJsBridge;
        if (dMTJsBridge != null) {
            return dMTJsBridge.checkJsEventEnable(valueCallback);
        }
        return false;
    }

    public void checkLogMsg(String str) {
        if (str != null && str.startsWith("bytedance://")) {
            reportLocalEvent(str);
        }
    }

    public boolean isSafeDomain(String str) {
        DMTJsBridge dMTJsBridge = this.mIesJsBridge;
        if (dMTJsBridge != null) {
            return dMTJsBridge.isSafeHost(str);
        }
        return false;
    }

    public static boolean isHttpUrl(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1519880pXr
    public boolean needUpdateConfig(JsMsg jsMsg) {
        if (jsMsg != null && "call".equals(jsMsg.type) && "config".equals(jsMsg.func) && !StringUtils.isEmpty(jsMsg.callback_id)) {
            return true;
        }
        return false;
    }

    @JavascriptInterface
    public boolean reportLocalEvent(String str) {
        boolean z = false;
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (!"log_event".equals(uri.getHost())) {
                return false;
            }
            z = true;
            Message messageObtainMessage = this.mHandler.obtainMessage(1);
            messageObtainMessage.obj = uri;
            this.mHandler.sendMessage(messageObtainMessage);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.sd.we.bas9", "rloce", "java/lang/Exception", ProfileManager.VERSION);
            return z;
        }
    }

    public BaseJsMessageHandler(Context context) {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "BaseJsMessageHandler_<init>_mHandler");
        this.mHandler = weakHandler;
        this.mLastConfigItem = null;
        this.mSupportList = new JSONArray();
        this.mContextRef = new WeakReference<>(context);
        C1544810qC4 c1544810qC4LIZIZ = C1544810qC4.LIZIZ();
        if (c1544810qC4LIZIZ.LIZJ == null) {
            c1544810qC4LIZIZ.LIZJ = new ArrayList();
        }
        if (!((ArrayList) c1544810qC4LIZIZ.LIZJ).contains(this)) {
            ((ArrayList) c1544810qC4LIZIZ.LIZJ).add(this);
        }
    }

    private void registerMethod(DMTJsBridge dMTJsBridge) {
        IESJsBridge iesJsBridge = dMTJsBridge.getIesJsBridge();
        WeakReference<Context> weakReference = this.mContextRef;
        this.mLoginMethod = new C1544850qC8(iesJsBridge);
        dMTJsBridge.registerJavaMethod("isAppInstalled", new C815760VsZ(weakReference));
        dMTJsBridge.registerJavaMethod("open", new C815770Vsa(this.mContextRef));
        dMTJsBridge.registerJavaMethod("login", this.mLoginMethod);
        dMTJsBridge.registerJavaMethod("copyToClipboard", new C0VTO(this.mContextRef));
        dMTJsBridge.registerJavaMethod("adInfo", new IJavaMethod(this) { // from class: X.0qC7
            public final InterfaceC1544870qCA a;

            {
                this.a = this;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                InterfaceC1544870qCA interfaceC1544870qCA = this.a;
                if (interfaceC1544870qCA != null) {
                    interfaceC1544870qCA.putAdInfo(jSONObject);
                }
            }
        });
        dMTJsBridge.registerJavaMethod("openThirdApp", new C815750VsY(this.mContextRef));
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) throws NumberFormatException {
        long j;
        JSONObject jSONObject;
        if (message.what == 1) {
            try {
                Object obj = message.obj;
                if (obj instanceof Uri) {
                    Uri uri = (Uri) obj;
                    if ("log_event".equals(uri.getHost())) {
                        String queryParameter = uri.getQueryParameter("category");
                        String queryParameter2 = uri.getQueryParameter("tag");
                        String queryParameter3 = uri.getQueryParameter("label");
                        String queryParameter4 = uri.getQueryParameter("is_ad_event");
                        long j2 = 0;
                        try {
                            j = Long.parseLong(uri.getQueryParameter("value"));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.sd.we.bas9", "hms", "java/lang/Exception", ProfileManager.VERSION);
                            j = 0;
                        }
                        try {
                            j2 = Long.parseLong(uri.getQueryParameter("ext_value"));
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.sd.we.bas9", "hms", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        String queryParameter5 = uri.getQueryParameter(MiPushMessage.KEY_EXTRA);
                        BaseJsMessageHandler baseJsMessageHandler = null;
                        if (!StringUtils.isEmpty(queryParameter5)) {
                            try {
                                jSONObject = new JSONObject(queryParameter5);
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.sd.we.bas9", "hms", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        } else {
                            jSONObject = null;
                        }
                        try {
                            baseJsMessageHandler = this;
                            InterfaceC1544830qC6 interfaceC1544830qC6LIZ = C811950VmQ.LIZ();
                            if (interfaceC1544830qC6LIZ != null && baseJsMessageHandler.supportV1V3ForConsoleLog(queryParameter3, queryParameter4)) {
                                interfaceC1544830qC6LIZ.onEvent(baseJsMessageHandler.mContextRef.get(), queryParameter, queryParameter2, queryParameter3, j, j2, jSONObject);
                                return;
                            }
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.sd.we.bas9", "hms", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        MobClickCombiner.onEvent(baseJsMessageHandler.mContextRef.get(), queryParameter, queryParameter2, queryParameter3, j, j2, jSONObject);
                    }
                }
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.sd.we.bas9", "hms", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void putAdInfo(JSONObject jSONObject) throws JSONException {
        int i;
        if (TextUtils.equals(this.hasAdInfoJson, ProfileManager.VERSION) && !TextUtils.isEmpty(this.mAdInfoJson)) {
            JSONObject jSONObject2 = new JSONObject(this.mAdInfoJson);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.opt(next));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.sd.we.bas9", "puadi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            return;
        }
        jSONObject.put("cid", this.mAdCId);
        jSONObject.put("group_id", this.mGroupId);
        jSONObject.put("ad_type", this.mAdSystemOrigin);
        jSONObject.put("log_extra", this.mLogExtra);
        jSONObject.put("download_url", this.mDownloadUrl);
        jSONObject.put(Constants.PACKAGE_NAME, this.mPackageName);
        jSONObject.put("app_name", this.mAppName);
        if (this.mAdCId == 0) {
            i = 0;
        } else {
            i = 1;
        }
        jSONObject.put("code", i);
        jSONObject.put("extra_ad_type", this.mExtraAdType);
    }

    private void invokeJsMethod(String str, String... strArr) {
        DMTJsBridge dMTJsBridge = this.mIesJsBridge;
        if (dMTJsBridge != null) {
            dMTJsBridge.invokeJsMethod(str, strArr);
        }
    }

    public void sendEventMsg(String str, JSONObject jSONObject) {
        DMTJsBridge dMTJsBridge = this.mIesJsBridge;
        if (dMTJsBridge != null) {
            dMTJsBridge.sendJsEvent(str, jSONObject);
        }
    }

    public List<String> getSafeHost(List<String> list, boolean z) {
        if (this.mSafeHost == null) {
            this.mSafeHost = new ArrayList();
        }
        return this.mSafeHost;
    }

    public void setIesJsBridge(DMTJsBridge dMTJsBridge, C1546420qEf c1546420qEf) {
        this.mIesJsBridge = dMTJsBridge;
        if (dMTJsBridge != null) {
            registerMethod(dMTJsBridge);
            registerJavaMethod(this.mIesJsBridge, c1546420qEf);
        }
    }

    private boolean supportV1V3ForConsoleLog(String str, String str2) {
        if ("convert".equals(str)) {
            return true;
        }
        return ProfileManager.VERSION.equals(str2);
    }

    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        Activity activityCtx;
        AlertDialog alertDialog;
        if (!this.allowGeolocationPermissions.booleanValue() || StringUtils.isEmpty(str) || callback == null || (activityCtx = getActivityCtx()) == null) {
            return;
        }
        WeakReference<AlertDialog> weakReference = this.mGeoDlg;
        if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
            alertDialog.dismiss();
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activityCtx);
        builder.setTitle(R.string.__res_0x7f1135f6);
        builder.setMessage(activityCtx.getString(R.string.__res_0x7f1135f5, str));
        ACListenerS69S1100000_11 aCListenerS69S1100000_11 = new ACListenerS69S1100000_11(callback, str, 2);
        builder.setNegativeButton(R.string.__res_0x7f1135f4, aCListenerS69S1100000_11);
        builder.setPositiveButton(R.string.__res_0x7f1135f3, aCListenerS69S1100000_11);
        builder.setCancelable(false);
        this.mGeoDlg = new WeakReference<>(builder.show());
    }

    @Override // X.InterfaceC1544860qC9
    public void onJsConfigLoaded(String str, C1544820qC5 c1544820qC5, String str2) throws JSONException {
        String url;
        int i;
        List<String> list;
        WebView webView;
        if (str != null && str.equals(this.mPendingConfigKey) && this.mPendingConfigMsg != null) {
            DMTJsBridge dMTJsBridge = this.mIesJsBridge;
            if (dMTJsBridge != null && (webView = dMTJsBridge.getWebView()) != null) {
                url = webView.getUrl();
            } else {
                url = null;
            }
            if (!StringUtils.isEmpty(url) && isHttpUrl(url)) {
                try {
                    String host = Uri.parse(url).getHost();
                    if (host != null && host.equals(str2)) {
                        JSONObject jSONObject = new JSONObject();
                        if (c1544820qC5 != null) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        jSONObject.put("code", i);
                        if (c1544820qC5 == null) {
                            list = null;
                        } else {
                            list = c1544820qC5.LIZIZ;
                        }
                        InterfaceC1506280pBv interfaceC1506280pBv = this.mProtectedUpdateListener;
                        if (interfaceC1506280pBv != null) {
                            interfaceC1506280pBv.onUpdate(list, this.mPendingConfigMsg, jSONObject);
                        }
                        this.mLastConfigItem = c1544820qC5;
                        this.mPendingConfigKey = null;
                        this.mPendingConfigMsg = null;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.sd.we.bas9", "ojsconloa2", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
    
        if (r10 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00cc, code lost:
    
        if (r15 < 1200000) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void config(com.bytedance.ies.web.jsbridge.JsMsg r20, org.json.JSONObject r21, java.lang.String r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.sdk.webview.BaseJsMessageHandler.config(com.bytedance.ies.web.jsbridge.JsMsg, org.json.JSONObject, java.lang.String):void");
    }

    @Override // X.InterfaceC1519880pXr
    public void updateProtectedFunc(JsMsg jsMsg, JSONObject jSONObject, String str, InterfaceC1506280pBv interfaceC1506280pBv) {
        try {
            this.mProtectedUpdateListener = interfaceC1506280pBv;
            if (interfaceC1506280pBv != null) {
                config(jsMsg, jSONObject, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.sd.we.bas9", "upro24fun", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setAdInfo(long j, String str, int i, String str2, String str3, String str4, String str5, String str6) {
        this.mAdCId = j;
        this.mAdType = str;
        this.mAdSystemOrigin = i;
        this.mLogExtra = str2;
        this.mDownloadUrl = str3;
        this.hasAdInfoJson = str4;
        this.mAdInfoJson = str5;
        this.mExtraAdType = str6;
    }
}
