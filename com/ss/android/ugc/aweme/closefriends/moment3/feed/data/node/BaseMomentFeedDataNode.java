package com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node;

import X.AbstractC1405510mZO;
import X.C1402430mUQ;
import X.C1405380mZB;
import X.C1405480mZL;
import X.C1405530mZQ;
import X.InterfaceC1405560mZT;
import X.InterfaceC1405900ma1;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class BaseMomentFeedDataNode extends AbstractC1405510mZO<C1405530mZQ, C1402430mUQ> {
    public volatile int LJIILL;
    public volatile long LJIILLIIL;
    public volatile int LJIIZILJ;
    public volatile int LJIJ;
    public final List<InterfaceC1405560mZT<C1405530mZQ>> LJIJI;
    public final List<InterfaceC1405900ma1<C1402430mUQ>> LJIJJ;

    @Override // com.bytedance.ies.ezdatanode.node.BaseDataNode
    public final Object LJJIII(Continuation<? super List<? extends C1402430mUQ>> continuation) {
        return LJJIZ(this, continuation);
    }

    public abstract int LJJJ();

    public abstract int LJJJI();

    public abstract String LJJJIL();

    public void LJJJJIZL(C1405380mZB apiParams) {
        Intrinsics.checkNotNullParameter(apiParams, "apiParams");
    }

    @Override // X.AbstractC1405510mZO
    public final int LJJIJLIJ() {
        return this.LJIILL;
    }

    @Override // X.AbstractC1405510mZO
    public final boolean LJJIJL() {
        if (!LJJIL()) {
            return false;
        }
        return super.LJJIJL();
    }

    public long LJJJJ() {
        Long l = this.LJIILJJIL.LJ;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // X.AbstractC1405510mZO, com.bytedance.ies.ezdatanode.node.BaseDataNode
    public final void LJJIFFI() {
        ((ArrayList) this.LJIJI).addAll(this.LJIILIIL.LJIILIIL);
        ((ArrayList) this.LJIJJ).addAll(this.LJIILIIL.LJIILJJIL);
        super.LJJIFFI();
    }

    public boolean LJJIL() {
        if (this.LJIJ < this.LJIILIIL.LJIIIZ && this.LJIIZILJ < 3) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ezdatanode.node.BaseDataNode, X.InterfaceC1405990maA
    public void reset() {
        this.LJIILLIIL = 9223372036854775L;
        this.LJIIZILJ = 0;
        this.LJIJ = 0;
        this.LJIILL = 0;
        super.reset();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMomentFeedDataNode(C1405480mZL<C1405530mZQ, C1402430mUQ> config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIILLIIL = 9223372036854775L;
        this.LJIJI = new ArrayList();
        this.LJIJJ = new ArrayList();
    }

    public void LJJJJJ(C1405530mZQ response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.LJFF() == 0) {
            this.LJIILLIIL = response.LJ();
            if (!response.LIZIZ()) {
                finish();
            }
            this.LJIJ++;
            if (this.LJIJ >= this.LJIILIIL.LJIIIZ) {
                finish();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response statusCode is ");
        sb.append(response.LJFF());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1405510mZO, X.InterfaceC1352490lBs
    public void onMonitorEvent(String event, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        super.onMonitorEvent(event, params);
        params.put("source", String.valueOf(LJJJI()));
    }

    public void LJJJJI(String tag, C1405530mZQ response) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(response, "response");
        LJJJJJ(response);
        Iterator it = ((ArrayList) this.LJIJI).iterator();
        while (it.hasNext()) {
            ((InterfaceC1405560mZT) it.next()).LIZ(response, tag);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LJJIZ(com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.BaseMomentFeedDataNode r51, kotlin.coroutines.Continuation<? super java.util.List<? extends X.C1402430mUQ>> r52) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.BaseMomentFeedDataNode.LJJIZ(com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.BaseMomentFeedDataNode, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
