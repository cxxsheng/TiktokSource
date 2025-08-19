package com.ss.android.ugc.aweme.draft.core;

import com.GlobalProxyLancet;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes2.dex */
public final class DraftScope implements CoroutineScope {
    public static final DraftScope INSTANCE = new DraftScope();
    public static final CompletableJob a = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(a);
    }
}
