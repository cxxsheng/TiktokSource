package com.bytedance.ies.ugc.aweme.horizon.feed.ui.gallery;

import X.C1659160tAV;
import X.InterfaceC1658150t8s;
import X.InterfaceC1658160t8t;
import android.view.View;
import android.view.ViewParent;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;

/* loaded from: classes28.dex */
public interface IGalleryLayout {
    public static final C1659160tAV LLLLJI = C1659160tAV.LIZ;

    ViewParent getParentView();

    View getRealView();

    void setData(List<ImageUrlStruct> list);

    void setGalleryLayoutListener(InterfaceC1658160t8t interfaceC1658160t8t);

    void setPreviewDataCallback(InterfaceC1658150t8s interfaceC1658150t8s);
}
