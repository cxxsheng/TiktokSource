package com.ss.android.ugc.aweme.commercialize.feed.photo.components;

import X.C1673390tXS;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdPhotoMusicModule extends QUIModule {
    public final ViewGroup a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AdPhotoMusicModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1673390tXS();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPhotoMusicModule(ViewGroup container) {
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
