package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C1841970xvM;
import X.InterfaceC1841700xuv;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImShareCandidateReduceExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RecentAllDataWithoutFansGroupSource extends C1841970xvM implements InterfaceC1841700xuv {
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 397));

    @Override // X.C1841970xvM, com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    public final Object LJIIJJI(Continuation<? super List<? extends Conversation>> continuation) {
        return this.LJFF.getValue();
    }

    @Override // X.InterfaceC1841700xuv
    public final void LIZJ(List<? extends IMContact> contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Iterator<T> it = contact.iterator();
        while (it.hasNext()) {
            ((IMContact) it.next()).putExtra("insert_type", "recent_chat");
        }
    }

    @Override // X.InterfaceC1841700xuv
    public final boolean LIZIZ(int i, List curList) {
        Intrinsics.checkNotNullParameter(curList, "curList");
        if (AbImShareCandidateReduceExp.LIZ().LIZ() && curList.size() >= AbImShareCandidateReduceExp.LIZ().LJ()) {
            return false;
        }
        return true;
    }
}
