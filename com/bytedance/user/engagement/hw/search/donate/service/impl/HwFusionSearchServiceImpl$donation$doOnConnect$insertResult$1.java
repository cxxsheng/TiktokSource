package com.bytedance.user.engagement.hw.search.donate.service.impl;

import com.huawei.nb.searchmanager.client.model.IndexData;
import com.huawei.searchabilitymanager.client.SearchServiceAbility;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes3.dex */
public final /* synthetic */ class HwFusionSearchServiceImpl$donation$doOnConnect$insertResult$1 extends FunctionReferenceImpl implements Function1<List<IndexData>, List<IndexData>> {
    public HwFusionSearchServiceImpl$donation$doOnConnect$insertResult$1(Object obj) {
        super(1, obj, SearchServiceAbility.class, "insert", "insert(Ljava/util/List;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final List<IndexData> invoke(List<IndexData> list) {
        return ((SearchServiceAbility) this.receiver).insert(list);
    }
}
