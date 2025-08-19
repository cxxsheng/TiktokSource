package com.ss.android.ugc.aweme.account.business.authorize;

import X.C0V5P;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes13.dex */
public /* synthetic */ class AuthorizeFragment$onSuccess$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AuthorizeFragment$onSuccess$1(Object obj) {
        super(0, obj, AuthorizeFragment.class, "successAction", "successAction()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Fragment fragment = (Fragment) this.receiver;
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            ((C0V5P) ViewModelProviders.of(activity).get(C0V5P.class)).b.postValue(arguments);
        }
    }
}
