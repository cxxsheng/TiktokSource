package kotlin.jvm.internal;

import X.C1740710vI2;
import X.C1754270vdu;
import X.C1854550yFe;
import android.content.Context;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.FeedVoipShareInviteViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupFeedShareParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public class ALambdaS46S0310000_34 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S0310000_34 aLambdaS46S0310000_34) {
        String str;
        XrMobEnterFrom xrMobEnterFrom;
        IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
        if (xrtcProxy != null) {
            Context contextLIZJ = C1740710vI2.LIZJ();
            String enterFrom = ((StartIMGroupFeedShareParams) ((Ref.ObjectRef) aLambdaS46S0310000_34.l0).element).getEnterFrom();
            SessionInfo sessionInfo = (SessionInfo) aLambdaS46S0310000_34.l2;
            if (sessionInfo != null && sessionInfo.getLoadingByHalfScreen()) {
                xrMobEnterFrom = XrMobEnterFrom.CHAT_HALF;
            } else {
                xrMobEnterFrom = XrMobEnterFrom.CHAT;
            }
            xrtcProxy.LJJJJLI(contextLIZJ, ((Long) aLambdaS46S0310000_34.l1).longValue(), new XrMobParams(xrMobEnterFrom.getValue(), XrMobEnterMethod.CHAT_CALL_CARD.getValue(), null, null), enterFrom, "chat_card_click_dialog", true, aLambdaS46S0310000_34.z3, null);
        }
        if (aLambdaS46S0310000_34.z3) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "audio";
        }
        C1854550yFe.LLIIJI(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S0310000_34 aLambdaS46S0310000_34) {
        String str;
        XrMobEnterFrom xrMobEnterFrom;
        IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
        if (xrtcProxy != null) {
            Context contextLIZJ = C1740710vI2.LIZJ();
            String enterFrom = ((StartIMGroupFeedShareParams) ((Ref.ObjectRef) aLambdaS46S0310000_34.l0).element).getEnterFrom();
            SessionInfo sessionInfo = ((FeedVoipShareInviteViewHolder) aLambdaS46S0310000_34.l2).n4;
            if (sessionInfo != null && sessionInfo.getLoadingByHalfScreen()) {
                xrMobEnterFrom = XrMobEnterFrom.CHAT_HALF;
            } else {
                xrMobEnterFrom = XrMobEnterFrom.CHAT;
            }
            xrtcProxy.LJJJJLI(contextLIZJ, ((Long) aLambdaS46S0310000_34.l1).longValue(), new XrMobParams(xrMobEnterFrom.getValue(), XrMobEnterMethod.CHAT_CALL_CARD.getValue(), null, null), enterFrom, "chat_card_click_dialog", true, aLambdaS46S0310000_34.z3, null);
        }
        if (aLambdaS46S0310000_34.z3) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "audio";
        }
        C1854550yFe.LLIIJI(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S0310000_34(Ref.ObjectRef objectRef, Ref.ObjectRef<StartIMGroupFeedShareParams> objectRef2, FeedVoipShareInviteViewHolder feedVoipShareInviteViewHolder, Long l, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l1 = feedVoipShareInviteViewHolder;
        this.z3 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S0310000_34(Ref.ObjectRef objectRef, Ref.ObjectRef<StartIMGroupFeedShareParams> objectRef2, SessionInfo sessionInfo, Long l, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l1 = sessionInfo;
        this.z3 = l;
    }
}
