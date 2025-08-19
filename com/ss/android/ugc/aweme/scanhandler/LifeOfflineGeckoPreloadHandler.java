package com.ss.android.ugc.aweme.scanhandler;

import X.C1002310c54;
import X.C1030250co8;
import X.C1523070pd0;
import X.C1532150pre;
import X.C2401111IsM;
import Y.ACallableS61S0300000_31;
import android.net.Uri;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

@ScanHandler(desc = "生活服务线下扫码预加载gecko", owner = "gaolei.1010@bytedance.com", priority = 8200, uri = {".*"})
/* loaded from: classes26.dex */
public final class LifeOfflineGeckoPreloadHandler extends AbstractScanResultHandler {
    public static final C1523070pd0 Companion = new Object() { // from class: X.0pd0
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "others";
    }

    public final void preloadOfflineGeckoIfNeed() {
        ALog.d("LifeOfflineGeckoPreloadHandler", "preloadOfflineGeckoIfNeed");
        C1030250co8.a = System.currentTimeMillis();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (!GeckoUtils.checkIsExists("poi_lynx_tickets_offline")) {
            C2401111IsM.LIZIZ.LJIIJJI("poi_lynx_tickets_offline");
            String strLIZ = C1532150pre.LJ.LIZ();
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(strLIZ);
            if (geckoClientFromRegister != null) {
                geckoClientFromRegister.checkUpdateMulti("", new GeckoUpdateListener() { // from class: X.0okM
                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                        super.onUpdateFailed(updatePackage, th);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onUpdateFailed() called with: updatePackage = [");
                        sb.append(updatePackage);
                        sb.append("], e = [");
                        sb.append(th);
                        sb.append(']');
                        ALog.d("LifeOfflineGeckoPreloadHandler", StringBuilderCache.release(sb));
                        C1002310c54.LIZJ("offline_preload_gecko", MapsKt__MapsKt.mapOf(TuplesKt.to("channel_name", "poi_lynx_tickets_offline"), TuplesKt.to("from_cache", "0"), TuplesKt.to("download_state", "parse_schema"), TuplesKt.to("start_time", String.valueOf(jCurrentTimeMillis2)), TuplesKt.to("end_time", String.valueOf(System.currentTimeMillis())), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2)), TuplesKt.to("is_success", "0")));
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                        super.onUpdateSuccess(updatePackage, j);
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onUpdateSuccess() called with: updatePackage = [");
                        sb.append(updatePackage);
                        sb.append("], version = [");
                        sb.append(j);
                        sb.append(']');
                        ALog.d("LifeOfflineGeckoPreloadHandler", StringBuilderCache.release(sb));
                        C1002310c54.LIZJ("offline_preload_gecko", MapsKt__MapsKt.mapOf(TuplesKt.to("channel_name", "poi_lynx_tickets_offline"), TuplesKt.to("from_cache", "0"), TuplesKt.to("start_time", String.valueOf(jCurrentTimeMillis2)), TuplesKt.to("download_state", "parse_schema"), TuplesKt.to("end_time", String.valueOf(jCurrentTimeMillis3)), TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2)), TuplesKt.to("duration_from_parse_finish", String.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis)), TuplesKt.to("is_success", ProfileManager.VERSION)));
                    }
                }, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(strLIZ, CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel("poi_lynx_tickets_offline")))));
                return;
            }
            return;
        }
        C1002310c54.LIZJ("offline_preload_gecko", MapsKt__MapsKt.mapOf(TuplesKt.to("channel_name", "poi_lynx_tickets_offline"), TuplesKt.to("from_cache", ProfileManager.VERSION), TuplesKt.to("download_state", "parse_schema"), TuplesKt.to("is_success", ProfileManager.VERSION)));
    }

    public final void handleOfflineScanFinish(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        NativeProviderFactory.providerNativeStorage(AppContextManager.INSTANCE.getApplicationContext()).setStorageItem("offline_finish_parse_time", String.valueOf(jCurrentTimeMillis), null, "x.setStorageItem", null);
        C1002310c54.LIZJ("scan_schema_of_offline", MapsKt__MapsKt.mapOf(TuplesKt.to("offline_finish_parse_time", String.valueOf(jCurrentTimeMillis)), TuplesKt.to("schema", str)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        QrCodeScanService qrCodeScanServiceLJIIL = QrCodeScanImpl.LJIIL();
        try {
            String result = scanResult.getResult();
            if (result == null) {
                result = "";
            }
            Uri uri = Uri.parse(result);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("host=");
            sb.append(uri.getHost());
            sb.append(" path=");
            sb.append(uri.getPath());
            ALog.d("LifeOfflineGeckoPreloadHandler", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(uri.getHost(), "life.douyin.com") && Intrinsics.areEqual(uri.getPath(), "/h5/materials/bind")) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                    UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), "暂时无法查看");
                    EventBus.getDefault().post(new HandleSuccessEvent(1, 0, null, 6, null));
                    return true;
                }
                Task.call(new ACallableS61S0300000_31(this, scanResult, qrCodeScanServiceLJIIL, 4), Task.BACKGROUND_EXECUTOR);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sca1.lif31", "doh", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }
}
