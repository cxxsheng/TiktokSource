package com.ss.android.ugc.aweme.feed.cocreate;

import X.C23571095i;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.ugc.aweme.CoCreatorStruct;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes45.dex */
public final class CoCreateVM extends ViewModel {
    public final QLiveData<C23571095i> a = new QLiveData<>();
    public final QLiveData<CoCreatorStruct> b = new QLiveData<>();
    public final QLiveData<Pair<String, Boolean>> c = new QLiveData<>();
    public String d = "";
    public final MutableSharedFlow<FollowStatus> e = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);

    public final void Yk1(FollowStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CoCreateVM$receivedFollowEvent$1(this, status, null), 3, null);
    }
}
