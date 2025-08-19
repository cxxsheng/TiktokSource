package com.ss.android.ugc.aweme.detail.extensions.ui;

import X.C21629419e5;
import X.InterfaceC1659530tB6;
import X.InterfaceC21575019Ov;
import X.InterfaceC2238708j8;
import X.InterfaceC928600aAB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.detail.extensions.BaseDetailFeedExtension;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class DetailFeedUIExtension<PARAM extends FeedParam> extends BaseDetailFeedExtension<PARAM> {
    public boolean asyncBind() {
        return true;
    }

    public QUIModule bottomUIModule(int i) {
        return null;
    }

    public List<FeedTypeConfig> buildCommonTypeConfigList() {
        return null;
    }

    public AbstractFeedAdapter createFeedPagerAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        return null;
    }

    public QUIModule frontLayerUIModule(int i) {
        return null;
    }

    public VideoViewHolderTypeConfig getVideoViewHolderTypeConfig() {
        return null;
    }

    public void initStatusView(DmtStatusView statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
    }

    public boolean interceptOnBack(InterfaceC21575019Ov resumeAfterInterception) {
        Intrinsics.checkNotNullParameter(resumeAfterInterception, "resumeAfterInterception");
        return false;
    }

    public List<QUIModule> provideDynamicQUIModules() {
        return null;
    }

    public QUIModule topUIModule(int i) {
        return null;
    }

    public DetailUIConfig uiConfig() {
        return null;
    }
}
