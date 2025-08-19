package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import X.C802800VUl;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.network.ICustomServerResponseExtraInfoParser;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS148S1100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes17.dex */
public final class CustomResponseExtraParser {
    public static final CustomResponseExtraParser INSTANCE = new CustomResponseExtraParser();

    public final C802800VUl parseFromThrowable(Throwable th) {
        Set services;
        if (th == null || (services = ServiceManager.get().getServices(ICustomServerResponseExtraInfoParser.class)) == null) {
            return null;
        }
        return (C802800VUl) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(services), new ALambdaS907S0100000_23(th, 434)), new ALambdaS907S0100000_23(th, 435)));
    }

    public final C802800VUl from(String url, SsResponse<Object> ssResponse) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
        Set services = ServiceManager.get().getServices(ICustomServerResponseExtraInfoParser.class);
        if (services != null) {
            return (C802800VUl) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(services), new ALambdaS907S0100000_23(ssResponse, (SsResponse<Object>) 433)), new ALambdaS148S1100000_23(url, (String) ssResponse, (SsResponse<Object>) 11)));
        }
        return null;
    }
}
