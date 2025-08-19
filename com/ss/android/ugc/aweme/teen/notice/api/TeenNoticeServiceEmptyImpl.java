package com.ss.android.ugc.aweme.teen.notice.api;

import Y.AObjectS83S0200000_28;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenNoticeServiceEmptyImpl implements ITeenNoticeService {
    @Override // com.ss.android.ugc.aweme.teen.notice.api.ITeenNoticeService
    public final Class<? extends Fragment> provideNoticeFragmentClass() {
        return Fragment.class;
    }

    @Override // com.ss.android.ugc.aweme.teen.notice.api.ITeenNoticeService
    public final INoticeUnreadCount getNoticeCount() {
        return new INoticeUnreadCount() { // from class: X.0jyC
            @Override // com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount
            public final void clear() {
            }

            @Override // com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount
            public final void clearAllNoticeRedDot() {
            }

            @Override // com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount
            public final int getCount() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount
            public final void pullNoticeCount() {
            }

            @Override // com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount
            public final void setCount(int i) {
            }

            @Override // com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount
            public final void LIZ(LifecycleOwner lifecycleOwner, AObjectS83S0200000_28 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
            }
        };
    }
}
