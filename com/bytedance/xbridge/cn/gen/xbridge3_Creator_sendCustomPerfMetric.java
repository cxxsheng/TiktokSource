package com.bytedance.xbridge.cn.gen;

import X.AbstractC519000KGx;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.LoadStage;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.salamander.anniex.SLEndToEndStage;
import com.bytedance.salamander.anniex.SLEndToEndStatus;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public class xbridge3_Creator_sendCustomPerfMetric {
    public static IDLXBridgeMethod create() {
        return new AbstractC519000KGx() { // from class: X.0qFA
            {
                C1505900pBJ.LIZ(C1546730qFA.class, new C1505910pBK(InterfaceC519010KGy.class, InterfaceC519020KGz.class));
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                BulletContext bulletContext;
                IBulletContainer iBulletContainer;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                if (contextProviderFactory != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null) {
                    bulletContext = iBulletContainer.getBulletContext();
                } else {
                    bulletContext = null;
                }
                IContainer iContainerLJ = C1534960pwB.LJ(bridgeContext);
                if (iContainerLJ != null) {
                    MonitorManager monitorManager = MonitorManager.LIZ;
                    String bid = iContainerLJ.getBid();
                    String containerId = iContainerLJ.getContainerId();
                    monitorManager.getClass();
                    MonitorManager.LJJJLIIL(bid, containerId);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC519020KGz.class)), null, 2, null);
                    return;
                }
                if (bulletContext != null) {
                    String sessionId = bulletContext.getSessionId();
                    if (sessionId != null) {
                        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
                        SLEndToEndStage sLEndToEndStage = SLEndToEndStage.DataUpdate;
                        SLEndToEndStatus sLEndToEndStatus = SLEndToEndStatus.Success;
                        sLMonitorCompat.getClass();
                        SLMonitorCompat.LIZIZ(sessionId, sLEndToEndStage, sLEndToEndStatus, null, null);
                    }
                    BulletContainerContext containerContext = bulletContext.getContainerContext();
                    containerContext.getClass();
                    containerContext.LJIILLIIL = "update";
                    C1546750qFC monitorContext = bulletContext.getMonitorContext();
                    LoadStage loadStage = LoadStage.UPDATE;
                    monitorContext.getClass();
                    Intrinsics.checkNotNullParameter(loadStage, "<set-?>");
                    monitorContext.LJFF = loadStage;
                    C1546750qFC monitorContext2 = bulletContext.getMonitorContext();
                    monitorContext2.getClass();
                    monitorContext2.LJI = "data_update";
                    C1546710qF8.LJ(bulletContext, "update");
                    C1546710qF8.LJFF(bulletContext);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC519020KGz.class)), null, 2, null);
            }
        };
    }
}
