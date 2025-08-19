package com.bytedance.android.shopping.store.repository.vo;

import X.C600930Naq;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ShopHeaderVideoVO implements Serializable {
    public static final C600930Naq Companion = new Object() { // from class: X.0Naq
    };
    public List<ShopHeaderVideoInfoVO> feedData;

    public final List<ShopHeaderVideoInfoVO> getFeedData() {
        return this.feedData;
    }

    public final void setFeedData(List<ShopHeaderVideoInfoVO> list) {
        this.feedData = list;
    }
}
