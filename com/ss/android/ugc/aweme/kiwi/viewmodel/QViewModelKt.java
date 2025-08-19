package com.ss.android.ugc.aweme.kiwi.viewmodel;

import X.C548140LUz;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes6.dex */
public final class QViewModelKt {
    public static final CoroutineScope getViewModelScope(QViewModel qViewModel) {
        Intrinsics.checkNotNullParameter(qViewModel, "<this>");
        CoroutineScope coroutineScope = (CoroutineScope) qViewModel.getTag("QViewModel.JOB_KEY");
        if (coroutineScope != null) {
            return coroutineScope;
        }
        return (CoroutineScope) qViewModel.setTagIfAbsent("QViewModel.JOB_KEY", new C548140LUz(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain())));
    }
}
