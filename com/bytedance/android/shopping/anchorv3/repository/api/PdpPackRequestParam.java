package com.bytedance.android.shopping.anchorv3.repository.api;

import java.io.Serializable;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public abstract class PdpPackRequestParam implements Serializable {
    public abstract JSONObject asJsonDescription();

    public abstract String getEcomSceneId();

    public abstract PdpPackRequestParam getSimplifiedCacheKey();

    /* renamed from: isPreload */
    public abstract boolean mo332isPreload();

    public abstract void updateAddressDetail(String str);

    public abstract void updateAddressId(String str, Integer num);

    public abstract void updateClientStorage(String str);

    public abstract void updateFullResp(boolean z);

    public abstract void updateIsAuth(boolean z);

    public abstract void updateNormalSkuId(String str);

    public abstract void updateSelectedIds(List<String> list);

    public abstract void updateShopRecommendTabIndex(Integer num);

    public abstract void updateSkuSwitch(String str);
}
