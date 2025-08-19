package com.ss.android.ugc.aweme.nativetext;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$3 extends FunctionReferenceImpl implements Function0<String> {
    public BaseNativeTextInputUIComponent$getBaseActions$3(Object obj) {
        super(0, obj, BaseNativeTextInputUIComponent.class, "getContentType", "getContentType()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return ((BaseNativeTextInputUIComponent) this.receiver).getContentType();
    }
}
