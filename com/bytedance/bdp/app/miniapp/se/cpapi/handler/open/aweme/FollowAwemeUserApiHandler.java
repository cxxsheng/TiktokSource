package com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme;

import X.AbstractC1803070wuc;
import X.C1803080wud;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.FollowAwemeUserApiHandler;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.api.CpApiStateService;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.appbase.service.protocol.im.ImService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.bcauth.BCAuthHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FollowAwemeUserApiHandler extends AbstractC1803070wuc {
    public final CpApiStateService LIZIZ;
    public final AwemeService LIZJ;
    public final boolean LIZLLL;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void onCallbackData(ApiCallbackData apiCallbackData) {
        Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
        this.LIZIZ.changeCpApiState(getApiName(), CpApiStateService.CpApiStateType.DEFAULT);
        super.onCallbackData(apiCallbackData);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowAwemeUserApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        boolean z;
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = (CpApiStateService) this.LIZ.getService(CpApiStateService.class);
        this.LIZJ = (AwemeService) this.LIZ.getService(AwemeService.class);
        if (MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionInt() >= 3070000) {
            z = true;
        } else {
            z = false;
        }
        this.LIZLLL = z;
    }

    @Override // X.AbstractC1803070wuc
    public final void LIZ(final C1803080wud paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        CpApiStateService.CpApiStateType cpApiState = this.LIZIZ.getCpApiState(getApiName());
        CpApiStateService.CpApiStateType cpApiStateType = CpApiStateService.CpApiStateType.EXECUTING;
        if (cpApiState == cpApiStateType) {
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "previous API call not finished yet", 21101, 2, "D").build());
            this.LIZIZ.changeCpApiState(getApiName(), cpApiStateType);
            return;
        }
        this.LIZIZ.changeCpApiState(getApiName(), cpApiStateType);
        if (!this.LIZJ.hasAwemeDepend()) {
            callbackFeatureNotSupport();
            return;
        }
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        new BCAuthHelper(context).checkBCAuthForUidWithSuffixBackup(getApiName(), paramParser.LIZ, new Function4<String, String, Boolean, String, Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.FollowAwemeUserApiHandler$handleApi$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Boolean bool, String str3) {
                final String str4;
                String uid = str;
                String secUid = str2;
                bool.booleanValue();
                final String str5 = str3;
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                final FollowAwemeUserApiHandler followAwemeUserApiHandler = this.this$0;
                if (followAwemeUserApiHandler.LIZLLL) {
                    str4 = paramParser.LIZIZ;
                } else {
                    str4 = null;
                }
                final String str6 = paramParser.LIZ;
                if (!followAwemeUserApiHandler.LIZJ.hasLogin()) {
                    followAwemeUserApiHandler.callbackHostNotLoginError();
                } else {
                    Activity currentActivity = followAwemeUserApiHandler.LIZ.getCurrentActivity();
                    if (currentActivity == null) {
                        followAwemeUserApiHandler.callbackInternalError("activity is null");
                    } else {
                        ((AwemeService) followAwemeUserApiHandler.LIZ.getService(AwemeService.class)).followAwemeAccountDirectly(currentActivity, uid, secUid, new FollowAwemeCallback() { // from class: X.0wuf
                            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback
                            public final void onFollowAwemeResult(Boolean bool2) {
                                int i;
                                FollowAwemeUserApiHandler followAwemeUserApiHandler2 = followAwemeUserApiHandler;
                                C1803090wue c1803090wue = new C1803090wue();
                                c1803090wue.LIZ.put("followed", bool2);
                                followAwemeUserApiHandler2.callbackOk(c1803090wue.LIZ);
                                if (Intrinsics.areEqual("authorizePrivateMessage", str4) && !TextUtils.isEmpty(str5) && (bool2 == null || !bool2.booleanValue())) {
                                    ImService imService = (ImService) followAwemeUserApiHandler.LIZ.getService(ImService.class);
                                    String appId = followAwemeUserApiHandler.LIZ.getAppInfo().getAppId();
                                    String str7 = "";
                                    if (appId == null) {
                                        appId = "";
                                    }
                                    String str8 = str5;
                                    if (str8 != null) {
                                        str7 = str8;
                                    }
                                    i = 1;
                                    imService.openAuthorizePrivateMessageSchema(appId, str7, "mp_follow_account", 1);
                                } else {
                                    i = 0;
                                }
                                if (bool2 == null || !bool2.booleanValue()) {
                                    JsRuntimeService jsRuntimeService = (JsRuntimeService) followAwemeUserApiHandler.LIZ.getService(JsRuntimeService.class);
                                    C1803110wug c1803110wug = new C1803110wug();
                                    c1803110wug.LIZ.put("awemeId", str6);
                                    c1803110wug.LIZ.put("hasCallPrivateMessageView", Integer.valueOf(i));
                                    jsRuntimeService.sendMsgToJsCore("onFollowAwemeUserSuccess", new BdpCpApiInvokeParam(c1803110wug.LIZ).toJson().toString());
                                }
                            }

                            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback
                            public final void onFailure(int i, String str7) {
                                if (i != -6) {
                                    if (i != -4) {
                                        FollowAwemeUserApiHandler followAwemeUserApiHandler2 = followAwemeUserApiHandler;
                                        followAwemeUserApiHandler2.callbackData(ApiCallbackData.Builder.createFail(followAwemeUserApiHandler2.getApiName(), "following request failed", 21102, 3, "F").build());
                                        return;
                                    } else {
                                        followAwemeUserApiHandler.callbackFailCancel();
                                        return;
                                    }
                                }
                                FollowAwemeUserApiHandler followAwemeUserApiHandler3 = followAwemeUserApiHandler;
                                followAwemeUserApiHandler3.callbackData(ApiCallbackData.Builder.createFail(followAwemeUserApiHandler3.getApiName(), "popup reaches limit", 21105, 6, "D").build());
                            }
                        });
                    }
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS866S0100000_35(this, 105), new ALambdaS919S0100000_35(this, 98), new ALambdaS866S0100000_35(this, 106), new ALambdaS866S0100000_35(this, 107), new ALambdaS842S0100000_11(this, 217), new ALambdaS919S0100000_35(this, 99));
    }
}
