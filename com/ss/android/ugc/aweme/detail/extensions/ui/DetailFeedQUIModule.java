package com.ss.android.ugc.aweme.detail.extensions.ui;

import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class DetailFeedQUIModule<PARAM extends FeedParam> extends QUIModule {
    public final IDetailFeedContext<PARAM> a;
    public final Lazy b;
    public final Lazy c;

    public final PARAM LJIIZILJ() {
        return (PARAM) this.c.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailFeedQUIModule(int i, IDetailFeedContext<PARAM> detailFeedContext) {
        super(i);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = detailFeedContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 179));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 180));
    }
}
