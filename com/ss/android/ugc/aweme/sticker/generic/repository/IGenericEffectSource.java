package com.ss.android.ugc.aweme.sticker.generic.repository;

import X.C0G13;
import X.InterfaceC413960G4x;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectSearchModel;
import java.util.List;

/* loaded from: classes2.dex */
public interface IGenericEffectSource {

    public static final class DefaultImpls {
    }

    InterfaceC413960G4x LIZIZ();

    LiveData<LiveDataWrapper<C0G13>> LIZJ();

    List<GenericEffectPanelModel> LIZLLL(String str);

    LiveData LJ(boolean z, boolean z2);

    LiveData<LiveDataWrapper<List<GenericEffectPanelModel>>> LJFF();

    LiveData<LiveDataWrapper<GenericEffectSearchModel>> LJI();

    LiveData<LiveDataWrapper<?>> LJII();

    void dispose();

    List<GenericEffectCategoryModel> getCategoryList();

    LiveData<LiveDataWrapper<List<GenericEffectPanelModel>>> panelListInfoData(boolean z, String str);
}
