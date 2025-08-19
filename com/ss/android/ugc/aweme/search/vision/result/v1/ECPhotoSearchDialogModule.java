package com.ss.android.ugc.aweme.search.vision.result.v1;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECPhotoSearchDialogModule extends ECSearchBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECPhotoSearchDialogModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECPhotoSearchDialogModule(View rootView) {
        super(0);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }
}
