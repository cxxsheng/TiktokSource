package com.minigame.merge.miniapp.base.launchoption;

import X.C476400IfT;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.entity.ColdLaunchOptionEntity;
import com.minigame.merge.miniapp.game.DiversionTool;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes4.dex */
public final class MiniAppLaunchInfoServiceImpl extends LaunchInfoService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppLaunchInfoServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v58, types: [T, java.lang.Boolean] */
    @Override // com.bytedance.minigame.merge.appbase.launchoption.contextservice.LaunchInfoService
    public void modifyColdLaunchOption(ColdLaunchOptionEntity coldLaunchOption) {
        String entryPath;
        Pair pair;
        Intrinsics.checkNotNullParameter(coldLaunchOption, "coldLaunchOption");
        IAppInfo appInfo = getAppContext().getAppInfo();
        boolean z = false;
        if (appInfo.isGame()) {
            SchemaInfo schemeInfo = appInfo.getSchemeInfo();
            Intrinsics.checkNotNull(schemeInfo);
            coldLaunchOption.query = String.valueOf(schemeInfo.getQuery());
            coldLaunchOption.path = "";
        } else {
            AppConfig appConfigCache = ((PkgSources) getAppContext().getService(PkgSources.class)).getAppConfigCache();
            Intrinsics.checkNotNull(appConfigCache);
            SchemaInfo schemeInfo2 = appInfo.getSchemeInfo();
            if (schemeInfo2 == null || (entryPath = schemeInfo2.getStartPage()) == null) {
                entryPath = "";
            }
            if (TextUtils.isEmpty(entryPath) || TextUtils.isEmpty(entryPath) || !appConfigCache.isPagePathValid(AppConfigParser.getPagePath(entryPath))) {
                entryPath = appConfigCache.getEntryPath();
            }
            String[] strArr = (String[]) new Regex("\\?").split(entryPath, 0).toArray(new String[0]);
            if (strArr.length > 1) {
                pair = new Pair(strArr[0], strArr[1]);
            } else {
                pair = new Pair(strArr[0], "");
            }
            coldLaunchOption.path = (String) pair.getFirst();
            coldLaunchOption.query = (String) pair.getSecond();
        }
        MiniAppSchemaParseHelper miniAppSchemaParseHelper = MiniAppSchemaParseHelper.INSTANCE;
        coldLaunchOption.scene = miniAppSchemaParseHelper.getScene(appInfo.getSchemeInfo());
        coldLaunchOption.subScene = miniAppSchemaParseHelper.getSubScene(appInfo.getSchemeInfo());
        coldLaunchOption.shareTicket = miniAppSchemaParseHelper.getShareTicket(appInfo.getSchemeInfo());
        coldLaunchOption.groupId = ((DiversionTool) getAppContext().getService(DiversionTool.class)).getGroupId();
        coldLaunchOption.awemeId = ((DiversionTool) getAppContext().getService(DiversionTool.class)).getAwemeId();
        coldLaunchOption.refererInfo = C476400IfT.LIZ(appInfo.getSchemeInfo());
        coldLaunchOption.extra = appInfo.getExtraJson();
        coldLaunchOption.isSticky = true;
        IAppInfo appInfo2 = getAppContext().getAppInfo();
        HostAppInfoUtil.getInstance().getAppId();
        if (HostAppInfoUtil.getInstance().isDyBasedApp()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.valueOf(Intrinsics.areEqual(appInfo2.getScene(), "024001"));
            }
            if (((Boolean) callScope.getCallResult().value).booleanValue() && (Intrinsics.areEqual(appInfo2.getLocation(), "message_tab_redbag") || Intrinsics.areEqual(appInfo2.getLocation(), "im_redbag") || Intrinsics.areEqual(appInfo2.getLocation(), "im_activity_action") || Intrinsics.areEqual(appInfo2.getLocation(), "im_action") || Intrinsics.areEqual(appInfo2.getLocation(), "more_selected_page_game"))) {
                z = true;
            }
        }
        coldLaunchOption.suggestCreateRoomAutomatically = z;
    }
}
