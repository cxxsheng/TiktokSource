package com.bytedance.android.shopping.api;

import android.view.View;
import com.bytedance.android.shopping.model.CommerceInteractiveLogData;
import com.bytedance.android.shopping.model.FeedCardProduct;
import java.util.List;

/* loaded from: classes53.dex */
public interface ICommerceInteractiveLayout {
    void bindData(FeedCardProduct feedCardProduct, CommerceInteractiveLogData commerceInteractiveLogData);

    void enterProductDetail();

    List<ShowArea> getShowAreaList();

    View getView();

    void onViewSelected();

    void setListener(ICommerceInteractiveListener iCommerceInteractiveListener);
}
