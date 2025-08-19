package com.bytedance.bdp.app.miniapp.se.business.host;

import X.C0JJ2;
import X.InterfaceC487050Iwe;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class HostServiceImpl extends HostService {
    public static final C0JJ2 Companion = new Object() { // from class: X.0JJ2
    };
    public final ConcurrentLinkedQueue<HostService.HostAppLoginListener> hostAppLoginListeners;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.hostAppLoginListeners.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.hostAppLoginListeners = new ConcurrentLinkedQueue<>();
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService
    public void loginHostApp(HostService.HostAppLoginListener hostAppLoginListener) {
        Intrinsics.checkNotNullParameter(hostAppLoginListener, "hostAppLoginListener");
        if (this.hostAppLoginListeners.isEmpty()) {
            this.hostAppLoginListeners.add(hostAppLoginListener);
            ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestLoginHostClient(new InterfaceC487050Iwe() { // from class: X.0JIz
                @Override // X.InterfaceC487050Iwe
                public final void LIZJ() {
                    BdpLogger.d("HostServiceImpl", "onTriggerHostClientLogin");
                }

                @Override // X.InterfaceC487050Iwe
                public final void onLoginUnSupport() {
                    Iterator<HostService.HostAppLoginListener> it = this.LIZ.hostAppLoginListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onLoginUnSupport();
                    }
                    this.LIZ.hostAppLoginListeners.clear();
                }

                @Override // X.InterfaceC487050Iwe
                public final void onLoginWhenBackground() {
                    Iterator<HostService.HostAppLoginListener> it = this.LIZ.hostAppLoginListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onLoginWhenBackground();
                    }
                    this.LIZ.hostAppLoginListeners.clear();
                }

                @Override // X.InterfaceC487050Iwe
                public final void onLoginFail(String str) {
                    if (str == null) {
                        str = "host login fail";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("login fail reason: ");
                    sb.append(str);
                    BdpLogger.i("HostServiceImpl", StringBuilderCache.release(sb));
                    Iterator<HostService.HostAppLoginListener> it = this.LIZ.hostAppLoginListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onLoginFail(str);
                    }
                    this.LIZ.hostAppLoginListeners.clear();
                }

                @Override // X.InterfaceC487050Iwe
                public final void onLoginSuccess(BdpUserInfo userInfo) {
                    Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                    Iterator<HostService.HostAppLoginListener> it = this.LIZ.hostAppLoginListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onLoginSuccess(userInfo);
                    }
                    this.LIZ.hostAppLoginListeners.clear();
                }
            }, null, null);
        } else {
            this.hostAppLoginListeners.add(hostAppLoginListener);
        }
    }
}
