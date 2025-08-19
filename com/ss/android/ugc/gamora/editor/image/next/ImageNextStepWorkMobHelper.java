package com.ss.android.ugc.gamora.editor.image.next;

import X.C1370670lfC;
import X.C1G59;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes5.dex */
public final class ImageNextStepWorkMobHelper {
    public final VideoPublishEditModel LIZ;
    public long LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;

    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        long j = this.LIZLLL;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ImageNextStepWorkMobHelper$markNextStepWorkEnd$1(this, this.LIZJ, j, this.LJ, null), 3, null);
        this.LIZIZ = 0L;
        this.LIZJ = 0;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageNextStep:workEnd] next step work cost ");
        sb.append(jCurrentTimeMillis);
        StringBuilderCache.release(sb);
        C1370670lfC tag = C1370670lfC.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public ImageNextStepWorkMobHelper(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
        this.LIZIZ = System.currentTimeMillis();
        this.LIZLLL = -1L;
        this.LJ = -1L;
    }
}
