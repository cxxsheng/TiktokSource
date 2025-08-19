package com.bytedance.android.shopping.api.ligo.api;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;

/* loaded from: classes7.dex */
public interface ILigoViewComponent extends ILigoComponentFactory {
    View createView(ViewGroup viewGroup, DynamicRegion dynamicRegion, ILigoComponentHandler<?> iLigoComponentHandler);

    void unload(View view);

    void updateView(View view, DynamicRegion dynamicRegion);
}
