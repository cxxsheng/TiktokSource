package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CoverOffsetServiceLogic extends RipsServiceLogic {
    public final MutableLiveData<Integer> c;
    public final MutableLiveData<Integer> d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverOffsetServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
    }
}
