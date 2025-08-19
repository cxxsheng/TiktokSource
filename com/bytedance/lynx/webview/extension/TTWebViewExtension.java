package com.bytedance.lynx.webview.extension;

import X.AbstractC21696819ox;
import X.C1653410t1E;
import X.C19829212bP;
import X.C19838712cw;
import X.C21698719pG;
import X.C21704119q8;
import X.C21710919rE;
import X.C21711019rF;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebMessagePort;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.glue.ITTWebPluginManager;
import com.bytedance.lynx.webview.glue.IWebViewExtension;
import com.bytedance.lynx.webview.glue.TTRenderProcessGoneDetail;
import com.bytedance.lynx.webview.glue.TTWebViewSettings;
import com.bytedance.lynx.webview.glue.TextSelectedEventListener;
import com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.lynx.webview.internal.WebViewClientWrapper;
import com.bytedance.lynx.webview.proxy.WebViewProviderProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class TTWebViewExtension implements IWebViewExtension {
    public static final String TAG = "TTWebViewExtension";
    public static Map<String, Method> mNameToMethod = AbstractC21696819ox.LIZ(IWebViewExtension.class, "com.bytedance.webview.chromium.glue.IWebViewExtension");
    public Object mImpl;
    public IWebViewExtension.PerformanceTimingListener mPerformanceTimingListener;
    public Field mProviderLocalField;
    public WeakReference<WebView> mWebview;

    public interface BlankDetectAsyncCallback {

        public static class BlankDetectResult {
            public int advice_color_diff_esp = -1;
            public String color_counts;
            public boolean is_blank;
            public boolean is_pure_color;
            public boolean is_success;
            public int pure_color_argb;
        }

        void onResult(BlankDetectResult blankDetectResult);
    }

    public boolean isTTWebView() {
        if (this.mImpl != null) {
            return true;
        }
        return false;
    }

    public static void refreshNameToMethod() {
        mNameToMethod = AbstractC21696819ox.LIZ(IWebViewExtension.class, "com.bytedance.webview.chromium.glue.IWebViewExtension");
    }

    @Override // com.bytedance.lynx.webview.glue.IWebViewExtension
    public void displaySafeBrowsingWarningAgain() {
        try {
            Method method = mNameToMethod.get("displaySafeBrowsingWarningAgain");
            Object obj = this.mImpl;
            if (obj != null && method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "displaySafeBrowsingWarningAgain", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public ITTWebPluginManager getTTWebPluginManager() {
        Method method = mNameToMethod.get("getTTWebPluginManager");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                final Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                    return new ITTWebPluginManager(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke) { // from class: X.19r7
                        public static final Map<String, Method> LIZIZ = AbstractC21696819ox.LIZ(C21710219r7.class, "com.bytedance.webview.chromium.plugin.TTWebPluginManager");
                        public final Object LIZ;

                        @Override // com.bytedance.lynx.webview.glue.sdk113.ITTWebPluginManagersdk113
                        public final int getMaxAllowPreCreate() {
                            Method method2 = (Method) ((HashMap) LIZIZ).get("getMaxAllowPreCreate");
                            Object obj2 = this.LIZ;
                            if (obj2 != null && method2 != null) {
                                try {
                                    return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj2, new Object[0])).intValue();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebPluginManagerWrapper", "getMaxAllowPreCreate", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            return 0;
                        }

                        @Override // com.bytedance.lynx.webview.glue.ITTWebPluginManager
                        public final void registerListener(ITTWebPluginManager.Listener listener) {
                            registerListener((Object) listener);
                        }

                        @Override // com.bytedance.lynx.webview.glue.ITTWebPluginManager
                        public final void unregisterListener(ITTWebPluginManager.Listener listener) {
                            unregisterListener((Object) listener);
                        }

                        {
                            this.LIZ = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        }

                        @Override // com.bytedance.lynx.webview.glue.sdk113.ITTWebPluginManagersdk113
                        public final void destroyPreCreatePlugin(int i) {
                            Method method2 = (Method) ((HashMap) LIZIZ).get("destroyPreCreatePlugin");
                            Object obj2 = this.LIZ;
                            if (obj2 != null && method2 != null) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj2, new Object[]{Integer.valueOf(i)});
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebPluginManagerWrapper", "destroyPreCreatePlugin", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }

                        @Override // com.bytedance.lynx.webview.glue.sdk113.ITTWebPluginManagersdk113
                        public final void registerListener(Object obj2) {
                            Method method2 = (Method) ((HashMap) LIZIZ).get("registerListener");
                            Object obj3 = this.LIZ;
                            if (obj3 != null && method2 != null) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj3, new Object[]{obj2});
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebPluginManagerWrapper", "reglis", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }

                        @Override // com.bytedance.lynx.webview.glue.sdk113.ITTWebPluginManagersdk113
                        public final void setMaxAllowPreCreate(int i) {
                            Method method2 = (Method) ((HashMap) LIZIZ).get("setMaxAllowPreCreate");
                            Object obj2 = this.LIZ;
                            if (obj2 != null && method2 != null) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj2, new Object[]{Integer.valueOf(i)});
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebPluginManagerWrapper", "setMaxAllowPreCreate", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }

                        @Override // com.bytedance.lynx.webview.glue.sdk113.ITTWebPluginManagersdk113
                        public final void unregisterListener(Object obj2) {
                            Method method2 = (Method) ((HashMap) LIZIZ).get("unregisterListener");
                            Object obj3 = this.LIZ;
                            if (obj3 != null && method2 != null) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj3, new Object[]{obj2});
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebPluginManagerWrapper", "unr1lis", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }

                        @Override // com.bytedance.lynx.webview.glue.sdk113.ITTWebPluginManagersdk113
                        public final boolean execute(String str, Bundle bundle) {
                            Method method2 = (Method) ((HashMap) LIZIZ).get("execute");
                            Object obj2 = this.LIZ;
                            if (obj2 != null && method2 != null) {
                                try {
                                    return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj2, new Object[]{str, bundle})).booleanValue();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebPluginManagerWrapper", "exe", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            return false;
                        }

                        @Override // com.bytedance.lynx.webview.glue.sdk113.ITTWebPluginManagersdk113
                        public final int preCreatePlugin(String str, String str2) {
                            if (str != null && !str.isEmpty()) {
                                Method method2 = (Method) ((HashMap) LIZIZ).get("preCreatePlugin");
                                Object obj2 = this.LIZ;
                                if (obj2 != null && method2 != null) {
                                    try {
                                        return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj2, new Object[]{str, str2})).intValue();
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebPluginManagerWrapper", "preCreatePlugin", "java/lang/Exception", ProfileManager.VERSION);
                                        return -2;
                                    }
                                }
                                return -2;
                            }
                            return -1;
                        }
                    };
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "getTTWebPluginManager", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionNetsdk111
    public Map<String, Object> getTTWebViewProxyMap() {
        Method method = mNameToMethod.get("getTTWebViewProxyMap");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "getTTWebViewProxyMap", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionsdk111
    public TTWebViewSettings getTTWebViewSettings() {
        Method method = mNameToMethod.get("getTTWebViewSettings");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                final Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                    return new TTWebViewSettings(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke) { // from class: X.19oy
                        public static final Map<String, Method> LIZIZ = AbstractC21696819ox.LIZ(TTWebViewSettings.class, "com.bytedance.webview.chromium.glue.TTWebViewSettings");
                        public final Object LIZ;

                        @Override // com.bytedance.lynx.webview.glue.sdk112.ITTWebViewSettingssdk112
                        public final void clearAllActionModeMenuItems() {
                            Method method2 = (Method) ((HashMap) LIZIZ).get("clearAllActionModeMenuItems");
                            Object obj2 = this.LIZ;
                            if (obj2 != null && method2 != null) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj2, new Object[0]);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebViewSettingsWrapper", "clearAllActionModeMenuItems", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }

                        {
                            this.LIZ = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        }

                        @Override // com.bytedance.lynx.webview.glue.sdk113.ITTWebViewSettingssdk113
                        public final void setAcceptCookie(boolean z) {
                            Method method2 = (Method) ((HashMap) LIZIZ).get("setAcceptCookie");
                            Object obj2 = this.LIZ;
                            if (obj2 != null && method2 != null) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj2, new Object[]{Boolean.valueOf(z)});
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebViewSettingsWrapper", "setAcceptCookie", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }

                        @Override // com.bytedance.lynx.webview.glue.sdk111.ITTWebViewSettingssdk111
                        public final void setDisabledActionModeMenuItems(int i) {
                            Method method2 = (Method) ((HashMap) LIZIZ).get("setDisabledActionModeMenuItems");
                            Object obj2 = this.LIZ;
                            if (obj2 != null && method2 != null) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj2, new Object[]{Integer.valueOf(i)});
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebViewSettingsWrapper", "setDisabledActionModeMenuItems", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }

                        @Override // com.bytedance.lynx.webview.glue.sdk112.ITTWebViewSettingssdk112
                        public final void setIsNeedShowActionMode(boolean z) {
                            Method method2 = (Method) ((HashMap) LIZIZ).get("setIsNeedShowActionMode");
                            Object obj2 = this.LIZ;
                            if (obj2 != null && method2 != null) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj2, new Object[]{Boolean.valueOf(z)});
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebViewSettingsWrapper", "setIsNeedShowActionMode", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }

                        @Override // com.bytedance.lynx.webview.glue.sdk111.ITTWebViewSettingssdk111
                        public final void addActionModeMenuItem(String str, TextSelectedEventListener textSelectedEventListener) {
                            addActionModeMenuItem(str, (Object) textSelectedEventListener, -1);
                        }

                        @Override // com.bytedance.lynx.webview.glue.sdk111.ITTWebViewSettingssdk111
                        public final void addActionModeMenuItem(String str, TextSelectedEventListener textSelectedEventListener, int i) {
                            addActionModeMenuItem(str, (Object) textSelectedEventListener, i);
                        }

                        @Override // com.bytedance.lynx.webview.glue.sdk111.ITTWebViewSettingssdk111
                        public final void addActionModeMenuItem(String str, Object obj2, int i) {
                            Method method2 = (Method) ((HashMap) LIZIZ).get("addActionModeMenuItem");
                            Object obj3 = this.LIZ;
                            if (obj3 != null && method2 != null) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj3, new Object[]{str, obj2, Integer.valueOf(i)});
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebViewSettingsWrapper", "addActionModeMenuItem", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    };
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "getTTWebViewSettings", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void notificationV8ToGC() {
        Method method = mNameToMethod.get("notificationV8ToGC");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "notificationV8ToGC", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void notifyV8ToGC() {
        Method method = mNameToMethod.get("notifyV8ToGC");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "notifyV8ToGC", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void resetWebView() {
        try {
            Method method = mNameToMethod.get("resetWebView");
            Object obj = this.mImpl;
            if (obj != null && method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "resetWebView", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public WebMessagePort[] createWebMessageChannel() {
        Method method;
        try {
            if (this.mImpl == null || (method = mNameToMethod.get("createWebMessageChannel")) == null) {
                return null;
            }
            return (WebMessagePort[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mImpl, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "createWebMessageChannel", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th);
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            return null;
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionNetsdk113
    public int getAllRequestCount() {
        Method method = mNameToMethod.get("getAllRequestCount");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).intValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "getAllRequestCount", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        return 0;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionNetsdk113
    public int getCacheHitRequestCount() {
        Method method = mNameToMethod.get("getCacheHitRequestCount");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).intValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "getCacheHitRequestCount", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        return 0;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionPerfermancesdk111
    public long getLoadingStatusCode() {
        Method method = mNameToMethod.get("getLoadingStatusCode");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                return ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).longValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "getLoadingStatusCode", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
                return -1L;
            }
        }
        return -1L;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionPerfermancesdk111
    public String getPerformanceTiming() {
        Method method = mNameToMethod.get("getPerformanceTiming");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "getPerformanceTiming", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
                return "{}";
            }
        }
        return "{}";
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.IWebViewExtensionPerfermancesdk112
    public String getRenderProfile() {
        Method method = mNameToMethod.get("getRenderProfile");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "getRenderProfile", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
                return "[]";
            }
        }
        return "[]";
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionPredictorsdk113
    public boolean hitPrerender() {
        Method method = mNameToMethod.get("hitPrerender");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "hitPrerender", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionTTRendersdk111
    public boolean isTTRenderInBrowserEnabled() {
        Method method = mNameToMethod.get("isTTRenderInBrowserEnabled");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0])).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "isTTRenderInBrowserEnabled", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.IWebViewExtension
    public void addResourceEventListener(IWebViewExtension.ResourceEventListener resourceEventListener) {
        addResourceEventListener((Object) resourceEventListener);
    }

    @Override // com.bytedance.lynx.webview.glue.IWebViewExtension
    public void removeResourceEventListener(IWebViewExtension.ResourceEventListener resourceEventListener) {
        removeResourceEventListener((Object) resourceEventListener);
    }

    @Override // com.bytedance.lynx.webview.glue.IWebViewExtension
    public void setMemoryEventListener(IWebViewExtension.MemoryEventListener memoryEventListener) {
        setMemoryEventListener((Object) memoryEventListener);
    }

    @Override // com.bytedance.lynx.webview.glue.IWebViewExtension
    public void setPerformanceTimingListener(IWebViewExtension.PerformanceTimingListener performanceTimingListener) {
        setPerformanceTimingListener((Object) performanceTimingListener);
    }

    @Override // com.bytedance.lynx.webview.glue.IWebViewExtension
    public void setPlatformViewLayersScrollListener(IWebViewExtension.PlatformViewLayersScrollListener platformViewLayersScrollListener) {
        setPlatformViewLayersScrollListener((Object) platformViewLayersScrollListener);
    }

    @Override // com.bytedance.lynx.webview.glue.IWebViewExtension
    public void setPredictorEventListener(IWebViewExtension.PredictorEventListener predictorEventListener) {
        setPredictorEventListener((Object) predictorEventListener);
    }

    @Override // com.bytedance.lynx.webview.glue.IWebViewExtension
    public void setResourceLoadListener(IWebViewExtension.ResourceLoadListener resourceLoadListener) {
        setResourceLoadListener((Object) resourceLoadListener);
    }

    @Override // com.bytedance.lynx.webview.glue.IWebViewExtension
    public void setTTAdblockEventListener(IWebViewExtension.TTAdblockEventListener tTAdblockEventListener) {
        setTTAdblockEventListener((Object) tTAdblockEventListener);
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionsdk111
    public void setTextSelectedEventListener(TextSelectedEventListener textSelectedEventListener) {
        setTextSelectedEventListener((Object) textSelectedEventListener);
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public boolean isFeatureSupport(String str) {
        return isFeatureSupport(str, 1);
    }

    public TTWebViewExtension(WebView webView) {
        this.mImpl = getWebviewExtensionImpl(webView);
        this.mWebview = new WeakReference<>(webView);
    }

    @Override // com.bytedance.lynx.webview.glue.IWebViewExtension
    public void setTTUserResponseListener(IWebViewExtension.TTUserResponseListener tTUserResponseListener) {
        if (this.mImpl != null) {
            setTTUserResponseListener((Object) tTUserResponseListener);
        } else {
            C21704119q8.LIZIZ("TTWebViewExtension", "setTTUserResponseListener failed, is not ttwebview?");
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.IWebViewExtensionsdk112
    public void addPluginFactory(Object obj) {
        Method method = mNameToMethod.get("addPluginFactory");
        Object obj2 = this.mImpl;
        if (obj2 != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "addPluginFactory", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void addResourceEventListener(Object obj) {
        try {
            Method method = mNameToMethod.get("addResourceEventListener");
            Object obj2 = this.mImpl;
            if (obj2 != null && method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "addResourceEventListener", "java/lang/Throwable", ProfileManager.VERSION);
            C21704119q8.LIZIZ(TAG, th.toString());
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionPredictorsdk113
    public boolean prerenderUrl(String str) {
        Method method = mNameToMethod.get("prerenderUrl");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str});
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "prerenderUrl", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionNetsdk113
    public void preresolveHosts(String[] strArr) {
        Method method = mNameToMethod.get("preresolveHosts");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{strArr});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "preresolveHosts", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.IWebViewExtensionsdk112
    public void removePluginFactory(String str) {
        Method method = mNameToMethod.get("removePluginFactory");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "removePluginFactory", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void removeResourceEventListener(Object obj) {
        try {
            Method method = mNameToMethod.get("removeResourceEventListener");
            Object obj2 = this.mImpl;
            if (obj2 != null && method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "removeResourceEventListener", "java/lang/Throwable", ProfileManager.VERSION);
            C21704119q8.LIZIZ(TAG, th.toString());
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void setMemoryEventListener(Object obj) {
        try {
            Method method = mNameToMethod.get("setMemoryEventListener");
            Object obj2 = this.mImpl;
            if (obj2 != null && method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "setMemoryEventListener", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionPerfermancesdk111
    public void setPerformanceTimingListener(Object obj) {
        Method method = mNameToMethod.get("setPerformanceTimingListener");
        Object obj2 = this.mImpl;
        if (obj2 != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "setPerformanceTimingListener", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionTTRendersdk111
    public void setPlatformViewLayersScrollListener(Object obj) {
        Method method = mNameToMethod.get("setPlatformViewLayersScrollListener");
        Object obj2 = this.mImpl;
        if (obj2 != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "setPlatformViewLayersScrollListener", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append("IWebViewExtension is null");
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void setPredictorEventListener(Object obj) {
        try {
            Method method = mNameToMethod.get("setPredictorEventListener");
            Object obj2 = this.mImpl;
            if (obj2 != null && method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "setPredictorEventListener", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.IWebViewExtensionsdk112
    public void setRenderProcessGoneListener(Object obj) {
        try {
            Method method = mNameToMethod.get("setRenderProcessGoneListener");
            Object obj2 = this.mImpl;
            if (obj2 != null && method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "setRenderProcessGoneListener", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void setResourceLoadListener(Object obj) {
        try {
            Method method = mNameToMethod.get("setResourceLoadListener");
            Object obj2 = this.mImpl;
            if (obj2 != null && method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "setResourceLoadListener", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void setSccExtraInfo(JSONObject jSONObject) {
        Method method;
        try {
            if (this.mImpl == null || (method = mNameToMethod.get("setSccExtraInfo")) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mImpl, new Object[]{jSONObject});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "setSccExtraInfo", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th);
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void setSccExtraScene(String str) {
        Method method;
        try {
            if (this.mImpl == null || (method = mNameToMethod.get("setSccExtraScene")) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mImpl, new Object[]{str});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "setSccExtraScene", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th);
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void setTTAdblockEventListener(Object obj) {
        Method method;
        try {
            if (this.mImpl != null && (method = mNameToMethod.get("setTTAdblockEventListener")) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mImpl, new Object[]{obj});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "setTTAdblockEventListener", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th);
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void setTTSafeBrowsingListener(Object obj) {
        try {
            Method method = mNameToMethod.get("setTTSafeBrowsingListener");
            Object obj2 = this.mImpl;
            if (obj2 != null && method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "setTTSafeBrowsingListener", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th);
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void setTTUserResponseListener(Object obj) {
        try {
            Method method = mNameToMethod.get("setTTUserResponseListener");
            Object obj2 = this.mImpl;
            if (obj2 != null && method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "setTTUserResponseListener", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th);
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionNetsdk111
    public void setTTWebViewProxyMap(Map<String, Object> map) {
        Method method = mNameToMethod.get("setTTWebViewProxyMap");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{map});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "setTTWebViewProxyMap", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionNetsdk111
    public void setTag(String str) {
        Method method = mNameToMethod.get("setTag");
        if (this.mImpl != null && method != null) {
            WeakReference<WebView> weakReference = this.mWebview;
            if (weakReference != null) {
                synchronized (C1653410t1E.class) {
                    C1653410t1E.LIZ.put(weakReference, str);
                }
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mImpl, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "setag", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionsdk111
    public void setTextSelectedEventListener(Object obj) {
        Method method = mNameToMethod.get("setTextSelectedEventListener");
        Object obj2 = this.mImpl;
        if (obj2 != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{obj});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "setTextSelectedEventListener", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public long GetNativeMessagePort(WebMessagePort webMessagePort) {
        Method method;
        try {
            if (this.mImpl == null || (method = mNameToMethod.get("GetNativeMessagePort")) == null) {
                return 0L;
            }
            return ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mImpl, new Object[]{webMessagePort})).longValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "GetNativeMessagePort", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th);
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            return 0L;
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionPerfermancesdk111
    public String getPerformanceMetrics(String str) {
        Method method = mNameToMethod.get("getPerformanceMetrics");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "getPerformanceMetrics", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
                return "{}";
            }
        }
        return "{}";
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.IWebViewExtensionTTRendersdk112
    public boolean isTTRenderEnabled(String str) {
        Method method = mNameToMethod.get("isTTRenderEnabled");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "isTTRenderEnabled", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionTTRendersdk111
    public void platformViewParpareDraw(int i) {
        Method method = mNameToMethod.get("platformViewParpareDraw");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Integer.valueOf(i)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "platformViewParpareDraw", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void setCSPEnableFromClient(boolean z) {
        Method method;
        try {
            if (this.mImpl != null && (method = mNameToMethod.get("setCSPEnableFromClient")) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mImpl, new Object[]{Boolean.valueOf(z)});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "setCSPEnableFromClient", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th);
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void setImageLazyLoadEnabled(boolean z) {
        Method method = mNameToMethod.get("setImageLazyLoadEnabled");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Boolean.valueOf(z)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "setImageLazyLoadEnabled", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionsdk111
    public void setIsNeedTTwebviewUserAgent(boolean z) {
        Method method = mNameToMethod.get("setIsNeedTTwebviewUserAgent");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Boolean.valueOf(z)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "setIsNeedTTwebviewUserAgent", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void setQuickResponseEnabled(boolean z) {
        Method method = mNameToMethod.get("setQuickResponseEnabled");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Boolean.valueOf(z)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "setQuickResponseEnabled", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.IWebViewExtension
    public void setRenderProcessGoneListener(final IWebViewExtension.RenderProcessGoneListener renderProcessGoneListener) throws JSONException {
        WebView webView;
        if (this.mImpl != null) {
            setRenderProcessGoneListener(new IWebViewExtension.RenderProcessGoneListenerWrapper() { // from class: X.19rB
                @Override // com.bytedance.lynx.webview.glue.sdk112.IRenderProcessGoneListenerWrappersdk112
                public final boolean onRenderProcessGone(WebView webView2, boolean z, int i) {
                    renderProcessGoneListener.onRenderProcessGone(webView2, new TTRenderProcessGoneDetail(z, i));
                    return true;
                }
            });
            return;
        }
        if (Build.VERSION.SDK_INT < 26 || (webView = this.mWebview.get()) == null || webView.getWebViewClient() == null) {
            return;
        }
        if (TTWebSdk.isWebSdkInit() && Setting.LIZLLL().LJIIJJI() && (webView.getWebViewClient() instanceof WebViewClientWrapper)) {
            ((WebViewClientWrapper) webView.getWebViewClient()).setListener(renderProcessGoneListener);
            return;
        }
        WebViewClientWrapper webViewClientWrapper = new WebViewClientWrapper(webView.getWebViewClient());
        webViewClientWrapper.setListener(renderProcessGoneListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, webViewClientWrapper);
    }

    @Override // com.bytedance.lynx.webview.glue.IWebViewExtension
    public void setTTSafeBrowsingListener(IWebViewExtension.TTSafeBrowsingListener tTSafeBrowsingListener) {
        if (this.mImpl != null) {
            setTTSafeBrowsingListener((Object) tTSafeBrowsingListener);
            return;
        }
        WebView webView = this.mWebview.get();
        if (webView == null) {
            return;
        }
        if (C21711019rF.LIZ == null) {
            synchronized (C21711019rF.class) {
                if (C21711019rF.LIZ == null) {
                    C21711019rF.LIZ = new WeakHashMap<>();
                }
            }
        }
        C19838712cw.LIZJ();
        C21711019rF.LIZ.put(webView, tTSafeBrowsingListener);
        if (C21711019rF.LIZIZ != null) {
            return;
        }
        C21710919rE c21710919rE = new C21710919rE(new C19829212bP(new C21698719pG()));
        C21711019rF.LIZIZ = c21710919rE;
        TTWebSdk.registerGlobalWebViewHandler(c21710919rE);
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void setWebContentsDebuggingEnabled(boolean z) {
        Method method = mNameToMethod.get("setWebContentsDebuggingEnabled");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Boolean.valueOf(z)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "setWebContentsDebuggingEnabled", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    private Object getWebviewExtensionImpl(WebView webView) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        if (webView != null && TTWebContext.LJIILL()) {
            try {
                if (this.mProviderLocalField == null) {
                    Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.webkit.WebView").getDeclaredField("mProvider");
                    this.mProviderLocalField = declaredField;
                    declaredField.setAccessible(true);
                }
                Object realWebViewProvider = this.mProviderLocalField.get(webView);
                if (TTWebSdk.isWebSdkInit() && Setting.LIZLLL().LJIIJJI() && (realWebViewProvider instanceof WebViewProviderProxy.RealGetter)) {
                    realWebViewProvider = ((WebViewProviderProxy.RealGetter) realWebViewProvider).getRealWebViewProvider();
                }
                Method method = TTWebContext.getInstance().LIZIZ.LIZJ("com.bytedance.webview.chromium.WebViewChromium", true).getMethod("getWebviewExtension", new Class[0]);
                if (realWebViewProvider != null && method != null) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, realWebViewProvider, new Object[0]);
                }
                C21704119q8.LIZIZ("TT_WEBVIEW", "getWebviewExtensionImpl error.");
                EventStatistics.LJ(EventType.EXTENSION_ERROR, null);
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "getWebviewExtensionImpl", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getWebviewExtension e:");
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public BlankDetectAsyncCallback.BlankDetectResult ParseBlankDetectResultJson(String str) {
        BlankDetectAsyncCallback.BlankDetectResult blankDetectResult = new BlankDetectAsyncCallback.BlankDetectResult();
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        boolean z = jSONObject.getBoolean("is_success");
                        blankDetectResult.is_success = z;
                        if (!z) {
                            return blankDetectResult;
                        }
                        blankDetectResult.is_blank = jSONObject.getBoolean("is_blank");
                        boolean z2 = jSONObject.getBoolean("is_pure_color");
                        blankDetectResult.is_pure_color = z2;
                        if (z2) {
                            blankDetectResult.pure_color_argb = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(jSONObject.getString("pure_color_argb"));
                            blankDetectResult.advice_color_diff_esp = jSONObject.getInt("advice_color_diff_esp");
                        }
                        blankDetectResult.color_counts = jSONObject.getString("color_counts");
                        return blankDetectResult;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "ParseBlankDetectResultJson", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(TAG);
                        sb.append("  blankDetectAsync parse result [");
                        sb.append(str);
                        sb.append("] failed. ");
                        sb.append(e);
                        C21704119q8.LIZIZ(StringBuilderCache.release(sb));
                        blankDetectResult.is_success = false;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return blankDetectResult;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public boolean blankDetectAsyncImpl(Object obj, int i) throws Exception {
        throw new Exception("use blankDetectAsync");
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void downloadFileImpl(String str, Object obj) throws Exception {
        throw new Exception("use downloadFile");
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public boolean grabSnapshotAsyncImpl(Canvas canvas, Object obj) throws Exception {
        throw new Exception("use grabSnapshotAsync");
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionPerfermancesdk113
    public void setPerformanceTimingFeatureEnable(String str, JSONObject jSONObject) {
        try {
            Method method = mNameToMethod.get("setPerformanceTimingFeatureEnable");
            Object obj = this.mImpl;
            if (obj != null && method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, jSONObject});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "setPerformanceTimingFeatureEnable", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th);
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    public void downloadFile(String str, IWebViewExtensionsdk113.DownloadFileCallback downloadFileCallback) {
        try {
            Method method = mNameToMethod.get("downloadFileImpl");
            Object obj = this.mImpl;
            if (obj != null && method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, downloadFileCallback});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "dowfi", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.IWebViewExtensionsdk112
    public boolean enableFeature(String str, boolean z) {
        Method method = mNameToMethod.get("enableFeature");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, Boolean.valueOf(z)})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "enableFeature", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public boolean execute(String str, Bundle bundle) {
        try {
            Method method = mNameToMethod.get("execute");
            Object obj = this.mImpl;
            if (obj != null && method != null) {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, bundle})).booleanValue();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "exe", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
        return false;
    }

    public void grabSnapshotAsync(Canvas canvas, IWebViewExtensionsdk113.GrabSnapshotAsyncCallback grabSnapshotAsyncCallback) {
        Object obj;
        Method method = mNameToMethod.get("grabSnapshotAsyncImpl");
        if (method != null && (obj = this.mImpl) != null) {
            try {
                if (!((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{canvas, grabSnapshotAsyncCallback})).booleanValue()) {
                    grabSnapshotAsyncCallback.onResult(canvas, false);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "grabSnapshotAsync", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(" ");
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
                grabSnapshotAsyncCallback.onResult(canvas, false);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(TAG);
        sb2.append(" not found grabSnapshotAsyncImpl");
        C21704119q8.LIZIZ(StringBuilderCache.release(sb2));
        grabSnapshotAsyncCallback.onResult(canvas, false);
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public boolean isFeatureSupport(String str, int i) {
        Method method = mNameToMethod.get("isFeatureSupport");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, Integer.valueOf(i)})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "isFeatureSupport", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.IWebViewExtensionNetsdk112
    public void preconnectUrl(String str, int i) {
        Method method = mNameToMethod.get("preconnectUrl");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, Integer.valueOf(i)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "pre17ur", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionTTRendersdk111
    public void registerPlatformView(View view, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTWebViewExtension::registerPlatformView viewID: ");
        sb.append(i);
        C21704119q8.LIZLLL("TT_WEBVIEW", StringBuilderCache.release(sb));
        Method method = mNameToMethod.get("registerPlatformView");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{view, Integer.valueOf(i)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "registerPlatformView", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(TAG);
                sb2.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.IWebViewExtensionTTRendersdk112
    public boolean renderEvaluateJavaScript(String str, ValueCallback<String> valueCallback) {
        Method method = mNameToMethod.get("renderEvaluateJavaScript");
        if (method == null) {
            return false;
        }
        Object obj = this.mImpl;
        if (obj == null) {
            return true;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, valueCallback});
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "renderEvaluateJavaScript", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(e.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            return false;
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionsdk111
    public void setHeadXRequestWith(boolean z, String str) {
        Method method = mNameToMethod.get("setHeadXRequestWith");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Boolean.valueOf(z), str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "setHeadXRequestWith", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113
    public void setTouchHitTestListener(String[] strArr, ValueCallback<JSONObject> valueCallback) {
        try {
            Method method = mNameToMethod.get("setTouchHitTestListener");
            Object obj = this.mImpl;
            if (obj != null && method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{strArr, valueCallback});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.ext1.TTWebViewExtension", "setTouchHitTestListener", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TAG);
            sb.append(th.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionNetsdk111
    public void setUrlPreconnect(String str, int i) {
        Method method = mNameToMethod.get("setUrlPreconnect");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str, Integer.valueOf(i)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "setUrlPreconnect", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionTTRendersdk111
    public void unregisterPlatformView(View view, int i) {
        Method method = mNameToMethod.get("unregisterPlatformView");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{view, Integer.valueOf(i)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "unregisterPlatformView", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    public void blankDetectAsync(final BlankDetectAsyncCallback blankDetectAsyncCallback, Integer num) {
        Method method = mNameToMethod.get("blankDetectAsyncImpl");
        if (method != null && this.mImpl != null) {
            if (num == null) {
                num = -1;
            }
            try {
                if (!((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mImpl, new Object[]{new IWebViewExtensionsdk113.BlankDetectAsyncCallbackImpl() { // from class: X.19r9
                    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.BlankDetectAsyncCallbackImpl
                    public final void onResult(String str) {
                        blankDetectAsyncCallback.onResult(this.LIZIZ.ParseBlankDetectResultJson(str));
                    }
                }, num})).booleanValue()) {
                    blankDetectAsyncCallback.onResult(null);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "blankDetectAsync", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(" ");
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
                blankDetectAsyncCallback.onResult(null);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(TAG);
        sb2.append(" not found blankDetectAsyncImpl");
        C21704119q8.LIZIZ(StringBuilderCache.release(sb2));
        blankDetectAsyncCallback.onResult(null);
    }

    @Override // com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionTTRendersdk111
    public void platformViewOnComputeScroll(int i, int i2, int i3) {
        Method method = mNameToMethod.get("platformViewOnComputeScroll");
        Object obj = this.mImpl;
        if (obj != null && method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.TTWebViewExtension", "platformViewOnComputeScroll", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TAG);
                sb.append(e.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }
}
