package com.bytedance.minigame.merge.appbase.service.protocol.ad.callback;

import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import kotlin.Pair;

/* loaded from: classes30.dex */
public interface IAdResultCallback {
    void adLoaded(String str);

    Pair<Boolean, IAdInterceptor> fail(int i, String str, String str2, GameAdModel gameAdModel, Runnable runnable);
}
