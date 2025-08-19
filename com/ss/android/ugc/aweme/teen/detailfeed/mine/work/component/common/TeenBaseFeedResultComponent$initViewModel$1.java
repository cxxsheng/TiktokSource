package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common;

import X.AbstractC1305930jym;
import X.AbstractC2139608Jr;
import androidx.viewpager.widget.PagerAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class TeenBaseFeedResultComponent$initViewModel$1 extends FunctionReferenceImpl implements Function1<List<? extends Aweme>, Unit> {
    public TeenBaseFeedResultComponent$initViewModel$1(Object obj) {
        super(1, obj, TeenBaseFeedResultComponent.class, "handleAwemeListUpdate", "handleAwemeListUpdate(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Aweme> list) {
        invoke2(list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<? extends Aweme> list) {
        AbstractC1305930jym abstractC1305930jym;
        AbstractC2139608Jr abstractC2139608Jr = (AbstractC2139608Jr) ((TeenBaseFeedResultComponent) this.receiver).e.getValue();
        PagerAdapter adapter = null;
        if (abstractC2139608Jr != null) {
            adapter = abstractC2139608Jr.getAdapter();
        }
        if ((adapter instanceof AbstractC1305930jym) && (abstractC1305930jym = (AbstractC1305930jym) adapter) != null) {
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            abstractC1305930jym.setData(list);
        }
    }
}
