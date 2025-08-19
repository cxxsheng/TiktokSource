package com.ss.android.ugc.aweme.im.picker.rips.list;

import X.C1842120xvb;
import com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;

/* loaded from: classes6.dex */
public interface PickerListUIApi extends ExposeApi {
    void forceRefresh();

    List<C1842120xvb> getCurPageData();

    PickerRepository getCurRepository();

    boolean isSectionSelectedAll(String str);
}
