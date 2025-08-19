package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes15.dex */
public final /* synthetic */ class SearchMixVideoViewHolder$tryInflateChapter$1$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public SearchMixVideoViewHolder$tryInflateChapter$1$1$1$1(Object obj) {
        super(0, obj, SearchMixVideoViewHolder.class, "performChapterAllSingleTap", "performChapterAllSingleTap()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        SearchMixVideoViewHolder searchMixVideoViewHolder = (SearchMixVideoViewHolder) this.receiver;
        searchMixVideoViewHolder.M6 = true;
        searchMixVideoViewHolder.i4();
    }
}
