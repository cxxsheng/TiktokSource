package com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme;

import android.app.Activity;
import com.byted.mgl.merge.service.api.aweme.FollowDesignateAwemeUserCallback;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsFollowDesignateAwemeUserApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class FollowDesignateAwemeUserApiHandler extends AbsFollowDesignateAwemeUserApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowDesignateAwemeUserApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsFollowDesignateAwemeUserApiHandler
    public void handleApi(AbsFollowDesignateAwemeUserApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (((AwemeService) getContext().getService(AwemeService.class)).hasAwemeDepend() && getContext().getAppInfo().isGame()) {
            Activity currentActivity = getContext().getCurrentActivity();
            if (currentActivity == null) {
                callbackInternalError("activity is null");
                return;
            }
            AwemeService awemeService = (AwemeService) getContext().getService(AwemeService.class);
            String str = paramParser.secUid;
            if (str == null) {
                str = "";
            }
            awemeService.followDesignateAwemeUser(currentActivity, str, new FollowDesignateAwemeUserCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.FollowDesignateAwemeUserApiHandler.handleApi.1
                @Override // com.byted.mgl.merge.service.api.aweme.FollowDesignateAwemeUserCallback
                public void onSuccess() {
                    FollowDesignateAwemeUserApiHandler.this.callbackOk();
                }

                @Override // com.byted.mgl.merge.service.api.aweme.FollowDesignateAwemeUserCallback
                public void onFailure(int i) {
                    if (i != 1) {
                        if (i != 2) {
                            FollowDesignateAwemeUserApiHandler.this.callbackFollowfail();
                            return;
                        } else {
                            FollowDesignateAwemeUserApiHandler.this.callbackUserqueryfail();
                            return;
                        }
                    }
                    FollowDesignateAwemeUserApiHandler.this.callbackInvailduid();
                }
            });
            return;
        }
        callbackFeatureNotSupport();
    }
}
