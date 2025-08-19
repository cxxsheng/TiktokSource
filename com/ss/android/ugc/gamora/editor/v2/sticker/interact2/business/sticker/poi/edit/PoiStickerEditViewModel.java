package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.edit;

import X.C693740R2z;
import X.InterfaceC737800Sq7;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PoiStickerEditViewModel extends JediViewModel<PoiStickerEditState> implements InterfaceC737800Sq7 {
    public final MutableLiveData<PoiStruct> a = new MutableLiveData<>();
    public StickerMobParams b;

    @Override // X.InterfaceC737800Sq7
    public final MutableLiveData vW0() {
        return this.a;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new PoiStickerEditState(new C693740R2z(), null, null);
    }

    @Override // X.InterfaceC737800Sq7
    public final void do0() {
        setState(AFLambdaS373S0000000_17.get$arr$(343));
        setState(AFLambdaS373S0000000_17.get$arr$(344));
    }

    @Override // X.InterfaceC737800Sq7
    public final void v91(PoiStruct poi) {
        Intrinsics.checkNotNullParameter(poi, "poi");
        this.a.setValue(poi);
    }

    @Override // X.InterfaceC737800Sq7
    public final void Af0(StickerMobParams stickerMobParams) {
        setState(AFLambdaS373S0000000_17.get$arr$(345));
        this.b = stickerMobParams;
        setState(AFLambdaS373S0000000_17.get$arr$(346));
    }
}
