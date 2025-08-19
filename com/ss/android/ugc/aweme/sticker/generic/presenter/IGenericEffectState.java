package com.ss.android.ugc.aweme.sticker.generic.presenter;

import X.C0G8Q;
import X.C700330RSi;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.tools.repository.api.CommonDataState;

/* loaded from: classes31.dex */
public interface IGenericEffectState {
    MutableLiveData LIZ();

    MutableLiveData LIZIZ();

    void LIZJ();

    MutableLiveData LIZLLL();

    void LJ();

    MutableLiveData LJFF();

    void LJI(C700330RSi c700330RSi);

    void LJII(GenericEffectPanelModel genericEffectPanelModel, int i);

    void LJIIIIZZ(C0G8Q c0g8q);

    MutableLiveData LJIIIZ();

    MutableLiveData LJIIJ();

    void clickSticker(ClickGenericEffectEvent clickGenericEffectEvent);

    void refresh();

    void updateEffectState(GenericEffectPanelModel genericEffectPanelModel, CommonDataState commonDataState, Integer num);

    void useStickerInternal(GenericEffectPanelModel genericEffectPanelModel);
}
