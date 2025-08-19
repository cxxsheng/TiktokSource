package com.ss.android.ugc.aweme.detail.extensions;

import X.InterfaceC1659530tB6;
import X.InterfaceC565710M0o;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* loaded from: classes6.dex */
public interface IDetailFeedContext<PARAM extends FeedParam> {
    InterfaceC565710M0o LIZIZ();

    PARAM LJJIL();

    IDetailDataContext dataContext();

    FragmentActivity getActivity();

    InterfaceC1659530tB6 getFeedContext();

    InterfaceC1659530tB6 getFeedContextNullable();
}
