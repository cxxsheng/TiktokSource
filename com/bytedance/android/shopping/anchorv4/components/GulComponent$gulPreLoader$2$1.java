package com.bytedance.android.shopping.anchorv4.components;

import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes53.dex */
public /* synthetic */ class GulComponent$gulPreLoader$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public GulComponent$gulPreLoader$2$1(Object obj) {
        super(0, obj, GulComponent.class, "doGulPrefetch", "doGulPrefetch()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        GulComponent gulComponent = (GulComponent) this.receiver;
        if (!gulComponent.d) {
            IECMallFeedComponent iECMallFeedComponent = gulComponent.e;
            if (iECMallFeedComponent != null) {
                iECMallFeedComponent.prefetch();
            }
            gulComponent.d = true;
        }
    }
}
