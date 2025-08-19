package kotlin.jvm.internal;

import X.C1754270vdu;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.feedvoipshareinvite.FeedVoipShareInviteCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.FeedVoipShareInviteViewHolder;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes29.dex */
public class ALambdaS98S0100100_34 extends Lambda implements Function2 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0100100_34(long j, FeedVoipShareInviteViewHolder feedVoipShareInviteViewHolder, int i) {
        super(2);
        this.$t = i;
        this.j1 = j;
        this.l0 = feedVoipShareInviteViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0100100_34(long j, FeedVoipShareInviteCellUI feedVoipShareInviteCellUI, int i) {
        super(2);
        this.$t = i;
        this.j1 = j;
        this.l0 = feedVoipShareInviteCellUI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS98S0100100_34 aLambdaS98S0100100_34, Object obj, Object obj2) {
        IIMXRtcProxy xrtcProxy;
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue() && (xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy()) != null) {
            xrtcProxy.LJII(aLambdaS98S0100100_34.j1, new ALambdaS159S1100000_34((FeedVoipShareInviteCellUI) aLambdaS98S0100100_34.l0, str, 3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS98S0100100_34 aLambdaS98S0100100_34, Object obj, Object obj2) {
        IIMXRtcProxy xrtcProxy;
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue() && (xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy()) != null) {
            xrtcProxy.LJII(aLambdaS98S0100100_34.j1, new ALambdaS128S1100000_2((FeedVoipShareInviteViewHolder) aLambdaS98S0100100_34.l0, str, 8));
        }
        return Unit.INSTANCE;
    }
}
