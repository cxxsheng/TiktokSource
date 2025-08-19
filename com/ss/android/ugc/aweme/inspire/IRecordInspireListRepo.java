package com.ss.android.ugc.aweme.inspire;

import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.rv.ICategory;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public interface IRecordInspireListRepo {
    boolean hasMore(ICategory iCategory);

    Object loadMore(ICategory iCategory, Continuation<? super List<MaterialDetail>> continuation);

    Object refresh(ICategory iCategory, Continuation<? super List<MaterialDetail>> continuation);

    void release();
}
