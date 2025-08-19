package com.ss.ugc.effectplatform.model.net;

import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class PanelInfoPagingCheckedModel implements Serializable {
    public CategoryEffectListResponse categoryEffectsResponse;
    public PanelInfoCheckedResponse panelInfoResponse;

    public final CategoryEffectListResponse getCategoryEffectsResponse() {
        return this.categoryEffectsResponse;
    }

    public final PanelInfoCheckedResponse getPanelInfoResponse() {
        return this.panelInfoResponse;
    }

    public final PanelInfoModel getPanelInfo() {
        PanelInfoCheckedResponse panelInfoCheckedResponse = this.panelInfoResponse;
        if (panelInfoCheckedResponse == null) {
            return null;
        }
        return panelInfoCheckedResponse.getData();
    }

    public final void setCategoryEffectsResponse(CategoryEffectListResponse categoryEffectListResponse) {
        this.categoryEffectsResponse = categoryEffectListResponse;
    }

    public final void setPanelInfoResponse(PanelInfoCheckedResponse panelInfoCheckedResponse) {
        this.panelInfoResponse = panelInfoCheckedResponse;
    }

    public PanelInfoPagingCheckedModel(PanelInfoCheckedResponse panelInfoCheckedResponse, CategoryEffectListResponse categoryEffectListResponse) {
        CategoryPageModel data;
        CategoryPageModel.Extra extra;
        String rec_id;
        PanelInfoModel data2;
        CategoryPageModel data3;
        List<String> url_prefix;
        PanelInfoCheckedResponse panelInfoResponse;
        PanelInfoModel data4;
        PanelInfoModel data5;
        CategoryPageModel data6;
        this.panelInfoResponse = panelInfoCheckedResponse;
        this.categoryEffectsResponse = categoryEffectListResponse;
        CategoryEffectModel category_effects = null;
        if (panelInfoCheckedResponse != null && (data5 = panelInfoCheckedResponse.getData()) != null) {
            CategoryEffectListResponse categoryEffectListResponse2 = this.categoryEffectsResponse;
            if (categoryEffectListResponse2 != null && (data6 = categoryEffectListResponse2.getData()) != null) {
                category_effects = data6.getCategory_effects();
            }
            data5.setCategory_effects(category_effects);
        }
        CategoryEffectListResponse categoryEffectListResponse3 = this.categoryEffectsResponse;
        if (categoryEffectListResponse3 != null && (data3 = categoryEffectListResponse3.getData()) != null && (url_prefix = data3.getUrl_prefix()) != null && (panelInfoResponse = getPanelInfoResponse()) != null && (data4 = panelInfoResponse.getData()) != null) {
            data4.setUrl_prefix(url_prefix);
        }
        CategoryEffectListResponse categoryEffectListResponse4 = this.categoryEffectsResponse;
        if (categoryEffectListResponse4 != null && (data = categoryEffectListResponse4.getData()) != null && (extra = data.getExtra()) != null && (rec_id = extra.getRec_id()) != null) {
            PanelInfoModel.Extra extra2 = new PanelInfoModel.Extra();
            extra2.setRec_id(rec_id);
            PanelInfoCheckedResponse panelInfoResponse2 = getPanelInfoResponse();
            if (panelInfoResponse2 != null && (data2 = panelInfoResponse2.getData()) != null) {
                data2.setExtra(extra2);
            }
        }
    }
}
