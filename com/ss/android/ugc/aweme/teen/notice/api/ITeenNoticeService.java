package com.ss.android.ugc.aweme.teen.notice.api;

import androidx.fragment.app.Fragment;

/* loaded from: classes22.dex */
public interface ITeenNoticeService {
    INoticeUnreadCount getNoticeCount();

    Class<? extends Fragment> provideNoticeFragmentClass();
}
