package com.ss.android.ugc.aweme.im.business.group.adapter;

import X.AbstractC375870Ehi;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class NewAtMemberAdapter extends BaseSelectListAdapter<IMContact> {
    public final AbstractC375870Ehi F;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewAtMemberAdapter(AbstractC375870Ehi abstractC375870Ehi, LifecycleOwner owner) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.F = abstractC375870Ehi;
        this.z = 0;
        this.G = new ALambdaS996S0100000_8(this, 10);
    }
}
