package com.bytedance.xbridge.cn.gen;

import X.AbstractC1493570orQ;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_luckycatShowFeedCardLoginGuide {
    public static IDLXBridgeMethod create() {
        return new AbstractC1493570orQ() { // from class: X.0orV
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1493580orR params = (InterfaceC1493580orR) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (AccountProxyService.userService().isLogin()) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1493590orS.class);
                    ((InterfaceC1493590orS) xBaseModelCreateXModel).setStatus("loggedIn");
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    ALog.i("LuckycatShowFeedCardLoginGuideMethod", "account is already loggedIn, directly return status = loggedIn.");
                    return;
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "currentActivity is null", null, 4, null);
                    ALog.i("LuckycatShowFeedCardLoginGuideMethod", "currentActivity is null.");
                    return;
                }
                String loginTitle = params.getLoginTitle();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loginTitle = ");
                sb.append(loginTitle);
                ALog.i("LuckycatShowFeedCardLoginGuideMethod", StringBuilderCache.release(sb));
                Bundle bundle = new Bundle();
                bundle.putString("login_title", loginTitle);
                bundle.putString("loginDesc", loginTitle);
                bundle.putBoolean("show_half_page", true);
                AccountProxyService.showLogin(currentActivity, "homepage_hot", "feed_newbie_redpacket_open", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0orU
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        CompletionBlock<InterfaceC1493590orS> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1493590orS.class);
                        ((InterfaceC1493590orS) xBaseModelCreateXModel2).setStatus("loggedIn");
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                        ALog.i("LuckycatShowFeedCardLoginGuideMethod", "account is loggedIn, status = loggedIn.");
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultCancelled(Bundle bundle2) {
                        CompletionBlock<InterfaceC1493590orS> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1493590orS.class);
                        ((InterfaceC1493590orS) xBaseModelCreateXModel2).setStatus("cancelled");
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                        ALog.i("LuckycatShowFeedCardLoginGuideMethod", "account is cancelled, status = cancelled.");
                    }
                });
            }
        };
    }
}
