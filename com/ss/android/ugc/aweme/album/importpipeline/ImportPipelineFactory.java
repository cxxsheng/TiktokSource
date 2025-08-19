package com.ss.android.ugc.aweme.album.importpipeline;

import X.AbstractC1880740yvt;
import X.C1880680yvn;
import X.C1880690yvo;
import X.C1880700yvp;
import X.C1880710yvq;
import X.C1880720yvr;
import X.C1880730yvs;
import android.content.Context;
import com.ss.android.ugc.aweme.album.importpipeline.pipelines.MixContentPipeline;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS164S1200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ImportPipelineFactory {
    public final Integer LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final Lazy LIZLLL;
    public AbstractC1880740yvt LJ;

    public final MixContentPipeline LIZIZ() {
        return (MixContentPipeline) this.LIZLLL.getValue();
    }

    public final MixContentPipeline LIZ() {
        AbstractC1880740yvt abstractC1880740yvt = this.LJ;
        if (Intrinsics.areEqual(abstractC1880740yvt, C1880680yvn.LIZ)) {
            return LIZIZ();
        }
        if (Intrinsics.areEqual(abstractC1880740yvt, C1880690yvo.LIZ)) {
            return LIZIZ();
        }
        if (Intrinsics.areEqual(abstractC1880740yvt, C1880700yvp.LIZ)) {
            return LIZIZ();
        }
        if (Intrinsics.areEqual(abstractC1880740yvt, C1880710yvq.LIZ)) {
            return LIZIZ();
        }
        if (Intrinsics.areEqual(abstractC1880740yvt, C1880720yvr.LIZ)) {
            return LIZIZ();
        }
        if (Intrinsics.areEqual(abstractC1880740yvt, C1880730yvs.LIZ)) {
            return LIZIZ();
        }
        throw new NoWhenBranchMatchedException();
    }

    public ImportPipelineFactory(String creationId, Context context, Integer num, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS164S1200000_37(creationId, context, this, 6));
        this.LJ = C1880680yvn.LIZ;
    }
}
