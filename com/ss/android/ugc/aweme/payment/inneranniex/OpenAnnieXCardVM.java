package com.ss.android.ugc.aweme.payment.inneranniex;

import X.C1573880qwx;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes6.dex */
public final class OpenAnnieXCardVM extends QViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1082));
    public final CoroutineScope b = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()));
    public final MutableSharedFlow<C1573880qwx> c = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public boolean d;
    public boolean e;

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.e = false;
    }

    public final void Yk1(C1573880qwx data) {
        String aid;
        Intrinsics.checkNotNullParameter(data, "data");
        String str = (String) this.a.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSchemaWithAnnieXCard for aid:");
        Aweme aweme = data.LJFF;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.i(str, StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new OpenAnnieXCardVM$openSchemaWithAnnieXCard$1(this, data, null), 3, null);
    }
}
