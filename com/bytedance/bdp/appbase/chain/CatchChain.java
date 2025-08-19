package com.bytedance.bdp.appbase.chain;

import X.C1HBJ;
import Y.ACallableS49S0300000_11;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.Throwable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CatchChain<R, M extends Throwable> extends LinkChain<Object, R> {
    public final Class<M> LJIIJ;

    @Override // com.bytedance.bdp.appbase.chain.LinkChain
    public final boolean LJ(Flow data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LJ == null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.chain.LinkChain
    public final LinkChain<?, ?> LJFF(Flow data) throws Throwable {
        Object objInvoke;
        Throwable th;
        Intrinsics.checkNotNullParameter(data, "data");
        if (LJ(data)) {
            return LJI(data);
        }
        try {
            C1HBJ c1hbj = data.LJ;
            Intrinsics.checkNotNull(c1hbj);
            Throwable tr = c1hbj.LIZ;
            Intrinsics.checkNotNullParameter(tr, "tr");
            if (this.LJIIJ.isAssignableFrom(tr.getClass())) {
                String strLJII = LinkChain.LJII(data);
                if (strLJII != null) {
                    objInvoke = BdpPool.directRun(strLJII, new ACallableS49S0300000_11(this, data, tr, 2));
                } else {
                    objInvoke = this.LIZ.invoke(data, tr);
                }
                data.LIZLLL = objInvoke;
                C1HBJ c1hbj2 = data.LJ;
                data.LJ = null;
                if (data.LJIIJ) {
                    if (c1hbj2 == null || (th = c1hbj2.LIZ) == null || !(th instanceof CancelEvent)) {
                        throw new CancelEvent("Canceled");
                    }
                    throw th;
                }
                return LJI(data);
            }
            throw tr;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.app.cha5.cat18", "dota", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZLLL(th2, data);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CatchChain(Class<M> cls, Function2<? super Flow, ? super M, ? extends R> block) {
        super(new ALambdaS948S0100000_11((Function2) block, 193));
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(block, "block");
        this.LJIIJ = cls;
    }
}
