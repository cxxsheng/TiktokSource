package com.bytedance.bdp.app.miniapp.se.cpapi.handler.im;

import X.AbstractC1808520x3P;
import X.C1808530x3Q;
import android.app.Activity;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.im.AuthorizePrivateMessageApiHandler;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.errorcode.NetErrorUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService;
import com.bytedance.bdp.serviceapi.hostimpl.im.IAuthPrivateMsgCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.im.ImServiceHelper;
import com.tt.miniapphost.bcauth.BCAuthHelper;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AuthorizePrivateMessageApiHandler extends AbstractC1808520x3P {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizePrivateMessageApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1808520x3P
    public final void LIZ(final C1808530x3Q paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final BdpAuthPrivateMsgService bdpAuthPrivateMsgService = (BdpAuthPrivateMsgService) BdpManager.getInst().getService(BdpAuthPrivateMsgService.class);
        if (bdpAuthPrivateMsgService == null) {
            callbackFeatureNotSupport();
            return;
        }
        final Activity currentActivity = this.LIZ.getCurrentActivity();
        if (currentActivity == null) {
            callbackInternalError("activity is null.");
            return;
        }
        if (NetErrorUtil.isNetworkDisable(currentActivity, "")) {
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "network error", 21100, 1, "U").build());
            return;
        }
        final String appId = this.LIZ.getAppInfo().getAppId();
        String fullPath = ((MiniAppStatusService) this.LIZ.getService(MiniAppStatusService.class)).getCurPage();
        Intrinsics.checkNotNullExpressionValue(fullPath, "fullPath");
        final String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(fullPath, "?", (String) null, 2, (Object) null);
        final String strSubstringAfter = StringsKt__StringsKt.substringAfter(fullPath, "?", "");
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        new BCAuthHelper(context).checkBCAuthForOpenId(getApiName(), paramParser.LIZIZ, new Function1<String, Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.cpapi.handler.im.AuthorizePrivateMessageApiHandler$handleApi$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                String str2 = str;
                ImServiceHelper imServiceHelper = ImServiceHelper.INSTANCE;
                BdpAppContext context2 = this.this$0.LIZ;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                HashMap<String, String> imAuthAttMob = imServiceHelper.getImAuthAttMob(context2);
                BdpAuthPrivateMsgService bdpAuthPrivateMsgService2 = bdpAuthPrivateMsgService;
                Activity activity = currentActivity;
                String str3 = appId;
                if (str2 == null) {
                    str2 = paramParser.LIZ;
                }
                String str4 = paramParser.LIZJ;
                String str5 = strSubstringBefore$default;
                String str6 = strSubstringAfter;
                final AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler = this.this$0;
                bdpAuthPrivateMsgService2.authPrivateMsg(activity, str3, str2, imAuthAttMob, str4, str5, str6, new IAuthPrivateMsgCallback() { // from class: X.0x3O
                    @Override // com.bytedance.bdp.serviceapi.hostimpl.im.IAuthPrivateMsgCallback
                    public final void onResult(boolean z, int i, String str7, JSONObject jSONObject) {
                        if (z) {
                            authorizePrivateMessageApiHandler.callbackOk();
                        }
                        switch (i) {
                            case 20001:
                                AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler2 = authorizePrivateMessageApiHandler;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str7);
                                sb.append(", code=");
                                sb.append(i);
                                authorizePrivateMessageApiHandler2.callbackInternalError(StringBuilderCache.release(sb));
                                break;
                            case 20004:
                                AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler3 = authorizePrivateMessageApiHandler;
                                authorizePrivateMessageApiHandler3.callbackData(ApiCallbackData.Builder.createFail(authorizePrivateMessageApiHandler3.getApiName(), "not login", 10601, 96, "U").build());
                                break;
                            case 20006:
                                AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler4 = authorizePrivateMessageApiHandler;
                                authorizePrivateMessageApiHandler4.callbackData(ApiCallbackData.Builder.createFail(authorizePrivateMessageApiHandler4.getApiName(), "network error", 21100, 1, "U").build());
                                break;
                            case 20018:
                                AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler5 = authorizePrivateMessageApiHandler;
                                authorizePrivateMessageApiHandler5.callbackData(ApiCallbackData.Builder.createFail(authorizePrivateMessageApiHandler5.getApiName(), "invalid user", 21103, 4, "U").build());
                                break;
                            case 20025:
                                AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler6 = authorizePrivateMessageApiHandler;
                                authorizePrivateMessageApiHandler6.callbackData(ApiCallbackData.Builder.createFail(authorizePrivateMessageApiHandler6.getApiName(), "feature is not supported in app", 21105, 6, "D").build());
                                break;
                            case 20029:
                                AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler7 = authorizePrivateMessageApiHandler;
                                authorizePrivateMessageApiHandler7.callbackData(ApiCallbackData.Builder.createFail(authorizePrivateMessageApiHandler7.getApiName(), "guest mode", 21104, 5, "U").build());
                                break;
                            case 20034:
                                AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler8 = authorizePrivateMessageApiHandler;
                                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject(jSONObject);
                                ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(authorizePrivateMessageApiHandler8.getApiName(), "cancel", 10502, 95, "U");
                                builderCreateFail.responseData(sandboxJsonObject);
                                authorizePrivateMessageApiHandler8.callbackData(builderCreateFail.build());
                                break;
                            case 2100004:
                            case 2100006:
                                AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler9 = authorizePrivateMessageApiHandler;
                                authorizePrivateMessageApiHandler9.callbackData(ApiCallbackData.Builder.createFail(authorizePrivateMessageApiHandler9.getApiName(), String.format("server error:%s", str7), 21101, 2, "F").build());
                                break;
                            case 2100009:
                            case 2100014:
                                AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler10 = authorizePrivateMessageApiHandler;
                                String strValueOf = String.valueOf(i);
                                SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject(jSONObject);
                                ApiCallbackData.Builder builderCreateFail2 = ApiCallbackData.Builder.createFail(authorizePrivateMessageApiHandler10.getApiName(), String.format("request fail:%s, code=%s", str7, strValueOf), 21108, 9, "U");
                                builderCreateFail2.responseData(sandboxJsonObject2);
                                authorizePrivateMessageApiHandler10.callbackData(builderCreateFail2.build());
                                break;
                            default:
                                AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler11 = authorizePrivateMessageApiHandler;
                                String strValueOf2 = String.valueOf(i);
                                SandboxJsonObject sandboxJsonObject3 = new SandboxJsonObject(jSONObject);
                                ApiCallbackData.Builder builderCreateFail3 = ApiCallbackData.Builder.createFail(authorizePrivateMessageApiHandler11.getApiName(), String.format("request fail:%s, code=%s", str7, strValueOf2), 21102, 3, "D");
                                builderCreateFail3.responseData(sandboxJsonObject3);
                                authorizePrivateMessageApiHandler11.callbackData(builderCreateFail3.build());
                                break;
                        }
                    }
                });
                return Unit.INSTANCE;
            }
        }, new ALambdaS866S0100000_35(this, 100), new ALambdaS866S0100000_35(this, 101), new ALambdaS842S0100000_11(this, 213), new ALambdaS919S0100000_35(this, 95));
    }
}
