package com.ss.android.ugc.aweme.tools.infini.sticker.panel;

import X.C1GAI;
import X.C739500Ssr;
import Y.AConsumerS116S0100000_29;
import Y.AObjectS132S0300000_29;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.infoSticker.InfoStickerRepository;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniStickerPanelComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function2<Effect, StickerMobParams, Unit> {
    public InfiniStickerPanelComponent$sceneActions$1$2(Object obj) {
        super(2, obj, InfiniStickerPanelComponent.class, "requestSelectEffect", "requestSelectEffect(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;Lcom/ss/android/ugc/aweme/editSticker/model/StickerMobParams;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Effect effect, StickerMobParams stickerMobParams) {
        invoke2(effect, stickerMobParams);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final Effect p0, StickerMobParams stickerMobParams) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(p0, "p0");
        final InfiniStickerPanelComponent infiniStickerPanelComponent = (InfiniStickerPanelComponent) this.receiver;
        infiniStickerPanelComponent.getClass();
        if (C739500Ssr.LJIIZILJ(p0)) {
            final String strLIZ = C1GAI.LIZ(7);
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0lPP
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Pair<Effect, String>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    MutableLiveData mutableLiveDataLIZ = ((InfoStickerRepository) infiniStickerPanelComponent.o.getValue()).LIZ(strLIZ);
                    mutableLiveDataLIZ.observeForever(new AObjectS132S0300000_29(emitter, p0, mutableLiveDataLIZ, 1));
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
            Disposable disposableSubscribe = singleCreate.subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS490S0200000_17(infiniStickerPanelComponent, stickerMobParams, 375), 138), new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(infiniStickerPanelComponent, 1007), 138));
            infiniStickerPanelComponent.p.add(disposableSubscribe);
            Intrinsics.checkNotNull(disposableSubscribe);
            return;
        }
        if (C739500Ssr.LIZLLL(p0)) {
            infiniStickerPanelComponent.UY(p0, infiniStickerPanelComponent.d);
            return;
        }
        if (C739500Ssr.LJIILLIIL(p0)) {
            return;
        }
        int iLIZIZ = C739500Ssr.LIZIZ(p0);
        if (iLIZIZ == 2 || (iLIZIZ != 3 && iLIZIZ != 4)) {
            strValueOf = null;
        } else {
            strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        }
        infiniStickerPanelComponent.e4(p0, strValueOf, stickerMobParams);
    }
}
