package com.ss.android.ugc.aweme.closefriends.moment3.base;

import X.InterfaceC1400690mRc;
import android.view.View;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root.MomentEmptyStatusRootModule;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes12.dex */
public abstract class BaseMomentQModelViewHolder<T extends InterfaceC1400690mRc> extends BaseMomentFeedHolder<T> {
    public final QUIManager p;

    public abstract MomentEmptyStatusRootModule LJIILJJIL();

    public abstract Class<? extends QUIModule> LJIIZILJ();

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentFeedHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() throws JSONException {
        super.unBind();
        this.p.unbind(LJIIZILJ());
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentFeedHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        super.bind(aweme);
        this.p.bind(LJIIZILJ(), this.o);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMomentQModelViewHolder(View rootView, VideoViewHolderProducerParams vhParams) {
        super(rootView, vhParams);
        Intrinsics.checkNotNullParameter(vhParams, "vhParams");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        QUIManager qUIManager = new QUIManager();
        this.p = qUIManager;
        qUIManager.init(LJIILJJIL(), getContext(), this.n, true);
    }
}
