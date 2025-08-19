package com.ss.android.ugc.aweme.notice.merge;

import X.AbstractC1078260e3Z;
import X.C1070810drY;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes18.dex */
public final class CommentMergeViewModel extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public final NextLiveData<AbstractC1078260e3Z> a = new NextLiveData<>();
    public final C1070810drY b = new C1070810drY();
    public List<? extends Comment> c = new ArrayList();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(555));
    public Integer e = -1;
    public int f;

    public final Aweme getAweme() {
        return (Aweme) this.d.getValue();
    }
}
