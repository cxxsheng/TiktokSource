package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.social;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnInviteStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCreateInvitePanelApiHandler;
import com.minigame.merge.miniapp.game.social.room.InvitePanelService;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CreateInvitePanelApiHandler extends AbsCreateInvitePanelApiHandler {
    public final IApiRuntime sandboxAppApiRuntime;

    public final IApiRuntime getSandboxAppApiRuntime() {
        return this.sandboxAppApiRuntime;
    }

    public final void callbackOnClose(ApiInvokeInfo apiInvokeInfo) {
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        OnInviteStateChangeApiInvokeParamBuilder onInviteStateChangeApiInvokeParamBuilderCreate = OnInviteStateChangeApiInvokeParamBuilder.create();
        onInviteStateChangeApiInvokeParamBuilderCreate.state("close");
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onInviteStateChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …  .state(\"close\").build()");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onInviteStateChange", bdpCpApiInvokeParamBuild).build());
    }

    public final void callbackOnShow(ApiInvokeInfo apiInvokeInfo) {
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        OnInviteStateChangeApiInvokeParamBuilder onInviteStateChangeApiInvokeParamBuilderCreate = OnInviteStateChangeApiInvokeParamBuilder.create();
        onInviteStateChangeApiInvokeParamBuilderCreate.state("show");
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onInviteStateChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …   .state(\"show\").build()");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onInviteStateChange", bdpCpApiInvokeParamBuild).build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateInvitePanelApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.sandboxAppApiRuntime = sandboxAppApiRuntime;
    }

    public final void callbackInviteFail(ApiInvokeInfo apiInvokeInfo, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        OnInviteStateChangeApiInvokeParamBuilder onInviteStateChangeApiInvokeParamBuilderCreate = OnInviteStateChangeApiInvokeParamBuilder.create();
        onInviteStateChangeApiInvokeParamBuilderCreate.state("inviteFail");
        onInviteStateChangeApiInvokeParamBuilderCreate.data(jSONObject);
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onInviteStateChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …                 .build()");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onInviteStateChange", bdpCpApiInvokeParamBuild).build());
    }

    public final void callbackInviteSuccess(ApiInvokeInfo apiInvokeInfo, JSONObject jSONObject) {
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        OnInviteStateChangeApiInvokeParamBuilder onInviteStateChangeApiInvokeParamBuilderCreate = OnInviteStateChangeApiInvokeParamBuilder.create();
        onInviteStateChangeApiInvokeParamBuilderCreate.state("inviteSuccess");
        onInviteStateChangeApiInvokeParamBuilderCreate.data(jSONObject);
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onInviteStateChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …                 .build()");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onInviteStateChange", bdpCpApiInvokeParamBuild).build());
    }

    public final void callbackOnError(ApiInvokeInfo apiInvokeInfo, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        OnInviteStateChangeApiInvokeParamBuilder onInviteStateChangeApiInvokeParamBuilderCreate = OnInviteStateChangeApiInvokeParamBuilder.create();
        onInviteStateChangeApiInvokeParamBuilderCreate.state("error");
        onInviteStateChangeApiInvokeParamBuilderCreate.data(jSONObject);
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onInviteStateChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …                 .build()");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onInviteStateChange", bdpCpApiInvokeParamBuild).build());
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCreateInvitePanelApiHandler
    public void handleApi(AbsCreateInvitePanelApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.roomId;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.roomId");
        JSONObject jSONObject = paramParser.query;
        JSONObject jSONObject2 = paramParser.extra;
        if (TextUtils.isEmpty(str)) {
            callbackInvalidparameter("roomId");
            return;
        }
        InvitePanelService invitePanelService = (InvitePanelService) this.sandboxAppApiRuntime.getAppContext().getService(InvitePanelService.class);
        if (!invitePanelService.checkSupportInvitePanel()) {
            callbackFeatureNotSupport();
        } else if (invitePanelService.isInvitePanelShowing()) {
            callbackAlreadyinvitingerror();
        } else {
            invitePanelService.showInvitePanel(str, jSONObject, jSONObject2, new OnInvitePanelCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.social.CreateInvitePanelApiHandler.handleApi.1
                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                public void onInviteClick() {
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                public void onShow() {
                    CreateInvitePanelApiHandler.this.callbackOnShow(apiInvokeInfo);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                public void onClose(int i) {
                    CreateInvitePanelApiHandler.this.callbackOnClose(apiInvokeInfo);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                public void onError(String str2) throws JSONException {
                    CreateInvitePanelApiHandler.this.callbackOnError(apiInvokeInfo, str2);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                public void onInviteFail(String str2) throws JSONException {
                    CreateInvitePanelApiHandler.this.callbackInviteFail(apiInvokeInfo, str2);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                public void onInviteSuccess(JSONObject jSONObject3) {
                    CreateInvitePanelApiHandler.this.callbackInviteSuccess(apiInvokeInfo, jSONObject3);
                }
            });
            callbackOk();
        }
    }
}
