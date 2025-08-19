package com.ss.android.ugc.aweme.profile.model;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public /* synthetic */ class ProfileEditLocationPresenter$initLocationDataV2$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public ProfileEditLocationPresenter$initLocationDataV2$2(Object obj) {
        super(1, obj, ProfileEditLocationPresenter.class, "onLoadProfileLocationFail", "onLoadProfileLocationFail(Ljava/lang/Throwable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th) {
        ((ProfileEditLocationPresenter) this.receiver).LJIILIIL(th);
    }
}
