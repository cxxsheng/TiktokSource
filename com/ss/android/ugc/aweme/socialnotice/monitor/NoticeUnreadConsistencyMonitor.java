package com.ss.android.ugc.aweme.socialnotice.monitor;

import X.C205160159n;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeUnreadTypeBlackList;
import com.ss.android.ugc.aweme.utils.SocialExtentionsKt;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NoticeUnreadConsistencyMonitor {
    public final int LIZ;
    public final int LIZIZ;
    public boolean LIZJ;
    public int LIZLLL = -1;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(598));

    public final void LIZIZ(int i) {
        this.LIZJ = true;
        this.LIZLLL = i;
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unread Consistency start: group: ");
        sb.append(this.LIZ);
        sb.append(", scene: ");
        sb.append(this.LIZIZ);
        sb.append(", unreadCount ");
        sb.append(i);
        socialLog.LIZLLL("Notice_Consis", StringBuilderCache.release(sb));
    }

    public final void LIZ(NoticeResponse resp) {
        boolean z;
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (!this.LIZJ) {
            return;
        }
        List<BaseNotice> noticeItems = resp.getNoticeItems();
        if (noticeItems != null && this.LIZLLL <= noticeItems.size()) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = noticeItems.iterator();
            while (true) {
                z = true;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                BaseNotice baseNotice = (BaseNotice) next;
                int[] iArr = NoticeUnreadTypeBlackList.LIZ;
                int type = baseNotice.getType();
                int[] iArr2 = (int[]) NoticeUnreadTypeBlackList.LIZIZ.getValue();
                if (iArr2 == null || !ArraysKt___ArraysKt.contains(iArr2, type)) {
                    if (!baseNotice.hasRead) {
                        arrayList.add(next);
                    }
                }
            }
            int size = arrayList.size();
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unread consistency onResponse: group ");
            sb.append(this.LIZ);
            sb.append(", scene ");
            sb.append(this.LIZIZ);
            sb.append(", desiredCount: ");
            sb.append(this.LIZLLL);
            sb.append(", count: ");
            sb.append(size);
            socialLog.LIZLLL("Notice_Consis", StringBuilderCache.release(sb));
            if (size < this.LIZLLL) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unread count inconsistency: items ");
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
                socialLog.LIZLLL("Notice_Consis", StringBuilderCache.release(sb2));
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("notice_count_group", this.LIZ);
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, this.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("notice_outer_count", this.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("notice_inner_count", size);
            eventMapBuilderNewBuilder.appendParam("is_high_fans", SocialExtentionsKt.LIZIZ(Boolean.valueOf(!C205160159n.LIZIZ())));
            if (size != this.LIZLLL) {
                z = false;
            }
            eventMapBuilderNewBuilder.appendParam("is_equal_total_count", Boolean.valueOf(z));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_count_consistency", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.monitor.NoticeUnreadConsistencyMonitor", "com.ss.android.ugc.aweme.socialnotice.monitor.NoticeUnreadConsistencyMonitor", "onResponse", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/NoticeResponse;)V", "0");
            this.LIZLLL = -1;
            this.LIZJ = false;
            return;
        }
        this.LIZLLL = -1;
        this.LIZJ = false;
    }

    public NoticeUnreadConsistencyMonitor(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
