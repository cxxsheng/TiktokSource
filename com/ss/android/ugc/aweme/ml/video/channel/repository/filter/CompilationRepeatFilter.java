package com.ss.android.ugc.aweme.ml.video.channel.repository.filter;

import X.C1699130uCy;
import X.C1B47;
import X.C21331418Td;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CompilationRepeatFilter implements IDataFilter {
    public static volatile CompilationRepeatFilter LIZIZ;
    public final Set<String> LIZ = new LinkedHashSet();

    public static CompilationRepeatFilter LIZJ() {
        if (LIZIZ == null) {
            synchronized (CompilationRepeatFilter.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CompilationRepeatFilter();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf("0");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    public final boolean isMeetCondition(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (CompilationDistributionStyleExperiment.LIZ() && C1699130uCy.LJIIIIZZ(source)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    public final boolean LIZ(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.LIZ.contains(source.getMixId())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DataFilterManager: repeat compilation filter , ");
            sb.append(source.getAid());
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            C1B47.LIZ(9, null, source.getAid());
            return true;
        }
        Set<String> set = this.LIZ;
        String mixId = source.getMixId();
        Intrinsics.checkNotNullExpressionValue(mixId, "getMixId(...)");
        set.add(mixId);
        return false;
    }
}
