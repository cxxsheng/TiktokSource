package com.bytedance.bdp.appbase.service.protocol.route;

import X.InterfaceC473120IaB;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class RouteService extends ContextService<BdpAppContext> {
    public abstract void navigateBack(int i, InterfaceC473120IaB interfaceC473120IaB);

    public abstract void navigateTo(String str, boolean z, InterfaceC473120IaB interfaceC473120IaB);

    public abstract void reLaunch(String str, InterfaceC473120IaB interfaceC473120IaB);

    public abstract void redirectTo(String str, boolean z, InterfaceC473120IaB interfaceC473120IaB);

    public abstract void switchTab(String str, InterfaceC473120IaB interfaceC473120IaB);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouteService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
