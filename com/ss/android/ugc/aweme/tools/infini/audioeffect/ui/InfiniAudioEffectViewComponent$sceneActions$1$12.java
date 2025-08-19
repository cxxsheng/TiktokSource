package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import X.C0SJL;
import com.bytedance.als.ui.UIStateComponent;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$12 extends FunctionReferenceImpl implements Function0<Pair<? extends String, ? extends String>> {
    public InfiniAudioEffectViewComponent$sceneActions$1$12(Object obj) {
        super(0, obj, InfiniAudioEffectViewComponent.class, "getMobParams", "getMobParams()Lkotlin/Pair;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Pair<? extends String, ? extends String> invoke() {
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        return new Pair<>(((C0SJL) uIStateComponent.getState()).LJ, ((C0SJL) uIStateComponent.getState()).LJFF);
    }
}
