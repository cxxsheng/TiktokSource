package com.ss.android.ugc.aweme.im.sdk.relations.viewholder;

import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* loaded from: classes31.dex */
public final class TopRecommendOnlineUserListViewHolder$toChatPage$1 implements View.OnClickListener {
    public final /* synthetic */ TopRecommendOnlineUserListViewHolder a;

    public TopRecommendOnlineUserListViewHolder$toChatPage$1(TopRecommendOnlineUserListViewHolder topRecommendOnlineUserListViewHolder) {
        this.a = topRecommendOnlineUserListViewHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, TopRecommendOnlineUserListViewHolder$toChatPage$1.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopRecommendOnlineUserListViewHolder$toChatPage$1 r82, android.view.View r83) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopRecommendOnlineUserListViewHolder$toChatPage$1.LIZ(com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopRecommendOnlineUserListViewHolder$toChatPage$1, android.view.View):void");
    }
}
