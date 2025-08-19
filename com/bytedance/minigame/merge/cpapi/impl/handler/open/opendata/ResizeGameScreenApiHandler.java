package com.bytedance.minigame.merge.cpapi.impl.handler.open.opendata;

import X.C0J50;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsResizeGameScreenApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ResizeGameScreenApiHandler extends AbsResizeGameScreenApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResizeGameScreenApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsResizeGameScreenApiHandler
    public void handleApi(AbsResizeGameScreenApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!getContext().getAppInfo().isGame()) {
            callbackFeatureNotSupport();
            return;
        }
        if (TextUtils.isEmpty(paramParser.type)) {
            return;
        }
        if (getContext().getCurrentActivity() == null) {
            callbackInternalError("activity is null");
            return;
        }
        C0J50 miniAppContainerView = ((MiniAppStatusService) getContext().getService(MiniAppStatusService.class)).getMiniAppContainerView();
        if (miniAppContainerView == null) {
            return;
        }
        int iLJIIIIZZ = miniAppContainerView.LJIIIIZZ(Intrinsics.areEqual(paramParser.type, "full"));
        if (iLJIIIIZZ != -2) {
            if (iLJIIIIZZ != -1) {
                if (iLJIIIIZZ != 0) {
                    if (iLJIIIIZZ == 1) {
                        callbackOk();
                        return;
                    }
                    return;
                }
                callbackInternalError("current game doesn't support resize screen");
                return;
            }
            callbackInternalError("already in full type");
            return;
        }
        callbackInternalError("already in split type");
    }
}
