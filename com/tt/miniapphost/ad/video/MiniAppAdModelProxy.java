package com.tt.miniapphost.ad.video;

import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MiniAppAdModelProxy extends MiniAppAdModel {
    public MiniAppAdModel mModel;

    public MiniAppAdModelProxy(MiniAppAdModel miniAppAdModel) {
        super(miniAppAdModel);
        this.mModel = miniAppAdModel;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel
    public void onAdStateChanged(String str, JSONObject jSONObject) {
        MiniAppAdModel miniAppAdModel = this.mModel;
        if (miniAppAdModel != null) {
            miniAppAdModel.onAdStateChanged(str, jSONObject);
        }
    }
}
