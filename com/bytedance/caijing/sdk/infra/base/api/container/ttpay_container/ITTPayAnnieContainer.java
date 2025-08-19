package com.bytedance.caijing.sdk.infra.base.api.container.ttpay_container;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes26.dex */
public interface ITTPayAnnieContainer extends ICJService {
    String getBid();

    void init(Context context);
}
