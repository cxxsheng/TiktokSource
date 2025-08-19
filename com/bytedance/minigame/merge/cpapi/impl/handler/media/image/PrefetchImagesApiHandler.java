package com.bytedance.minigame.merge.cpapi.impl.handler.media.image;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsPrefetchImagesApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class PrefetchImagesApiHandler extends AbsPrefetchImagesApiHandler {
    public final IApiRuntime apiRuntime;

    public final IApiRuntime getApiRuntime() {
        return this.apiRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrefetchImagesApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.apiRuntime = apiRuntime;
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsPrefetchImagesApiHandler
    public void handleApi(AbsPrefetchImagesApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        JSONArray jSONArray = paramParser.images;
        if (jSONArray == null) {
            callbackImagesIsNull();
            return;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArray.optString(i);
            if (strOptString != null && strOptString.length() != 0) {
                ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).prefetchImage(this.apiRuntime.getAppContext().getApplicationContext(), new BdpLoadImageOptions(strOptString));
            }
        }
        callbackOk();
    }
}
