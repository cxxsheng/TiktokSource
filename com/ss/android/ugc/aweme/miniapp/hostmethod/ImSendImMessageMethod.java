package com.ss.android.ugc.aweme.miniapp.hostmethod;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.tt.miniapphost.process.HostProcessBridge;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ImSendImMessageMethod extends BdpHostMethod {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public ImSendImMessageMethod() {
        super("aweme_sendImMessage");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams params, final BdpHostMethodCallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strOptString = params.getParams().optString(MiPushMessage.KEY_CONTENT);
        ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).sendImMessage(params.getParams().optInt("type"), params.getParams().optString("uid"), params.getParams().optString("cid"), params.getParams().optInt("msg_type"), strOptString, null, new IpcBaseCallback<String>() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.ImSendImMessageMethod.callAsync.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                if (i == 100) {
                    if (str2 != null && str2.length() != 0) {
                        callback.onResponse(this.buildFail(str2));
                    } else {
                        callback.onResponse(this.buildOk());
                    }
                }
            }
        });
    }
}
