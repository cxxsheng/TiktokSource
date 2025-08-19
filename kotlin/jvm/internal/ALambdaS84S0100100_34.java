package kotlin.jvm.internal;

import X.C1740710vI2;
import X.InterfaceC1866530yYy;
import android.content.Context;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.XiaoMiOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS84S0100100_34 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS84S0100100_34 aLambdaS84S0100100_34) {
        ((ThreadMsgAnchorLogic) aLambdaS84S0100100_34.l0).tryUpdateDisplay(aLambdaS84S0100100_34.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS84S0100100_34 aLambdaS84S0100100_34) {
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        String conversationId = ((GroupInputUI) aLambdaS84S0100100_34.l0).getMSessionInfo().getConversationId();
        long j = aLambdaS84S0100100_34.j1;
        GroupMemberManager.LJIIIIZZ(j, new ALambdaS59S0100100_34((GroupInputUI) aLambdaS84S0100100_34.l0, j, 1), conversationId, "GroupInputUI");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS84S0100100_34 aLambdaS84S0100100_34) {
        InterfaceC1866530yYy awemePush = PlatformAbility.LIZIZ.getAwemePush();
        Context contextLIZJ = C1740710vI2.LIZJ();
        XiaoMiOfflineNotificationManager xiaoMiOfflineNotificationManager = (XiaoMiOfflineNotificationManager) aLambdaS84S0100100_34.l0;
        long j = aLambdaS84S0100100_34.j1;
        xiaoMiOfflineNotificationManager.getClass();
        int i = (int) (j & 2147483647L);
        if (i == 0) {
            i = 1;
        }
        awemePush.clearMiPushNotification(contextLIZJ, i);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0100100_34(GroupInputUI groupInputUI, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = groupInputUI;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0100100_34(XiaoMiOfflineNotificationManager xiaoMiOfflineNotificationManager, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = xiaoMiOfflineNotificationManager;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0100100_34(ThreadMsgAnchorLogic threadMsgAnchorLogic, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = threadMsgAnchorLogic;
        this.j1 = j;
    }
}
