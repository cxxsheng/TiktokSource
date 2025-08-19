package com.ss.android.ugc.aweme.bullet.business;

import X.C1512440pLr;
import X.C1545000qCN;
import X.C1549160qJ5;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.ss.android.ugc.aweme.zhima.BulletBusinessService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XpathBusiness extends BulletBusinessService.Business {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XpathBusiness(IBulletBusiness bulletBusiness) {
        super(bulletBusiness);
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
    }

    public final void xpathDirect(WebView webView) {
        C1549160qJ5 c1549160qJ5;
        long jLongValue;
        String strLIZIZ;
        C1549160qJ5 c1549160qJ52;
        C1512440pLr c1512440pLr;
        Long value;
        ISchemaModel kitModel = this.LIZ.getKitModel();
        String value2 = null;
        if (kitModel instanceof C1549160qJ5) {
            c1549160qJ5 = (C1549160qJ5) kitModel;
        } else {
            c1549160qJ5 = null;
        }
        if (c1549160qJ5 != null && (c1512440pLr = c1549160qJ5.LJJJJIZL) != null && (value = c1512440pLr.getValue()) != null) {
            jLongValue = value.longValue();
        } else {
            jLongValue = 0;
        }
        ISchemaModel kitModel2 = this.LIZ.getKitModel();
        if ((kitModel2 instanceof C1549160qJ5) && (c1549160qJ52 = (C1549160qJ5) kitModel2) != null) {
            StringParam stringParam = c1549160qJ52.LJJLJ;
            if (stringParam != null) {
                value2 = stringParam.getValue();
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("adJsUrl");
            }
        }
        if (jLongValue > 0 && !TextUtils.isEmpty(value2) && (strLIZIZ = C1545000qCN.LIZIZ(jLongValue, value2)) != null && strLIZIZ.length() != 0 && webView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, strLIZIZ);
        }
    }
}
