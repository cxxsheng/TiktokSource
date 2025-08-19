package kotlin.jvm.internal;

import X.C1854550yFe;
import X.C1866710yZG;
import android.app.NotificationManager;
import com.bytedance.android.xr.business.helper.XRtcBackgroundIncomingNotificationHelper;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ShareScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS74S0001000_36 extends Lambda implements Function0 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS74S0001000_36 aLambdaS74S0001000_36) {
        if (aLambdaS74S0001000_36.i0 == ShareScene.GROUP.getValue()) {
            IMIncentiveChatInvitePanelServiceImpl.LJII = true;
        }
        IMIncentiveChatInvitePanelServiceImpl.LJIIIIZZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS74S0001000_36 aLambdaS74S0001000_36) {
        int i = aLambdaS74S0001000_36.i0;
        int i2 = i - (i % 5);
        ConcurrentHashMap<String, Boolean> concurrentHashMap = SessionPageEventUtils.LIZ;
        String strLIZ = SessionPageEventUtils.LIZ("chat_cell_scroll", String.valueOf(i2));
        if (!SessionPageEventUtils.LIZIZ(strLIZ)) {
            new C1854550yFe();
            HashMap map = new HashMap();
            map.put("show_cell_cnt", String.valueOf(i2));
            C1866710yZG.LJFF("chat_cell_scroll", map);
            SessionPageEventUtils.LJIILLIIL(strLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS74S0001000_36 aLambdaS74S0001000_36) {
        int i = aLambdaS74S0001000_36.i0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/background, cancelNotification notificationId = ");
        sb.append(i);
        sb.append(", currentShowNotificationId = ");
        sb.append(XRtcBackgroundIncomingNotificationHelper.LIZJ);
        IMLog.i(StringBuilderCache.release(sb));
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cancelNotification->id:");
        sb2.append(i);
        xrRtcLogger.LJI("XRtcBackgroundIncomingNotificationHelper", StringBuilderCache.release(sb2));
        Integer num = XRtcBackgroundIncomingNotificationHelper.LIZJ;
        if (num != null && i == num.intValue()) {
            XRtcBackgroundIncomingNotificationHelper.LJ();
            NotificationManager notificationManager = XRtcBackgroundIncomingNotificationHelper.LIZ;
            if (notificationManager != null) {
                notificationManager.cancel(i);
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("not cancelNotification, not equal, ");
            sb3.append(i);
            sb3.append(' ');
            sb3.append(XRtcBackgroundIncomingNotificationHelper.LIZJ);
            xrRtcLogger.LJI("XRtcBackgroundIncomingNotificationHelper", StringBuilderCache.release(sb3));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0001000_36(int i, int i2) {
        super(0);
        this.$t = i2;
        this.i0 = i;
    }
}
