package com.ss.android.ugc.aweme.profile.sidebar.service;

import X.C0XOZ;
import X.C849860XFl;
import X.InterfaceC828980WXd;
import X.InterfaceC853020XRp;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public interface IProfileSideBarService {
    Map<String, Class<? extends BaseSideBarCellComponent>> LIZ();

    void LIZIZ(LifecycleOwner lifecycleOwner);

    InterfaceC853020XRp<JSONObject> LIZJ();

    <T> InterfaceC828980WXd<T> LIZLLL(C849860XFl c849860XFl);

    int LJ();

    void LJFF(LifecycleOwner lifecycleOwner);

    <T> InterfaceC828980WXd<T> LJI(C849860XFl c849860XFl);

    C0XOZ getSideBarBridge();

    Class<? extends CommonPageFragment> getSideBarFragmentClazz();

    void resetWidth();
}
