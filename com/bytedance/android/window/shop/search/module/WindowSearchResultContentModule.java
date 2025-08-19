package com.bytedance.android.window.shop.search.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.search.presenter.WindowSearchResultContentPresenter;
import com.bytedance.android.window.shop.search.presenter.WindowSearchResultTopBarPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowSearchResultContentModule extends QUIModule {
    public final View a;
    public final Fragment b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "WindowSearchResultContentModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new WindowSearchResultContentPresenter(this.b));
        qGroupPresenter.add(new WindowSearchResultTopBarPresenter(this.b));
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowSearchResultContentModule(Fragment fragment, View fragmentContainer) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(fragmentContainer, "fragmentContainer");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragmentContainer;
        this.b = fragment;
    }
}
