package com.bytedance.ott.sourceui.api.common.interfaces;

import com.bytedance.ott.sourceui.api.bean.CastSelectionItemData;
import java.util.List;

/* loaded from: classes14.dex */
public interface ICastSelectionPanelView {
    int getSelectedItem();

    boolean isShow();

    void select(int i);

    void setItems(List<CastSelectionItemData> list);

    void setScrollViewHeight(int i);

    void updateItemText(int i, String str);
}
