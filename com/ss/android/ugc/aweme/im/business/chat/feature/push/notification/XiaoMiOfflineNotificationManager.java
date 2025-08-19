package com.ss.android.ugc.aweme.im.business.chat.feature.push.notification;

import X.C1754050vdY;
import Y.ACallableS389S0100000_1;
import android.app.Notification;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS84S0100100_34;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class XiaoMiOfflineNotificationManager extends BaseOfflineNotificationManager {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager
    public final void LJII() {
        Bundle bundle;
        String str;
        if (LJFF() != null && (!this.LIZJ.isEmpty())) {
            try {
                StatusBarNotification[] activeNotifications = LJFF().getActiveNotifications();
                if (activeNotifications != null) {
                    Iterator it = ArrayIteratorKt.iterator(activeNotifications);
                    while (it.hasNext()) {
                        StatusBarNotification statusBarNotification = (StatusBarNotification) it.next();
                        Notification notification = statusBarNotification.getNotification();
                        if (notification != null && (bundle = notification.extras) != null) {
                            String string = bundle.getString("android.title");
                            notification.extras.getString("android.text");
                            if (string != null && string.length() > 0 && (str = this.LIZLLL) != null && StringsKt__StringsJVMKt.startsWith$default(str, string, false, 2, null)) {
                                LJFF().cancel(statusBarNotification.getId());
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.pus.no.xia2", "rucle", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e(e);
            }
            Message message = this.LIZJ.get(0);
            Intrinsics.checkNotNullExpressionValue(message, "get(...)");
            Message message2 = message;
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clear_outside_push_max_ts_");
            sb.append(message2.getConversationId());
            if (message2.getCreatedAt() > c1754050vdYLJ.LIZ.getLong(StringBuilderCache.release(sb), 0L)) {
                C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("clear_outside_push_max_ts_");
                sb2.append(message2.getConversationId());
                c1754050vdYLJ2.LIZ.storeLong(StringBuilderCache.release(sb2), message2.getCreatedAt());
            }
            this.LIZJ.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager
    public final void LIZ(long j) {
        ImTask.callInBackground("XiaoMiOfflineNotificationManager_clear", new ACallableS389S0100000_1(new ALambdaS84S0100100_34(this, j, 2), 13));
    }
}
