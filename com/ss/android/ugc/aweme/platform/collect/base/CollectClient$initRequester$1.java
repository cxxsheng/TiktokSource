package com.ss.android.ugc.aweme.platform.collect.base;

import X.InterfaceC1340780ksz;
import X.InterfaceC1340790kt0;
import X.InterfaceC1340810kt2;
import X.InterfaceC1341160ktb;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final /* synthetic */ class CollectClient$initRequester$1 extends FunctionReferenceImpl implements Function2<Boolean, Object, Unit> {
    public final /* synthetic */ CollectClient<InterfaceC1340790kt0, InterfaceC1341160ktb<Object>, InterfaceC1340780ksz, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectClient$initRequester$1(CollectClient<InterfaceC1340790kt0, InterfaceC1341160ktb<Object>, InterfaceC1340780ksz, Object> collectClient) {
        super(2, Intrinsics.Kotlin.class, "onSuccess", "initRequester$onSuccess(Lcom/ss/android/ugc/aweme/platform/collect/base/CollectClient;ZLjava/lang/Object;)V", 0);
        this.this$0 = collectClient;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Object obj) {
        invoke(bool.booleanValue(), obj);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, Object obj) {
        ICollectEventManager.CollectEventReason collectEventReason;
        CollectClient<InterfaceC1340790kt0, InterfaceC1341160ktb<Object>, InterfaceC1340780ksz, Object> collectClient = this.this$0;
        T t2 = collectClient.LJIIJJI;
        if (t2 != 0) {
            collectClient.LJ.LJ(obj, z);
            collectClient.LJI.LIZLLL(collectClient.LJIIIIZZ, t2, z, obj);
            collectClient.LJII.LIZIZ(collectClient, t2, z, collectClient.LJIIIIZZ, obj);
            Iterator it = ((Set) collectClient.LJIIJ.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1340810kt2) it.next()).LIZ(obj, z);
            }
            ICollectEventManager<T> iCollectEventManager = collectClient.LIZJ;
            if (z) {
                collectEventReason = ICollectEventManager.CollectEventReason.COLLECT_SUCCESS;
            } else {
                collectEventReason = ICollectEventManager.CollectEventReason.UN_COLLECT_SUCCESS;
            }
            iCollectEventManager.LIZIZ(t2, collectEventReason, collectClient.LJIIIIZZ);
        }
    }
}
