package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFans;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public /* synthetic */ class RecommendFansLoader$converter$1 extends FunctionReferenceImpl implements Function1<RecommendFans, IMContact> {
    public RecommendFansLoader$converter$1(Object obj) {
        super(1, obj, RecommendFansLoader.class, "convertInternal", "convertInternal(Lcom/ss/android/ugc/aweme/im/sdk/group/fansgroup/model/RecommendFans;)Lcom/ss/android/ugc/aweme/im/service/model/IMContact;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final IMContact invoke(RecommendFans p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return p0.LIZIZ();
    }
}
