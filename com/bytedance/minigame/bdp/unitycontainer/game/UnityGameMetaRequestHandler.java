package com.bytedance.minigame.bdp.unitycontainer.game;

import X.C473420Iaf;
import X.C473750IbC;
import X.C481380InV;
import X.C489900J2z;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnityGameMetaRequestHandler {
    public static final Companion Companion = new Companion();
    public static final String TAG = "AbsMetaInfoRequest";

    public static final class Companion {
    }

    private final void easterPageLocalCacheVerify(BdpAppContext bdpAppContext) {
        ((LaunchTaskOptService) bdpAppContext.getService(LaunchTaskOptService.class)).delayTask("easterPageLocalCacheVerify", new ALambdaS536S0200000_11(bdpAppContext, this, 48));
    }

    public void onSchemeParsed(BdpAppContext context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSchemeParsed，scheme = ");
        sb.append(str);
        BdpLogger.d(TAG, StringBuilderCache.release(sb));
    }

    public void onMetaError(BdpAppContext context, String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMetaError ");
        sb.append(str2);
        BdpLogger.i(TAG, StringBuilderCache.release(sb));
        C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
        if (c473420IafLIZ != null) {
            c473420IafLIZ.LJFF("meta_request_fail");
            boolean z = c473420IafLIZ.LIZIZ;
            long jLIZ = c473420IafLIZ.LIZ();
            long jLIZIZ = c473420IafLIZ.LIZIZ();
            long jLIZLLL = c473420IafLIZ.LIZLLL();
            if (str2 == null) {
                str2 = "";
            }
            C473750IbC.LJFF(context, "meta_request_fail", z, jLIZ, jLIZIZ, jLIZLLL, str2, c473420IafLIZ.LJIIIIZZ, c473420IafLIZ.LJ());
        }
    }

    public void onMetaInvalid(BdpAppContext context, ErrorCode.META meta) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMetaInvalid,invalidType = ");
        sb.append(meta);
        BdpLogger.i(TAG, StringBuilderCache.release(sb));
        C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
        if (c473420IafLIZ != null) {
            c473420IafLIZ.LJFF("meta_request_fail");
            boolean z = c473420IafLIZ.LIZIZ;
            long jLIZ = c473420IafLIZ.LIZ();
            long jLIZIZ = c473420IafLIZ.LIZIZ();
            long jLIZLLL = c473420IafLIZ.LIZLLL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("invalidType = ");
            sb2.append(meta);
            C473750IbC.LJFF(context, "meta_request_fail", z, jLIZ, jLIZIZ, jLIZLLL, StringBuilderCache.release(sb2), c473420IafLIZ.LJIIIIZZ, c473420IafLIZ.LJ());
        }
    }

    public final void showEasterEggModalDialog(final BdpAppContext bdpAppContext, final JSONObject jSONObject) {
        final SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && StringsKt__StringsJVMKt.equals(schemeInfo.getLaunchFrom(), "scan", true)) {
            BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
            builder.setTitle(ResUtils.getString(R.string.__res_0x7f115d11));
            builder.setContent(ResUtils.getString(R.string.__res_0x7f115d10));
            builder.setContentSize(10);
            builder.showCancel(true);
            builder.setCancelColor("#00000080");
            builder.setCancelText(ResUtils.getString(R.string.__res_0x7f115d0e));
            builder.setConfirmColor("#000000FF");
            builder.setConfirmText(ResUtils.getString(R.string.__res_0x7f115d0f));
            BdpModalConfig modalConfig = builder.build();
            BasicUiService basicUiService = (BasicUiService) bdpAppContext.getService(BasicUiService.class);
            Intrinsics.checkNotNullExpressionValue(modalConfig, "modalConfig");
            basicUiService.showModal(modalConfig, new BdpShowModalCallback() { // from class: com.bytedance.minigame.bdp.unitycontainer.game.UnityGameMetaRequestHandler$showEasterEggModalDialog$1$1
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onConfirmClickWithContent(String str) {
                    BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onShow() {
                    BdpShowModalCallback.CC.$default$onShow(this);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onConfirmClick() {
                    BdpLogger.i(UnityGameMetaRequestHandler.TAG, "onConfirmClick");
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onCancelClick() {
                    BdpLogger.i(UnityGameMetaRequestHandler.TAG, "onCancelClick");
                    SchemaInfo schemaInfoBuild = new SchemaInfo.Builder(jSONObject.optString("origin_schema")).build();
                    C481380InV.LIZ(bdpAppContext.getApplicationContext()).edit().remove(schemeInfo.getAppId()).apply();
                    bdpAppContext.getAppInfo().setSchemeInfo(schemaInfoBuild);
                    ((LaunchAppService) bdpAppContext.getService(LaunchAppService.class)).restartApp(false, "restart after close the easter egg mode");
                }
            });
        }
    }

    public void onMetaReady(BdpAppContext appcontext, MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(appcontext, "appcontext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMetaReady, metaInfo = ");
        sb.append(fileDao.metaInfo);
        sb.append(", name = ");
        sb.append(fileDao.metaInfo.appName);
        sb.append(" ,version = ");
        sb.append(fileDao.metaInfo.version);
        BdpLogger.i(TAG, StringBuilderCache.release(sb));
        appcontext.getAppInfo().setMetaInfo(fileDao.metaInfo);
        ((MpTimeLineReporterService) appcontext.getService(MpTimeLineReporterService.class)).addPoint("app_info", new Callable() { // from class: com.bytedance.minigame.bdp.unitycontainer.game.UnityGameMetaRequestHandler.onMetaReady.1
            @Override // java.util.concurrent.Callable
            public final JSONObject call() {
                MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                extraBuilder.kv("screen_split_rate", Float.valueOf(1.0f));
                extraBuilder.kv("pkg_cache_type", 0);
                extraBuilder.kv("subpackage", "main");
                extraBuilder.kv("game_type", 1);
                return extraBuilder.build();
            }
        });
        easterPageLocalCacheVerify(appcontext);
        ((LaunchInfoService) appcontext.getService(LaunchInfoService.class)).initColdLaunchOption(null);
        IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
        iBatManMangerLIZ.LJIJJLI(iBatManMangerLIZ.LJ(appcontext, fileDao));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("is openCloud = ");
        sb2.append(iBatManMangerLIZ.LJIILL());
        sb2.append(" batmanMgr = ");
        sb2.append(iBatManMangerLIZ);
        BdpLogger.d(TAG, StringBuilderCache.release(sb2));
        if (iBatManMangerLIZ.LJIILL()) {
            ((LoadStateManager) appcontext.getService(LoadStateManager.class)).setRenderType("cloud");
        }
    }
}
