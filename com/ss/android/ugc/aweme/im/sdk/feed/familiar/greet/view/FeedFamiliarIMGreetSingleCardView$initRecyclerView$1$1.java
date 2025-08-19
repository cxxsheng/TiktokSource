package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view;

import X.C2247201Cqh;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes23.dex */
public final /* synthetic */ class FeedFamiliarIMGreetSingleCardView$initRecyclerView$1$1 extends FunctionReferenceImpl implements Function3<View, Aweme, String, Unit> {
    public FeedFamiliarIMGreetSingleCardView$initRecyclerView$1$1(Object obj) {
        super(3, obj, C2247201Cqh.class, "onClick", "onClick(Landroid/view/View;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View view, Aweme aweme, String str) {
        ((C2247201Cqh) this.receiver).onClick(view, aweme, str);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(View view, Aweme aweme, String str) {
        invoke2(view, aweme, str);
        return Unit.INSTANCE;
    }
}
