package com.bytedance.xbridge.cn.gen;

import X.C0K9N;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public class xbridge3_Creator_requestCoinConfig {
    public static IDLXBridgeMethod create() {
        return new C0K9N() { // from class: X.0K9Q
            public long d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                String str = "requestCoinConfig";
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    if (this.d + PageSessionHandleDelay.DEFAULT > System.currentTimeMillis()) {
                        CampaignLogger.INSTANCE.i("requestCoinConfig", "requestCoinConfig: already request");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -2, "requestCoinConfig: already request", null, 4, null);
                        return;
                    }
                    this.d = System.currentTimeMillis();
                    Task.delay(1000L).continueWith(new Continuation() { // from class: X.0KpO
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            KproPopupRequestManager.LIZ().doAwemeSettingRequest(true, null, false, false, true, "", "", "", "", "", "", null, false, false);
                            return Unit.INSTANCE;
                        }
                    });
                    CampaignLogger.INSTANCE.i("requestCoinConfig", "requestCoinConfig success");
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0K9M.class));
                    ((C0K9M) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.js.req22", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestCoinConfig fail, error = ");
                    sb.append(e);
                    campaignLogger.e("requestCoinConfig", StringBuilderCache.release(sb));
                    String message = e.getMessage();
                    if (message != null) {
                        str = message;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, str, null, 4, null);
                }
            }
        };
    }
}
