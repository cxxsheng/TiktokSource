package com.bytedance.ies.ugc.aweme.classroom.datasource;

import X.C373940Eeb;
import com.bytedance.ies.ugc.aweme.classroom.bean.JoinVipImGroupResponse;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ClassroomVipServiceEntranceModel extends QViewModel {
    public final void Yk1(long j, Function1<? super JoinVipImGroupResponse, Unit> joinSuccess) {
        Intrinsics.checkNotNullParameter(joinSuccess, "joinSuccess");
        C373940Eeb.LIZ(QViewModelKt.getViewModelScope(this), null, null, new ClassroomVipServiceEntranceModel$joinVipGroup$1(j, joinSuccess, null), 7);
    }
}
