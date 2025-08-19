package com.ss.android.ugc.aweme.miniapp.hostmethod;

import androidx.core.content.ContextCompat;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CheckContactsPermissionMethod extends BdpHostMethod {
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

    public CheckContactsPermissionMethod() {
        super("aweme_checkContactsPermission");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams params, BdpHostMethodCallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (ContextCompat.checkSelfPermission(params.getActivity(), "android.permission.READ_CONTACTS") == 0) {
            callback.onResponse(buildOk());
        } else {
            callback.onResponse(buildFail("尚未授权"));
        }
    }
}
