package com.ss.android.ugc.aweme.nativetext;

import X.C0U4F;
import com.ss.android.ugc.aweme.text.NativeTextMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$25 extends FunctionReferenceImpl implements Function1<C0U4F, Unit> {
    public BaseNativeTextInputUIComponent$getBaseActions$25(Object obj) {
        super(1, obj, BaseNativeTextInputUIComponent.class, "onSelectHashtag", "onSelectHashtag(Lcom/ss/android/ugc/aweme/video/hashtag/HashTagItem;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0U4F c0u4f) {
        invoke2(c0u4f);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0U4F c0u4f) {
        BaseNativeTextInputUIComponent baseNativeTextInputUIComponent = (BaseNativeTextInputUIComponent) this.receiver;
        baseNativeTextInputUIComponent.getClass();
        if (c0u4f != null) {
            baseNativeTextInputUIComponent.setState(new ALambdaS901S0100000_17(c0u4f, 94));
            NativeTextMobHelper.LIZ(baseNativeTextInputUIComponent.getEnterFrom());
        }
    }
}
