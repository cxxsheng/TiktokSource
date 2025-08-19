package com.ss.android.ugc.aweme.fund.transfer.viewmodel;

import X.C0LYY;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes6.dex */
public final class GroupSplitBillViewModel extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final Lazy a;

    public GroupSplitBillViewModel() {
        new NextLiveData();
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(466));
        new C0LYY(CoroutineExceptionHandler.Key);
    }

    public static Object Yk1(String str, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new GroupSplitBillViewModel$querySplitBillInfo$2(str, null), continuation);
    }
}
