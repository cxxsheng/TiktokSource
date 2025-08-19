package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import X.C1676090tbo;
import X.C1676140tbt;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedDirectPlayCardModule extends AbsACTContentModule {
    public final Function1<Context, View> c;
    public C1676140tbt d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedDirectPlayCardModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C1676140tbt c1676140tbt = new C1676140tbt(this.a);
        this.d = c1676140tbt;
        return c1676140tbt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FeedDirectPlayCardModule(Function1<? super Context, ? extends View> pagerViewProvider) {
        Intrinsics.checkNotNullParameter(pagerViewProvider, "pagerViewProvider");
        this.c = pagerViewProvider;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule
    public final View LJIIZILJ(Context context) {
        C1676090tbo c1676090tbo;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInvoke = this.c.invoke(context);
        C1676140tbt c1676140tbt = this.d;
        if (c1676140tbt != null) {
            if (viewInvoke instanceof C1676090tbo) {
                c1676090tbo = (C1676090tbo) viewInvoke;
            } else {
                c1676090tbo = null;
            }
            c1676140tbt.b = c1676090tbo;
        }
        return viewInvoke;
    }
}
