package com.ss.android.ugc.aweme.tools.beauty.manager;

import X.InterfaceC1393240mFb;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public final class BeautySourceHelper {
    public Job LIZ;

    public final void LIZ(InterfaceC1393240mFb beautySource, CoroutineScope scope, Function2<? super String, ? super String, int[]> composerNodeExclusionChecker) {
        Intrinsics.checkNotNullParameter(beautySource, "beautySource");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(composerNodeExclusionChecker, "composerNodeExclusionChecker");
        Job job = this.LIZ;
        if (job != null && !job.isCancelled()) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.LIZ = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new BeautySourceHelper$doUpdatePanelComposerData$1$2(beautySource, composerNodeExclusionChecker, null), 3, null);
    }
}
