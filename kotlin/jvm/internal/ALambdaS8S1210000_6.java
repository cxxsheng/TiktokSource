package kotlin.jvm.internal;

import X.C0C7T;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.widget.LinkInviteListWidget;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class ALambdaS8S1210000_6 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S1210000_6 aLambdaS8S1210000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig inviteFriendByIM = (IMiddlewareHostSocial.InviteFriendsConfig) obj;
        Intrinsics.checkNotNullParameter(inviteFriendByIM, "$this$inviteFriendByIM");
        IRoom iRoom = (IRoom) aLambdaS8S1210000_6.l1;
        LinkInviteListWidget linkInviteListWidget = (LinkInviteListWidget) aLambdaS8S1210000_6.l2;
        C0C7T.LIZ(inviteFriendByIM, iRoom, linkInviteListWidget.G, linkInviteListWidget.vh(), LinkPanelUtilKt.LJIJJLI(), aLambdaS8S1210000_6.z3, aLambdaS8S1210000_6.s0, 1);
        inviteFriendByIM.setUserListFilter(((LinkInviteListWidget) aLambdaS8S1210000_6.l2).H);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S1210000_6 aLambdaS8S1210000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig inviteFriendsByIM = (IMiddlewareHostSocial.InviteFriendsConfig) obj;
        Intrinsics.checkNotNullParameter(inviteFriendsByIM, "$this$inviteFriendsByIM");
        IRoom iRoom = (IRoom) aLambdaS8S1210000_6.l1;
        LinkInviteListWidget linkInviteListWidget = (LinkInviteListWidget) aLambdaS8S1210000_6.l2;
        C0C7T.LIZ(inviteFriendsByIM, iRoom, linkInviteListWidget.G, linkInviteListWidget.vh(), LinkPanelUtilKt.LJIJJLI(), aLambdaS8S1210000_6.z3, aLambdaS8S1210000_6.s0, 1);
        inviteFriendsByIM.setUserListFilter(((LinkInviteListWidget) aLambdaS8S1210000_6.l2).H);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S1210000_6(IRoom iRoom, LinkInviteListWidget linkInviteListWidget, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = iRoom;
        this.l2 = linkInviteListWidget;
        this.z3 = z;
        this.s0 = str;
    }
}
