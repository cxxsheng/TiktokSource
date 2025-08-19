package com.ss.android.ugc.aweme.base.module.photoalbum;

import X.C861260Xjl;
import X.InterfaceC862100Xl7;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes15.dex */
public /* synthetic */ class SearchPhotoAlbumEndMultiPhotoConsumePresenter$onRollOutPlayRegionObserver$1 extends FunctionReferenceImpl implements Function1<Unit, Unit> {
    public SearchPhotoAlbumEndMultiPhotoConsumePresenter$onRollOutPlayRegionObserver$1(Object obj) {
        super(1, obj, SearchPhotoAlbumEndMultiPhotoConsumePresenter.class, "onRollOutPlayRegion", "onRollOutPlayRegion(Lkotlin/Unit;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
        invoke2(unit);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Unit unit) {
        FragmentActivity activity;
        InterfaceC862100Xl7 interfaceC862100Xl7;
        Fragment fragment;
        SearchPhotoAlbumEndMultiPhotoConsumePresenter searchPhotoAlbumEndMultiPhotoConsumePresenter = (SearchPhotoAlbumEndMultiPhotoConsumePresenter) this.receiver;
        C861260Xjl c861260Xjl = searchPhotoAlbumEndMultiPhotoConsumePresenter.i;
        SearchCardParams searchCardParams = searchPhotoAlbumEndMultiPhotoConsumePresenter.h;
        if (searchCardParams != null && (interfaceC862100Xl7 = searchCardParams.a) != null && (fragment = interfaceC862100Xl7.fragment()) != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        c861260Xjl.LIZ(activity);
    }
}
