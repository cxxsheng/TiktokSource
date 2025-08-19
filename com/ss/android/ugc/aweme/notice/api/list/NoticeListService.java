package com.ss.android.ugc.aweme.notice.api.list;

import X.InterfaceC1056670dUk;
import X.InterfaceC205121158a;
import X.InterfaceC205127158g;
import android.content.Context;
import com.ss.android.ugc.aweme.base.Callback;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeDetailResponse;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes37.dex */
public interface NoticeListService {
    void fetchGameHelperNotice();

    InterfaceC205127158g getNewsPresenter();

    Observable<NoticeDetailResponse> getNoticeObserver(long j);

    InterfaceC205121158a getSessionManager();

    void maybeSyncLatestSessionWithRefreshList(List<? extends BaseNotice> list, int i, boolean z, String str);

    InterfaceC1056670dUk register();

    void showFoldGuideDialog(Context context, Callback<Boolean> callback);
}
