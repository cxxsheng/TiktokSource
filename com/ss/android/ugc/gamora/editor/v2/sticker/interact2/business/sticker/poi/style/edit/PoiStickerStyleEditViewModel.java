package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.edit;

import X.C693740R2z;
import X.InterfaceC735460SmL;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;

/* loaded from: classes10.dex */
public final class PoiStickerStyleEditViewModel extends JediViewModel<PoiStickerStyleEditState> implements InterfaceC735460SmL {
    public final MutableLiveData<List<Effect>> a = new MutableLiveData<>();
    public final MutableLiveData<Effect> b = new MutableLiveData<>();

    @Override // X.InterfaceC735460SmL
    public final MutableLiveData i10() {
        return this.a;
    }

    @Override // X.InterfaceC735460SmL
    public final MutableLiveData ts0() {
        return this.b;
    }

    @Override // X.InterfaceC735460SmL
    public final void LJJLIIIJ() {
        setState(AFLambdaS373S0000000_17.get$arr$(351));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new PoiStickerStyleEditState(new C693740R2z(), null);
    }

    @Override // X.InterfaceC735460SmL
    public final boolean P4() {
        boolean z;
        List<Effect> value = this.a.getValue();
        if (value != null && !value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // X.InterfaceC735460SmL
    public final void hM0(List<? extends Effect> list) {
        this.a.setValue(list);
    }

    @Override // X.InterfaceC735460SmL
    public final void vA0(Effect effect) {
        this.b.setValue(effect);
    }
}
