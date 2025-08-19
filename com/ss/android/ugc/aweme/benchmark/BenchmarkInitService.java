package com.ss.android.ugc.aweme.benchmark;

import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.services.external.bl.IBenchmarkInitService;

/* loaded from: classes21.dex */
public final class BenchmarkInitService implements IBenchmarkInitService {
    @Override // com.ss.android.ugc.aweme.services.external.bl.IBenchmarkInitService
    public LegoTask getBenchmarkInitComponent() {
        return new BenchmarkInitTask();
    }
}
