package com.bytedance.ies.seclink;

import X.C1525300pgb;
import X.C1557140qVx;
import X.C1557150qVy;
import android.content.Context;
import android.webkit.WebView;
import com.bytedance.ies.security.web.safe.FlexibleSecStrategy;
import com.bytedance.webx.seclink.base.ISecLinkStrategy;
import java.util.Map;

/* loaded from: classes26.dex */
public interface ISecLinkService {

    public static final class DefaultImpls {
    }

    boolean LIZ(String str);

    ISecLinkStrategy LIZIZ(WebView webView);

    void LIZJ(WebView webView, String str, FlexibleSecStrategy flexibleSecStrategy);

    void LIZLLL();

    C1557140qVx LJ(C1557150qVy c1557150qVy);

    String LJFF(Context context, String str);

    boolean LJI(WebView webView, String str);

    void LJII(WebView webView, String str);

    String LJIIIIZZ(String str, String str2, String str3);

    C1525300pgb LJIIIZ(WebView webView);

    void LJIIJ(WebView webView, String str, Map<String, Object> map);

    boolean canGoBack(WebView webView);

    boolean goBack(WebView webView);

    String onLoadUrl(WebView webView, String str);

    void prepare();
}
