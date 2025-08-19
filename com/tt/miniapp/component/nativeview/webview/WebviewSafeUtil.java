package com.tt.miniapp.component.nativeview.webview;

import O.O;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.domains.DomainService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class WebviewSafeUtil {
    public static final WebviewSafeUtil INSTANCE = new WebviewSafeUtil();

    public final boolean isHttpUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (TextUtils.isEmpty(url)) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(url, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(url, "https://", false, 2, null)) {
            return false;
        }
        return true;
    }

    public final boolean isUrlInRecorderWhiteList(BdpAppContext appContext, String str) {
        List<String> list;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (str == null) {
            return false;
        }
        try {
            URL url = new URL(str);
            Map<String, List<String>> domainMap = ((DomainService) appContext.getService(DomainService.class)).getDomainMap();
            if (domainMap == null || (list = domainMap.get("webview_recorder")) == null) {
                return false;
            }
            if (!list.contains(url.getHost())) {
                new StringBuilder();
                if (!list.contains(O.C(url.getHost(), url.getPath()))) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.web87", "isurinrec9whili", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("WebviewSafeUtil", e);
            return false;
        }
    }
}
