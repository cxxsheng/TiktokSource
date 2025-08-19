package com.bytedance.lynx.hybrid.webkit.extension.basic;

import X.AbstractC1545760qDb;
import X.AbstractC822500W8f;
import X.C1545750qDa;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class CustomWebChromeClient extends AbstractC1545760qDb {
    public AbstractC822500W8f<C1545750qDa> c;

    @Override // X.AbstractC822490W8e
    public final AbstractC822500W8f<C1545750qDa> LIZJ() {
        AbstractC822500W8f<C1545750qDa> abstractC822500W8f = this.c;
        if (abstractC822500W8f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customExtension");
        }
        return abstractC822500W8f;
    }
}
