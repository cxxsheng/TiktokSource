package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C734060Sk5;
import X.InterfaceC1371980lhJ;
import X.InterfaceC1374030lkc;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$61 extends FunctionReferenceImpl implements Function2<SlotsType, String, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$61(Object obj) {
        super(2, obj, NewInfiniSubtitleViewComponent.class, "requestAnotherAndApplyTemplate", "requestAnotherAndApplyTemplate(Lcom/ss/android/ugc/aweme/tools/infini/subtitle/ui/v2/SlotsType;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(SlotsType slotsType, String str) {
        invoke2(slotsType, str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final SlotsType p0, final String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        final NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        newInfiniSubtitleViewComponent.getClass();
        if ((p0 == SlotsType.ORIGINAL && !newInfiniSubtitleViewComponent.getState().LJIL) || (p0 == SlotsType.MUSIC && !newInfiniSubtitleViewComponent.getState().LJJ)) {
            newInfiniSubtitleViewComponent.a1(p0);
            return;
        }
        Effect effectA0 = newInfiniSubtitleViewComponent.A0();
        C734060Sk5 c734060Sk5A0 = newInfiniSubtitleViewComponent.I0().A0();
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$requestAnotherSubtitle$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<Boolean> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                InterfaceC1371980lhJ interfaceC1371980lhJQ0 = newInfiniSubtitleViewComponent.Q0();
                SlotsType slotsType = p0;
                String str = p1;
                final NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent2 = newInfiniSubtitleViewComponent;
                interfaceC1371980lhJQ0.cs(slotsType, str, new InterfaceC1374030lkc() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$requestAnotherSubtitle$1.1
                    @Override // X.InterfaceC1374030lkc
                    public final void LIZIZ() {
                        newInfiniSubtitleViewComponent2.setState(AFLambdaS387S0000000_29.get$arr$(390));
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(newInfiniSubtitleViewComponent2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NewInfiniSubtitleViewComponent$requestAnotherSubtitle$1$1$onStartRequest$2(newInfiniSubtitleViewComponent2, null), 2, null);
                    }

                    @Override // X.InterfaceC1374030lkc
                    public final void LIZ(ArrayList<UtteranceWithWords> subtitles) {
                        Intrinsics.checkNotNullParameter(subtitles, "subtitles");
                        emitter.onSuccess(Boolean.TRUE);
                    }

                    @Override // X.InterfaceC1374030lkc
                    public final void onError(String error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        emitter.onError(NewInfiniSubtitleViewComponent.RequestAndApplyTemplateError.RequestSubtitleError.INSTANCE);
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        singleCreate.doOnSuccess(new AConsumerS116S0100000_29((Function1) new ALambdaS502S0200000_29(effectA0, newInfiniSubtitleViewComponent, 174), 142)).observeOn(AndroidSchedulers.mainThread()).flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS252S0300000_29(newInfiniSubtitleViewComponent, effectA0, c734060Sk5A0, 63), 22)).doOnSuccess(new AConsumerS116S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(389), 142)).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS502S0200000_29(newInfiniSubtitleViewComponent, p0, 176), 142), new AConsumerS116S0100000_29((Function1) new ALambdaS502S0200000_29(newInfiniSubtitleViewComponent, p0, 177), 142));
    }
}
