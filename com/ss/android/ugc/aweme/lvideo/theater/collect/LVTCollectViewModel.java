package com.ss.android.ugc.aweme.lvideo.theater.collect;

import X.C09JA;
import X.C09JB;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lvideo.filter.utils.RetorfitUtilsKt;
import com.ss.android.ugc.aweme.lvideo.theater.presenter.TheaterApi;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes45.dex */
public final class LVTCollectViewModel extends ViewModel implements C09JB {
    public final Lazy a = RetorfitUtilsKt.LIZ(TheaterApi.class);
    public final MutableSharedFlow<C09JA> b = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);

    @Override // X.C09JB
    public final SharedFlow<C09JA> mQ() {
        return FlowKt.asSharedFlow(this.b);
    }

    public final void Yk1(String albumId, boolean z) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LVTCollectViewModel$collectVideo$1(this, albumId, z, null), 2, null);
    }
}
