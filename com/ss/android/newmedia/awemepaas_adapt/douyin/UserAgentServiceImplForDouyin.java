package com.ss.android.newmedia.awemepaas_adapt.douyin;

import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.newmedia.ui.webview.IUserAgentService;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class UserAgentServiceImplForDouyin implements IUserAgentService {
    public static volatile UserAgentServiceImplForDouyin LIZ;

    public static UserAgentServiceImplForDouyin LIZ() {
        if (LIZ == null) {
            synchronized (UserAgentServiceImplForDouyin.class) {
                if (LIZ == null) {
                    LIZ = new UserAgentServiceImplForDouyin();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.newmedia.ui.webview.IUserAgentService
    public final String getCustomUserAgent(TokenCert tokenCert) {
        Intrinsics.checkNotNullParameter(tokenCert, "tokenCert");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" aweme_");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        sb.append(appContextManager.getBussinessVersionCode());
        sb.append(" JsSdk/1.0 NetType/");
        String networkAccessTypeWithCert = NetworkUtils.getNetworkAccessTypeWithCert(appContextManager.getApplicationContext(), tokenCert);
        Intrinsics.checkNotNullExpressionValue(networkAccessTypeWithCert, "getNetworkAccessTypeWithCert(...)");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = networkAccessTypeWithCert.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        sb.append(upperCase);
        sb.append(" Channel/");
        sb.append(appContextManager.getChannel());
        sb.append(" AppName/");
        sb.append(appContextManager.getAppName());
        sb.append(" app_version/");
        sb.append(appContextManager.getBussinessVersionName());
        return StringBuilderCache.release(sb);
    }
}
