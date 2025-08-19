package com.ss.android.ugc.aweme.scanhandler;

import X.C1002310c54;
import X.C1350110l82;
import X.C303800zp;
import Y.ACallableS7S0200100_31;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.poi.experiment.NearbyShareReflowExperiment;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.scanredirect.EventType;
import com.ss.android.ugc.aweme.scanredirect.LifeServiceScanAlertDialog;
import com.ss.android.ugc.aweme.scanredirect.LifeServiceScanRedirectApi;
import com.ss.android.ugc.aweme.scanredirect.LifeServiceScanRedirectResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "生活服务扫码动态路由Handler", owner = "chenyichao.leo@bytedance.com", priority = 2147482646, uri = {".*"})
/* loaded from: classes26.dex */
public final class LifeServiceScanRedirectHandler extends AbstractScanResultHandler {
    public LifeServiceScanRedirectResponse response;
    public final ArrayList<String> scanRedirectUriList;

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "others";
    }

    public LifeServiceScanRedirectHandler() {
        C303800zp.LIZ.getClass();
        this.scanRedirectUriList = C303800zp.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public void afterHandle(ScanResult scanResult) {
        String strLIZJ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        super.afterHandle(scanResult);
        LifeServiceScanRedirectResponse lifeServiceScanRedirectResponse = this.response;
        if (lifeServiceScanRedirectResponse != null) {
            Integer numLJJLIIIJLLLLLLLZ = lifeServiceScanRedirectResponse.LJJLIIIJLLLLLLLZ();
            int value = EventType.TOAST.getValue();
            if (numLJJLIIIJLLLLLLLZ != null && numLJJLIIIJLLLLLLLZ.intValue() == value) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                String strLJJLJ = lifeServiceScanRedirectResponse.LJJLJ();
                if (strLJJLJ == null) {
                    strLJJLJ = "发生错误";
                }
                DmtToast.makeNeutralToast(applicationContext, strLJJLJ).show();
                return;
            }
            int value2 = EventType.ALERT.getValue();
            if (numLJJLIIIJLLLLLLLZ != null && numLJJLIIIJLLLLLLLZ.intValue() == value2) {
                Bundle bundle = new Bundle();
                C1350110l82 c1350110l82LJJLIIIJLJLI = lifeServiceScanRedirectResponse.LJJLIIIJLJLI();
                String strLIZ = null;
                if (c1350110l82LJJLIIIJLJLI != null) {
                    strLIZJ = c1350110l82LJJLIIIJLJLI.LIZJ();
                } else {
                    strLIZJ = null;
                }
                bundle.putString(MiPushMessage.KEY_TITLE, strLIZJ);
                C1350110l82 c1350110l82LJJLIIIJLJLI2 = lifeServiceScanRedirectResponse.LJJLIIIJLJLI();
                if (c1350110l82LJJLIIIJLJLI2 != null) {
                    strLIZIZ = c1350110l82LJJLIIIJLJLI2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                bundle.putString("message", strLIZIZ);
                C1350110l82 c1350110l82LJJLIIIJLJLI3 = lifeServiceScanRedirectResponse.LJJLIIIJLJLI();
                if (c1350110l82LJJLIIIJLJLI3 != null) {
                    strLIZ = c1350110l82LJJLIIIJLJLI3.LIZ();
                }
                bundle.putString("button_text", strLIZ);
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    return;
                }
                Intent intent = new Intent(currentActivity, (Class<?>) LifeServiceScanAlertDialog.class);
                intent.putExtra("alert_info", bundle);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
                return;
            }
            int value3 = EventType.ROUTER.getValue();
            if (numLJJLIIIJLLLLLLLZ == null || numLJJLIIIJLLLLLLLZ.intValue() != value3) {
                return;
            }
            reportOfflineSchema(scanResult, this.response);
            String strLJJLIIJ = lifeServiceScanRedirectResponse.LJJLIIJ();
            NearbyShareReflowExperiment.LIZ.getClass();
            if (NearbyShareReflowExperiment.LIZJ != null && strLJJLIIJ != null) {
                strLJJLIIJ = NearbyShareReflowExperiment.LIZIZ(strLJJLIIJ);
            }
            SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), strLJJLIIJ).open();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        try {
            Iterator<String> it = this.scanRedirectUriList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Uri uri = Uri.parse(next);
                String result = scanResult.getResult();
                String str = "";
                if (result == null) {
                    result = "";
                }
                Uri uri2 = Uri.parse(result);
                if (Intrinsics.areEqual(uri.getHost(), uri2.getHost()) && Intrinsics.areEqual(uri.getPath(), uri2.getPath())) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LifeServiceScanRedirectApi.LIZ.getClass();
                    Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(LifeServiceScanRedirectApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    LifeServiceScanRedirectApi lifeServiceScanRedirectApi = (LifeServiceScanRedirectApi) objCreate;
                    String result2 = scanResult.getResult();
                    if (result2 != null) {
                        str = result2;
                    }
                    this.response = lifeServiceScanRedirectApi.redirect(str).execute().body();
                    Task.call(new ACallableS7S0200100_31(this, scanResult, jCurrentTimeMillis, 1), Task.BACKGROUND_EXECUTOR);
                    if (this.response == null) {
                        return false;
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sca1.lif48", "doh", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    private final void reportOfflineSchema(ScanResult scanResult, LifeServiceScanRedirectResponse lifeServiceScanRedirectResponse) {
        String strLJJLIIJ;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("business", "life_offline");
        pairArr[1] = TuplesKt.to("location", "life_scan");
        pairArr[2] = TuplesKt.to("in_schema", scanResult.getResult());
        if (lifeServiceScanRedirectResponse != null) {
            strLJJLIIJ = lifeServiceScanRedirectResponse.LJJLIIJ();
        } else {
            strLJJLIIJ = null;
        }
        pairArr[3] = TuplesKt.to("out_schema", strLJJLIIJ);
        C1002310c54.LIZJ("schema_report", MapsKt__MapsKt.mapOf(pairArr));
    }

    public final void checkOfflineRedirect(long j, ScanResult scanResult, LifeServiceScanRedirectResponse lifeServiceScanRedirectResponse) {
        String str;
        String result = scanResult.getResult();
        if (result == null) {
            result = "";
        }
        Uri uri = Uri.parse(result);
        if (Intrinsics.areEqual(uri.getHost(), "life.douyin.com") && Intrinsics.areEqual(uri.getPath(), "/h5/materials/bind")) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            long jCurrentTimeMillis = System.currentTimeMillis();
            NativeProviderFactory.providerNativeStorage(applicationContext).setStorageItem("offline_finish_redirect_time", String.valueOf(jCurrentTimeMillis), null, "x.setStorageItem", null);
            String strLJJLIIJ = null;
            Object storageItem = NativeProviderFactory.providerNativeStorage(applicationContext).getStorageItem("offline_finish_parse_time", "x.getStorageItem", null);
            if (storageItem != null) {
                long jLJFF = DataTransferHelperKt.LJFF(storageItem.toString());
                if (1 <= jLJFF && jLJFF <= jCurrentTimeMillis) {
                    Pair[] pairArr = new Pair[5];
                    pairArr[0] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis - j));
                    pairArr[1] = TuplesKt.to("duration_from_parse_finish", String.valueOf(jCurrentTimeMillis - jLJFF));
                    pairArr[2] = TuplesKt.to("schema_before", scanResult.getResult());
                    if (lifeServiceScanRedirectResponse != null) {
                        strLJJLIIJ = lifeServiceScanRedirectResponse.LJJLIIJ();
                    }
                    pairArr[3] = TuplesKt.to("schema_result", strLJJLIIJ);
                    if (lifeServiceScanRedirectResponse != null) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    pairArr[4] = TuplesKt.to("is_success", str);
                    C1002310c54.LIZJ("offline_redirect_result", MapsKt__MapsKt.mapOf(pairArr));
                }
            }
        }
    }
}
