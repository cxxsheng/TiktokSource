package com.ss.android.ugc.tools.infosticker.repository.internal;

import X.C413500G3d;
import X.C413510G3e;
import X.InterfaceC413530G3g;
import X.InterfaceC413540G3h;
import Y.AConsumerS97S0100000_9;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import io.reactivex.Observable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DefaultLegacyInfoStickerRepository implements InterfaceC413530G3g {
    public final InterfaceC413540G3h LIZ;
    public final ConcurrentHashMap<String, EffectCategoryResponse> LIZIZ;

    @Override // X.InterfaceC413530G3g
    public final Observable<C413500G3d> LJJIIJZLJL() {
        Observable<C413500G3d> observableRequest = this.LIZ.request();
        observableRequest.doOnNext(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 1172), 107));
        return observableRequest;
    }

    public DefaultLegacyInfoStickerRepository(C413510G3e dataFetcher) {
        Intrinsics.checkNotNullParameter(dataFetcher, "dataFetcher");
        this.LIZ = dataFetcher;
        this.LIZIZ = new ConcurrentHashMap<>();
    }
}
