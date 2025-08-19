package com.minigame.merge.miniapp.extraWeb.control;

import X.C0J4D;
import X.C0J4E;
import X.C0J9U;
import X.C0JON;
import X.C482310Ip0;
import X.C484670Iso;
import X.C489960J3f;
import X.C491060J7l;
import X.C491110J7q;
import X.C496360JRv;
import X.InterfaceC491170J7w;
import X.RunnableC491020J7h;
import Y.AComparatorS64S0000000_10;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.WebViewManager;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.offlinezip.OfflineZipFileHelper;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ModalWebViewControl extends ContextService<C484670Iso> {
    public LinkedHashMap<Integer, Integer> mModalWebViewIndex;
    public SparseArray<C489960J3f> mModalWebViewRenderArray;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public ModalWebViewControl(C484670Iso c484670Iso) {
        super(c484670Iso);
        this.mModalWebViewRenderArray = new SparseArray<>();
        this.mModalWebViewIndex = new LinkedHashMap<>();
    }

    public boolean closeModalWebView(int i) {
        AppBrandLogger.d("ModalWebViewControl", "closeModalWebView");
        final C489960J3f c489960J3fLIZIZ = LIZIZ(i, true);
        if (c489960J3fLIZIZ == null) {
            return false;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0J7j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WebViewManager webViewManager = (WebViewManager) this.b.getAppContext().getService(WebViewManager.class);
                if (webViewManager != null) {
                    webViewManager.removeRender(c489960J3fLIZIZ.LIZIZ);
                }
                C19819012Zl.LIZ(c489960J3fLIZIZ.LIZ);
            }
        }, true);
        return true;
    }

    public boolean onBackPressed(int i) {
        C489960J3f c489960J3fValueAt;
        int webViewId;
        int size = this.mModalWebViewRenderArray.size() - 1;
        if (size >= 0 && (c489960J3fValueAt = this.mModalWebViewRenderArray.valueAt(size)) != null && (webViewId = c489960J3fValueAt.getWebViewId()) != -1) {
            ((JscCoreService) getAppContext().getService(JscCoreService.class)).sendAppOnPressBackButton("modalWebview", webViewId);
            return true;
        }
        return false;
    }

    public static boolean LIZ(JSONObject jSONObject) {
        if (jSONObject.has("left") || jSONObject.has("top") || jSONObject.has("width") || jSONObject.has("height")) {
            try {
                JSONObjectProtectorUtils.getInt(jSONObject, "left");
                JSONObjectProtectorUtils.getInt(jSONObject, "top");
                int i = JSONObjectProtectorUtils.getInt(jSONObject, "width");
                int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "height");
                if (i < 0 || i2 < 0) {
                    return false;
                }
                return true;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ext11.con7.mod4", "chstyval", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("ModalWebViewControl", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), e);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026 A[Catch: all -> 0x0039, TryCatch #0 {, blocks: (B:5:0x0004, B:7:0x000e, B:9:0x0018, B:10:0x001c, B:12:0x0026, B:13:0x0034), top: B:20:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C489960J3f LIZIZ(int r4, boolean r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            r0 = -1
            if (r4 != r0) goto L1c
            android.util.SparseArray<X.0J3f> r0 = r3.mModalWebViewRenderArray     // Catch: java.lang.Throwable -> L39
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L39
            int r1 = r0 + (-1)
            if (r1 < 0) goto L36
            android.util.SparseArray<X.0J3f> r0 = r3.mModalWebViewRenderArray     // Catch: java.lang.Throwable -> L39
            java.lang.Object r0 = r0.valueAt(r1)     // Catch: java.lang.Throwable -> L39
            X.0JPw r0 = (X.InterfaceC495850JPw) r0     // Catch: java.lang.Throwable -> L39
            if (r0 == 0) goto L36
            int r4 = r0.getWebViewId()     // Catch: java.lang.Throwable -> L39
        L1c:
            android.util.SparseArray<X.0J3f> r0 = r3.mModalWebViewRenderArray     // Catch: java.lang.Throwable -> L39
            java.lang.Object r2 = r0.get(r4)     // Catch: java.lang.Throwable -> L39
            X.0J3f r2 = (X.C489960J3f) r2     // Catch: java.lang.Throwable -> L39
            if (r5 == 0) goto L34
            android.util.SparseArray<X.0J3f> r0 = r3.mModalWebViewRenderArray     // Catch: java.lang.Throwable -> L39
            r0.remove(r4)     // Catch: java.lang.Throwable -> L39
            java.util.LinkedHashMap<java.lang.Integer, java.lang.Integer> r1 = r3.mModalWebViewIndex     // Catch: java.lang.Throwable -> L39
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L39
            r1.remove(r0)     // Catch: java.lang.Throwable -> L39
        L34:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            goto L38
        L36:
            r4 = -1
            goto L1c
        L38:
            return r2
        L39:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.extraWeb.control.ModalWebViewControl.LIZIZ(int, boolean):X.0J3f");
    }

    public boolean isSameUri(Uri uri, Uri uri2) {
        if (uri == uri2) {
            return true;
        }
        if (uri != null && uri2 != null && TextUtils.equals(uri.getScheme(), uri2.getScheme()) && TextUtils.equals(uri.getHost(), uri2.getHost()) && TextUtils.equals(uri.getPath(), uri2.getPath())) {
            return true;
        }
        return false;
    }

    public synchronized int getModalWebViewInsertIndex(ViewGroup viewGroup, int i) {
        ArrayList arrayList = new ArrayList(this.mModalWebViewIndex.entrySet());
        Collections.sort(arrayList, new AComparatorS64S0000000_10(11));
        this.mModalWebViewIndex.clear();
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            Map.Entry entry = (Map.Entry) arrayList.get(i3);
            if (((Integer) entry.getKey()).intValue() == i) {
                i2 = i3;
            }
            this.mModalWebViewIndex.put((Integer) entry.getKey(), (Integer) entry.getValue());
        }
        if (i2 + 1 >= arrayList.size()) {
            return -1;
        }
        return viewGroup.indexOfChild(this.mModalWebViewRenderArray.get(((Integer) ((Map.Entry) arrayList.get(r1)).getKey()).intValue()).LIZ) - 1;
    }

    public void openModalWebView(String str, final C0J4E c0j4e) throws JSONException, IOException {
        String strOptString;
        final boolean z;
        final boolean z2;
        AppBrandLogger.d("ModalWebViewControl", "openModalWebView");
        final FragmentActivity currentActivity = ((C484670Iso) getAppContext()).getCurrentActivity();
        if (currentActivity == null) {
            AppBrandLogger.e("ModalWebViewControl", "openModalWebView currentActivity == null");
            ((C0J4D) c0j4e).LIZ(false, 1003, "activity is null", -1);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            AppBrandLogger.e("ModalWebViewControl", "openModalWebView TextUtils.isEmpty(params)");
            ((C0J4D) c0j4e).LIZ(false, 1003, "params is empty", -1);
            return;
        }
        final C491110J7q c491110J7q = new C491110J7q();
        try {
            final String canonicalPath = OfflineZipFileHelper.INSTANCE.getOfflineDir(currentActivity.getBaseContext()).getCanonicalPath();
            JSONObject jSONObject = new JSONObject(str);
            String strOptString2 = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
            if (jSONObjectOptJSONObject != null) {
                try {
                    if (!TextUtils.equals("{}", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject))) {
                        if (!LIZ(jSONObjectOptJSONObject)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("openModalWebView style params invalid ");
                            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                            AppBrandLogger.e("ModalWebViewControl", StringBuilderCache.release(sb));
                            ((C0J4D) c0j4e).LIZ(false, 1003, C0JON.LIZ("style"), -1);
                            return;
                        }
                        if (jSONObjectOptJSONObject.has("left") && jSONObjectOptJSONObject.has("top") && jSONObjectOptJSONObject.has("width") && jSONObjectOptJSONObject.has("height")) {
                            c491110J7q.LIZ = (int) C496360JRv.LIZIZ(jSONObjectOptJSONObject.optInt("left"));
                            c491110J7q.LIZIZ = (int) C496360JRv.LIZIZ(jSONObjectOptJSONObject.optInt("top"));
                            c491110J7q.LIZJ = (int) C496360JRv.LIZIZ(jSONObjectOptJSONObject.optInt("width"));
                            c491110J7q.LIZLLL = (int) C496360JRv.LIZIZ(jSONObjectOptJSONObject.optInt("height"));
                        }
                        c491110J7q.LJ = jSONObjectOptJSONObject.optInt("zIndex");
                    }
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.ext11.con7.mod4", "opmod6wev", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("ModalWebViewControl", "openModalWebView", e);
                    ((C0J4D) c0j4e).LIZ(false, 1003, C0JON.LIZIZ(e), -1);
                    BdpAppContext appContext = getAppContext();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("openModalWebView parse loadUrl exception:");
                    sb2.append(e);
                    C482310Ip0.LJJJJIZL(appContext, StringBuilderCache.release(sb2));
                    return;
                }
            }
            if (!TextUtils.isEmpty(strOptString2) && strOptString2.startsWith("ttoffline")) {
                strOptString = OfflineZipManager.INSTANCE.offlineUrlToFileUrl(currentActivity.getBaseContext(), strOptString2, false);
                if (TextUtils.isEmpty(strOptString)) {
                    AppBrandLogger.e("ModalWebViewControl", "openModalWebView TextUtils.isEmpty(loadUrl) params:", str);
                    ((C0J4D) c0j4e).LIZ(false, 1003, C0JON.LIZ(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), -1);
                }
                z = true;
            } else {
                strOptString = jSONObject.optString("url");
                if (TextUtils.isEmpty(strOptString)) {
                    AppBrandLogger.e("ModalWebViewControl", "openModalWebView TextUtils.isEmpty(loadUrl) params:", str);
                    ((C0J4D) c0j4e).LIZ(false, 1003, C0JON.LIZ("url"), -1);
                    return;
                }
                z = false;
            }
            if (jSONObject.optInt("hide") == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!TextUtils.isEmpty(strOptString) && strOptString.contains(canonicalPath)) {
                String strSubstring = strOptString.substring(strOptString.indexOf(canonicalPath) + canonicalPath.length());
                if (strSubstring.length() > 0 && strSubstring.indexOf(File.separator) == 0) {
                    strSubstring = strSubstring.substring(1);
                }
                final String str2 = strOptString;
                OfflineZipManager.INSTANCE.loadOfflineResource(currentActivity.getBaseContext(), strSubstring.split(File.separator)[0], "micro_game", new OnOfflineResourceCheckAvailableListener() { // from class: X.0J7p
                    @Override // com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener
                    public final void onComplete(boolean z3) {
                        this.LJII.loadWebView(currentActivity, c0j4e, z, canonicalPath, str2, c491110J7q, z2);
                    }
                });
                return;
            }
            loadWebView(currentActivity, c0j4e, z, canonicalPath, strOptString, c491110J7q, z2);
        } catch (Exception e2) {
            e = e2;
        }
    }

    public void operateModalWebViewShowState(int i, final boolean z, final InterfaceC491170J7w interfaceC491170J7w) {
        final C489960J3f c489960J3fLIZIZ = LIZIZ(i, false);
        if (c489960J3fLIZIZ != null) {
            C0J9U.LIZLLL(new Runnable() { // from class: X.0J7k
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    WebView webView = c489960J3fLIZIZ.getWebView();
                    int i2 = 0;
                    if (webView != null) {
                        if (!z) {
                            i2 = 8;
                        }
                        webView.setVisibility(i2);
                        ((C491060J7l) interfaceC491170J7w).LIZ(true);
                        return;
                    }
                    ((C491060J7l) interfaceC491170J7w).LIZ(false);
                }
            }, true);
        } else {
            ((C491060J7l) interfaceC491170J7w).LIZ(false);
        }
    }

    public void loadWebView(Activity activity, C0J4E c0j4e, boolean z, String str, String str2, C491110J7q c491110J7q, boolean z2) {
        C0J9U.LIZLLL(new RunnableC491020J7h(this, activity, Uri.parse(str2), c0j4e, z, str, str2, c491110J7q, z2), true);
    }
}
