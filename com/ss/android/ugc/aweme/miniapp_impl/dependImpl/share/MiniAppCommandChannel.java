package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share;

import X.AbstractC20673315oG;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.CommonCommandChannel;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class MiniAppCommandChannel extends CommonCommandChannel {
    public final String b;
    public final String c;
    public final String d;
    public final OnMicroShareEventListener e;

    public static final class a {
    }

    @Override // com.ss.android.ugc.aweme.share.CommonCommandChannel
    public final int LJIJ() {
        return 34;
    }

    @Override // com.ss.android.ugc.aweme.share.CommonCommandChannel
    public final String LJIIIIZZ() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.share.CommonCommandChannel
    public final String LJIILJJIL() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.share.CommonCommandChannel
    public final String LJIIZILJ() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.share.CommonCommandChannel
    public final void LJIILL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("share_method", "token");
        this.e.onCancel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    @Override // com.ss.android.ugc.aweme.share.CommonCommandChannel
    public final void LJIILLIIL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("share_method", "token");
        this.e.onSuccess(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    @Override // com.ss.android.ugc.aweme.share.CommonCommandChannel, com.ss.android.ugc.aweme.sharer.ext.CommandWrapperChannel
    public final void LJ(final Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.MiniAppCommandChannel$shareByCommand$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final AwemeIpcProvider awemeIpcProvider = (AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class);
                MiniAppCommandChannel miniAppCommandChannel = this.a;
                String str = miniAppCommandChannel.d;
                miniAppCommandChannel.getClass();
                final MiniAppCommandChannel miniAppCommandChannel2 = this.a;
                String str2 = miniAppCommandChannel2.b;
                final Context context2 = context;
                awemeIpcProvider.getTokenCommand(str, 34, str2, new IpcBaseCallback<Bundle>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.MiniAppCommandChannel$shareByCommand$1.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str3, Bundle bundle) {
                        if (i == 100) {
                            if (bundle != null) {
                                bundle.getString(MiPushCommandMessage.KEY_COMMAND);
                                String string = bundle.getString("commandV2");
                                String string2 = bundle.getString("template");
                                if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
                                    Intrinsics.checkNotNull(string2);
                                    final String strReplace$default = StringsKt__StringsJVMKt.replace$default(string2, "{0}", miniAppCommandChannel2.c, false, 4, (Object) null);
                                    ShareProxyService.extService().LJJIII(context2, strReplace$default, null);
                                    AwemeIpcProvider awemeIpcProvider2 = awemeIpcProvider;
                                    String strKey = miniAppCommandChannel2.a.key();
                                    final MiniAppCommandChannel miniAppCommandChannel3 = miniAppCommandChannel2;
                                    final Context context3 = context2;
                                    awemeIpcProvider2.getChannelMsg(strKey, new IpcBaseCallback<String>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.MiniAppCommandChannel$shareByCommand$1$1$onResponse$1
                                        @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                                        public void onResponse(int i2, String str4, final String str5) {
                                            if (i2 == 100) {
                                                final Context context4 = context3;
                                                final MiniAppCommandChannel miniAppCommandChannel4 = miniAppCommandChannel3;
                                                final String str6 = strReplace$default;
                                                BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.MiniAppCommandChannel$shareByCommand$1$1$onResponse$1$onResponse$1
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
                                                        Context context5 = context4;
                                                        String strKey2 = miniAppCommandChannel4.a.key();
                                                        String str7 = str5;
                                                        if (str7 == null) {
                                                            str7 = "";
                                                        }
                                                        iShareUtilServiceLJJJLIIL.LJJIJIIJI(context5, strKey2, str7, str6, R.string.__res_0x7f118035, R.string.__res_0x7f118034, new ALambdaS873S0100000_42(miniAppCommandChannel4, 401), new ALambdaS873S0100000_42(miniAppCommandChannel4, 402));
                                                    }
                                                });
                                                return;
                                            }
                                            miniAppCommandChannel3.e.onFail(null);
                                        }
                                    });
                                    ShareExtService shareExtServiceExtService = ShareProxyService.extService();
                                    Context context4 = context2;
                                    Intrinsics.checkNotNull(string);
                                    shareExtServiceExtService.markLocalCommand(context4, string);
                                    return;
                                }
                                miniAppCommandChannel2.e.onFail(null);
                                return;
                            }
                            return;
                        }
                        if (i != 103) {
                            return;
                        }
                        miniAppCommandChannel2.e.onFail(null);
                    }
                });
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppCommandChannel(IntentChannel channel, String appId, String appName, String schema, OnMicroShareEventListener callback) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = appId;
        this.c = appName;
        this.d = schema;
        this.e = callback;
    }
}
