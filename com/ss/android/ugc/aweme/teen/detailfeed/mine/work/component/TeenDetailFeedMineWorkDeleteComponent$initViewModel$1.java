package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component;

import X.AbstractC1970207gv;
import X.C0LSD;
import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public final /* synthetic */ class TeenDetailFeedMineWorkDeleteComponent$initViewModel$1 extends FunctionReferenceImpl implements Function1<List<? extends Aweme>, Unit> {
    public TeenDetailFeedMineWorkDeleteComponent$initViewModel$1(Object obj) {
        super(1, obj, C0LSD.class, "handleAwemeList", "handleAwemeList(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Aweme> list) {
        invoke2(list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<? extends Aweme> list) {
        Activity activity;
        AbstractC1970207gv abstractC1970207gv = (AbstractC1970207gv) this.receiver;
        abstractC1970207gv.getClass();
        if ((list == null || list.isEmpty()) && (activity = abstractC1970207gv.getActivity()) != null) {
            activity.finish();
        }
    }
}
