package com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.anim;

import X.C08TW;
import X.C1049750dJa;
import X.C1055690dTA;
import X.C1057450dW0;
import X.C1060320dad;
import X.C1063290dfQ;
import X.C1063390dfa;
import X.C1063430dfe;
import X.C964500b65;
import X.InterfaceC1037470czm;
import X.InterfaceC1060210daS;
import X.InterfaceC1062770dea;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.experiment.CommentComponentCommunicateNewSettings;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class InputAnimViewModel extends StateViewModel<C1063290dfQ> implements InterfaceC1060210daS, InterfaceC1062770dea {
    public final C1055690dTA g;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final InterfaceC1037470czm hl1() {
        if (!CommentComponentCommunicateNewSettings.LIZ()) {
            return null;
        }
        return this;
    }

    @Override // X.InterfaceC1060210daS
    public final void De0(C964500b65 publishAnimParam) {
        Intrinsics.checkNotNullParameter(publishAnimParam, "publishAnimParam");
        ll1(new ALambdaS908S0100000_24(publishAnimParam, 230));
    }

    @Override // X.InterfaceC1060210daS
    public final void TJ(C1063430dfe fullPageAnimParam) {
        Intrinsics.checkNotNullParameter(fullPageAnimParam, "fullPageAnimParam");
        ll1(new ALambdaS908S0100000_24(fullPageAnimParam, 228));
    }

    @Override // X.InterfaceC1060210daS
    public final void zk(C1060320dad panelHolderAnimParam) {
        Intrinsics.checkNotNullParameter(panelHolderAnimParam, "panelHolderAnimParam");
        ll1(new ALambdaS908S0100000_24(panelHolderAnimParam, 229));
    }

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1049750dJa) {
            if (this.g.f2865t) {
                ll1(AFLambdaS382S0000000_24.get$arr$(38));
            }
        } else {
            if (!(event instanceof C1057450dW0)) {
                return;
            }
            ll1(AFLambdaS382S0000000_24.get$arr$(39));
        }
    }

    @Override // X.InterfaceC1062770dea
    @Deprecated(message = "等at组件化完成之后迁移到at组件")
    public final void Qa0(final int i, final boolean z) {
        ll1(new Function1<C1063290dfQ, C1063290dfQ>() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.anim.InputAnimViewModel$updateAtSpaceHeight$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C1063290dfQ invoke(C1063290dfQ c1063290dfQ) {
                C1063290dfQ updateViewState = c1063290dfQ;
                Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
                return new C1063290dfQ(null, null, null, new C1063390dfa(i, z), false, updateViewState.LJFF + 1, 23);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputAnimViewModel(C1055690dTA inputContext, C1063290dfQ initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.g = inputContext;
        if (!CommentComponentCommunicateNewSettings.LIZ()) {
            Fragment fragment = inputContext.e;
            if (fragment != null) {
                StateViewModel.jl1(InterfaceC1060210daS.class, this, fragment);
            }
            Fragment fragment2 = inputContext.e;
            if (fragment2 != null) {
                StateViewModel.jl1(InterfaceC1062770dea.class, this, fragment2);
            }
        }
    }
}
