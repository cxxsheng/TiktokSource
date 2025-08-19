package kotlin.jvm.internal;

import X.C1740710vI2;
import X.C1754270vdu;
import android.content.Context;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.feedvoipshareinvite.FeedVoipShareInviteCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.xrtc.XrtcChatRoomEnterFrom;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS37S0300100_34 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S0300100_34 aLambdaS37S0300100_34) {
        IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
        if (xrtcProxy != null) {
            xrtcProxy.LJIJJLI(String.valueOf(aLambdaS37S0300100_34.j3), new ALambdaS37S0300100_34((XrtcChatRoomEnterFrom) aLambdaS37S0300100_34.l0, (SessionInfo) aLambdaS37S0300100_34.l1, aLambdaS37S0300100_34.j3, (FeedVoipShareInviteCellUI) aLambdaS37S0300100_34.l2, 0), AFLambdaS332S0000000_34.get$arr$(374));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S0300100_34 aLambdaS37S0300100_34) {
        XrMobEnterFrom xrMobEnterFrom;
        IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
        if (xrtcProxy != null) {
            Context contextLIZJ = C1740710vI2.LIZJ();
            String value = ((XrtcChatRoomEnterFrom) aLambdaS37S0300100_34.l0).getValue();
            SessionInfo sessionInfo = (SessionInfo) aLambdaS37S0300100_34.l1;
            if (sessionInfo != null && sessionInfo.getLoadingByHalfScreen()) {
                xrMobEnterFrom = XrMobEnterFrom.CHAT_HALF;
            } else {
                xrMobEnterFrom = XrMobEnterFrom.CHAT;
            }
            XrMobParams xrMobParams = new XrMobParams(xrMobEnterFrom.getValue(), XrMobEnterMethod.CHAT_CALL_CARD.getValue(), null, null);
            long j = aLambdaS37S0300100_34.j3;
            xrtcProxy.LJJJJLI(contextLIZJ, j, xrMobParams, "chat", value, true, false, new ALambdaS98S0100100_34(j, (FeedVoipShareInviteCellUI) aLambdaS37S0300100_34.l2, 0));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0300100_34(XrtcChatRoomEnterFrom xrtcChatRoomEnterFrom, SessionInfo sessionInfo, long j, FeedVoipShareInviteCellUI feedVoipShareInviteCellUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = xrtcChatRoomEnterFrom;
        this.l1 = sessionInfo;
        this.j3 = j;
        this.l2 = feedVoipShareInviteCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0300100_34(long j, XrtcChatRoomEnterFrom xrtcChatRoomEnterFrom, SessionInfo sessionInfo, FeedVoipShareInviteCellUI feedVoipShareInviteCellUI, int i) {
        super(0);
        this.$t = i;
        this.j3 = j;
        this.l0 = xrtcChatRoomEnterFrom;
        this.l1 = sessionInfo;
        this.l2 = feedVoipShareInviteCellUI;
    }
}
