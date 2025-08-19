package com.ss.android.ugc.aweme.profile.model;

import X.C400140Ffl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public /* synthetic */ class ProfileEditLocationPresenter$initLocationDataV2$3 extends FunctionReferenceImpl implements Function1<List<? extends C400140Ffl>, Unit> {
    public ProfileEditLocationPresenter$initLocationDataV2$3(Object obj) {
        super(1, obj, ProfileEditLocationPresenter.class, "onLoadProfileLocationSuccess", "onLoadProfileLocationSuccess(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends C400140Ffl> list) {
        invoke2((List<C400140Ffl>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<C400140Ffl> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ProfileEditLocationPresenter) this.receiver).LJIILJJIL(p0);
    }
}
