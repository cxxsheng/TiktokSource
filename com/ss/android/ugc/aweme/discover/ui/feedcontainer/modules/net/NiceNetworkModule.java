package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net;

import X.C0ZJ2;
import X.C0ZJ6;
import X.C0ZJD;
import X.C1183850gns;
import X.C1196770h8i;
import X.C901390ZHq;
import X.C901420ZHt;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class NiceNetworkModule<MODEL, REQUEST extends C1183850gns<MODEL>> extends C901390ZHq implements INetworkModule<MODEL> {
    public final C1196770h8i<C0ZJ6<MODEL>> d = new C1196770h8i<>();
    public final C1196770h8i<C0ZJ2> e = new C1196770h8i<>();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.NiceNetworkModule$mMainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "NiceNetworkModule$mMainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public C0ZJD g;
    public boolean h;
    public boolean i;
    public int j;

    public abstract void LJIJI(C0ZJ6<MODEL> c0zj6);

    public abstract void Rv(C901420ZHt c901420ZHt, C1183850gns<?> c1183850gns);

    public void cancelRequest() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule
    public final C1196770h8i<C0ZJ6<MODEL>> U6() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule
    public final C1196770h8i<C0ZJ2> q6() {
        return this.e;
    }

    @Override // X.InterfaceC901430ZHu
    public final void Rx(C1183850gns<?> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        request.LJJIZ(0);
        this.i = true;
        Rv(new C901420ZHt(INetworkModule.RequestType.REFRESH), request);
    }

    @Override // X.InterfaceC901430ZHu
    public final void iP(C1183850gns<?> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!this.h && !this.i) {
            request.LJJIZ(this.j);
            this.h = true;
            Rv(new C901420ZHt(INetworkModule.RequestType.LOAD_MORE), request);
        }
    }
}
