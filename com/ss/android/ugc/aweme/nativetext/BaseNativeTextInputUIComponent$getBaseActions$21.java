package com.ss.android.ugc.aweme.nativetext;

import com.bytedance.als.ui.UIStateComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS68S1000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$21 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public BaseNativeTextInputUIComponent$getBaseActions$21(Object obj) {
        super(1, obj, BaseNativeTextInputUIComponent.class, "onSearchHashtag", "onSearchHashtag(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        if (StringsKt__StringsKt.isBlank(p0)) {
            p0 = "";
        }
        uIStateComponent.setState(new ALambdaS68S1000000_17(p0, 3));
    }
}
