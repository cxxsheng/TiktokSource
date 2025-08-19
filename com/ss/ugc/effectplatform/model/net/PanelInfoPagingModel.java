package com.ss.ugc.effectplatform.model.net;

import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class PanelInfoPagingModel implements Serializable {
    public CategoryEffectListResponse categoryEffectsResponse;
    public PanelInfoResponse panelInfoResponse;

    public final CategoryEffectListResponse getCategoryEffectsResponse() {
        return this.categoryEffectsResponse;
    }

    public final PanelInfoResponse getPanelInfoResponse() {
        return this.panelInfoResponse;
    }

    public final PanelInfoModel getPanelInfo() {
        PanelInfoResponse panelInfoResponse = this.panelInfoResponse;
        if (panelInfoResponse == null) {
            return null;
        }
        return panelInfoResponse.getData();
    }

    public final void setCategoryEffectsResponse(CategoryEffectListResponse categoryEffectListResponse) {
        this.categoryEffectsResponse = categoryEffectListResponse;
    }

    public final void setPanelInfoResponse(PanelInfoResponse panelInfoResponse) {
        this.panelInfoResponse = panelInfoResponse;
    }

    public PanelInfoPagingModel(PanelInfoResponse panelInfoResponse, CategoryEffectListResponse categoryEffectListResponse) {
        CategoryPageModel data;
        CategoryPageModel.Extra extra;
        String rec_id;
        PanelInfoModel data2;
        CategoryPageModel data3;
        List<String> url_prefix;
        PanelInfoResponse panelInfoResponse2;
        PanelInfoModel data4;
        PanelInfoModel data5;
        CategoryPageModel data6;
        this.panelInfoResponse = panelInfoResponse;
        this.categoryEffectsResponse = categoryEffectListResponse;
        CategoryEffectModel category_effects = null;
        if (panelInfoResponse != null && (data5 = panelInfoResponse.getData()) != null) {
            CategoryEffectListResponse categoryEffectListResponse2 = this.categoryEffectsResponse;
            if (categoryEffectListResponse2 != null && (data6 = categoryEffectListResponse2.getData()) != null) {
                category_effects = data6.getCategory_effects();
            }
            data5.setCategory_effects(category_effects);
        }
        CategoryEffectListResponse categoryEffectListResponse3 = this.categoryEffectsResponse;
        if (categoryEffectListResponse3 != null && (data3 = categoryEffectListResponse3.getData()) != null && (url_prefix = data3.getUrl_prefix()) != null && (panelInfoResponse2 = getPanelInfoResponse()) != null && (data4 = panelInfoResponse2.getData()) != null) {
            data4.setUrl_prefix(url_prefix);
        }
        CategoryEffectListResponse categoryEffectListResponse4 = this.categoryEffectsResponse;
        if (categoryEffectListResponse4 != null && (data = categoryEffectListResponse4.getData()) != null && (extra = data.getExtra()) != null && (rec_id = extra.getRec_id()) != null) {
            PanelInfoModel.Extra extra2 = new PanelInfoModel.Extra();
            extra2.setRec_id(rec_id);
            PanelInfoResponse panelInfoResponse3 = getPanelInfoResponse();
            if (panelInfoResponse3 != null && (data2 = panelInfoResponse3.getData()) != null) {
                data2.setExtra(extra2);
            }
        }
    }
}
