package com.tencent.open;

import X.C0IFT;
import X.C823080WAl;
import X.C824390WFm;
import android.net.Uri;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes14.dex */
public class b {
    public final HashMap<String, C0414b> LIZ = new HashMap<>();

    public static class a {
        public final WeakReference<WebView> LIZ;
        public final long LIZIZ;

        public void LIZ() {
            WebView webView = this.LIZ.get();
            if (webView == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("javascript:window.JsBridge&&JsBridge.callback(");
            sb.append(this.LIZIZ);
            sb.append(",{'r':0,'result':");
            sb.append("'undefined'");
            sb.append("});");
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, StringBuilderCache.release(sb));
        }

        public void LIZJ() {
            WebView webView = this.LIZ.get();
            if (webView == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("javascript:window.JsBridge&&JsBridge.callback(");
            sb.append(this.LIZIZ);
            sb.append(",{'r':1,'result':'no such method'})");
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, StringBuilderCache.release(sb));
        }

        public void LIZIZ(String str) {
            WebView webView = this.LIZ.get();
            if (webView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("javascript:");
                sb.append(str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, StringBuilderCache.release(sb));
            }
        }

        public a(long j, C823080WAl c823080WAl) {
            this.LIZ = new WeakReference<>(c823080WAl);
            this.LIZIZ = j;
        }
    }

    public boolean LIZIZ(C823080WAl c823080WAl, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-->canHandleUrl---url = ");
        sb.append(str);
        C0IFT.LJII("openSDK_LOG.JsBridge", StringBuilderCache.release(sb));
        if (str == null || !Uri.parse(str).getScheme().equals("jsbridge")) {
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("/#");
        ArrayList arrayList = new ArrayList(Arrays.asList(StringBuilderCache.release(sb2).split("/")));
        if (arrayList.size() < 6) {
            return false;
        }
        LIZ((String) arrayList.get(2), (String) arrayList.get(3), arrayList.subList(4, arrayList.size() - 1), new a(4L, c823080WAl));
        return true;
    }

    /* renamed from: com.tencent.open.b$b, reason: collision with other inner class name */
    public static class C0414b {
        public final void LIZ(String str, List<String> list, a aVar) throws SecurityException {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            Method[] declaredMethods = getClass().getDeclaredMethods();
            int length = declaredMethods.length;
            int i = 0;
            while (true) {
                String string = null;
                if (i < length) {
                    Method method = declaredMethods[i];
                    if (!method.getName().equals(str) || method.getParameterTypes().length != list.size()) {
                        i++;
                    } else {
                        try {
                            int size = list.size();
                            if (size != 0) {
                                if (size != 1) {
                                    if (size != 2) {
                                        if (size != 3) {
                                            if (size != 4) {
                                                if (size == 5) {
                                                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[]{list.get(0), list.get(1), list.get(2), list.get(3), list.get(4)});
                                                } else {
                                                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[]{list.get(0), list.get(1), list.get(2), list.get(3), list.get(4), list.get(5)});
                                                }
                                            } else {
                                                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[]{list.get(0), list.get(1), list.get(2), list.get(3)});
                                            }
                                        } else {
                                            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[]{list.get(0), list.get(1), list.get(2)});
                                        }
                                    } else {
                                        objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[]{list.get(0), list.get(1)});
                                    }
                                } else {
                                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[]{list.get(0)});
                                }
                            } else {
                                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[0]);
                            }
                            Class<?> returnType = method.getReturnType();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("-->call, result: ");
                            sb.append(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                            sb.append(" | ReturnType: ");
                            sb.append(returnType.getName());
                            C0IFT.LIZIZ("openSDK_LOG.JsBridge", StringBuilderCache.release(sb));
                            if (!"void".equals(returnType.getName()) && returnType != Void.class) {
                                if (this instanceof C824390WFm) {
                                    if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                                        string = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.toString();
                                    }
                                    aVar.LIZIZ(string);
                                    return;
                                }
                                return;
                            }
                            aVar.LIZ();
                            return;
                        } catch (Exception e) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("-->handler call mehtod ex. targetMethod: ");
                            sb2.append(method);
                            C0IFT.LIZLLL("openSDK_LOG.JsBridge", StringBuilderCache.release(sb2), e);
                            aVar.LIZJ();
                            return;
                        }
                    }
                } else {
                    aVar.LIZJ();
                    return;
                }
            }
        }
    }

    public void LIZ(String str, String str2, List<String> list, a aVar) throws SecurityException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getResult---objName = ");
        sb.append(str);
        sb.append(" methodName = ");
        sb.append(str2);
        C0IFT.LJII("openSDK_LOG.JsBridge", StringBuilderCache.release(sb));
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                list.set(i, URLDecoder.decode(list.get(i), "UTF-8"));
            } catch (UnsupportedEncodingException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        C0414b c0414b = this.LIZ.get(str);
        if (c0414b != null) {
            C0IFT.LIZIZ("openSDK_LOG.JsBridge", "call----");
            c0414b.LIZ(str2, list, aVar);
        } else {
            C0IFT.LIZIZ("openSDK_LOG.JsBridge", "not call----objName NOT FIND");
            aVar.LIZJ();
        }
    }
}
