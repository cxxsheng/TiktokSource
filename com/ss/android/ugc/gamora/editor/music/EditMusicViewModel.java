package com.ss.android.ugc.gamora.editor.music;

import X.C693740R2z;
import X.InterfaceC716750RxG;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS52S0010000_53;
import kotlin.jvm.internal.ALambdaS61S0001000_53;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class EditMusicViewModel extends JediViewModel<EditMusicState> implements InterfaceC716750RxG {
    public boolean a;
    public float b = 1.0f;
    public boolean c;

    @Override // X.InterfaceC716750RxG
    public final boolean isShowing() {
        return this.a;
    }

    @Override // X.InterfaceC716750RxG
    public final void CC0() {
        setState(AFLambdaS413S0000000_53.get$arr$(348));
    }

    @Override // X.InterfaceC716750RxG
    public final void ET0() {
        setState(AFLambdaS413S0000000_53.get$arr$(345));
    }

    @Override // X.InterfaceC716750RxG
    public final void LJJIJL() {
        setState(AFLambdaS413S0000000_53.get$arr$(347));
    }

    @Override // X.InterfaceC716750RxG
    public final void Yf1() {
        setStateImmediate(AFLambdaS413S0000000_53.get$arr$(346));
    }

    public final void al1() {
        setState(AFLambdaS413S0000000_53.get$arr$(351));
    }

    @Override // X.InterfaceC716750RxG
    public final void zY0() {
        setState(AFLambdaS413S0000000_53.get$arr$(350));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditMusicState(null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, new C693740R2z());
    }

    @Override // X.InterfaceC716750RxG
    public final void LIZ(boolean z) {
        setState(new ALambdaS52S0010000_53(z, 15));
        this.a = true;
    }

    @Override // X.InterfaceC716750RxG
    public final void Lc1(int i) {
        setState(new ALambdaS61S0001000_53(i, 4));
    }

    @Override // X.InterfaceC716750RxG
    public final void Nc1(AVMusic model) {
        Intrinsics.checkNotNullParameter(model, "model");
        setState(new ALambdaS937S0100000_53(model, 164));
    }

    @Override // X.InterfaceC716750RxG
    public final void RT0(AVMusic aVMusic) {
        setState(new ALambdaS937S0100000_53(aVMusic, 162));
    }

    public final void Yk1(boolean z) {
        setStateImmediate(new ALambdaS52S0010000_53(z, 11));
    }

    @Override // X.InterfaceC716750RxG
    public final void Z5(boolean z) {
        setState(new ALambdaS52S0010000_53(z, 12));
    }

    public final void Zk1(boolean z) {
        setState(new ALambdaS52S0010000_53(z, 13));
    }

    @Override // X.InterfaceC716750RxG
    public final void ab1(AVChallenge challenge) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        setStateImmediate(new ALambdaS937S0100000_53(challenge, 163));
    }

    @Override // X.InterfaceC716750RxG
    public final void kv0(MusicEditMobParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        setState(new ALambdaS937S0100000_53(params, 165));
    }

    @Override // X.InterfaceC716750RxG
    public final void rf1(AdvanceEditorModel advanceEditorModel) {
        Intrinsics.checkNotNullParameter(advanceEditorModel, "advanceEditorModel");
        setState(new ALambdaS937S0100000_53(advanceEditorModel, 166));
    }

    @Override // X.InterfaceC716750RxG
    public final void s40(boolean z) {
        setState(new ALambdaS52S0010000_53(z, 14));
    }
}
