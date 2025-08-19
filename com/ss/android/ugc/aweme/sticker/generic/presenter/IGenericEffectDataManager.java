package com.ss.android.ugc.aweme.sticker.generic.presenter;

import X.C0G77;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad;
import java.util.List;
import java.util.Map;

/* loaded from: classes31.dex */
public interface IGenericEffectDataManager extends IStickerIconLoad {
    IGenericEffectSource LIZIZ();

    void LJ(GenericEffectCategoryModel genericEffectCategoryModel);

    IGenericEffectRepository LJIJJ();

    List<GenericEffectCategoryModel> getCategoryList();

    String getCategoryName(String str);

    C0G77 getConfigure();

    GenericEffectCategoryModel getCurrentCategoryModel();

    GenericEffectPanelModel getCurrentEffect();

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    /* synthetic */ long getEffectIconClickTime();

    Map<String, Boolean> getNeedUpdatePanelList();

    List<GenericEffectPanelModel> getPanelListInfo(String str);

    Map<String, List<Integer>> getSubTitleIndexList();

    void setCategoryName(List<? extends GenericEffectCategoryModel> list);

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    /* synthetic */ void setEffectIconClickTime(long j);

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    /* synthetic */ void setEffectTabClickTime(long j);

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    /* synthetic */ void setShowStartTime(long j);

    IGenericEffectState stickerChanges();
}
