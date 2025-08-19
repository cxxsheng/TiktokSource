package com.ss.android.ugc.aweme.metrics;

import X.C1994307ko;
import X.C562730LvQ;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.metrics.AbsDetailEnterEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class AbsDetailEnterEvent<E extends AbsDetailEnterEvent<E>> extends CommonMetricsEvent<E> {
    public String LJJJJZ;
    public String LJJJJZI;
    public int LJJJLIIL;
    public final int LJJJLL;

    public final void LJJJJJ() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type E of com.ss.android.ugc.aweme.metrics.AbsDetailEnterEvent");
    }

    public final void LJJJJJL() {
        this.LJJJLIIL = 0;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type E of com.ss.android.ugc.aweme.metrics.AbsDetailEnterEvent");
    }

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent, X.AbstractC20793016Ib
    public final void LJIIJ() {
        super.LJIIJ();
        String str = this.LJJJJZI;
        if (!TextUtils.isEmpty(this.LJJJJZ)) {
            LJ("search_keyword", this.LJJJJZ, InterfaceC1992507kW.LIZ);
        }
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("enter_method", str, c8398039t);
        int i = this.LJJJLIIL;
        if (i != -1) {
            LJ("is_fullscreen", String.valueOf(i), c8398039t);
        }
        int i2 = this.LJJJLL;
        if (i2 != -1) {
            LJ("is_aladdin", String.valueOf(i2), c8398039t);
        }
    }

    public final void LJJJJIZL(String str) {
        this.LJJJJZI = str;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type E of com.ss.android.ugc.aweme.metrics.AbsDetailEnterEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsDetailEnterEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJJJLIIL = -1;
        this.LJJJLL = -1;
    }

    public final void LJJJJL(String rank) {
        Intrinsics.checkNotNullParameter(rank, "rank");
        this.LJIIJJI = rank;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type E of com.ss.android.ugc.aweme.metrics.AbsDetailEnterEvent");
    }

    public final void LJJJJLI(Context context) {
        if (context == null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type E of com.ss.android.ugc.aweme.metrics.AbsDetailEnterEvent");
            return;
        }
        C1994307ko.b.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(context);
        LJJJJI(feedParamLIZ);
        this.LJJJJZ = feedParamLIZ.getSearchKeyword();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type E of com.ss.android.ugc.aweme.metrics.AbsDetailEnterEvent");
    }
}
