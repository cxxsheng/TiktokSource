package com.ss.android.ugc.aweme.im.sdk.chat.rips.service;

import X.C1AK7;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class AbsUserInfoServiceLogic extends RipsServiceLogic {
    public abstract MutableLiveData<IMUser> LJIILLIIL();

    public abstract MutableLiveData<IMUser> LJIIZILJ();

    public abstract C1AK7<IMUser> LJIJ();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsUserInfoServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
