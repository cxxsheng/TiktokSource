package com.ss.android.ugc.gamora.editor.sticker.lyric;

import X.C0SFO;
import X.C0SH6;
import X.C693740R2z;
import X.C733480Sj9;
import X.C738310Sqw;
import X.InterfaceC732920SiF;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditLyricStickerViewModel extends JediViewModel<EditLyricStickerState> implements C0SH6 {
    public EditLyricStickerScene a;
    public Integer b;
    public boolean c;

    @Override // X.C0SH6
    public final void hide() {
        EditLyricStickerScene editLyricStickerScene = this.a;
        if (editLyricStickerScene != null) {
            editLyricStickerScene.hide();
        }
    }

    @Override // X.C0SH6
    public final Effect FI0() {
        EditLyricStickerScene editLyricStickerScene = this.a;
        if (editLyricStickerScene != null) {
            return editLyricStickerScene.FI0();
        }
        return null;
    }

    @Override // X.C0SH6
    public final void b3() {
        setState(AFLambdaS373S0000000_17.get$arr$(298));
    }

    @Override // X.C0SH6
    public final void is0() {
        setState(AFLambdaS373S0000000_17.get$arr$(296));
    }

    @Override // X.C0SH6
    public final boolean jj1() {
        withState(new ALambdaS901S0100000_17(this, 848));
        return this.c;
    }

    @Override // X.C0SH6
    public final void wb1() {
        setStateImmediate(AFLambdaS373S0000000_17.get$arr$(299));
    }

    @Override // X.C0SH6
    public final String L70() {
        C733480Sj9 c733480Sj9;
        C0SFO c0sfo;
        InfoStickerBizModel infoStickerBizModel;
        String stickerId;
        EditLyricStickerScene editLyricStickerScene = this.a;
        if (editLyricStickerScene == null || (c733480Sj9 = editLyricStickerScene.M) == null || (c0sfo = c733480Sj9.L) == null || (infoStickerBizModel = c0sfo.LIZIZ) == null || (stickerId = infoStickerBizModel.getStickerId()) == null) {
            return "";
        }
        return stickerId;
    }

    @Override // X.C0SH6
    public final boolean Ua() {
        InterfaceC732920SiF interfaceC732920SiFLLJLLIL;
        EditLyricStickerScene editLyricStickerScene = this.a;
        if (editLyricStickerScene == null || (interfaceC732920SiFLLJLLIL = editLyricStickerScene.LLJLLIL()) == null) {
            return false;
        }
        return interfaceC732920SiFLLJLLIL.Ko(editLyricStickerScene.T);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditLyricStickerState(null, null, null, null, null, null, null, null, null, null, null, null, new C693740R2z());
    }

    @Override // X.C0SH6
    public final void MH0(Integer num) {
        this.b = num;
        setState(new ALambdaS901S0100000_17(num, 851));
    }

    @Override // X.C0SH6
    public final void O51(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        setState(new ALambdaS901S0100000_17(sticker, 852));
    }

    @Override // X.C0SH6
    public final void b10(Effect effect, String str) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        EditLyricStickerScene editLyricStickerScene = this.a;
        if (editLyricStickerScene != null) {
            editLyricStickerScene.A = new C738310Sqw(effect, str);
        }
    }

    @Override // X.C0SH6
    public final void qM(Effect effect, String str, boolean z, int i) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        EditLyricStickerScene editLyricStickerScene = this.a;
        if (editLyricStickerScene != null) {
            editLyricStickerScene.qM(effect, str, z, 1);
        }
    }

    @Override // X.C0SH6
    public final void d71(AVMusic curMusic, Effect effect, String str, boolean z, StickerMobParams stickerMobParams, Function0<Unit> function0) {
        Effect effectFI0 = effect;
        Intrinsics.checkNotNullParameter(curMusic, "curMusic");
        EditLyricStickerScene editLyricStickerScene = this.a;
        if (editLyricStickerScene != null) {
            if (effectFI0 == null) {
                effectFI0 = FI0();
            }
            editLyricStickerScene.d71(curMusic, effectFI0, str, z, stickerMobParams, function0);
        }
    }
}
