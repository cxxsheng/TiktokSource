package com.ss.android.ugc.aweme.wavepublish.cloudcompile;

import com.ss.android.ugc.aweme.shortvideo.publish.PublishConfigModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniCloudCompileManager$1$1$onCompileDone$1 extends AdaptedFunctionReference implements Function1<PublishConfigModel, Unit> {
    public InfiniCloudCompileManager$1$1$onCompileDone$1(Object obj) {
        super(1, obj, InfiniCloudCompileManager.class, "onCloudCompileDone", "onCloudCompileDone(Lcom/ss/android/ugc/aweme/shortvideo/publish/PublishConfigModel;)Lkotlin/Unit;", 8);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PublishConfigModel publishConfigModel) {
        invoke2(publishConfigModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PublishConfigModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniCloudCompileManager infiniCloudCompileManager = (InfiniCloudCompileManager) this.receiver;
        infiniCloudCompileManager.getClass();
        infiniCloudCompileManager.LJII(new ALambdaS543S0200000_18(p0, infiniCloudCompileManager, 105));
    }
}
