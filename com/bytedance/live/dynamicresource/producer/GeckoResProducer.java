package com.bytedance.live.dynamicresource.producer;

import X.C17G3;
import X.InterfaceC792240Uvj;
import com.bytedance.live.dynamicresource.client.ResourceClientContext;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.ALambdaS32S0600000_43;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GeckoResProducer<EntranceModel, LayoutConfig, RouterKey> implements C17G3<EntranceModel, LayoutConfig, RouterKey> {
    public final InterfaceC792240Uvj LIZ;
    public EntranceModel LIZIZ;
    public final Map<RouterKey, LayoutConfig> LIZJ;

    @Override // X.C17G3
    public final void LIZIZ(RouterKey routerKey, ResourceClientContext<EntranceModel, LayoutConfig, RouterKey> context, LayoutConfig res) {
        Intrinsics.checkNotNullParameter(routerKey, "routerKey");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(res, "res");
    }

    public GeckoResProducer(InterfaceC792240Uvj provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LIZJ = new LinkedHashMap();
    }

    @Override // X.C17G3
    public final LayoutConfig LIZJ(RouterKey routerKey, ResourceClientContext<EntranceModel, LayoutConfig, RouterKey> context) {
        Intrinsics.checkNotNullParameter(routerKey, "routerKey");
        Intrinsics.checkNotNullParameter(context, "context");
        return (LayoutConfig) ((LinkedHashMap) this.LIZJ).get(routerKey);
    }

    @Override // X.C17G3
    public final Disposable LIZ(RouterKey routerKey, ResourceClientContext<EntranceModel, LayoutConfig, RouterKey> context, Function1<? super LayoutConfig, Unit> onSuccess, final Function1<? super Throwable, Unit> onFail) {
        Intrinsics.checkNotNullParameter(routerKey, "routerKey");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Disposable disposableFromAction = Disposables.INSTANCE.fromAction(AFLambdaS341S0000000_43.get$arr$(89));
        EntranceModel entrancemodel = this.LIZIZ;
        ALambdaS32S0600000_43 aLambdaS32S0600000_43 = new ALambdaS32S0600000_43((GeckoResProducer) this, (GeckoResProducer<EntranceModel, LayoutConfig, ResourceClientContext<EntranceModel, LayoutConfig, RouterKey>>) routerKey, context, (ResourceClientContext<EntranceModel, LayoutConfig, ResourceClientContext<EntranceModel, LayoutConfig, RouterKey>>) disposableFromAction, (Disposable) onSuccess, (Function1) onFail, (Function1<? super Throwable, Unit>) 2);
        if (entrancemodel == null) {
            this.LIZ.LIZ(context.LIZ(context.LJ), context.LJI, new ALambdaS512S0200000_39(this, (GeckoResProducer<Object, Object, Object>) aLambdaS32S0600000_43, (Function1<Object, Unit>) 169), new Function1<Throwable, Unit>() { // from class: com.bytedance.live.dynamicresource.producer.GeckoResProducer$getEntranceFile$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable it = th;
                    Intrinsics.checkNotNullParameter(it, "it");
                    onFail.invoke(it);
                    return Unit.INSTANCE;
                }
            });
            return disposableFromAction;
        }
        aLambdaS32S0600000_43.invoke(entrancemodel);
        return disposableFromAction;
    }
}
