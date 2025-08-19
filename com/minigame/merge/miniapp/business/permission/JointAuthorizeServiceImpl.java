package com.minigame.merge.miniapp.business.permission;

import android.view.View;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.permission.jointauth.JointAuthorizeService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class JointAuthorizeServiceImpl extends JointAuthorizeService {
    @Override // com.tt.miniapp.permission.jointauth.JointAuthorizeService
    public void authorizeJointAuth(boolean z) {
    }

    @Override // com.tt.miniapp.permission.jointauth.JointAuthorizeService
    public View createJointAuthAppView() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JointAuthorizeServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
    }
}
