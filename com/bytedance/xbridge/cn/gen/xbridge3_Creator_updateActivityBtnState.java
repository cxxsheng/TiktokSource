package com.bytedance.xbridge.cn.gen;

import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import defpackage.y1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes37.dex */
public class xbridge3_Creator_updateActivityBtnState {
    public static IDLXBridgeMethod create() {
        return new y1() { // from class: X.14Wb
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                long jLongValue;
                InterfaceC20319714Wa params = (InterfaceC20319714Wa) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    String activityName = params.getActivityName();
                    MutableLiveData<Integer> mutableLiveData = C20319914Wc.LIZ.get(activityName);
                    if (mutableLiveData != null) {
                        mutableLiveData.setValue(Integer.valueOf(params.getState().intValue()));
                    }
                    String btnText = params.getBtnText();
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(params.getNowTimestamp());
                    if (longOrNull != null) {
                        jLongValue = longOrNull.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    C20319914Wc.LIZIZ.put(activityName, new C20320114We(btnText, jLongValue));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C14WY.class), null, 2, null);
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handle success, activityName=");
                    sb.append(params.getActivityName());
                    sb.append(", state=");
                    sb.append(params.getState());
                    sb.append(", text=");
                    sb.append(params.getBtnText());
                    sb.append(", nowTimestamp=");
                    sb.append(params.getNowTimestamp());
                    campaignLogger.d("UpdateActivityBtnStateMethod", StringBuilderCache.release(sb));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.con38.js.upd10", "h", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handle failed, msg: ");
                    sb2.append(e.getMessage());
                    campaignLogger2.d("UpdateActivityBtnStateMethod", StringBuilderCache.release(sb2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }
}
