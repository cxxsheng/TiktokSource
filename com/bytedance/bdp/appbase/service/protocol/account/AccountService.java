package com.bytedance.bdp.appbase.service.protocol.account;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AccountService extends ContextService<BdpAppContext> {
    public abstract void authorizeUserInfoPermission(SimpleDataFetchListener<String> simpleDataFetchListener);

    public abstract HostAppUserInfo getHostAppUserInfoFromMainProcess();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
