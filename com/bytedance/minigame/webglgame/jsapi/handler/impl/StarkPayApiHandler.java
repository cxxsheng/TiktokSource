package com.bytedance.minigame.webglgame.jsapi.handler.impl;

import X.C0J87;
import X.C0J8E;
import X.C0J8M;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.UCPay;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class StarkPayApiHandler extends AbsAsyncApiHandler {
    public final IApiRuntime originApiRuntime;

    public final IApiRuntime getOriginApiRuntime() {
        return this.originApiRuntime;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(final ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        C0J8E.LIZ(this.originApiRuntime.getAppContext(), true, false, new C0J8M() { // from class: com.bytedance.minigame.webglgame.jsapi.handler.impl.StarkPayApiHandler.handleApi.1
            @Override // X.C0J8M
            public void onLoginFail(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("login be call fail :");
                sb.append(errMsg);
                BdpLogger.e("StarkPayApiHandler", StringBuilderCache.release(sb));
                this.callbackFail(errMsg, -1);
            }

            @Override // X.C0J8M
            public void onLoginSuccess(String str, String str2, String str3, String str4, Boolean bool) {
                String string = apiInvokeInfo.getJsonParams().getString("orderInfo");
                if (TextUtils.isEmpty(string)) {
                    BdpLogger.e("StarkPayApiHandler", "gamePay param not contains orderInfo");
                    this.callbackFail("gamePay param not contains orderInfo", -1);
                } else {
                    LinkedHashSet<String> linkedHashSet = UCPay.LIZ;
                    BdpAppContext appContext = this.getOriginApiRuntime().getAppContext();
                    final StarkPayApiHandler starkPayApiHandler = this;
                    UCPay.LIZ(appContext, string, new C0J87() { // from class: com.bytedance.minigame.webglgame.jsapi.handler.impl.StarkPayApiHandler$handleApi$1$onLoginSuccess$1
                        @Override // X.C0J87
                        public void onSuccess(JSONObject param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("gamePay success, param :");
                            sb.append(param);
                            BdpLogger.d("StarkPayApiHandler", StringBuilderCache.release(sb));
                            starkPayApiHandler.callbackOk(new SandboxJsonObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(param)));
                        }

                        @Override // X.C0J87
                        public void onFail(int i, String str5, String errorType) {
                            String msg = str5;
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            Intrinsics.checkNotNullParameter(errorType, "errorType");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("gamePay onFail, code :");
                            sb.append(i);
                            sb.append(",msg:");
                            sb.append(msg);
                            sb.append(",errorType :");
                            sb.append(errorType);
                            BdpLogger.e("StarkPayApiHandler", StringBuilderCache.release(sb));
                            if (StringsKt__StringsKt.contains$default((CharSequence) msg, (CharSequence) "requestGamePayment:fail", false, 2, (Object) null)) {
                                msg = StringsKt__StringsJVMKt.replace$default(msg, "requestGamePayment:fail", "", false, 4, (Object) null);
                            }
                            starkPayApiHandler.callbackFail(msg, i, i, errorType);
                        }
                    });
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StarkPayApiHandler(IApiRuntime originApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(originApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(originApiRuntime, "originApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.originApiRuntime = originApiRuntime;
    }
}
