package com.bytedance.ies.seclink.impl;

import X.AnonymousClass0158;
import X.C01I6;
import X.C02B4;
import X.C02B5;
import X.C0WN4;
import X.C1525300pgb;
import X.C1557170qW0;
import X.C1557260qW9;
import X.C1571470qt4;
import X.C2009407nF;
import X.C2009507nG;
import X.C5767026o;
import X.C900003Wx;
import X.ViewOnAttachStateChangeListenerC919903bu;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.seclink.ISecLinkService;
import com.bytedance.ies.security.web.safe.FlexibleSecStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.bytedance.webx.seclink.base.ISecLinkStrategy;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SecLinkServiceImpl implements ISecLinkService {
    public static volatile SecLinkServiceImpl LIZ;

    public static SecLinkServiceImpl LJIIL() {
        if (LIZ == null) {
            synchronized (SecLinkServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SecLinkServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final void LIZLLL() {
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final void prepare() {
        Map<View, ISecLinkStrategy> map = SecLinkManager.LIZ;
    }

    public static ISecLinkService LJIIJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISecLinkService.class, false);
        if (serviceFromMap != null) {
            return (ISecLinkService) serviceFromMap;
        }
        return LJIIL();
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final boolean LIZ(String str) {
        Map<View, ISecLinkStrategy> map = SecLinkManager.LIZ;
        boolean zLJI = false;
        if (!TextUtils.isEmpty(str)) {
            try {
                zLJI = C1571470qt4.LJI(str);
                return zLJI;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sec1.im.sec9", "stwsechossaf1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return zLJI;
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final ISecLinkStrategy LIZIZ(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Map<View, ISecLinkStrategy> map = SecLinkManager.LIZ;
        return (ISecLinkStrategy) ((ConcurrentHashMap) SecLinkManager.LIZ).get(webView);
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final boolean canGoBack(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Map<View, ISecLinkStrategy> map = SecLinkManager.LIZ;
        ISecLinkStrategy iSecLinkStrategy = (ISecLinkStrategy) ((ConcurrentHashMap) SecLinkManager.LIZ).get(webView);
        if (iSecLinkStrategy != null) {
            return iSecLinkStrategy.canGoBack();
        }
        return true;
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final boolean goBack(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Map<View, ISecLinkStrategy> map = SecLinkManager.LIZ;
        ISecLinkStrategy iSecLinkStrategy = (ISecLinkStrategy) ((ConcurrentHashMap) SecLinkManager.LIZ).get(webView);
        if (iSecLinkStrategy != null) {
            return iSecLinkStrategy.handleGoBack();
        }
        return false;
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final C1525300pgb LJIIIZ(WebView webView) {
        String str;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Map<View, ISecLinkStrategy> map = SecLinkManager.LIZ;
        Object tag = webView.getTag(R.id.yv5);
        if (!(tag instanceof String) || (str = (String) tag) == null) {
            return null;
        }
        return new C1525300pgb(str, new C1557260qW9());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v5, types: [kotlin.Pair] */
    @Override // com.bytedance.ies.seclink.ISecLinkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1557140qVx LJ(X.C1557150qVy r25) {
        /*
            Method dump skipped, instructions count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.seclink.impl.SecLinkServiceImpl.LJ(X.0qVy):X.0qVx");
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final String LJFF(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C1557170qW0.LIZ(context, str);
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final void LJII(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        SecLinkManager.LIZJ(webView, str);
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final String onLoadUrl(WebView webView, String str) {
        C02B4 c02b4;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Map<View, ISecLinkStrategy> map = SecLinkManager.LIZ;
        C02B4 c02b42 = C02B5.LIZ;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            c02b4 = C02B5.LIZ;
            C02B4 c02b43 = (C02B4) settingsManager.getValueSafely("seclink_token_config", C02B4.class, c02b4);
            if (c02b43 != null) {
                c02b4 = c02b43;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec1.im.set1.sec24", "g", "java/lang/Throwable", ProfileManager.VERSION);
            c02b4 = C02B5.LIZ;
        }
        if (c02b4.LIZ() && str != null && StringsKt__StringsJVMKt.startsWith(str, "http", true)) {
            boolean zLIZIZ = C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet);
            Map<View, ISecLinkStrategy> map2 = SecLinkManager.LIZ;
            if (zLIZIZ) {
                String strLIZIZ2 = SecLinkManager.LIZIZ(webView);
                if (strLIZIZ2 != null) {
                    webView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC919903bu(null));
                    webView.setTag(R.id.yv4, Boolean.TRUE);
                    webView.setTag(R.id.yv5, strLIZIZ2);
                }
                return SecLinkManager.LIZ(str);
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) SecLinkManager.LIZ;
            if (concurrentHashMap.get(webView) != null || (strLIZIZ = SecLinkManager.LIZIZ(webView)) == null) {
                return str;
            }
            SecLinkManager.LIZJ(webView, strLIZIZ);
            String strLIZ = SecLinkManager.LIZ(str);
            ISecLinkStrategy iSecLinkStrategy = (ISecLinkStrategy) concurrentHashMap.get(webView);
            if (iSecLinkStrategy == null) {
                return strLIZ;
            }
            return iSecLinkStrategy.handleLoadUrl(strLIZ);
        }
        return str;
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final boolean LJI(WebView webView, String str) throws JSONException {
        boolean z;
        C2009407nF c2009407nF;
        Boolean boolValueOf;
        boolean zStartsWith;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Map<View, ISecLinkStrategy> map = SecLinkManager.LIZ;
        boolean zLIZIZ = false;
        if (str != null && StringsKt__StringsJVMKt.startsWith(str, "http", true)) {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                try {
                    BizInfoManager.LIZIZ.put(str, Integer.valueOf(System.identityHashCode(webView)));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.sec1.im.biz6", "so", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                c2009407nF = C2009507nG.LIZ;
                C2009407nF c2009407nF2 = (C2009407nF) settingsManager.getValueSafely("seclink_config", C2009407nF.class, c2009407nF);
                if (c2009407nF2 != null) {
                    c2009407nF = c2009407nF2;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.sec1.set1.sec36", "g", "java/lang/Throwable", ProfileManager.VERSION);
                c2009407nF = C2009507nG.LIZ;
            }
            List<C01I6> listLIZ = c2009407nF.LIZ();
            if (listLIZ != null) {
                Iterator<T> it = listLIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    C01I6 c01i6 = (C01I6) next;
                    int iLIZJ = c01i6.LIZJ();
                    if (iLIZJ == TypeEnum.START_WITH.getType()) {
                        zStartsWith = StringsKt__StringsJVMKt.startsWith(str, c01i6.LIZIZ(), true);
                    } else if (iLIZJ == TypeEnum.CONTAINS.getType()) {
                        zStartsWith = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) c01i6.LIZIZ(), false, 2, (Object) null);
                    } else if (iLIZJ == TypeEnum.REGEX_MATCHES.getType()) {
                        zStartsWith = new Regex(c01i6.LIZIZ()).matches(str);
                    } else if (iLIZJ == TypeEnum.REGEX_CONTAINS_MATCH_IN.getType()) {
                        zStartsWith = new Regex(c01i6.LIZIZ()).containsMatchIn(str);
                    } else if (iLIZJ == TypeEnum.EQUAL.getType()) {
                        zStartsWith = Intrinsics.areEqual(c01i6.LIZIZ(), str);
                    } else {
                        continue;
                    }
                    if (zStartsWith) {
                        if (next != null) {
                            SecLinkManager.LIZJ(webView, "common");
                        }
                    }
                }
            }
            ISecLinkStrategy iSecLinkStrategy = (ISecLinkStrategy) ((ConcurrentHashMap) SecLinkManager.LIZ).get(webView);
            if (iSecLinkStrategy != null) {
                String url = webView.getUrl();
                if (webView instanceof SSWebView) {
                    boolValueOf = Boolean.valueOf(((SSWebView) webView).LLIIIJ());
                } else {
                    boolValueOf = null;
                }
                if (AnonymousClass0158.LIZ().LIZ(url) && Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    zLIZIZ = iSecLinkStrategy.LIZIZ(str);
                    JSONObject jSONObject = new JSONObject();
                    if (!(!StringsKt__StringsJVMKt.startsWith(str, "http", true))) {
                        try {
                            jSONObject.put("host", Uri.parse(str).getHost());
                            jSONObject.put("url", str);
                            if (url != null) {
                                jSONObject.put("origin_hos", Uri.parse(url).getHost());
                                jSONObject.put("origin_url", url);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.sec1.im.sec9", "moseclin", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        ApmAgent.monitorEvent("monitor_seclink_first_jump", jSONObject, null, null);
                        return zLIZIZ;
                    }
                } else {
                    iSecLinkStrategy.handleOverrideUrlLoading(str);
                }
            }
        }
        return zLIZIZ;
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final void LIZJ(WebView webView, String str, FlexibleSecStrategy secStrategy) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(secStrategy, "secStrategy");
        SecLinkManager.LIZLLL(webView, str, secStrategy);
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final void LJIIJ(WebView webview, String str, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        int iIdentityHashCode = System.identityHashCode(webview);
        ConcurrentHashMap<Integer, C900003Wx> concurrentHashMap = BizInfoManager.LIZ;
        C900003Wx c900003Wx = concurrentHashMap.get(Integer.valueOf(iIdentityHashCode));
        if (c900003Wx == null) {
            c900003Wx = new C900003Wx(iIdentityHashCode, str);
        }
        if (str != null && str.length() != 0) {
            c900003Wx.LIZIZ = str;
            if (map == null) {
                c900003Wx.LIZJ = null;
            } else {
                c900003Wx.LIZJ = map;
            }
        }
        concurrentHashMap.put(Integer.valueOf(iIdentityHashCode), c900003Wx);
    }

    @Override // com.bytedance.ies.seclink.ISecLinkService
    public final String LJIIIIZZ(String str, String str2, String str3) {
        Map<View, ISecLinkStrategy> map = SecLinkManager.LIZ;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && SecLinkFacade.LIZIZ != null && !C1571470qt4.LJI(str)) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNull(uri);
            String strLIZIZ = C5767026o.LIZIZ(uri);
            List<String> list = SecLinkFacade.LIZIZ.LJI;
            if (list != null && (!list.isEmpty())) {
                for (String validHost : list) {
                    Intrinsics.checkNotNull(validHost);
                    Intrinsics.checkNotNullParameter(validHost, "validHost");
                    if (!TextUtils.isEmpty(strLIZIZ)) {
                        if (!TextUtils.equals(strLIZIZ, validHost)) {
                            Intrinsics.checkNotNull(strLIZIZ);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('.');
                            sb.append(validHost);
                            if (StringsKt__StringsJVMKt.endsWith$default(strLIZIZ, StringBuilderCache.release(sb), false, 2, null)) {
                            }
                        }
                        if (C1557170qW0.LIZIZ("https", uri.getScheme())) {
                            return str;
                        }
                    }
                }
            }
            return C1571470qt4.LIZ(SecLinkManager.LIZ(str), -1, "", str2, str3, null);
        }
        return str;
    }
}
