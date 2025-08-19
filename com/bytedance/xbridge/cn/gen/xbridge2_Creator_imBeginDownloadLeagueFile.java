package com.bytedance.xbridge.cn.gen;

import X.AbstractC20857916cw;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.filescan.FileDownloadAndScanActivity;
import com.ss.android.ugc.aweme.im.filescan.model.EnterFileDownloadAndScanParams;
import com.ss.android.ugc.aweme.im.filescan.setting.ImDownloadAndViewDocEnable;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class xbridge2_Creator_imBeginDownloadLeagueFile {
    public static IDLXBridgeMethod create() {
        return new AbstractC20857916cw() { // from class: X.16cv
            public long d;

            public final void LIZJ(final Activity activity, String str) {
                TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.16cy
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String b = "暂不支持下载该文件";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1745020vOz.LJIIIIZZ(activity, this.b, 0, 12);
                    }
                });
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC20858016cx params = (InterfaceC20858016cx) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                this.d = System.currentTimeMillis();
                Activity topActivity = ActivityStack.getTopActivity();
                try {
                    if (topActivity == null) {
                        IMLog.i("activity not found");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity not found", null, 4, null);
                        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "activity not found", null);
                        return;
                    }
                    if (!((Boolean) ImDownloadAndViewDocEnable.LIZ.getValue()).booleanValue()) {
                        LIZJ(topActivity, "暂不支持下载该文件");
                        IMLog.i("setting is off");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "setting is off", null, 4, null);
                        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "setting is off", null);
                        return;
                    }
                    if (TextUtils.isEmpty(params.getUri())) {
                        LIZJ(topActivity, "暂不支持下载该文件");
                        IMLog.i("uri not found");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "uri not found", null, 4, null);
                        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "uri not found", null);
                        return;
                    }
                    if (TextUtils.isEmpty(params.getUrl())) {
                        LIZJ(topActivity, "暂不支持下载该文件");
                        IMLog.i("url not found");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "url not found", null, 4, null);
                        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "url not found", null);
                        return;
                    }
                    if (TextUtils.isEmpty(params.getFileName())) {
                        LIZJ(topActivity, "暂不支持下载该文件");
                        IMLog.i("fileName not found");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "fileName not found", null, 4, null);
                        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "fileName not found", null);
                        return;
                    }
                    if (TextUtils.isEmpty(params.getFileType())) {
                        LIZJ(topActivity, "暂不支持下载该文件");
                        IMLog.i("fileType not found");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "fileType not found", null, 4, null);
                        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "fileType not found", null);
                        return;
                    }
                    if (TextUtils.isEmpty(params.getFileSize())) {
                        LIZJ(topActivity, "暂不支持下载该文件");
                        IMLog.i("fileSize not found");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "fileSize not found", null, 4, null);
                        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "fileSize not found", null);
                        return;
                    }
                    EnterFileDownloadAndScanParams enterFileDownloadAndScanParams = new EnterFileDownloadAndScanParams(params.getUri(), params.getUrl(), params.getFileName(), params.getFileType(), params.getFileSize(), params.getIconUrl());
                    Intent intent = new Intent(topActivity, (Class<?>) FileDownloadAndScanActivity.class);
                    intent.putExtra("input_data", enterFileDownloadAndScanParams);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(topActivity, intent);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (InterfaceC20858216cz) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC20858216cz.class)), null, 2, null);
                    C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), null, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.br.imb13", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    if (topActivity != null) {
                        LIZJ(topActivity, "暂不支持下载该文件");
                    }
                    C559630LqQ.LJI(th, false, false, 14);
                    C553401yz.LIZ(2, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), th.getMessage(), null);
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
