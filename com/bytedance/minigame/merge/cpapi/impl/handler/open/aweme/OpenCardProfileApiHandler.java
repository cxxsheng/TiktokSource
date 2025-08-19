package com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.OnProfileCardOpenCallback;
import com.bytedance.bdp.appbase.base.event.BdpAppEventHelper;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.EProjectViewService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOpenCardProfileApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class OpenCardProfileApiHandler extends AbsOpenCardProfileApiHandler {
    public boolean isShowing;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenCardProfileApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOpenCardProfileApiHandler
    public void handleApi(AbsOpenCardProfileApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (((AwemeService) getContext().getService(AwemeService.class)).hasAwemeDepend() && getContext().getAppInfo().isGame()) {
            if (TextUtils.isEmpty(paramParser.secUid)) {
                callbackInvaliduid();
                return;
            }
            if (this.isShowing) {
                callbackHasopenedsameprofile();
                return;
            }
            Activity currentActivity = getContext().getCurrentActivity();
            if (currentActivity == null) {
                callbackInternalError("activity is null");
                return;
            }
            JSONObject jSONObject = new JSONObject();
            BdpAppEventHelper.combineCommonParamsToJson(getContext().getAppInfo().getSchemeInfo(), getContext().getAppInfo().getMetaInfo(), jSONObject);
            jSONObject.put("launch_from", "minigame");
            AwemeService awemeService = (AwemeService) getContext().getService(AwemeService.class);
            String str = paramParser.secUid;
            if (str == null) {
                str = "";
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "extra.toString()");
            awemeService.openCardProfilePanel(currentActivity, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new OnProfileCardOpenCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.OpenCardProfileApiHandler.handleApi.1
                @Override // com.byted.mgl.merge.service.api.aweme.OnProfileCardOpenCallback
                public void onClose() {
                    OpenCardProfileApiHandler openCardProfileApiHandler = OpenCardProfileApiHandler.this;
                    openCardProfileApiHandler.isShowing = false;
                    ((EProjectViewService) openCardProfileApiHandler.getContext().getService(EProjectViewService.class)).onProfileCardClose("");
                }

                @Override // com.byted.mgl.merge.service.api.aweme.OnProfileCardOpenCallback
                public void onShow() {
                    OpenCardProfileApiHandler openCardProfileApiHandler = OpenCardProfileApiHandler.this;
                    openCardProfileApiHandler.isShowing = true;
                    openCardProfileApiHandler.callbackOk();
                    ((EProjectViewService) OpenCardProfileApiHandler.this.getContext().getService(EProjectViewService.class)).onProfileCardOpen("");
                }
            });
            return;
        }
        callbackFeatureNotSupport();
    }
}
