package com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render;

import X.C2324741FsT;
import X.InterfaceC2326681Fvb;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes47.dex */
public /* synthetic */ class TextRender$textRender$2$1$5 extends FunctionReferenceImpl implements Function0<InterfaceC2326681Fvb> {
    public TextRender$textRender$2$1$5(Object obj) {
        super(0, obj, TextRender.class, "getSearchWordClickHandler", "getSearchWordClickHandler()Lcom/ss/android/ugc/aweme/commerce/sdk/assistant/label/style/SearchWordClickHandler;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final InterfaceC2326681Fvb invoke() {
        TextRender textRender = (TextRender) this.receiver;
        C2324741FsT c2324741FsT = textRender.LJ;
        if (c2324741FsT == null) {
            c2324741FsT = new C2324741FsT(textRender.LIZ, null, null);
        }
        textRender.LJ = c2324741FsT;
        return c2324741FsT;
    }
}
