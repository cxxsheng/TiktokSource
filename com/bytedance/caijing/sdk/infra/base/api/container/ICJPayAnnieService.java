package com.bytedance.caijing.sdk.infra.base.api.container;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.List;

/* loaded from: classes26.dex */
public interface ICJPayAnnieService extends ICJService {
    String getBid();

    List<Object> getXElement(Object obj);

    void init(Context context);
}
