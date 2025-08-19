package com.ss.android.ugc.aweme.commercialize.feed.photo.components;

import X.C1035550cwg;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdSlideHeaderModule extends QUIModule {
    public final ViewGroup a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AdSlideHeaderModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1035550cwg();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSlideHeaderModule(ViewGroup container) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
