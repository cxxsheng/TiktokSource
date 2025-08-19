package com.bytedance.minigame.merge.appbase.service.protocol.ad.callback;

import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;

/* loaded from: classes43.dex */
public interface IAdInterceptor extends IAdOperateCallback {
    String getAdType();

    boolean intercept(int i, String str, GameAdModel gameAdModel, Runnable runnable);

    void onAdCreate(GameAdModel gameAdModel);

    void onAdDestroy(GameAdModel gameAdModel);
}
