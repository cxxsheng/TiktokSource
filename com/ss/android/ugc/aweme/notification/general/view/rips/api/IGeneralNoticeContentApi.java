package com.ss.android.ugc.aweme.notification.general.view.rips.api;

import X.C1034140cuP;
import X.C15AU;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IGeneralNoticeContentApi extends ExposeApi {
    C15AU getAdapter();

    void jump(Map<String, String> map);

    void onRefresh();

    void switchNoticeType(C1034140cuP c1034140cuP);
}
