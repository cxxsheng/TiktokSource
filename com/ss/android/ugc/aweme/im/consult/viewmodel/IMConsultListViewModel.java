package com.ss.android.ugc.aweme.im.consult.viewmodel;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.im.consult.IMConsultMsgManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class IMConsultListViewModel extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(338));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(341));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(340));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(339));

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        IMConsultMsgManager.LJ = null;
        IMConsultMsgManager.LJFF = null;
    }
}
