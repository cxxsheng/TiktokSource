package com.ss.android.ugc.aweme.sticker.repository.api;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2;
import com.ss.ugc.effectplatform.model.net.RecommendSearchWordsResponse;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public interface IStickerSource {

    public static final class DefaultImpls {
    }

    LiveData<LiveDataWrapper<CategoryEffectModel>> LIZIZ(boolean z, boolean z2, String str, int i, int i2, int i3, int i4, Map<String, String> map);

    LiveData<LiveDataWrapper<RecommendSearchWordsResponse>> LIZJ();

    Map<String, Effect> LIZLLL();

    MutableLiveData LJ();

    List<EffectCategoryModel> LJFF();

    CategoryEffectModel LJI(int i, String str);

    LiveData<LiveDataWrapper<SearchEffectResponseV2>> LJII();

    void LJIIIIZZ(List<? extends Effect> list);

    Map<String, LiveData<LiveDataWrapper<CategoryEffectModel>>> LJIIIZ();

    LiveData<LiveDataWrapper<StickerSugResponse>> LJIIJ();

    LiveData<Boolean> LJIIJJI();

    MutableLiveData LJIIL(GenericTemplateFetcherRequest genericTemplateFetcherRequest);

    LiveData<List<Effect>> LJIILIIL();

    List<CategoryEffectModel> LJIILJJIL(String str);

    MutableLiveData LJIILL(TemplateRequestModel templateRequestModel);

    MutableLiveData LJIILLIIL();

    void LJIIZILJ(List<? extends Effect> list);

    LiveData<LiveDataWrapper<PanelInfoModel>> LJIJ(boolean z, boolean z2, String str, boolean z3, Observable<PanelInfoModel> observable, boolean z4);

    MutableLiveData LJIJI();

    MutableLiveData LJIJJ(Map map, String str, boolean z, boolean z2);
}
