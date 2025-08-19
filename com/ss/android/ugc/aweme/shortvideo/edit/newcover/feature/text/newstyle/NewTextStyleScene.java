package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle;

import X.AbstractC1371610lgi;
import X.AbstractC2201941Azt;
import X.AbstractC714320RtL;
import X.C0U1U;
import X.C0U1W;
import X.C1371280lgB;
import X.C1371290lgC;
import X.C1371380lgL;
import X.C1395270mIs;
import X.C1IGZ;
import X.C515330K2u;
import X.InterfaceC1371190lg2;
import X.InterfaceC1371250lg8;
import X.InterfaceC769530U0m;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextStyleScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes24.dex */
public final class NewTextStyleScene extends AbstractC2201941Azt implements C1IGZ {
    public final EffectTextManager a;

    public NewTextStyleScene(EffectTextManager effectTextManager) {
        this.a = effectTextManager;
    }

    @Override // X.C1IGZ
    public final void LJJIJIIJI(String layerID) {
        Intrinsics.checkNotNullParameter(layerID, "layerID");
    }

    @Override // X.C1IGZ
    public final void LJJIJIL(AbstractC1371610lgi lastLayer) {
        Intrinsics.checkNotNullParameter(lastLayer, "lastLayer");
    }

    @Override // X.C1IGZ
    public final void LJJJI(String layerID) {
        Intrinsics.checkNotNullParameter(layerID, "layerID");
    }

    @Override // X.C1IGZ
    public final void LLIIL(AbstractC1371610lgi layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
    }

    @Override // X.C1IGZ
    public final void LLJI(AbstractC1371610lgi layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextStyleScene$onViewCreated$2", f = "NewTextStyleScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextStyleScene$onViewCreated$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<C1371380lgL, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $view;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(View view, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$view, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C1371380lgL c1371380lgL, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(c1371380lgL, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ((NewTextStyleEditLayout) this.$view).LJIIIZ((C1371380lgL) this.L$0);
                C1371290lgC c1371290lgC = ((NewTextStyleEditLayout) this.$view).j;
                if (c1371290lgC != null) {
                    c1371290lgC.LJFF();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextStyleScene$onViewCreated$3", f = "NewTextStyleScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextStyleScene$onViewCreated$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $view;
        public /* synthetic */ int I$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(View view, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$view, continuation);
            anonymousClass3.I$0 = ((Number) obj).intValue();
            return anonymousClass3;
        }

        public final Object invoke(int i, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
            return invoke(num.intValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ((NewTextStyleEditLayout) this.$view).LJIIIIZZ(this.I$0);
                NewTextStyleEditLayout newTextStyleEditLayout = (NewTextStyleEditLayout) this.$view;
                ColorSelectLayout colorSelectLayout = newTextStyleEditLayout.b;
                if (colorSelectLayout != null) {
                    colorSelectLayout.setSelectColorView(newTextStyleEditLayout.h);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.C1IGZ
    public final void LJJIJIIJIL(AbstractC1371610lgi layer, AbstractC1371610lgi abstractC1371610lgi) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        if (layer instanceof AbstractC714320RtL) {
            C1395270mIs.LIZJ(0L, new ALambdaS554S0200000_29(this, layer, 55));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC769530U0m interfaceC769530U0m;
        C0U1U c0u1uLJIJI;
        EffectTextManager effectTextManager;
        EffectTextViewModel effectTextViewModel;
        MutableLiveData<Pair<C1371280lgB, Boolean>> mutableLiveData;
        EffectTextViewModel effectTextViewModel2;
        MutableLiveData<AbstractC1371610lgi> mutableLiveData2;
        EffectTextViewModel effectTextViewModel3;
        SharedFlow<Integer> sharedFlow;
        Flow flowOnEach;
        EffectTextViewModel effectTextViewModel4;
        SharedFlow<C1371380lgL> sharedFlow2;
        Flow flowOnEach2;
        List<C0U1W> list;
        EffectTextViewModel effectTextViewModel5;
        MutableLiveData<AbstractC1371610lgi> mutableLiveData3;
        InterfaceC769530U0m interfaceC769530U0m2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (view instanceof NewTextStyleEditLayout) {
            EffectTextManager effectTextManager2 = this.a;
            if (effectTextManager2 != null && (interfaceC769530U0m2 = effectTextManager2.b) != null) {
                interfaceC769530U0m2.LJII((InterfaceC1371250lg8) view);
            }
            NewTextStyleEditLayout newTextStyleEditLayout = (NewTextStyleEditLayout) view;
            newTextStyleEditLayout.setTextStyleChangeListener(new InterfaceC1371190lg2() { // from class: X.0lgS
                @Override // X.InterfaceC1371190lg2
                public final void LIZLLL(int i) {
                    EffectTextViewModel effectTextViewModel6;
                    EffectTextManager effectTextManager3 = this.LIZ.a;
                    if (effectTextManager3 != null && (effectTextViewModel6 = effectTextManager3.c) != null) {
                        effectTextViewModel6.Yk1(i);
                    }
                }

                @Override // X.InterfaceC1371190lg2
                public final void LIZ(C1371380lgL fontType) {
                    EffectTextViewModel effectTextViewModel6;
                    Intrinsics.checkNotNullParameter(fontType, "fontType");
                    EffectTextManager effectTextManager3 = this.LIZ.a;
                    if (effectTextManager3 != null && (effectTextViewModel6 = effectTextManager3.c) != null) {
                        effectTextViewModel6.Zk1(fontType);
                    }
                }

                @Override // X.InterfaceC1371190lg2
                public final void LIZJ(C1371280lgB style) {
                    EffectTextViewModel effectTextViewModel6;
                    MutableLiveData<Pair<C1371280lgB, Boolean>> mutableLiveData4;
                    Intrinsics.checkNotNullParameter(style, "style");
                    EffectTextManager effectTextManager3 = this.LIZ.a;
                    if (effectTextManager3 != null && (effectTextViewModel6 = effectTextManager3.c) != null && (mutableLiveData4 = effectTextViewModel6.e) != null) {
                        mutableLiveData4.setValue(TuplesKt.to(style, Boolean.FALSE));
                    }
                }

                @Override // X.InterfaceC1371190lg2
                public final void LJ(C1371280lgB style) {
                    EffectTextViewModel effectTextViewModel6;
                    MutableLiveData<Pair<C1371280lgB, Boolean>> mutableLiveData4;
                    Intrinsics.checkNotNullParameter(style, "style");
                    EffectTextManager effectTextManager3 = this.LIZ.a;
                    if (effectTextManager3 != null && (effectTextViewModel6 = effectTextManager3.c) != null && (mutableLiveData4 = effectTextViewModel6.e) != null) {
                        mutableLiveData4.setValue(TuplesKt.to(style, Boolean.TRUE));
                    }
                }

                @Override // X.InterfaceC1371190lg2
                public final void LIZIZ(InterfaceC1371260lg9 record) {
                    EffectTextViewModel effectTextViewModel6;
                    MutableLiveData<AbstractC1371610lgi> mutableLiveData4;
                    AbstractC1371610lgi value;
                    C1371470lgU c1371470lgU;
                    Intrinsics.checkNotNullParameter(record, "record");
                    EffectTextManager effectTextManager3 = this.LIZ.a;
                    if (effectTextManager3 != null && (effectTextViewModel6 = effectTextManager3.c) != null && (mutableLiveData4 = effectTextViewModel6.j) != null && (value = mutableLiveData4.getValue()) != null) {
                        NewTextStyleScene newTextStyleScene = this.LIZ;
                        AbstractC1371610lgi abstractC1371610lgiLJIIIIZZ = newTextStyleScene.a.b.LJIJI().LJIIIIZZ(value.LIZ);
                        if (abstractC1371610lgiLJIIIIZZ != null) {
                            if (abstractC1371610lgiLJIIIIZZ instanceof C1371560lgd) {
                                c1371470lgU = new C1371470lgU(((C1371560lgd) abstractC1371610lgiLJIIIIZZ).LJIILJJIL.LIZ(), 1);
                            } else {
                                C1371280lgB c1371280lgBLIZ = null;
                                if (!(abstractC1371610lgiLJIIIIZZ instanceof C1371550lgc)) {
                                    return;
                                }
                                C1371550lgc c1371550lgc = (C1371550lgc) abstractC1371610lgiLJIIIIZZ;
                                C1371490lgW c1371490lgW = new C1371490lgW(c1371550lgc.LJIILJJIL, c1371550lgc.LJIILL);
                                C1371280lgB c1371280lgB = (C1371280lgB) CollectionsKt___CollectionsKt.firstOrNull((List) c1371550lgc.LJIILIIL);
                                if (c1371280lgB != null) {
                                    c1371280lgBLIZ = c1371280lgB.LIZ();
                                }
                                c1371470lgU = new C1371470lgU(c1371490lgW, c1371280lgBLIZ);
                            }
                            newTextStyleScene.a.b.LJIILLIIL(new C1371480lgV(abstractC1371610lgiLJIIIIZZ.LIZ, record, c1371470lgU));
                        }
                    }
                }
            });
            EffectTextManager effectTextManager3 = this.a;
            if ((effectTextManager3 == null || (effectTextViewModel5 = effectTextManager3.c) == null || (mutableLiveData3 = effectTextViewModel5.j) == null || mutableLiveData3.getValue() == null) && (effectTextManager = this.a) != null && (effectTextViewModel = effectTextManager.c) != null && (mutableLiveData = effectTextViewModel.e) != null) {
                mutableLiveData.setValue(TuplesKt.to(newTextStyleEditLayout.getMCurrentTextStyle$tools_creative_camera_edit_release(), Boolean.TRUE));
            }
            EffectTextManager effectTextManager4 = this.a;
            if (effectTextManager4 != null && (list = effectTextManager4.f) != null) {
                ((ArrayList) list).add(view);
            }
            EffectTextManager effectTextManager5 = this.a;
            if (effectTextManager5 != null && (effectTextViewModel4 = effectTextManager5.c) != null && (sharedFlow2 = effectTextViewModel4.n) != null && (flowOnEach2 = FlowKt.onEach(sharedFlow2, new AnonymousClass2(view, null))) != null) {
                FlowKt.launchIn(flowOnEach2, LifecycleOwnerKt.getLifecycleScope(this));
            }
            EffectTextManager effectTextManager6 = this.a;
            if (effectTextManager6 != null && (effectTextViewModel3 = effectTextManager6.c) != null && (sharedFlow = effectTextViewModel3.l) != null && (flowOnEach = FlowKt.onEach(sharedFlow, new AnonymousClass3(view, null))) != null) {
                FlowKt.launchIn(flowOnEach, LifecycleOwnerKt.getLifecycleScope(this));
            }
            EffectTextManager effectTextManager7 = this.a;
            if (effectTextManager7 != null && (effectTextViewModel2 = effectTextManager7.c) != null && (mutableLiveData2 = effectTextViewModel2.j) != null) {
                Context context = newTextStyleEditLayout.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                mutableLiveData2.observe((ComponentActivity) context, new C515330K2u(new ALambdaS502S0200000_29(view, this, 66)));
            }
        }
        EffectTextManager effectTextManager8 = this.a;
        if (effectTextManager8 != null && (interfaceC769530U0m = effectTextManager8.b) != null && (c0u1uLJIJI = interfaceC769530U0m.LJIJI()) != null) {
            c0u1uLJIJI.LJIIIZ(this);
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d202c, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
