package com.ss.android.ugc.aweme.base.module;

import X.C20996084h;
import X.C389501Wo;
import X.C861140XjZ;
import X.InterfaceC887930Ylg;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class InteractFollowFeedPresenter extends SearchBasePresenter implements InterfaceC887930Ylg {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 17));

    @Override // X.InterfaceC887930Ylg
    public final void LLLLIILLL() {
        QLiveData<Unit> qLiveData;
        C861140XjZ c861140XjZC0 = c0();
        if (c861140XjZC0 != null && (qLiveData = c861140XjZC0.a) != null) {
            qLiveData.postValue(null);
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void N0() {
        QLiveData<Unit> qLiveData;
        C861140XjZ c861140XjZC0 = c0();
        if (c861140XjZC0 != null && (qLiveData = c861140XjZC0.j) != null) {
            qLiveData.postValue(null);
        }
    }

    public final C861140XjZ c0() {
        return (C861140XjZ) this.i.getValue();
    }

    @Override // X.InterfaceC887930Ylg
    public final void l0() {
        QLiveData<Unit> qLiveData;
        C861140XjZ c861140XjZC0 = c0();
        if (c861140XjZC0 != null && (qLiveData = c861140XjZC0.c) != null) {
            qLiveData.postValue(null);
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void T1() {
        QLiveData<Integer> qLiveData;
        C861140XjZ c861140XjZC0 = c0();
        if (c861140XjZC0 != null && (qLiveData = c861140XjZC0.g) != null) {
            qLiveData.postValue(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            model.r = this;
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void Q(int i) {
        QLiveData<Integer> qLiveData;
        C861140XjZ c861140XjZC0 = c0();
        if (c861140XjZC0 != null && (qLiveData = c861140XjZC0.h) != null) {
            qLiveData.postValue(Integer.valueOf(i));
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void y(Aweme aweme) {
        QLiveData<Pair<Aweme, Long>> qLiveData;
        C861140XjZ c861140XjZC0 = c0();
        if (c861140XjZC0 != null && (qLiveData = c861140XjZC0.d) != null) {
            qLiveData.postValue(new Pair<>(aweme, 0L));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (searchCardParams != null) {
            searchCardParams.r = this;
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void LLLZ(int i, Boolean bool) {
        QLiveData<Pair<Integer, Boolean>> qLiveData;
        C861140XjZ c861140XjZC0 = c0();
        if (c861140XjZC0 != null && (qLiveData = c861140XjZC0.i) != null) {
            qLiveData.postValue(new Pair<>(Integer.valueOf(i), bool));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC887930Ylg
    public final void p1(final AwemeStatus awemeStatus, final UrlModel urlModel, final int i, final int i2) {
        QLiveData<C20996084h> qLiveData;
        C861140XjZ c861140XjZC0 = c0();
        if (c861140XjZC0 != null && (qLiveData = c861140XjZC0.b) != 0) {
            qLiveData.postValue(new Object(awemeStatus, urlModel, i, i2) { // from class: X.084h
                public final AwemeStatus LIZ;
                public final UrlModel LIZIZ;
                public final int LIZJ;
                public final int LIZLLL;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C20996084h)) {
                        return false;
                    }
                    C20996084h c20996084h = (C20996084h) obj;
                    return Intrinsics.areEqual(this.LIZ, c20996084h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20996084h.LIZIZ) && this.LIZJ == c20996084h.LIZJ && this.LIZLLL == c20996084h.LIZLLL;
                }

                public final int hashCode() {
                    AwemeStatus awemeStatus2 = this.LIZ;
                    int iHashCode = (awemeStatus2 == null ? 0 : awemeStatus2.hashCode()) * 31;
                    UrlModel urlModel2 = this.LIZIZ;
                    return ((((iHashCode + (urlModel2 != null ? urlModel2.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL;
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AwemeStatusParam(awemeStatus=");
                    sb.append(this.LIZ);
                    sb.append(", urlModel=");
                    sb.append(this.LIZIZ);
                    sb.append(", type=");
                    sb.append(this.LIZJ);
                    sb.append(", originPrivateStatus=");
                    sb.append(this.LIZLLL);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LIZ = awemeStatus;
                    this.LIZIZ = urlModel;
                    this.LIZJ = i;
                    this.LIZLLL = i2;
                }
            });
        }
    }
}
