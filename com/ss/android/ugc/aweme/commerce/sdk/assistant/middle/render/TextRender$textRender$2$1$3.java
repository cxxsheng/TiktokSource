package com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render;

import X.C2325871FuI;
import X.InterfaceC2326631FvW;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes47.dex */
public /* synthetic */ class TextRender$textRender$2$1$3 extends FunctionReferenceImpl implements Function0<InterfaceC2326631FvW> {
    public TextRender$textRender$2$1$3(Object obj) {
        super(0, obj, TextRender.class, "getExpendHandler", "getExpendHandler()Lcom/ss/android/ugc/aweme/commerce/sdk/assistant/middle/expend/ExpendSpanHandler;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final InterfaceC2326631FvW invoke() {
        TextRender textRender = (TextRender) this.receiver;
        C2325871FuI c2325871FuI = textRender.LIZLLL;
        if (c2325871FuI == null) {
            c2325871FuI = new C2325871FuI(textRender.LIZ, null);
        }
        textRender.LIZLLL = c2325871FuI;
        return c2325871FuI;
    }
}
