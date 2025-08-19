package com.bytedance.minigame.merge.cpapi.impl.handler.innerability.modalwebview;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCloseModalWebviewApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CloseModalWebviewApiHandler extends AbsCloseModalWebviewApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloseModalWebviewApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCloseModalWebviewApiHandler
    public void handleApi(AbsCloseModalWebviewApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        int i = InnerService.INVALID_WEB_VIEW_ID;
        try {
            String str = paramParser.id;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.id");
            i = Integer.parseInt(str);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.inn3.mod11.clo81", "hapi", "java/lang/NumberFormatException", ProfileManager.VERSION);
        }
        if (((InnerService) getContext().getService(InnerService.class)).closeModalWebView(i)) {
            callbackOk();
            return;
        }
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("errCode", Integer.valueOf(InnerService.NOT_EXIST_WEBVIEW_ID));
        callbackInvalidWebviewId(sandboxJsonObject);
    }
}
