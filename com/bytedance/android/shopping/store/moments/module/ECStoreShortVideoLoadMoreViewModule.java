package com.bytedance.android.shopping.store.moments.module;

import X.C596510NLa;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.moments.module.presenter.ECStoreShortVideoLoadMorePresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECStoreShortVideoLoadMoreViewModule extends QUIModule {
    public final View a;
    public final C596510NLa b;
    public final Fragment c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECStoreShortVideoLoadMoreViewModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        ECStoreShortVideoLoadMorePresenter eCStoreShortVideoLoadMorePresenter = new ECStoreShortVideoLoadMorePresenter(this.c);
        this.b.LIZ = eCStoreShortVideoLoadMorePresenter;
        return eCStoreShortVideoLoadMorePresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECStoreShortVideoLoadMoreViewModule(View rootView, C596510NLa shortVideoProxy, Fragment fragment) {
        super(-1);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(shortVideoProxy, "shortVideoProxy");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = rootView;
        this.b = shortVideoProxy;
        this.c = fragment;
    }
}
