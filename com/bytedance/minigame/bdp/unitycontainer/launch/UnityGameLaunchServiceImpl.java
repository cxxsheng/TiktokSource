package com.bytedance.minigame.bdp.unitycontainer.launch;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.minigame.bdp.unitycontainer.game.UnityGameMetaRequestHandler;
import com.bytedance.minigame.common.pkg.UnityGamePkgReader;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppVersionHelper;
import com.minigame.merge.miniapp.launchschedule.UnityGameLaunchService;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.tt.miniapp.container.LaunchData;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnityGameLaunchServiceImpl extends UnityGameLaunchService {
    public static final Companion Companion = new Companion();
    public final BdpAppContext context;
    public LaunchData launchData;
    public final UnityGameMetaRequestHandler metaRequestHandler;
    public final AbsentValue<MiniAppFileDao> unityGameLaunchResult;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final BdpAppContext getContext() {
        return this.context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityGameLaunchServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.unityGameLaunchResult = new AbsentValue<>();
        this.metaRequestHandler = new UnityGameMetaRequestHandler();
    }

    @Override // com.minigame.merge.miniapp.launchschedule.UnityGameLaunchService
    public void startLoadUnityGamePkg(MiniAppFileDao fileDao) {
        JSONObject settingJson;
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("bdp_unity_game_pkg_load_on_launch_ab")) != null && settingJson.optBoolean("enable", false)) {
            UnityGamePkgReader.INSTANCE.loadPackage(getAppContext(), this.launchData, fileDao);
        }
    }

    public final Chain<ErrorCodeEvent> doRequestMetaSucc(BdpAppContext bdpAppContext, MiniAppFileDao miniAppFileDao) {
        return Chain.Companion.simple(miniAppFileDao).join(new ALambdaS948S0100000_11(bdpAppContext, 235)).join(new ALambdaS587S0200000_11(this, bdpAppContext, 107)).map(new ALambdaS587S0200000_11(this, bdpAppContext, 108)).certain(AFLambdaS473S0000000_11.get$arr$(3));
    }

    @Override // com.minigame.merge.miniapp.launchschedule.UnityGameLaunchService
    public Chain<MiniAppFileDao> startLaunch(BdpAppContext appContext, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.unityGameLaunchResult.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        this.launchData = launchData;
        Throwable error = this.unityGameLaunchResult.getError();
        if (error != null) {
            Chain.Companion.create().map(new ALambdaS948S0100000_11(error, 236));
        }
        SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
        MiniAppVersionHelper miniAppVersionHelper = MiniAppVersionHelper.INSTANCE;
        miniAppVersionHelper.getBaseEventParam(appContext.getApplicationContext());
        miniAppVersionHelper.updateCrashParams(schemeInfo, appContext);
        ((MpTimeLineReporterService) appContext.getService(MpTimeLineReporterService.class)).addPoint("request_meta_start");
        BdpLogger.i("LaunchScheduler", "unity game meta request begin");
        return ((PkgSources) appContext.getService(PkgSources.class)).loadMiniGameFileDao().joinIfAbsent(this.unityGameLaunchResult, new ALambdaS587S0200000_11(appContext, this, 110)).certain(new ALambdaS998S0100000_11(this, 15));
    }
}
