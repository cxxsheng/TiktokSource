package com.ss.android.ugc.aweme.im.business.chat.feature.push.notification;

import X.C1754050vdY;
import X.C558860LpB;
import X.HandlerC1722710up0;
import android.app.Notification;
import android.app.NotificationManager;
import android.os.Bundle;
import android.os.Looper;
import android.service.notification.StatusBarNotification;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ABIMOfflineHonorNotification;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class BaseOfflineNotificationManager {
    public static final /* synthetic */ int LJII = 0;
    public String LIZLLL;
    public long LJ;
    public final HandlerC1722710up0 LJI;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(355));
    public final HashSet<Long> LIZIZ = new HashSet<>();
    public final ArrayList<Message> LIZJ = new ArrayList<>();
    public long LJFF = -1;

    public int LIZLLL(long j) {
        int i = (int) (j & 2147483647L);
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public final NotificationManager LJFF() {
        return (NotificationManager) this.LIZ.getValue();
    }

    public boolean LJI() {
        return !this.LIZJ.isEmpty();
    }

    public BaseOfflineNotificationManager() {
        final Looper looperLIZ = C558860LpB.LIZ();
        TransmitHandler transmitHandler = new TransmitHandler(looperLIZ) { // from class: X.0up0
            @Override // android.os.Handler
            public final void handleMessage(android.os.Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(android.os.Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 1) {
                    if (!PlatformAbility.LIZIZ.getApplication().isAppBackground()) {
                        this.r.LJII();
                        BaseOfflineNotificationManager baseOfflineNotificationManager = this.r;
                        baseOfflineNotificationManager.getClass();
                        if (System.currentTimeMillis() < baseOfflineNotificationManager.LJ && !QmiHandler.hasMessages2(baseOfflineNotificationManager.LJI, 1)) {
                            baseOfflineNotificationManager.LJI.sendEmptyMessageDelayed(1, baseOfflineNotificationManager.LJ - System.currentTimeMillis());
                            return;
                        }
                        return;
                    }
                    IMLog.LIZIZ("OfflineNotificationManager", "isAppBackground=true");
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "BaseOfflineNotificationManager_<init>");
        this.LJI = (HandlerC1722710up0) transmitHandler;
    }

    public final List<StatusBarNotification> LJ() {
        List<StatusBarNotification> mutableList;
        try {
            StatusBarNotification[] activeNotifications = LJFF().getActiveNotifications();
            if (activeNotifications == null || (mutableList = ArraysKt___ArraysKt.toMutableList(activeNotifications)) == null) {
                return new ArrayList();
            }
            return mutableList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.pus.no.BaseOfflineNotificationManager", "getActiveNotifications", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog2.LJI(th);
            return new ArrayList();
        }
    }

    public void LJII() {
        Message message;
        Bundle bundle;
        IMLog.LIZIZ("OfflineNotificationManager", "runClear");
        if (ABIMOfflineHonorNotification.LIZ()) {
            List<StatusBarNotification> listLJ = LJ();
            Iterator<Message> it = this.LIZJ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                long msgId = it.next().getMsgId();
                Iterator<StatusBarNotification> it2 = listLJ.iterator();
                while (it2.hasNext()) {
                    StatusBarNotification next = it2.next();
                    if (next != null) {
                        Notification notification = next.getNotification();
                        long j = -1;
                        if (notification != null && (bundle = notification.extras) != null) {
                            j = bundle.getLong("msg_id", -1L);
                        }
                        if (j == msgId) {
                            LJFF().cancel(next.getTag(), next.getId());
                            it2.remove();
                        }
                    }
                }
            }
        }
        ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(this, 396);
        if (ABIMOfflineHonorNotification.LIZ() && (message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZJ)) != null) {
            aLambdaS918S0100000_34.invoke(Integer.valueOf(LIZLLL(message.getConversationShortId())));
        }
        Iterator<Message> it3 = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            Message next2 = it3.next();
            LIZ(next2.getMsgId());
            this.LIZIZ.add(Long.valueOf(next2.getMsgId()));
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clear_outside_push_max_ts_");
            sb.append(next2.getConversationId());
            if (next2.getCreatedAt() > c1754050vdYLJ.LIZ.getLong(StringBuilderCache.release(sb), 0L)) {
                C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("clear_outside_push_max_ts_");
                sb2.append(next2.getConversationId());
                c1754050vdYLJ2.LIZ.storeLong(StringBuilderCache.release(sb2), next2.getCreatedAt());
                this.LJFF = next2.getCreatedAt();
            }
        }
        ArrayList arrayList = new ArrayList(this.LIZJ);
        this.LIZJ.clear();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it4 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            Message message2 = (Message) it4.next();
            if (jCurrentTimeMillis - message2.getCreatedAt() < 20000) {
                this.LIZJ.add(message2);
            }
        }
    }

    public void LIZIZ(int i) {
        LJFF().cancel(i);
    }

    public boolean LJIIIIZZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!msg.isSelf() && LIZJ(msg)) {
            this.LIZJ.add(msg);
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    public void LIZ(long j) {
        int i = (int) (j & 2147483647L);
        if (i == 0) {
            i = 1;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LJFF().cancel(i);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final boolean LIZJ(Message message) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.LIZIZ.contains(Long.valueOf(message.getMsgId())) && jCurrentTimeMillis - message.getCreatedAt() < 172800000 && message.getMsgId() != 0) {
            if (this.LJFF <= 0) {
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clear_outside_push_max_ts_");
                sb.append(message.getConversationId());
                this.LJFF = c1754050vdYLJ.LIZ.getLong(StringBuilderCache.release(sb), 0L);
            }
            if (message.getCreatedAt() > this.LJFF) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean LJIIIZ(Message msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        System.currentTimeMillis();
        if (!z && LIZJ(msg)) {
            this.LIZJ.add(msg);
            return true;
        }
        return false;
    }
}
