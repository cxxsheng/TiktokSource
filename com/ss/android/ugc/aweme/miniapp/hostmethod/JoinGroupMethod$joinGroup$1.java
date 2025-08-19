package com.ss.android.ugc.aweme.miniapp.hostmethod;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class JoinGroupMethod$joinGroup$1 implements IpcBaseCallback<JSONObject> {
    public final /* synthetic */ BdpHostMethodParams LIZ;
    public final /* synthetic */ JoinGroupMethod LIZIZ;
    public final /* synthetic */ BdpHostMethodCallback LIZJ;
    public final /* synthetic */ String LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070 A[PHI: r3
      0x0070: PHI (r3v1 int) = (r3v0 int), (r3v3 int) binds: [B:17:0x0062, B:19:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResponse(int r6, java.lang.String r7, org.json.JSONObject r8) {
        /*
            r5 = this;
            r0 = 100
            r3 = -2
            if (r6 != r0) goto L78
            java.lang.String r1 = "err_code"
            r2 = 0
            if (r8 == 0) goto L60
            int r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r8, r1)
            if (r0 != 0) goto L60
            com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams r0 = r5.LIZ
            org.json.JSONObject r1 = r0.getParams()
            java.lang.String r0 = "isHalfPage"
            boolean r4 = r1.optBoolean(r0, r2)
            java.lang.String r0 = "schema"
            java.lang.String r3 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r8, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L40
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService> r0 = com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r2 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService r2 = (com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService) r2
            if (r2 != 0) goto L41
            com.ss.android.ugc.aweme.miniapp.hostmethod.JoinGroupMethod r3 = r5.LIZIZ
            java.lang.String r2 = "host not support"
            com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback r1 = r5.LIZJ
            r0 = -3
            r3.LIZ(r0, r2, r1)
        L40:
            return
        L41:
            com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams r0 = r5.LIZ
            android.app.Activity r1 = r0.getActivity()
            java.lang.String r0 = "getActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = r5.LIZLLL
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r2.joinGroup(r1, r0, r4, r3)
            com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback r1 = r5.LIZJ
            com.ss.android.ugc.aweme.miniapp.hostmethod.JoinGroupMethod r0 = r5.LIZIZ
            com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult r0 = r0.buildOk()
            r1.onResponse(r0)
            return
        L60:
            com.ss.android.ugc.aweme.miniapp.hostmethod.JoinGroupMethod r2 = r5.LIZIZ
            if (r8 == 0) goto L70
            int r3 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r8, r1)
            java.lang.String r0 = "err_msg"
            java.lang.String r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r8, r0)
            if (r1 != 0) goto L72
        L70:
            java.lang.String r1 = "invoke error"
        L72:
            com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback r0 = r5.LIZJ
            r2.LIZ(r3, r1, r0)
            return
        L78:
            com.ss.android.ugc.aweme.miniapp.hostmethod.JoinGroupMethod r2 = r5.LIZIZ
            java.lang.String r1 = "ipc error"
            com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback r0 = r5.LIZJ
            r2.LIZ(r3, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.hostmethod.JoinGroupMethod$joinGroup$1.onResponse(int, java.lang.String, org.json.JSONObject):void");
    }

    public JoinGroupMethod$joinGroup$1(BdpHostMethodCallback bdpHostMethodCallback, BdpHostMethodParams bdpHostMethodParams, JoinGroupMethod joinGroupMethod, String str) {
        this.LIZ = bdpHostMethodParams;
        this.LIZIZ = joinGroupMethod;
        this.LIZJ = bdpHostMethodCallback;
        this.LIZLLL = str;
    }
}
