package com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.wordcount;

import X.C08TW;
import X.C1049760dJb;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1058500dXh;
import X.C1060540daz;
import X.C1060560db1;
import X.InterfaceC1037470czm;
import X.InterfaceC1058480dXf;
import X.InterfaceC1060550db0;
import X.InterfaceC1063930dgS;
import android.text.Editable;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.experiment.CommentComponentCommunicateNewSettings;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class InputWordCountViewModel extends StateViewModel<C1060540daz> implements InterfaceC1063930dgS {
    public final C1055690dTA g;
    public InterfaceC1058480dXf h;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final InterfaceC1037470czm hl1() {
        if (!CommentComponentCommunicateNewSettings.LIZ()) {
            return null;
        }
        return this;
    }

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1049760dJb) {
            GF0(true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    @Override // X.InterfaceC1063930dgS
    public final void GF0(boolean z) {
        int length;
        Fragment fragment;
        InterfaceC1060550db0 interfaceC1060550db0;
        Editable editableMV0;
        if (this.h == null) {
            C1058500dXh c1058500dXh = InterfaceC1058480dXf.g0;
            C1055690dTA c1055690dTA = this.g;
            c1058500dXh.getClass();
            this.h = C1058500dXh.LIZ(c1055690dTA);
        }
        InterfaceC1058480dXf interfaceC1058480dXf = this.h;
        if (interfaceC1058480dXf != null && interfaceC1058480dXf.mV0() != null) {
            C1055690dTA c1055690dTA2 = this.g;
            int i = c1055690dTA2.y;
            if (this.h == null) {
                InterfaceC1058480dXf.g0.getClass();
                this.h = C1058500dXh.LIZ(c1055690dTA2);
            }
            InterfaceC1058480dXf interfaceC1058480dXf2 = this.h;
            boolean z2 = false;
            if (interfaceC1058480dXf2 != null && (editableMV0 = interfaceC1058480dXf2.mV0()) != null) {
                length = editableMV0.length();
            } else {
                length = 0;
            }
            int i2 = i - length;
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 8;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (this.g.f) {
                if (i2 >= 0) {
                    intRef.element = 4;
                } else {
                    intRef.element = 0;
                    objectRef.element = String.valueOf(i2);
                }
            } else {
                if (i2 >= 0) {
                    intRef.element = 8;
                } else {
                    intRef.element = 0;
                    objectRef.element = String.valueOf(i2);
                }
                if (!CommentComponentCommunicateNewSettings.LIZ()) {
                    C1060560db1 c1060560db1 = InterfaceC1060550db0.h0;
                    C1055690dTA c1055690dTA3 = this.g;
                    c1060560db1.getClass();
                    if (c1055690dTA3 != null && (fragment = c1055690dTA3.e) != null && (interfaceC1060550db0 = (InterfaceC1060550db0) C1056400dUJ.LIZ(InterfaceC1060550db0.class, fragment)) != null) {
                        if (i2 < 0) {
                            z2 = true;
                        }
                        interfaceC1060550db0.r80(z2, z);
                    }
                } else {
                    InterfaceC1060550db0 interfaceC1060550db02 = (InterfaceC1060550db0) al1(InterfaceC1060550db0.class);
                    if (interfaceC1060550db02 != null) {
                        if (i2 < 0) {
                            z2 = true;
                        }
                        interfaceC1060550db02.r80(z2, z);
                    }
                }
            }
            ll1(new ALambdaS497S0200000_24(objectRef, (Ref.ObjectRef<String>) intRef, (Ref.IntRef) 47));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputWordCountViewModel(C1055690dTA inputContext, C1060540daz initialState) {
        Fragment fragment;
        super(initialState);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.g = inputContext;
        if (!CommentComponentCommunicateNewSettings.LIZ() && (fragment = inputContext.e) != null) {
            C1056400dUJ.LIZLLL(InterfaceC1063930dgS.class, this, fragment);
        }
    }
}
