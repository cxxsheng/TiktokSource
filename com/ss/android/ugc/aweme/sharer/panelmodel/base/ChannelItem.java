package com.ss.android.ugc.aweme.sharer.panelmodel.base;

import X.AbstractC1066610dkm;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class ChannelItem extends QUIModule {
    public final Lazy a;

    public abstract AbstractC1066610dkm LJIJ();

    public ChannelItem() {
        this(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        return LJIIZILJ();
    }

    public final QPresenter LJIIZILJ() {
        return (QPresenter) this.a.getValue();
    }

    public ChannelItem(int i) {
        super(i);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 719));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(context);
    }
}
