package com.bytedance.android.shopping.store.moments.module;

import X.C0NLW;
import X.C596510NLa;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.moments.module.presenter.ECStoreShortVideoPresenterNew;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECStoreShortVideoViewModuleNew extends QUIModule {
    public final ECStoreViewModel a;
    public final View b;
    public final C596510NLa c;
    public final Fragment d;
    public final C0NLW e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECStoreShortVideoViewModuleNew";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        ECStoreShortVideoPresenterNew eCStoreShortVideoPresenterNew = new ECStoreShortVideoPresenterNew(this.d, this.a, this.e);
        this.c.LIZ = eCStoreShortVideoPresenterNew;
        return eCStoreShortVideoPresenterNew;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECStoreShortVideoViewModuleNew(ECStoreViewModel storeViewModel, View rootView, C596510NLa shortVideoProxy, Fragment fragment, C0NLW viewHolder) {
        super(-1);
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(shortVideoProxy, "shortVideoProxy");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.a = storeViewModel;
        this.b = rootView;
        this.c = shortVideoProxy;
        this.d = fragment;
        this.e = viewHolder;
    }
}
