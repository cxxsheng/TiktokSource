package com.ss.android.ugc.aweme.account.business.phone.passwordlogin;

import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final /* synthetic */ class AccountPhonePasswordContainerFragment$initOtherLoginSection$1$1 extends FunctionReferenceImpl implements Function1<Function0<? extends Unit>, Unit> {
    public AccountPhonePasswordContainerFragment$initOtherLoginSection$1$1(Object obj) {
        super(1, obj, AccountPrivacyView.class, "remindAcceptPrivacyForThirdParty", "remindAcceptPrivacyForThirdParty(Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
        invoke2((Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Function0<Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AccountPrivacyView) this.receiver).LJII(p0);
    }
}
