package com.ss.android.ugc.aweme.memories.publish;

import X.C1387700m6f;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesSource;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public final class SourcePreLoader {
    public final CoroutineScope LIZ;
    public final LaunchConfig LIZIZ;
    public MemoriesSource LIZJ;
    public Job LIZLLL;
    public final Set<String> LJ;
    public final Set<String> LJFF;

    public final void LIZ() {
        if (this.LIZ == null) {
            return;
        }
        Job job = this.LIZLLL;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishSource<");
        sb.append(uuidRandomUUID);
        sb.append(">: SourcePreLoader start");
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        this.LIZLLL = BuildersKt__Builders_commonKt.launch$default(this.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SourcePreLoader$prepare$1(this, uuidRandomUUID, null), 2, null);
    }

    public SourcePreLoader(CoroutineScope coroutineScope, LaunchConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = coroutineScope;
        this.LIZIZ = config;
        this.LJ = new LinkedHashSet();
        this.LJFF = new LinkedHashSet();
    }
}
