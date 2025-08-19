package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C0WV3;
import X.C841900Wtd;
import android.util.LruCache;
import android.view.View;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;

/* loaded from: classes28.dex */
public final class RecCardShownOptComponent$tryScrollRV$1$1$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Aweme b;
    public final /* synthetic */ View c;

    public RecCardShownOptComponent$tryScrollRV$1$1$1(boolean z, Aweme aweme, View view) {
        this.a = z;
        this.b = aweme;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String aid;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this.c, 175));
        String aid2 = null;
        if (!this.a && PhotosFlowPageOpenOpt3AB.LIZ.getCardShootOpt()) {
            LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
            Aweme aweme = this.b;
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            C841900Wtd c841900WtdLIZIZ = SlidesStaggerScaleAnimStore.LIZIZ(aid2);
            if (c841900WtdLIZIZ != null) {
                c841900WtdLIZIZ.LIZJ = ((C0WV3) lazy.getValue()).LJ();
                return;
            }
            return;
        }
        LruCache<String, C841900Wtd> lruCache2 = SlidesStaggerScaleAnimStore.LIZ;
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        Aweme aweme3 = this.b;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        SlidesStaggerScaleAnimStore.LJII(aid, aid2, this.c, true, this.a, (C0WV3) lazy.getValue());
    }
}
