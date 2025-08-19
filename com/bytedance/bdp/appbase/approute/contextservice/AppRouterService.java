package com.bytedance.bdp.appbase.approute.contextservice;

import android.app.Application;
import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppError;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.meta.impl.meta.BaseMetaRequester;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.netapi.apt.meta.service.MetaModel;
import com.bytedance.bdp.netapi.apt.meta.service.MetaParams;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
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

    public void navigateToMiniApp(final NavigateToMiniAppEntity navigateToMiniAppEntity, final ExtendOperateListener<NavigateToMiniAppError> navigateMiniAppListener) {
        Intrinsics.checkNotNullParameter(navigateToMiniAppEntity, "navigateToMiniAppEntity");
        Intrinsics.checkNotNullParameter(navigateMiniAppListener, "navigateMiniAppListener");
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(navigateToMiniAppEntity.getAppId());
        builder.appId(navigateToMiniAppEntity.getAppId());
        SchemaInfo schemaInfoBuild = builder.build();
        Intrinsics.checkNotNull(schemaInfoBuild);
        Application systemContext = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        MetaParams metaParams = new MetaParams(schemaInfoBuild.getVersionType().name(), schemaInfoBuild.getAppId());
        metaParams.queryToken = schemaInfoBuild.getToken();
        Intrinsics.checkNotNullExpressionValue(systemContext, "systemContext");
        TTCode code = TTCodeHolder.getCode(systemContext);
        final String str = code.i;
        final String str2 = code.v;
        new BaseMetaRequester(systemContext, TriggerType.jump_single).requestMeta(metaParams, new RequestCallback<MetaModel>() { // from class: com.bytedance.bdp.appbase.approute.contextservice.AppRouterService.navigateToMiniApp.1
            /* JADX WARN: Removed duplicated region for block: B:30:0x00d6  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0132  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x0139  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x016e  */
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onResult(com.bytedance.bdp.appbase.netapi.base.NetResult<com.bytedance.bdp.netapi.apt.meta.service.MetaModel> r20) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 387
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.approute.contextservice.AppRouterService.AnonymousClass1.onResult(com.bytedance.bdp.appbase.netapi.base.NetResult):void");
            }
        });
    }
}
