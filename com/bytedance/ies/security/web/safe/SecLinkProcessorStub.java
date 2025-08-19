package com.bytedance.ies.security.web.safe;

import X.C0IQT;
import X.C0WN4;
import X.C1236000i9z;
import X.C404530Fmq;
import X.C783880UiF;
import X.C783890UiG;
import X.C959750ayQ;
import X.InterfaceC1241360iId;
import X.InterfaceC1525310pgc;
import android.net.Uri;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.seclink.ISecLinkService;
import com.bytedance.ies.seclink.impl.SecLinkServiceImpl;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.settings.SeclinkFlexibleSettings;
import com.bytedance.ies.security.settings.SeclinkRequestBizInjectConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.base.ISecLinkStrategy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@Deprecated(message = "不推荐使用，请使用统一流程")
/* loaded from: classes26.dex */
public final class SecLinkProcessorStub implements InterfaceC1525310pgc {
    public static final SecLinkProcessorStub INSTANCE = new SecLinkProcessorStub();
    public static final InterfaceC1241360iId LIZ;
    public static final ISecLinkService LIZIZ;

    static {
        SecurityServiceImpl.LJIIIIZZ().LIZLLL();
        LIZ = C1236000i9z.LIZ;
        LIZIZ = SecLinkServiceImpl.LJIIJJI();
    }

    public boolean canGoBack(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            return true;
        }
        try {
            return SecLinkServiceImpl.LJIIJJI().canGoBack(webView);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sec.web.saf2.sec12", "cangobac", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public boolean goBack(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            return false;
        }
        try {
            return SecLinkServiceImpl.LJIIJJI().goBack(webView);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sec.web.saf2.sec12", "gobac", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.ies.security.processor.ILoadURLProcessor
    public final String onPostUrl(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        return str;
    }

    @Override // X.InterfaceC1525310pgc
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            return false;
        }
        InterfaceC1241360iId interfaceC1241360iId = LIZ;
        if (interfaceC1241360iId.LIZJ() && str != null && StringsKt__StringsJVMKt.startsWith(str, "http", true)) {
            C0IQT c0iqt = (C0IQT) interfaceC1241360iId.LIZIZ(webView, str, "URL_CHANGE").getSecond();
            Object tag = webView.getTag(R.id.yv5);
            if (tag instanceof String) {
                str2 = (String) tag;
            } else {
                str2 = null;
            }
            LIZIZ.LJIIJ(webView, str2, LIZIZ(c0iqt, str2));
        }
        return SecLinkServiceImpl.LJIIJJI().LJI(webView, str);
    }

    public static Map LIZIZ(C0IQT c0iqt, String str) {
        Map<String, List<String>> mapLIZJ;
        List<String> list;
        Map<String, List<String>> mapLIZLLL;
        List<String> list2;
        String queryParameter;
        C404530Fmq c404530Fmq = (C404530Fmq) SeclinkRequestBizInjectConfig.LIZIZ.getValue();
        if (c404530Fmq.LIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Uri uri = c0iqt.LIZIZ;
            int iIntValue = 1;
            if (uri != null && uri.isHierarchical() && (mapLIZLLL = c404530Fmq.LIZLLL()) != null && (list2 = mapLIZLLL.get(str)) != null) {
                for (String str2 : list2) {
                    Uri uri2 = c0iqt.LIZIZ;
                    if (uri2 != null && (queryParameter = uri2.getQueryParameter(str2)) != null) {
                        linkedHashMap.put(str2, queryParameter);
                    }
                }
            }
            Map<String, Object> map = c0iqt.LIZLLL;
            if (map != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    List<String> listLIZIZ = c404530Fmq.LIZIZ();
                    if ((listLIZIZ != null && listLIZIZ.contains(entry.getKey())) || ((mapLIZJ = c404530Fmq.LIZJ()) != null && (list = mapLIZJ.get(str)) != null && list.contains(entry.getKey()))) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    Object value = entry2.getValue();
                    if (value != null) {
                        linkedHashMap.put(entry2.getKey(), value);
                    }
                }
            }
            Map<String, Boolean> mapLJ = c404530Fmq.LJ();
            if (mapLJ != null && Intrinsics.areEqual(mapLJ.get(str), Boolean.TRUE)) {
                Integer num = c0iqt.LJ;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                linkedHashMap.put("sqr_has_landing", Integer.valueOf(iIntValue));
            }
            return linkedHashMap;
        }
        return null;
    }

    @Override // com.bytedance.ies.security.processor.ILoadURLProcessor
    public String onLoadUrl(WebView webView, String str) {
        String str2;
        boolean z;
        Object obj;
        String str3;
        C783890UiG c783890UiG;
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            ISecLinkService iSecLinkService = LIZIZ;
            String strOnLoadUrl = iSecLinkService.onLoadUrl(webView, str);
            InterfaceC1241360iId interfaceC1241360iId = LIZ;
            if (interfaceC1241360iId.LIZJ() && str != null && StringsKt__StringsJVMKt.startsWith(str, "http", true) && strOnLoadUrl != null && StringsKt__StringsJVMKt.startsWith(strOnLoadUrl, "http", true)) {
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(strOnLoadUrl);
                Pair pairLIZIZ = interfaceC1241360iId.LIZIZ(webView, str, "LOAD_URL");
                boolean zBooleanValue = ((Boolean) pairLIZIZ.getFirst()).booleanValue();
                C0IQT c0iqt = (C0IQT) pairLIZIZ.getSecond();
                Object tag = webView.getTag(R.id.yv5);
                if (tag instanceof String) {
                    str2 = (String) tag;
                } else {
                    str2 = null;
                }
                String str4 = c0iqt.LIZJ;
                if (str4 != null && str4.length() != 0 && !Intrinsics.areEqual(str4, str2)) {
                    z = true;
                } else {
                    z = false;
                }
                iSecLinkService.LJIIJ(webView, str2, LIZIZ(c0iqt, str2));
                ISecLinkStrategy iSecLinkStrategyLIZIZ = iSecLinkService.LIZIZ(webView);
                if (interfaceC1241360iId.LIZ() && !zBooleanValue && z) {
                    if (iSecLinkStrategyLIZIZ == null) {
                        Intrinsics.checkNotNull(str4);
                        C783890UiG c783890UiG2 = SeclinkFlexibleSettings.LIZ;
                        Map<String, Object> map = c0iqt.LIZLLL;
                        if (map != null) {
                            obj = map.get("scene_name");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            str3 = (String) obj;
                        } else {
                            str3 = null;
                        }
                        Map<String, C783890UiG> mapLIZ = ((C783880UiF) SeclinkFlexibleSettings.LIZJ.getValue()).LIZ();
                        if (mapLIZ != null && !mapLIZ.isEmpty()) {
                            if (!StringExtKt.isNotNullOrEmpty(str3) || !mapLIZ.containsKey(str3) || (c783890UiG = mapLIZ.get(str3)) == null) {
                                if (mapLIZ.containsKey("default")) {
                                    c783890UiG = mapLIZ.get("default");
                                    if (c783890UiG == null) {
                                    }
                                }
                                c783890UiG = SeclinkFlexibleSettings.LIZ;
                            } else if (c783890UiG == null) {
                                c783890UiG = SeclinkFlexibleSettings.LIZ;
                            }
                        } else {
                            c783890UiG = SeclinkFlexibleSettings.LIZ;
                        }
                        FlexibleSecStrategy flexibleSecStrategy = new FlexibleSecStrategy(webView, str4, new C959750ayQ(c783890UiG.LIZIZ(), c783890UiG.LIZ(), c783890UiG.LIZLLL()), C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet));
                        iSecLinkService.LIZJ(webView, str4, flexibleSecStrategy);
                        if (iSecLinkService.LIZIZ(webView) != null) {
                            return flexibleSecStrategy.handleLoadUrl(str);
                        }
                        return strOnLoadUrl;
                    }
                    if (iSecLinkStrategyLIZIZ instanceof FlexibleSecStrategy) {
                        FlexibleSecStrategy flexibleSecStrategy2 = (FlexibleSecStrategy) iSecLinkStrategyLIZIZ;
                        if (str4 != null && str4.length() != 0) {
                            flexibleSecStrategy2.LIZIZ = str4;
                        }
                        webView.setTag(R.id.yv4, Boolean.TRUE);
                        webView.setTag(R.id.yv5, str4);
                        return flexibleSecStrategy2.handleLoadUrl(str);
                    }
                    iSecLinkService.LJII(webView, str4);
                    return iSecLinkService.onLoadUrl(webView, str);
                }
                return strOnLoadUrl;
            }
            return strOnLoadUrl;
        }
        return str;
    }
}
