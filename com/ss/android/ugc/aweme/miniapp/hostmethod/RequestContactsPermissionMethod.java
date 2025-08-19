package com.ss.android.ugc.aweme.miniapp.hostmethod;

import androidx.core.content.ContextCompat;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppHostDependHelper;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnPermissionResultListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RequestContactsPermissionMethod extends BdpHostMethod {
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

    public RequestContactsPermissionMethod() {
        super("aweme_requestContactsPermission");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.miniapp.hostmethod.RequestContactsPermissionMethod$callAsync$1] */
    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams params, final BdpHostMethodCallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (ContextCompat.checkSelfPermission(params.getActivity(), "android.permission.READ_CONTACTS") == 0) {
            callback.onResponse(buildOk());
        } else {
            MiniAppHostDependHelper.LIZ(params.getActivity(), new OnPermissionResultListener() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.RequestContactsPermissionMethod.callAsync.1
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnPermissionResultListener
                public final void onPermissionResult(boolean z) {
                    RequestContactsPermissionMethod requestContactsPermissionMethod = RequestContactsPermissionMethod.this;
                    BdpHostMethodCallback bdpHostMethodCallback = callback;
                    if (z) {
                        bdpHostMethodCallback.onResponse(requestContactsPermissionMethod.buildOk());
                    } else {
                        bdpHostMethodCallback.onResponse(requestContactsPermissionMethod.buildFail("拒绝授权"));
                    }
                }
            });
        }
    }
}
