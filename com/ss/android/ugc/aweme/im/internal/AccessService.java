package com.ss.android.ugc.aweme.im.internal;

import X.C1730050v0q;
import X.C1737550vCw;
import X.C1754050vdY;
import X.C20434714qs;
import X.C559630LqQ;
import Y.ACallableS421S0100000_34;
import Y.ARunnableS160S0000000_34;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.core.AwemeImManager;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ImplService;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.DmtSameLogicProxy;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AccessService implements IAccessService {
    public static volatile AccessService LIZ;

    public static AccessService LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (AccessService.class) {
                if (LIZ == null) {
                    LIZ = new AccessService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IAccessService
    public final void LJII() {
        WsDependImpl wsDependImpl = WsDependImpl.a;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IAccessService
    public final ImplService LIZ() {
        ImplService implServiceInst = ImplService.inst();
        Intrinsics.checkNotNullExpressionValue(implServiceInst, "getImpl(...)");
        return implServiceInst;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IAccessService
    public final boolean LJFF() {
        ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
        return ClientBridgeImpl.LJII.get();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IAccessService
    public final DmtSameLogicProxy getDmtSameLogicProxy() {
        return AwemeImManager.instance().getProxy().getDmtSameLogicProxy();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IAccessService
    public final IIMMainProxy getProxy() {
        IIMMainProxy proxy = AwemeImManager.instance().getProxy();
        Intrinsics.checkNotNullExpressionValue(proxy, "getProxy(...)");
        return proxy;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IAccessService
    public final void LIZJ() {
        AwemeImManager.instance().getClass();
        ImTask.callInBackground("AwemeImManager_lazyFetch", new ACallableS421S0100000_34(new ARunnableS160S0000000_34(0), 40));
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IAccessService
    public final boolean LIZLLL() {
        AwemeImManager awemeImManagerInstance = AwemeImManager.instance();
        if (awemeImManagerInstance.LIZJ == null) {
            awemeImManagerInstance.LIZJ = C1754050vdY.LJ().LJIIIIZZ();
        }
        return !awemeImManagerInstance.LIZJ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IAccessService
    public final void LJI() {
        AwemeImManager.instance().getClass();
        C1730050v0q.LIZ().getClass();
        C20434714qs.a.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IAccessService
    public final boolean LIZIZ(C1737550vCw observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
        if (!ClientBridgeImpl.LIZIZ) {
            ((Set) ClientBridgeImpl.LIZJ.getValue()).add(observer);
        }
        return ClientBridgeImpl.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IAccessService
    public final void LJ(String chatPermission) {
        Intrinsics.checkNotNullParameter(chatPermission, "chatPermission");
        AwemeImManager awemeImManagerInstance = AwemeImManager.instance();
        awemeImManagerInstance.getClass();
        try {
            awemeImManagerInstance.LIZJ = (ChatPermission) GsonUtil.LJ(ChatPermission.class, chatPermission);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.awe52", "ucha3pe", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
        }
    }
}
