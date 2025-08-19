package com.tt.miniapp.permission.jointauth;

import android.view.View;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class JointAuthorizeService extends ContextService<BdpAppContext> {
    public abstract void authorizeJointAuth(boolean z);

    public abstract View createJointAuthAppView();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JointAuthorizeService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
