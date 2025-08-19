package com.ss.android.ugc.aweme.feed.model;

import X.AbstractC1023460cdB;
import X.C0Z31;
import X.C0Z3F;
import X.C0Z3R;
import X.InterfaceC1351280l9v;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FriendVideoMoreOperator extends C0Z3R<FriendVideoMoreModel, FriendVideoMorePresenter> implements InterfaceC1351280l9v {
    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 1;
    }

    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
        ((C0Z3F) this.mPresenter).LJJJJZI(c0z31);
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
        ((C0Z3F) this.mPresenter).LJJLIIIJILLIZJL(true);
    }

    public FriendVideoMoreOperator(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        this.mModel = abstractC1023460cdB instanceof FriendVideoMoreModel ? abstractC1023460cdB : new FriendVideoMoreModel();
        this.mPresenter = new FriendVideoMorePresenter();
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.mPresenter.sendRequest(Integer.valueOf(i), feedParam);
    }
}
