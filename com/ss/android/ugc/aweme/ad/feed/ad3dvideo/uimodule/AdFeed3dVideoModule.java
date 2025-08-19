package com.ss.android.ugc.aweme.ad.feed.ad3dvideo.uimodule;

import X.C21405518j4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AdFeed3dVideoModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AdFeed3dVideoModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C21405518j4();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFeed3dVideoModule(ViewStub containerStub) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(containerStub, "containerStub");
        containerStub.setLayoutResource(R.layout.__res_0x7f0d1f71);
        this.a = containerStub.inflate();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View container = this.a;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        return container;
    }
}
