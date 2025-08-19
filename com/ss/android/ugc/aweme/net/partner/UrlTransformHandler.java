package com.ss.android.ugc.aweme.net.partner;

import X.C1289040jXX;
import X.C1292000jcJ;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableUrl;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.internal.Util;

/* loaded from: classes21.dex */
public final class UrlTransformHandler implements InterfaceC1291470jbS {
    public static final UrlTransformHandler LIZ = new UrlTransformHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (!SettingsManager.getInstance().getBooleanValue("debug_replace_http_to_https", true)) {
            return;
        }
        if (SharePrefCache.inst().getUseHttps().getCache().booleanValue() && !Intrinsics.areEqual("vas_ad_track", request.LJIIIZ)) {
            String str = request.LIZIZ.LJIIIIZZ;
            Intrinsics.checkNotNullExpressionValue(str, "getOriginUrl(...)");
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "http://wap.cmpassport.com/openapi/wabpGetUseInfo", false, 2, null)) {
                request.LIZIZ.LIZ = "https";
            }
        }
        String strLIZ = request.LIZIZ.LJFF.LIZ();
        C1289040jXX c1289040jXX = request.LIZIZ.LJI;
        Intrinsics.checkNotNullExpressionValue(c1289040jXX, "getQuery(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "/passport/auth/login/", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "/passport/auth/login_only/", false, 2, (Object) null)) {
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "/service/settings/v2/", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "/service/settings/v3/", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "/location/sulite", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "push/get_service_addrs", false, 2, (Object) null)) {
                MutableUrl mutableUrl = request.LIZIZ;
                String str2 = AppContextManager.getApiHost().API_HOST_I_SNSSDK;
                mutableUrl.getClass();
                if (str2 != null) {
                    String strCanonicalizeHost = Util.canonicalizeHost(C1292000jcJ.LIZJ(str2, 0, str2.length(), false));
                    if (strCanonicalizeHost != null) {
                        mutableUrl.LIZLLL = strCanonicalizeHost;
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unexpected host: ");
                    sb.append(str2);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                throw new NullPointerException("host == null");
            }
            return;
        }
        String strLIZJ = c1289040jXX.LIZJ("access_token");
        if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
            c1289040jXX.LIZLLL("access_token", new Regex(" ").replace(strLIZJ, "+"));
        }
    }
}
