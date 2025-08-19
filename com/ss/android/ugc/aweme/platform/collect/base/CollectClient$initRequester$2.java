package com.ss.android.ugc.aweme.platform.collect.base;

import X.InterfaceC1340780ksz;
import X.InterfaceC1340790kt0;
import X.InterfaceC1341160ktb;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final /* synthetic */ class CollectClient$initRequester$2 extends FunctionReferenceImpl implements Function2<Boolean, Exception, Unit> {
    public final /* synthetic */ CollectClient<InterfaceC1340790kt0, InterfaceC1341160ktb<Object>, InterfaceC1340780ksz, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectClient$initRequester$2(CollectClient<InterfaceC1340790kt0, InterfaceC1341160ktb<Object>, InterfaceC1340780ksz, Object> collectClient) {
        super(2, Intrinsics.Kotlin.class, "onError", "initRequester$onError(Lcom/ss/android/ugc/aweme/platform/collect/base/CollectClient;ZLjava/lang/Exception;)V", 0);
        this.this$0 = collectClient;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Exception exc) {
        invoke(bool.booleanValue(), exc);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, Exception p1) {
        ICollectEventManager.CollectEventReason collectEventReason;
        Intrinsics.checkNotNullParameter(p1, "p1");
        CollectClient<InterfaceC1340790kt0, InterfaceC1341160ktb<Object>, InterfaceC1340780ksz, Object> collectClient = this.this$0;
        T t2 = collectClient.LJIIJJI;
        if (t2 != 0) {
            collectClient.LJI.LJ(collectClient.LJIIIIZZ, t2, z, p1);
            collectClient.LJII.LIZ(collectClient, t2, z, collectClient.LJIIIIZZ, p1);
            collectClient.LJ.LIZIZ(z);
            ICollectEventManager<T> iCollectEventManager = collectClient.LIZJ;
            if (z) {
                collectEventReason = ICollectEventManager.CollectEventReason.COLLECT_FAIL;
            } else {
                collectEventReason = ICollectEventManager.CollectEventReason.UN_COLLECT_FAIL;
            }
            iCollectEventManager.LIZIZ(t2, collectEventReason, collectClient.LJIIIIZZ);
        }
    }
}
