package com.ss.android.ugc.aweme.commerce.anywhere;

import X.C1271920j5v;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.keva.Keva;
import com.ss.android.anywheredoor_api.constant.AppType;
import com.ss.android.anywheredoor_api.depend.IAnyDoorDepend;
import com.ss.android.anywheredoor_api.depend.IAnyDoorRouterDepend;
import com.ss.android.anywheredoor_api.model.AnyDoorAppInfo;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AnyDoorService implements IAnyDoorDepend {
    @Override // com.ss.android.anywheredoor_api.depend.IAnyDoorDepend
    public AppType getAppType() {
        return AppType.CN;
    }

    @Override // com.ss.android.anywheredoor_api.depend.IAnyDoorDepend
    public Context getContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.ss.android.anywheredoor_api.depend.IAnyDoorDepend
    public IAnyDoorRouterDepend getRouter() {
        return new IAnyDoorRouterDepend() { // from class: X.0j5t
        };
    }

    @Override // com.ss.android.anywheredoor_api.depend.IAnyDoorDepend
    public void cleanExtraMockCacheIfNeed() {
        SplashAdServices.getSplashAdService().getPreloadManager().LIZLLL();
    }

    @Override // com.ss.android.anywheredoor_api.depend.IAnyDoorDepend
    public AnyDoorAppInfo getAppInfo() throws UnsupportedEncodingException {
        String strValueOf = String.valueOf(C1271920j5v.LIZ);
        String serverDeviceId = TeaAgent.getServerDeviceId();
        String str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(getContext().getPackageManager(), getContext().getPackageName(), 0).versionName;
        String strEncode = URLEncoder.encode(Build.MODEL, "UTF-8");
        boolean zEnableBoe = LocalTest.get().enableBoe();
        String curUserId = AccountProxyService.userService().getCurUserId();
        String str2 = Build.VERSION.RELEASE;
        String string = Keva.getRepo("aweme_network").getString("lastInputEmailPrefix", "");
        Intrinsics.checkNotNull(strEncode);
        return new AnyDoorAppInfo(strValueOf, curUserId, serverDeviceId, str, strEncode, str2, string, zEnableBoe);
    }
}
