package com.ss.android.ugc.aweme.teen.notice;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount;
import com.ss.android.ugc.aweme.teen.notice.api.ITeenNoticeService;
import com.ss.android.ugc.aweme.teen.notice.message.TeenNoticeFragment;
import com.ss.android.ugc.aweme.teen.notice.reddot.TeenNoticeCountManager;

/* loaded from: classes22.dex */
public final class TeenNoticeServiceImpl implements ITeenNoticeService {
    public static volatile TeenNoticeServiceImpl LIZ;

    public static TeenNoticeServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (TeenNoticeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenNoticeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.notice.api.ITeenNoticeService
    public final INoticeUnreadCount getNoticeCount() {
        return TeenNoticeCountManager.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.notice.api.ITeenNoticeService
    public final Class<? extends Fragment> provideNoticeFragmentClass() {
        return TeenNoticeFragment.class;
    }
}
