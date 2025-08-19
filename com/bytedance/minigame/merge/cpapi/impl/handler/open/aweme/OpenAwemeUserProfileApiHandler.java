package com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme;

import android.app.Activity;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.AwemeFollowService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOpenAwemeUserProfileApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OpenAwemeUserProfileApiHandler extends AbsOpenAwemeUserProfileApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final AwemeService awemeService = (AwemeService) getContext().getService(AwemeService.class);
        if (!awemeService.hasAwemeDepend()) {
            callbackFeatureNotSupport();
        } else {
            awemeService.getFollowAwemeModel(new AwemeCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.OpenAwemeUserProfileApiHandler.handleApi.1
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
                public void onFailure(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    OpenAwemeUserProfileApiHandler.this.callbackFailure(msg);
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
                public void onSuccess(FollowAwemeModel awemeModel) {
                    Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
                    if ((TextUtils.isEmpty(awemeModel.getUid()) || Intrinsics.areEqual("0", awemeModel.getUid())) && TextUtils.isEmpty(awemeModel.getSecUid())) {
                        OpenAwemeUserProfileApiHandler.this.callbackUidIsNull();
                        return;
                    }
                    if (!awemeService.hasLogin()) {
                        OpenAwemeUserProfileApiHandler.this.callbackNotLogin();
                        return;
                    }
                    Activity currentActivity = OpenAwemeUserProfileApiHandler.this.getContext().getCurrentActivity();
                    if (currentActivity == null) {
                        OpenAwemeUserProfileApiHandler.this.callbackActivityIsNull();
                    } else {
                        if (OpenAwemeUserProfileApiHandler.this.getContext().getAppInfo().isGame()) {
                            AwemeFollowService awemeFollowService = (AwemeFollowService) OpenAwemeUserProfileApiHandler.this.getContext().getService(AwemeFollowService.class);
                            final OpenAwemeUserProfileApiHandler openAwemeUserProfileApiHandler = OpenAwemeUserProfileApiHandler.this;
                            awemeFollowService.followAwemeOfficialAccount(currentActivity, awemeModel, new AwemeFollowService.FollowAwemeOfficialAccountListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.OpenAwemeUserProfileApiHandler$handleApi$1$onSuccess$1
                                @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.AwemeFollowService.FollowAwemeOfficialAccountListener
                                public void onFailure(String msg) {
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    openAwemeUserProfileApiHandler.callbackFailure(msg);
                                }

                                @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.AwemeFollowService.FollowAwemeOfficialAccountListener
                                public void onSuccess(Boolean bool) {
                                    if (bool != null) {
                                        OpenAwemeUserProfileApiHandler openAwemeUserProfileApiHandler2 = openAwemeUserProfileApiHandler;
                                        AbsOpenAwemeUserProfileApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsOpenAwemeUserProfileApiHandler.CallbackParamBuilder.create();
                                        callbackParamBuilderCreate.hasFollowed(bool);
                                        openAwemeUserProfileApiHandler2.callbackOk(callbackParamBuilderCreate.build());
                                        return;
                                    }
                                    openAwemeUserProfileApiHandler.callbackOk();
                                }
                            });
                            return;
                        }
                        OpenAwemeUserProfileApiHandler.this.openAwemeUserProfile(awemeService, currentActivity, awemeModel);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenAwemeUserProfileApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    public final void openAwemeUserProfile(AwemeService service, Activity activity, FollowAwemeModel awemeModel) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        service.openAwemeUserProfile(activity, awemeModel.getUid(), awemeModel.getSecUid(), awemeModel.getHasFollowedCallback(), new FollowAwemeCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.OpenAwemeUserProfileApiHandler.openAwemeUserProfile.1
            @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
            public void onFollowAwemeResult(Boolean bool) {
                if (bool != null) {
                    OpenAwemeUserProfileApiHandler openAwemeUserProfileApiHandler = OpenAwemeUserProfileApiHandler.this;
                    AbsOpenAwemeUserProfileApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsOpenAwemeUserProfileApiHandler.CallbackParamBuilder.create();
                    callbackParamBuilderCreate.hasFollowed(bool);
                    openAwemeUserProfileApiHandler.callbackOk(callbackParamBuilderCreate.build());
                    return;
                }
                OpenAwemeUserProfileApiHandler.this.callbackOk();
            }

            @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
            public void onFailure(int i, String str) {
                if (i == -2) {
                    OpenAwemeUserProfileApiHandler.this.callbackFeatureNotSupport();
                    return;
                }
                OpenAwemeUserProfileApiHandler openAwemeUserProfileApiHandler = OpenAwemeUserProfileApiHandler.this;
                if (str == null) {
                    str = "unknown";
                }
                openAwemeUserProfileApiHandler.callbackFailure(str);
            }
        });
    }
}
