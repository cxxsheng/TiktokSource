package com.ss.android.ugc.aweme.shareplatform.root;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class ShareChannelItem extends ChannelItem {
    public ShareChannelItem() {
        this(-1);
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return LJIIZILJ();
    }

    public ShareChannelItem(int i) {
        super(i);
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(context);
    }
}
