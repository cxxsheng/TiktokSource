package com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl;

import X.C09CB;
import X.C0MES;
import X.C1B7O;
import X.C1B7Q;
import X.C1B7R;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SkeletonFullSpanCard extends C09CB implements C0MES {
    public final Context d;
    public final Lazy e;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        C2FeedConfig c2FeedConfig;
        Integer num;
        C2Feed c2Feed = getC2Feed();
        if (c2Feed != null && (c2FeedConfig = c2Feed.b) != null && (num = c2FeedConfig.LJJL) != null) {
            return num.intValue();
        }
        return ((C1B7O) this.e.getValue()).layoutId();
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C1B7Q;
    }

    public SkeletonFullSpanCard(Context context, C2Feed c2Feed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c2Feed, "c2Feed");
        this.d = context;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, c2Feed, 88));
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onHolderCreated(View itemView, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onHolderCreated(itemView, holder);
        ((AbsCard) this.e.getValue()).onHolderCreated(itemView, holder);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        float f;
        C1B7Q c1b7q;
        C1B7Q c1b7q2;
        boolean z = c2Model instanceof C1B7Q;
        Integer num = null;
        if (z && (c1b7q2 = (C1B7Q) c2Model) != null) {
            f = c1b7q2.a;
        } else {
            f = 1.0f;
        }
        C1B7O c1b7o = (C1B7O) this.e.getValue();
        C1B7R c1b7r = new C1B7R(f);
        if (z && (c1b7q = (C1B7Q) c2Model) != null) {
            num = c1b7q.b;
        }
        c1b7r.b = num;
        c1b7o.onBindData(c1b7r, c2ItemViewHolder);
    }
}
