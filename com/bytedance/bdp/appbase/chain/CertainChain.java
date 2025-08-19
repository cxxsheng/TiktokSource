package com.bytedance.bdp.appbase.chain;

import X.C1HBJ;
import Y.ACallableS49S0300000_11;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CertainChain<T, R> extends LinkChain<Object, R> {
    public final Function3<Flow, T, Throwable, R> LJIIJ;

    @Override // com.bytedance.bdp.appbase.chain.LinkChain
    public final boolean LJ(Flow data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CertainChain(Function3<? super Flow, ? super T, ? super Throwable, ? extends R> certainBlock) {
        super(AFLambdaS424S0000000_11.get$arr$(89));
        Intrinsics.checkNotNullParameter(certainBlock, "certainBlock");
        this.LJIIJ = certainBlock;
    }

    @Override // com.bytedance.bdp.appbase.chain.LinkChain
    public final LinkChain<?, ?> LJFF(Flow data) throws Throwable {
        Throwable th;
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            C1HBJ c1hbj = data.LJ;
            String strLJII = LinkChain.LJII(data);
            ACallableS49S0300000_11 aCallableS49S0300000_11 = new ACallableS49S0300000_11(c1hbj, this, data, 3);
            if (strLJII == null) {
                data.LIZLLL = aCallableS49S0300000_11.call();
            } else {
                data.LIZLLL = BdpPool.directRun(strLJII, aCallableS49S0300000_11);
            }
            if (data.LJIIJ) {
                if (c1hbj == null || (th = c1hbj.LIZ) == null || !(th instanceof CancelEvent)) {
                    throw new CancelEvent("Canceled");
                }
                throw th;
            }
            return LJI(data);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.app.cha5.cer4", "dota", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZLLL(th2, data);
        }
    }
}
