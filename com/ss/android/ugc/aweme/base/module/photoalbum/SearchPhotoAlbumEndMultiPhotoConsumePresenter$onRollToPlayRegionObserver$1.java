package com.ss.android.ugc.aweme.base.module.photoalbum;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes15.dex */
public /* synthetic */ class SearchPhotoAlbumEndMultiPhotoConsumePresenter$onRollToPlayRegionObserver$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public SearchPhotoAlbumEndMultiPhotoConsumePresenter$onRollToPlayRegionObserver$1(Object obj) {
        super(1, obj, SearchPhotoAlbumEndMultiPhotoConsumePresenter.class, "onRollToPlayRegion", "onRollToPlayRegion(Ljava/lang/Integer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke2(num);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Integer num) {
        ((SearchPhotoAlbumEndMultiPhotoConsumePresenter) this.receiver).i.LIZJ = true;
    }
}
