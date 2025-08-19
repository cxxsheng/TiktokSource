package com.ss.android.ugc.aweme.mix.service;

import X.C554320Lhr;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public interface IMixDataService {
    MixLandscapeDataSource LIZ(String str, MixStruct mixStruct, long j, List list, Function1 function1);

    CompilationFlow LIZIZ(String str, MixStruct mixStruct, long j, List<? extends Aweme> list, C554320Lhr c554320Lhr);
}
