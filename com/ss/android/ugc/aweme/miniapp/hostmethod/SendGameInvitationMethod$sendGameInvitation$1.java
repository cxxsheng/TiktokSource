package com.ss.android.ugc.aweme.miniapp.hostmethod;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SendGameInvitationMethod$sendGameInvitation$1 implements IpcBaseCallback<Boolean> {
    public final /* synthetic */ BdpHostMethodCallback LIZ;
    public final /* synthetic */ SendGameInvitationMethod LIZIZ;

    public SendGameInvitationMethod$sendGameInvitation$1(BdpHostMethodCallback bdpHostMethodCallback, SendGameInvitationMethod sendGameInvitationMethod) {
        this.LIZ = bdpHostMethodCallback;
        this.LIZIZ = sendGameInvitationMethod;
    }

    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
    public void onResponse(int i, String str, Boolean bool) {
        if (i == 100) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                this.LIZ.onResponse(BdpHostMethodResult.Builder.createOk().build());
                return;
            } else {
                this.LIZIZ.LIZ(-2, "unknown error", this.LIZ);
                return;
            }
        }
        this.LIZIZ.LIZ(-2, "ipc error", this.LIZ);
    }
}
