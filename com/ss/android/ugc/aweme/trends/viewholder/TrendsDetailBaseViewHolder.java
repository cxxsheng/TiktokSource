package com.ss.android.ugc.aweme.trends.viewholder;

import X.AbstractC1077990e38;
import X.AbstractC1078560e43;
import X.C1075010dyK;
import X.C1078000e39;
import android.view.View;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class TrendsDetailBaseViewHolder<T> extends AbstractC1078560e43<TrendsDetailActivityPageData, Object, T> {
    public final C1078000e39<T> h;

    public void k2(List<AbstractC1077990e38<T>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.AbstractC1078560e43
    public void onUnbind() {
        unbind();
    }

    @Override // X.AbstractC1078560e43
    public void i2() {
        C1078000e39<T> c1078000e39 = this.h;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c1078000e39.LJJ(itemView, this.g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsDetailBaseViewHolder(View itemView, C1075010dyK<TrendsDetailActivityPageData> vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        final TrendsDetailBaseViewHolder$presenterGroup$1 trendsDetailBaseViewHolder$presenterGroup$1 = new TrendsDetailBaseViewHolder$presenterGroup$1(this);
        this.h = (C1078000e39<T>) new AbstractC1077990e38<Model>(trendsDetailBaseViewHolder$presenterGroup$1) { // from class: X.0e39
            public final Function1<List<AbstractC1077990e38<Model>>, Unit> f;
            public final List<AbstractC1077990e38<Model>> g;

            @Override // X.AbstractC1077990e38
            public final void LJJIIZ() {
                this.f.invoke(this.g);
            }

            @Override // X.AbstractC1077990e38
            public final void LJJIJ() {
                for (AbstractC1077990e38<Model> presenter : this.g) {
                    Intrinsics.checkNotNullParameter(presenter, "presenter");
                    presenter.unbind();
                }
            }

            @Override // X.AbstractC1077990e38
            public final void LJJIIJZLJL() {
                for (AbstractC1077990e38<Model> presenter : this.g) {
                    Intrinsics.checkNotNullParameter(presenter, "presenter");
                    presenter.LJJ(LJJIFFI(), LJJI());
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(trendsDetailBaseViewHolder$presenterGroup$1, "initGroup");
                this.f = trendsDetailBaseViewHolder$presenterGroup$1;
                this.g = new ArrayList();
            }
        };
    }
}
