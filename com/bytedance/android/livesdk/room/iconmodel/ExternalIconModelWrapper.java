package com.bytedance.android.livesdk.room.iconmodel;

import X.AbstractC1627740sLp;
import X.C1627450sLM;
import X.C1627720sLn;
import X.C2074007xf;
import X.InterfaceC1627490sLQ;
import X.InterfaceC2078907yS;
import android.animation.Animator;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalEntryEvent;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalEntryView;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ExternalIconModelWrapper<STATE> extends AbstractC1627740sLp<STATE> {
    public final IExternalIconModel<STATE> j;

    @Override // X.AbstractC1627750sLq
    public final void LJJIIJ() {
        this.j.onCreate();
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void onClick() {
        this.j.LJFF();
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void onDestroy() {
        this.j.onDestroy();
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void LIZIZ() {
        this.h = UtilityKotlinExtentionsKt.LJIIJ(36);
        this.j.onHideTempState();
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void LJIJ(int i) {
        this.j.onShowTempState(i);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final InterfaceC1627490sLQ LJIIIIZZ(STATE state) {
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC2078907yS interfaceC2078907ySLJ = this.j.LJ(state);
        if (interfaceC2078907ySLJ != null) {
            final View view = interfaceC2078907ySLJ.getView();
            final ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(interfaceC2078907ySLJ, 61);
            return new InterfaceC1627490sLQ(view, aLambdaS888S0100000_4) { // from class: X.07xe
                public final View a;
                public final Function1<Long, Animator> b;

                @Override // X.InterfaceC1627490sLQ
                public final View getView() {
                    return this.a;
                }

                @Override // X.InterfaceC1627490sLQ, com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
                public final Animator getEntryAnimation(long j) {
                    return this.b.invoke(Long.valueOf(j));
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(aLambdaS888S0100000_4, "animatorFun");
                    this.a = view;
                    this.b = aLambdaS888S0100000_4;
                }
            };
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalIconModelWrapper(IExternalIconModel<STATE> iExternalIconModel) {
        super(iExternalIconModel.LIZJ(), iExternalIconModel.LIZLLL());
        Intrinsics.checkNotNullParameter(iExternalIconModel, "iExternalIconModel");
        this.j = iExternalIconModel;
        iExternalIconModel.injectCallStub(new ALambdaS863S0100000_32(this, 362), new ALambdaS916S0100000_32((ExternalIconModelWrapper) this, 956), new ALambdaS916S0100000_32((ExternalIconModelWrapper) this, 957), new ALambdaS863S0100000_32(this, 363), new ALambdaS863S0100000_32(this, 364), new ALambdaS863S0100000_32(this, 365), new ALambdaS863S0100000_32(this, 366), new ALambdaS863S0100000_32(this, 367), new Function4<Long, STATE, Long, Function1<? super Long, ? extends String>, Unit>(this) { // from class: com.bytedance.android.livesdk.room.iconmodel.ExternalIconModelWrapper.9
            public final /* synthetic */ ExternalIconModelWrapper<STATE> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Long l, Object obj, Long l2, Function1<? super Long, ? extends String> function1) {
                long jLongValue = l.longValue();
                long jLongValue2 = l2.longValue();
                this.this$0.LJIIJ(jLongValue, Long.valueOf(jLongValue2), obj, function1);
                return Unit.INSTANCE;
            }
        }, new ALambdaS969S0100000_32(this, 97), new ALambdaS863S0100000_32(this, 360), new ALambdaS863S0100000_32(this, 361), new ALambdaS916S0100000_32((ExternalIconModelWrapper) this, 955));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final C1627450sLM LJIJJ(STATE state, STATE state2) {
        Intrinsics.checkNotNullParameter(state, "state");
        IExternalEntryView iExternalEntryViewLIZIZ = this.j.LIZIZ(state, state2);
        if (iExternalEntryViewLIZIZ != null) {
            return new C1627450sLM(iExternalEntryViewLIZIZ.LIZ, iExternalEntryViewLIZIZ.LIZIZ, 4);
        }
        return null;
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public void onEntryEvent(C1627450sLM entryView, IIconModel.EntryEvent event) {
        Intrinsics.checkNotNullParameter(entryView, "entryView");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C1627720sLn.LIZ[event.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.j.onEntryEvent(entryView.LIZ, IExternalEntryEvent.Skip);
                    return;
                }
                return;
            }
            this.j.onEntryEvent(entryView.LIZ, IExternalEntryEvent.End);
            return;
        }
        this.j.onEntryEvent(entryView.LIZ, IExternalEntryEvent.Start);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.07xf] */
    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void LJJII(STATE state, STATE curState, InterfaceC1627490sLQ interfaceC1627490sLQ) {
        C2074007xf c2074007xf;
        Intrinsics.checkNotNullParameter(curState, "curState");
        if (interfaceC1627490sLQ != null) {
            final View view = interfaceC1627490sLQ.getView();
            final ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(interfaceC1627490sLQ, 958);
            c2074007xf = new InterfaceC2078907yS(view, aLambdaS916S0100000_32) { // from class: X.07xf
                public final View a;
                public final Function1<Long, Animator> b;

                @Override // X.InterfaceC2078907yS
                public final View getView() {
                    return this.a;
                }

                @Override // X.InterfaceC2078907yS
                public final Animator getEntryAnimation(long j) {
                    return this.b.invoke(Long.valueOf(j));
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(aLambdaS916S0100000_32, "animatorFun");
                    this.a = view;
                    this.b = aLambdaS916S0100000_32;
                }
            };
        } else {
            c2074007xf = null;
        }
        this.j.LIZ(state, curState, c2074007xf);
    }
}
