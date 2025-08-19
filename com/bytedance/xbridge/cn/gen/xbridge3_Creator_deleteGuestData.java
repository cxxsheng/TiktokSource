package com.bytedance.xbridge.cn.gen;

import X.C0KDD;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.ALambdaS332S0300000_12;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_deleteGuestData {
    public static IDLXBridgeMethod create() {
        return new C0KDD() { // from class: X.0KFF
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = ActivityStack.getResumedActivity();
                }
                C0KDE c0kde = (C0KDE) XBridgeResultModelArguments.INSTANCE.createModel(C0KDE.class);
                if (ownerActivity == null) {
                    c0kde.setBusinessCode(-1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, c0kde, null, 2, null);
                    return;
                }
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(ownerActivity);
                duxAlertDialogBuilder.title("是否删除未登录时产生的数据");
                duxAlertDialogBuilder.message("点击确认，重启抖音后生效");
                duxAlertDialogBuilder.positiveButton("确认", new ALambdaS332S0300000_12(c0kde, (C0KDE) callback, (CompletionBlock<C0KDE>) ownerActivity, (Activity) 11));
                duxAlertDialogBuilder.negativeButton("取消", new ALambdaS588S0200000_12(c0kde, (C0KDE) callback, (CompletionBlock<C0KDE>) 34));
                duxAlertDialogBuilder.cancelable(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
            }
        };
    }
}
