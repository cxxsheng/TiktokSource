package com.ss.android.ugc.aweme.nativetext;

import android.text.Editable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$12 extends FunctionReferenceImpl implements Function1<Editable, Unit> {
    public BaseNativeTextInputUIComponent$getBaseActions$12(Object obj) {
        super(1, obj, BaseNativeTextInputUIComponent.class, "afterTextChanged", "afterTextChanged(Landroid/text/Editable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Editable editable) {
        invoke2(editable);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Editable editable) {
        this.receiver.getClass();
    }
}
