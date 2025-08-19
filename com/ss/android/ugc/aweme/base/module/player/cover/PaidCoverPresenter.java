package com.ss.android.ugc.aweme.base.module.player.cover;

import X.C0Y4Z;
import X.C1181120gjT;
import X.C1192970h2a;
import X.C1697760uAl;
import X.C860990XjK;
import X.C861140XjZ;
import X.C863490XnM;
import X.C865370XqO;
import X.C868170Xuu;
import X.C870990XzS;
import X.C887310Ykg;
import Y.AObjectS159S0100000_21;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.cover.PaidCover;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PaidCoverPresenter extends SearchBasePresenter {
    public PaidCover i;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 98));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 97));
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 75);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f8644m = new AObjectS159S0100000_21(this, 74);
    public final AObjectS159S0100000_21 n = new AObjectS159S0100000_21(this, 73);
    public final AObjectS159S0100000_21 o = new AObjectS159S0100000_21(this, 72);

    public final void c0() {
        PaidCover paidCover;
        PaidCover paidCover2;
        int iLJFF = C0Y4Z.LJFF(getAweme());
        if (iLJFF != 1) {
            if (iLJFF == 2 && (paidCover2 = this.i) != null) {
                paidCover2.LJJJJZ(false);
                return;
            }
            return;
        }
        if (!C1697760uAl.LIZIZ.LJI(getAweme()) || (paidCover = this.i) == null) {
            return;
        }
        paidCover.LJFF();
    }

    public final void showCover() {
        PaidCover paidCover;
        int iLJFF = C0Y4Z.LJFF(getAweme());
        if (iLJFF != 0) {
            if ((iLJFF != 1 && iLJFF != 2) || (paidCover = this.i) == null) {
                return;
            }
            paidCover.LJJJJLL(false);
            return;
        }
        PaidCover paidCover2 = this.i;
        if (paidCover2 == null) {
            return;
        }
        paidCover2.LJJJJZ(false);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        String strT;
        Aweme aweme;
        String str = this.a;
        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCardViewAttach] ");
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null) {
            strT = T(aweme);
        } else {
            strT = null;
        }
        sb.append(strT);
        C1181120gjT.LIZ(str, StringBuilderCache.release(sb));
        C887310Ykg c887310Ykg = (C887310Ykg) this.j.getValue();
        if (c887310Ykg != null) {
            c887310Ykg.Yk1(getQContext().activity(), this.n);
        }
        C1192970h2a.LIZ(getView(), new Runnable() { // from class: X.0Xnl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PaidCover paidCover = this.a.i;
                if (paidCover != null) {
                    paidCover.LJIIIIZZ();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        String strT;
        C870990XzS c870990XzS;
        Aweme aweme;
        String str = this.a;
        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCardViewDetach] ");
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null) {
            strT = T(aweme);
        } else {
            strT = null;
        }
        sb.append(strT);
        C1181120gjT.LIZ(str, StringBuilderCache.release(sb));
        showCover();
        C887310Ykg c887310Ykg = (C887310Ykg) this.j.getValue();
        if (c887310Ykg != null) {
            c887310Ykg.Zk1(this.n);
        }
        PaidCover paidCover = this.i;
        if (paidCover != null && (c870990XzS = paidCover.LJIJ) != null) {
            c870990XzS.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String strT;
        QLiveData<Unit> qLiveData;
        QLiveData<C868170Xuu> qLiveData2;
        QLiveData<C860990XjK> qLiveData3;
        Aweme aweme;
        String str = this.a;
        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onUnBind] ");
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null) {
            strT = T(aweme);
        } else {
            strT = null;
        }
        sb.append(strT);
        C1181120gjT.LIZ(str, StringBuilderCache.release(sb));
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData3 = c865370XqOU.d) != null) {
            qLiveData3.removeObserver(this.l);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData2 = c865370XqOU2.f) != null) {
            qLiveData2.removeObserver(this.f8644m);
        }
        C861140XjZ c861140XjZ = (C861140XjZ) this.k.getValue();
        if (c861140XjZ != null && (qLiveData = c861140XjZ.f2447m) != null) {
            qLiveData.removeObserver(this.o);
        }
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null) {
            searchCardParams2.C = null;
        }
        getQuery().gone();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        String strT;
        View view;
        QLiveData<Unit> qLiveData;
        QLiveData<C868170Xuu> qLiveData2;
        QLiveData<C860990XjK> qLiveData3;
        Intrinsics.checkNotNullParameter(model, "model");
        String str = this.a;
        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onBindSafe] ");
        Aweme aweme = model.f8617m;
        C870990XzS c870990XzS = null;
        if (aweme != null) {
            strT = T(aweme);
        } else {
            strT = null;
        }
        sb.append(strT);
        C1181120gjT.LIZ(str, StringBuilderCache.release(sb));
        C863490XnM c863490XnM = model.K;
        if (c863490XnM == null || (view = c863490XnM.LIZ) == null) {
            view = getView();
        }
        PaidCover paidCover = new PaidCover(view, null, getView(), 2);
        this.i = paidCover;
        paidCover.LJIIL = new ALambdaS905S0100000_21(this, 14);
        PaidCover paidCover2 = this.i;
        if (paidCover2 != null) {
            paidCover2.LIZ(model.f8617m, model.b);
        }
        PaidCover paidCover3 = this.i;
        if (paidCover3 != null) {
            c870990XzS = paidCover3.LJIJ;
        }
        model.C = c870990XzS;
        showCover();
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData3 = c865370XqOU.d) != null) {
            qLiveData3.observe(getQContext().lifecycleOwner(), this.l);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData2 = c865370XqOU2.f) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.f8644m);
        }
        C861140XjZ c861140XjZ = (C861140XjZ) this.k.getValue();
        if (c861140XjZ != null && (qLiveData = c861140XjZ.f2447m) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.o);
        }
    }
}
