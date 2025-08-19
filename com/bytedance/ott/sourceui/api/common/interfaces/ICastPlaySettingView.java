package com.bytedance.ott.sourceui.api.common.interfaces;

import com.bytedance.ott.sourceui.api.bean.CastSelectionItemData;
import java.util.List;

/* loaded from: classes14.dex */
public interface ICastPlaySettingView {
    void dismiss();

    boolean isShow();

    void updateSettings(List<CastSelectionItemData> list);
}
