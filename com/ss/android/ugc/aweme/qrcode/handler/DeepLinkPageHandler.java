package com.ss.android.ugc.aweme.qrcode.handler;

import O.O;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@ScanHandler(desc = "处理DeepLink页面的跳转协议", owner = "scan:xieweibin@bytedance.com, deeplink:zhangxin.x@bytedance.com", priority = 25000, uri = {"snssdk1128.*", "snssdk2329.*", "snssdk8663.*", "snssdk561124.*", "snssdk1349.*", "sslocal.*", "sslocal://goods/shop.*", "aweme://goods/store.*", "aweme://ec_search.*", "sslocal://ec_shop/goods/list.*", "sslocal://webcast_room.*", "sslocal://webcast_webview.*", "sslocal://webcast_lynxview.*", ".*://life_multi_tab.*", ".*://poi/detail.*"})
/* loaded from: classes21.dex */
public final class DeepLinkPageHandler extends AbstractScanResultHandler {
    public String url;

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isHit() {
        String str;
        String str2 = this.url;
        String str3 = null;
        if (str2 != null) {
            try {
                Uri uri = Uri.parse(str2);
                new StringBuilder();
                String strC = O.C(uri.getHost(), uri.getPath());
                Result.m1866constructorimpl(strC);
                str = strC;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.ha.dee11", "ishit", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                str = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(str)) {
                str3 = str;
            }
            str3 = str3;
        }
        if (!isPoi(str3) && !isUserProfile(str3) && !isAwemeDetail(str3) && !isPoiGoodsDetail(str3)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        String str;
        String str2 = this.url;
        String str3 = null;
        if (str2 != null) {
            try {
                Uri uri = Uri.parse(str2);
                new StringBuilder();
                String strC = O.C(uri.getHost(), uri.getPath());
                Result.m1866constructorimpl(strC);
                str = strC;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.ha.dee11", "gmloapag", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                str = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(str)) {
                str3 = str;
            }
            str3 = str3;
        }
        if (isPoi(str3)) {
            return "poi";
        }
        if (isUserProfile(str3)) {
            return "user";
        }
        if (isAwemeDetail(str3)) {
            return UGCMonitor.TYPE_VIDEO;
        }
        if (isPoiGoodsDetail(str3)) {
            return "product";
        }
        return "DeepLinkPageHandler";
    }

    private final boolean isAwemeDetail(String str) {
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "aweme/detail", false, 2, null)) {
            return false;
        }
        return true;
    }

    private final boolean isPoi(String str) {
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "poi/detail", false, 2, null)) {
            return false;
        }
        return true;
    }

    private final boolean isPoiGoodsDetail(String str) {
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "poi/goodsdetail", false, 2, null)) {
            return false;
        }
        return true;
    }

    private final boolean isUserProfile(String str) {
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "user/profile", false, 2, null)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        this.url = scanResult.getResult();
        Intent intent = new Intent(AppContextManager.INSTANCE.getApplicationContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
        intent.setData(Uri.parse(scanResult.getResult()).buildUpon().appendQueryParameter("sec_link_scene", "deeplink").appendQueryParameter("is_from_scan", ProfileManager.VERSION).appendQueryParameter("scan_from", scanResult.LIZJ.getSourceType()).build());
        intent.addFlags(268435456);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
            return true;
        }
        return true;
    }
}
