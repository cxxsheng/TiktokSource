package com.bytedance.xbridge.cn.gen;

import X.AbstractC817880Vvz;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.provider.Telephony;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class xbridge3_Creator_account_sendSms {
    public static IDLXBridgeMethod create() {
        return new AbstractC817880Vvz() { // from class: X.0Vvy
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock completionBlock) throws JSONException {
                InterfaceC817890Vw0 interfaceC817890Vw0 = (InterfaceC817890Vw0) xBaseParamModel;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Activity ownerActivity = iBDXBridgeContext.getOwnerActivity();
                if (ownerActivity != null) {
                    String phoneNumber = interfaceC817890Vw0.getPhoneNumber();
                    String content = interfaceC817890Vw0.getContent();
                    Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse(String.format("smsto:%s", phoneNumber)));
                    intent.putExtra("sms_body", content);
                    String defaultSmsPackage = Telephony.Sms.getDefaultSmsPackage(ownerActivity);
                    if (!TextUtils.isEmpty(defaultSmsPackage)) {
                        intent.setPackage(defaultSmsPackage);
                    }
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ownerActivity, intent);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.ut.Utils", "sendSms", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC817900Vw1.class), null, 2, null);
                String str = this.a;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("phoneNumber", interfaceC817890Vw0.getPhoneNumber());
                jSONObject.put(MiPushMessage.KEY_CONTENT, interfaceC817890Vw0.getContent());
                C804270Va2.LIZIZ(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null, jCurrentTimeMillis2, null, null, 116);
            }
        };
    }
}
