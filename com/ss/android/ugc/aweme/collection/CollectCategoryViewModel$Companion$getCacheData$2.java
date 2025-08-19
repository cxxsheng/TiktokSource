package com.ss.android.ugc.aweme.collection;

import X.C19269810Kf;
import com.ss.android.ugc.aweme.collection.CollectCategoryViewModel;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public /* synthetic */ class CollectCategoryViewModel$Companion$getCacheData$2 extends FunctionReferenceImpl implements Function1<List<C19269810Kf>, List<C19269810Kf>> {
    public CollectCategoryViewModel$Companion$getCacheData$2(Object obj) {
        super(1, obj, CollectCategoryViewModel.Companion.class, "filterItem", "filterItem(Ljava/util/List;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final List<C19269810Kf> invoke(List<C19269810Kf> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return CollectCategoryViewModel.Companion.LIZ(p0);
    }
}
