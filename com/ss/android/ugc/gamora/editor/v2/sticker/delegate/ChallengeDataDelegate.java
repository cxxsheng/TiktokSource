package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.InterfaceC680210QfQ;
import X.InterfaceC737660Spt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ChallengeDataDelegate implements InterfaceC737660Spt, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC737660Spt
    public final boolean LIZ() {
        return LJ().hasChallengeHashTagAutoAdded();
    }

    @Override // X.InterfaceC737660Spt
    public final void LIZLLL() {
        LJ().setHasChallengeHashTagAutoAdded(true);
    }

    public final VideoPublishEditModel LJ() {
        return (VideoPublishEditModel) this.b.getValue();
    }

    @Override // X.InterfaceC737660Spt
    public final ChallengeCenter LJJIIZ() {
        return LJ().getChallengeCenter();
    }

    @Override // X.InterfaceC737660Spt
    public final List<AVChallenge> nf() {
        return LJ().getChallenges();
    }

    @Override // X.InterfaceC737660Spt
    public final void LIZIZ(AVChallenge aVChallenge) {
        LJ().removeTitleAndChallenge(aVChallenge);
    }

    @Override // X.InterfaceC737660Spt
    public final void LIZJ(List<? extends AVChallenge> list) {
        LJ().setChallenges(list);
    }

    public ChallengeDataDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1104));
    }
}
