package com.ss.android.ugc.aweme.feed.ui;

import X.ViewOnLayoutChangeListenerC20149713m0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes13.dex */
public final class LayoutObserver$LogOnLayoutChangeListener$logPrefix$2 extends Lambda implements Function0<String> {
    public final /* synthetic */ ViewOnLayoutChangeListenerC20149713m0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutObserver$LogOnLayoutChangeListener$logPrefix$2(ViewOnLayoutChangeListenerC20149713m0 viewOnLayoutChangeListenerC20149713m0) {
        super(0);
        this.this$0 = viewOnLayoutChangeListenerC20149713m0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ String invoke() {
        this.this$0.getClass();
        String string = new StringBuilder("onLayout-> ").toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
