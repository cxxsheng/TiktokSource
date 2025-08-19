package com.bytedance.user.engagement.hw.search.donate.service.impl;

import com.huawei.nb.searchmanager.client.model.IndexData;
import com.huawei.searchabilitymanager.client.BDSearchServiceAbilityKt;
import com.huawei.searchabilitymanager.client.SearchServiceAbility;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class HwFusionSearchServiceImpl$donation$doOnConnect$deleteResult$1 extends FunctionReferenceImpl implements Function1<List<? extends IndexData>, List<? extends IndexData>> {
    public HwFusionSearchServiceImpl$donation$doOnConnect$deleteResult$1(Object obj) {
        super(1, obj, BDSearchServiceAbilityKt.class, "deleteById", "deleteById(Lcom/huawei/searchabilitymanager/client/SearchServiceAbility;Ljava/util/List;)Ljava/util/List;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final List<IndexData> invoke(List<? extends IndexData> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return BDSearchServiceAbilityKt.deleteById((SearchServiceAbility) this.receiver, p0);
    }
}
