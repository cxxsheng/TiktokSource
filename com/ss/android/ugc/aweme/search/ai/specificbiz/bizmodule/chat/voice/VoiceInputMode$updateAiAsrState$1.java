package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.voice;

import X.AbstractC1206910hP4;
import X.C0UO5;
import X.C898510Z6o;
import X.InterfaceC1202680hIF;
import X.InterfaceC1206880hP1;
import X.InterfaceC891850Ys0;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.asr.AiAsrStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes20.dex */
public final class VoiceInputMode$updateAiAsrState$1 extends Lambda implements Function1<SearchAiViewModel, Unit> {
    public final /* synthetic */ boolean $isRecording;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceInputMode$updateAiAsrState$1(boolean z) {
        super(1);
        this.$isRecording = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SearchAiViewModel searchAiViewModel) {
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        InterfaceC1206880hP1 interfaceC1206880hP1;
        AbstractC1206910hP4 abstractC1206910hP4;
        AiAsrStateValue aiAsrStateValue;
        SearchAiViewModel it = searchAiViewModel;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1202680hIF interfaceC1202680hIFYk1 = it.Yk1();
        if (interfaceC1202680hIFYk1 != null && (interfaceC891850Ys0LJIILIIL = interfaceC1202680hIFYk1.LJIILIIL()) != null && (interfaceC1206880hP1 = (InterfaceC1206880hP1) interfaceC891850Ys0LJIILIIL.LLZLI(InterfaceC1206880hP1.class)) != null && (abstractC1206910hP4 = (AbstractC1206910hP4) interfaceC1206880hP1.LIZ(StateType.ASR)) != null) {
            C0UO5 c0uo5 = new C0UO5();
            if (this.$isRecording) {
                aiAsrStateValue = AiAsrStateValue.RECORDING;
            } else {
                aiAsrStateValue = AiAsrStateValue.IDLE;
            }
            c0uo5.LIZ = aiAsrStateValue;
            abstractC1206910hP4.LIZIZ(c0uo5);
        }
        return Unit.INSTANCE;
    }
}
