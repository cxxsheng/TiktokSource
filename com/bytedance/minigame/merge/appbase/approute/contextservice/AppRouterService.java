package com.bytedance.minigame.merge.appbase.approute.contextservice;

import android.app.Application;
import com.bytedance.bdp.app.miniapp.pkg.requester.MiniAppMetaRequester;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.netapi.apt.meta.service.GameMetaParams;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppError;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import kotlin.jvm.internal.ALambdaS362S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class AppRouterService extends ContextService<BdpAppContext> {
    public final String TAG;

    public String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppRouterService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "AppRouterService";
    }

    public void navigateToMiniApp(NavigateToMiniAppEntity navigateToMiniAppEntity, ExtendOperateListener<NavigateToMiniAppError> navigateMiniAppListener) {
        Intrinsics.checkNotNullParameter(navigateToMiniAppEntity, "navigateToMiniAppEntity");
        Intrinsics.checkNotNullParameter(navigateMiniAppListener, "navigateMiniAppListener");
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(navigateToMiniAppEntity.getAppId());
        builder.appId(navigateToMiniAppEntity.getAppId());
        SchemaInfo schemaInfoBuild = builder.build();
        Intrinsics.checkNotNull(schemaInfoBuild);
        Application systemContext = HostAppInfoUtil.getHostApplication();
        new GameMetaParams(schemaInfoBuild.getVersionType().name(), schemaInfoBuild.getAppId());
        schemaInfoBuild.getToken();
        Intrinsics.checkNotNullExpressionValue(systemContext, "systemContext");
        new MiniAppMetaRequester(systemContext, TriggerType.jump_single).requestAnyMeta(schemaInfoBuild).certain(new ALambdaS362S0300000_11((ExtendOperateListener) navigateMiniAppListener, (ExtendOperateListener<NavigateToMiniAppError>) navigateToMiniAppEntity, (NavigateToMiniAppEntity) this, (AppRouterService) 3)).start();
    }
}
