package com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeIncentiveCardCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShowEncourageCardApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ShowEncourageCardApiHandler extends AbsShowEncourageCardApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AwemeService awemeService = (AwemeService) getContext().getService(AwemeService.class);
        Activity currentActivity = getContext().getCurrentActivity();
        if (currentActivity == null) {
            callbackActivityIsNull();
        } else {
            awemeService.showIncentiveCard((FragmentActivity) currentActivity, new AwemeIncentiveCardCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.ShowEncourageCardApiHandler.handleApi.1
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeIncentiveCardCallback
                public void onSuccess() {
                    ShowEncourageCardApiHandler.this.callbackOk();
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeIncentiveCardCallback
                public void onFailure(int i, String str) {
                    if (i != -7) {
                        if (i != -6) {
                            ShowEncourageCardApiHandler showEncourageCardApiHandler = ShowEncourageCardApiHandler.this;
                            if (str == null) {
                                str = "";
                            }
                            showEncourageCardApiHandler.callbackFailure(str);
                            return;
                        }
                        ShowEncourageCardApiHandler.this.callbackFeatureNotSupport();
                        return;
                    }
                    ShowEncourageCardApiHandler.this.callbackIsNotLogin();
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowEncourageCardApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
