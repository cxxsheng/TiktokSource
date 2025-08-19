package com.ss.android.ugc.pendant.mainpage;

import X.InterfaceC780810UdI;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DowngradePendantOnMainChangeServiceImpl implements IPendantOnMainChangeService {
    public void avoidLiveRoomIdChange(FragmentActivity fragmentActivity) {
    }

    public void awemeChange(FragmentActivity fragmentActivity, Aweme aweme) {
    }

    public void pageChange(FragmentActivity fragmentActivity, String prePage, String curPage) {
        Intrinsics.checkNotNullParameter(prePage, "prePage");
        Intrinsics.checkNotNullParameter(curPage, "curPage");
    }

    public void pinchChange(FragmentActivity fragmentActivity, boolean z) {
    }

    public void registerChangeListener(int i, InterfaceC780810UdI listener, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public void registerDefaultListeners(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public void taskPageVisible(FragmentActivity fragmentActivity, boolean z) {
    }

    public void unRegisterChangeListener(int i, InterfaceC780810UdI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }
}
