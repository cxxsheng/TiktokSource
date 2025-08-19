package com.ss.android.ugc.aweme.nativetext;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$5 extends FunctionReferenceImpl implements Function0<String> {
    public BaseNativeTextInputUIComponent$getBaseActions$5(Object obj) {
        super(0, obj, BaseNativeTextInputUIComponent.class, "getContentSource", "getContentSource()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return ((BaseNativeTextInputUIComponent) this.receiver).getContentSource();
    }
}
