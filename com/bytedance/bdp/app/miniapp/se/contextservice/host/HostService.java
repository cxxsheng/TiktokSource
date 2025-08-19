package com.bytedance.bdp.app.miniapp.se.contextservice.host;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class HostService extends ContextService<BdpAppContext> {

    public interface HostAppLoginListener {
        void onLoginFail(String str);

        void onLoginSuccess(BdpUserInfo bdpUserInfo);

        void onLoginUnSupport();

        void onLoginWhenBackground();
    }

    public abstract void loginHostApp(HostAppLoginListener hostAppLoginListener);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
