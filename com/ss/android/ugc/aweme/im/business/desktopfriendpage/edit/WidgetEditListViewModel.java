package com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit;

import X.C550860LcH;
import X.C552500Lev;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.sdk.common.ListViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes6.dex */
public final class WidgetEditListViewModel extends ListViewModel<C550860LcH> {
    public final List<C552500Lev> e = new ArrayList();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(243));

    public final NextLiveData<C550860LcH> kl1() {
        return (NextLiveData) this.f.getValue();
    }
}
