package com.ss.android.ugc.aweme.following.ui;

import X.AbstractC194821113w;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class NewFansSubTabConfig extends AbstractC194821113w {
    public int LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 299));

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onNotificationIndicatorEvent(NotificationIndicator event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int iLJII = NoticeManager.LJII(NoticeConstantsHelper.LJI());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNotificationIndicatorEvent() unreadCount: ");
        sb.append(iLJII);
        ALog.i("NewFansSubTabConfig", StringBuilderCache.release(sb));
        if (iLJII > 0) {
            this.LIZ++;
            CrashlyticsWrapper.log(5, "onDotUpdateReport", "report dot event, count: " + iLJII);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "fans");
            eventMapBuilderNewBuilder.appendParam("tab_name", "new_fans");
            eventMapBuilderNewBuilder.appendParam("dot_type", "badge_number");
            eventMapBuilderNewBuilder.appendParam("dot_cnt", iLJII);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("fans_page_red_dot_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.NewFansSubTabConfig", "com.ss.android.ugc.aweme.following.ui.NewFansSubTabConfig", "reportDotVisibleEvent", "(I)V", "0");
        }
    }
}
