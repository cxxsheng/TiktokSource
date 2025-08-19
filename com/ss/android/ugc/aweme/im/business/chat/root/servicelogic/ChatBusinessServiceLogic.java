package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class ChatBusinessServiceLogic extends RipsServiceLogic {
    public final MutableLiveData<InfoOtherResponse> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBusinessServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = new MutableLiveData<>();
    }
}
