package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C13IO;
import X.C13IQ;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes45.dex */
public final class PitayaLifeSmartPreloadViewModel extends ViewModel {
    public boolean a;
    public final Set<C13IQ> b = Collections.synchronizedSet(new LinkedHashSet());
    public final Set<C13IO> c = Collections.synchronizedSet(new LinkedHashSet());
    public final List<String> d = Collections.synchronizedList(new ArrayList());
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(808));

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        try {
            CoroutineScopeKt.cancel$default((CoroutineScope) this.e.getValue(), null, 1, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.xb.PitayaLifeSmartPreloadViewModel", "ocle2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
