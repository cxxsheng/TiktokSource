package com.bytedance.ies.ugc.aweme.evil;

import X.C0UPQ;
import X.C1868210ybg;
import X.InterfaceC802910VUw;
import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class OnReceiver implements InterfaceC802910VUw {
    public final WeakReference<FunctionToken> LIZ;
    public final WeakReference<C1868210ybg> LIZIZ;

    @Override // X.InterfaceC802910VUw
    public final void LIZ(C0UPQ c0upq) {
        Object obj;
        C1868210ybg c1868210ybg = this.LIZIZ.get();
        if (c1868210ybg != null) {
            obj = c1868210ybg.LJFF;
        } else {
            obj = null;
        }
        if (!(obj instanceof Card)) {
            obj = null;
        }
        Card card = (Card) obj;
        if (card != null) {
            card.LJIIIZ(new OnReceiver$onReceive$1(this, c0upq, null));
        }
    }

    public OnReceiver(WeakReference<FunctionToken> functionToken, WeakReference<C1868210ybg> hostInfoWeak) {
        Intrinsics.checkNotNullParameter(functionToken, "functionToken");
        Intrinsics.checkNotNullParameter(hostInfoWeak, "hostInfoWeak");
        this.LIZ = functionToken;
        this.LIZIZ = hostInfoWeak;
    }
}
