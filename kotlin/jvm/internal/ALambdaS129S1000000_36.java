package kotlin.jvm.internal;

import X.C1754050vdY;
import X.C1754210vdo;
import X.C1754270vdu;
import android.app.NotificationManager;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.manager.XrNotificationUtils;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager;
import com.ss.android.ugc.aweme.im.service.IIMService;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS129S1000000_36 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return this.s0;
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS129S1000000_36 aLambdaS129S1000000_36) {
        boolean z;
        if (aLambdaS129S1000000_36.s0 != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS129S1000000_36 aLambdaS129S1000000_36) {
        C1754270vdu.LJIIIIZZ().LIZ(aLambdaS129S1000000_36.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS129S1000000_36 aLambdaS129S1000000_36) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(XQContext.INSTANCE.getContextSecurity(), aLambdaS129S1000000_36.s0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS129S1000000_36 aLambdaS129S1000000_36) {
        SmartRouter.buildRoute(XQContext.INSTANCE.getContextSecurity(), aLambdaS129S1000000_36.s0).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS129S1000000_36 aLambdaS129S1000000_36) {
        RelationFetchManager relationFetchManager = RelationFetchManager.a;
        String record = aLambdaS129S1000000_36.s0;
        relationFetchManager.getClass();
        Intrinsics.checkNotNullParameter(record, "record");
        C1754050vdY.LJ().LIZ.storeString("KEY_COMMENT_SHARE_GROUP_CHAT_IDS", record);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS129S1000000_36 aLambdaS129S1000000_36) {
        Object systemService = XQContext.INSTANCE.getContextSecurity().getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        XrNotificationUtils xrNotificationUtils = XrNotificationUtils.LIZ;
        String str = aLambdaS129S1000000_36.s0;
        xrNotificationUtils.getClass();
        ((NotificationManager) systemService).cancel(str.hashCode());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS129S1000000_36 aLambdaS129S1000000_36) {
        IIMService iIMService;
        C1754210vdo c1754210vdo;
        if (Intrinsics.areEqual(aLambdaS129S1000000_36.s0, "NOTIFICATION") && (iIMService = IMProxy.get()) != null && iIMService.getMobService() != null) {
            MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
            Map<String, C1754210vdo> map = MessageListPerfMonitor.LIZIZ;
            C1754210vdo c1754210vdo2 = map.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor));
            if (c1754210vdo2 != null && c1754210vdo2.LJIL == 0 && (c1754210vdo = map.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor))) != null) {
                c1754210vdo.LJIL = System.currentTimeMillis();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1000000_36(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
