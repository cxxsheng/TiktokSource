package com.ss.android.ugc.aweme.nativetext;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.text.NativeTextMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS68S1000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$8 extends FunctionReferenceImpl implements Function0<Unit> {
    public BaseNativeTextInputUIComponent$getBaseActions$8(Object obj) {
        super(0, obj, BaseNativeTextInputUIComponent.class, "clickMention", "clickMention()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        BaseNativeTextInputUIComponent baseNativeTextInputUIComponent = (BaseNativeTextInputUIComponent) this.receiver;
        baseNativeTextInputUIComponent.c = true;
        String str = baseNativeTextInputUIComponent.getState().LJJIFFI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('@');
        baseNativeTextInputUIComponent.setState(new ALambdaS68S1000000_17(StringBuilderCache.release(sb), 2));
        baseNativeTextInputUIComponent.o1(true);
        NativeTextMobHelper.LIZLLL(baseNativeTextInputUIComponent.getEnterFrom());
    }
}
