package com.ss.android.ugc.aweme.external.model;

import X.C0TKC;
import X.C0TLV;
import X.C0TLX;
import X.C0TLY;
import com.ss.android.ugc.aweme.services.external.model.IAVModelService;
import com.ss.android.ugc.aweme.services.external.model.IAvPublishManagerModelService;
import com.ss.android.ugc.aweme.services.external.model.IAvPublishModelService;
import com.ss.android.ugc.aweme.services.external.model.IAvShortVideoService;
import com.ss.android.ugc.aweme.services.external.model.IAvVideoPublishEditModelService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

/* loaded from: classes11.dex */
public final class AvModelServiceImpl implements IAVModelService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(111));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(110));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(108));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(109));

    @Override // com.ss.android.ugc.aweme.services.external.model.IAVModelService
    public final IAvPublishManagerModelService publishManagerModelService() {
        return (C0TLY) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.model.IAVModelService
    public final IAvPublishModelService publishModelService() {
        return (C0TLV) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.model.IAVModelService
    public final IAvShortVideoService shortVideoService() {
        return (C0TLX) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.model.IAVModelService
    public final IAvVideoPublishEditModelService videoPublishEditModelService() {
        return (C0TKC) this.LIZ.getValue();
    }
}
