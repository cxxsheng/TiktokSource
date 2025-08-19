package com.ss.android.ugc.aweme.usercenter.internal.debug;

import X.AbstractC380560EpH;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public final class UCDebugViewModel extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final NextLiveData<List<AbstractC380560EpH>> a = new NextLiveData<>();
    public final NextLiveData<List<AbstractC380560EpH>> b = new NextLiveData<>();
    public UCTable c = UCTable.FRIEND;
    public Job d;

    public final List<AbstractC380560EpH> Yk1() {
        List<AbstractC380560EpH> value = this.b.getValue();
        if (value == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return value;
    }
}
