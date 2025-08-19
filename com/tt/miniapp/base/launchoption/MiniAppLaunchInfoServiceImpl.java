package com.tt.miniapp.base.launchoption;

import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.bdp.appbase.launchoption.contextservice.entity.ColdLaunchOptionEntity;
import com.bytedance.bdp.appbase.util.MiniAppSchemaParseHelper;
import com.bytedance.bdp.bdpbase.core.BdpTopApiOptAB;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.scene.Scene;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.navigate2.Nav2Util;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppLaunchInfoServiceImpl extends LaunchInfoService {
    public final Lazy diversionTool$delegate;
    public final boolean isGetLaunchOptionsSyncOpt;

    private final DiversionTool getDiversionTool() {
        return (DiversionTool) this.diversionTool$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.launchoption.contextservice.LaunchInfoService
    public ColdLaunchOptionEntity getColdLaunchOption() {
        if (getMColdLaunchOption() == null) {
            ColdLaunchOptionEntity coldLaunchOptionEntity = new ColdLaunchOptionEntity(null, null, null, null, null, null, null, null);
            modifyColdLaunchOption(coldLaunchOptionEntity);
            setMColdLaunchOption(coldLaunchOptionEntity);
        }
        ColdLaunchOptionEntity coldLaunchOption = super.getColdLaunchOption();
        coldLaunchOption.awemeId = ((DiversionTool) getAppContext().getService(DiversionTool.class)).getAwemeId();
        return coldLaunchOption;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppLaunchInfoServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.isGetLaunchOptionsSyncOpt = BdpTopApiOptAB.getLaunchOptionsSyncOpt();
        this.diversionTool$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS842S0100000_11(appContext, 507));
    }

    private final void modifyColdLaunchOption(ColdLaunchOptionEntity coldLaunchOptionEntity) {
        String customField;
        String customField2;
        DiversionTool diversionTool;
        String startPage;
        String startPage2;
        String startPage3;
        IAppInfo appInfo = getAppContext().getAppInfo();
        MiniAppSchemaParseHelper miniAppSchemaParseHelper = MiniAppSchemaParseHelper.INSTANCE;
        SchemaInfo schemeInfo = appInfo.getSchemeInfo();
        miniAppSchemaParseHelper.getClass();
        String customField3 = null;
        if (schemeInfo != null) {
            customField = schemeInfo.getCustomField(Scene.SCENE_SERVICE);
        } else {
            customField = null;
        }
        coldLaunchOptionEntity.scene = customField;
        SchemaInfo schemeInfo2 = appInfo.getSchemeInfo();
        if (schemeInfo2 != null) {
            customField2 = schemeInfo2.getCustomField("sub_scene");
        } else {
            customField2 = null;
        }
        coldLaunchOptionEntity.subScene = customField2;
        SchemaInfo schemeInfo3 = appInfo.getSchemeInfo();
        if (schemeInfo3 != null) {
            customField3 = schemeInfo3.getCustomField("shareTicket");
        }
        coldLaunchOptionEntity.shareTicket = customField3;
        if (this.isGetLaunchOptionsSyncOpt) {
            diversionTool = getDiversionTool();
        } else {
            diversionTool = (DiversionTool) getAppContext().getService(DiversionTool.class);
        }
        coldLaunchOptionEntity.groupId = diversionTool.getGroupId();
        coldLaunchOptionEntity.awemeId = diversionTool.getAwemeId();
        coldLaunchOptionEntity.refererInfo = Nav2Util.getReferer(appInfo);
        String str = "";
        if (this.isGetLaunchOptionsSyncOpt) {
            SchemaInfo schemeInfo4 = appInfo.getSchemeInfo();
            if (schemeInfo4 != null && (startPage3 = schemeInfo4.getStartPage()) != null) {
                String[] pagePathAndQuery = AppConfigParser.getPagePathAndQuery(startPage3);
                coldLaunchOptionEntity.path = pagePathAndQuery[0];
                coldLaunchOptionEntity.query = pagePathAndQuery[1];
                return;
            } else {
                coldLaunchOptionEntity.path = "";
                coldLaunchOptionEntity.query = "";
                return;
            }
        }
        AbsPkgSource absPkgSource = (AbsPkgSource) getAppContext().getService(AbsPkgSource.class);
        SchemaInfo schemeInfo5 = appInfo.getSchemeInfo();
        if (schemeInfo5 == null || (startPage = schemeInfo5.getStartPage()) == null) {
            startPage = "";
        }
        AppConfig orNull = absPkgSource.loadAppConfig(startPage).getOrNull();
        if (orNull == null) {
            BdpLogger.i("LaunchInfoService", "appConfig is null");
            return;
        }
        SchemaInfo schemeInfo6 = appInfo.getSchemeInfo();
        if (schemeInfo6 != null && (startPage2 = schemeInfo6.getStartPage()) != null) {
            str = startPage2;
        }
        String[] pagePathAndQuery2 = AppConfigParser.getPagePathAndQuery(AppConfigParser.LIZJ(orNull, str).LIZIZ);
        coldLaunchOptionEntity.path = pagePathAndQuery2[0];
        coldLaunchOptionEntity.query = pagePathAndQuery2[1];
    }
}
