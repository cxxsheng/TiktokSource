package com.ss.android.ugc.aweme.network;

import X.C08EL;
import X.C202515145u;
import X.InterfaceC2386409Gp;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes36.dex */
public final class RecommendRelatedDataSource implements InterfaceC2386409Gp<C202515145u, FeedItemList> {
    public final Integer LIZ;
    public int LIZJ;
    public String LJ;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public Aweme LJIIL;
    public String LJIILIIL;
    public int LJIILJJIL;
    public C202515145u LJIILL;
    public int LJIILLIIL;
    public String LIZIZ = "";
    public int LIZLLL = -1;
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public String LJIIJ = "";
    public String LJIIJJI = "";

    @Override // X.InterfaceC2386409Gp
    public final void LIZ() {
        C08EL.LIZ.clear();
    }

    @Override // X.InterfaceC2386409Gp
    public final Object loadMore(Continuation<? super FeedItemList> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new RecommendRelatedDataSource$doLoad$2(this, false, null), continuation);
    }

    public RecommendRelatedDataSource(Integer num) {
        this.LIZ = num;
    }

    @Override // X.InterfaceC2386409Gp
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final Object LIZIZ(C202515145u c202515145u, Continuation<? super FeedItemList> continuation) {
        this.LIZIZ = c202515145u.LIZ;
        this.LJ = c202515145u.LIZIZ;
        this.LJFF = c202515145u.LIZJ;
        this.LJII = c202515145u.LIZLLL;
        this.LJIIIIZZ = c202515145u.LJ;
        this.LJIIIZ = c202515145u.LJFF;
        this.LJIIJ = c202515145u.LJI;
        this.LJIIJJI = c202515145u.LJII;
        this.LJIIL = c202515145u.LJIIIIZZ;
        this.LJIILIIL = c202515145u.LJIIIZ;
        this.LJIILJJIL = c202515145u.LJIIJJI;
        this.LJIILLIIL = c202515145u.LJIILJJIL;
        this.LJIILL = c202515145u;
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new RecommendRelatedDataSource$doLoad$2(this, true, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(int r53, java.lang.String r54, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.feed.model.FeedItemList> r55) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.network.RecommendRelatedDataSource.LIZJ(int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
