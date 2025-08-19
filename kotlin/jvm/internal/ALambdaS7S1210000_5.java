package kotlin.jvm.internal;

import X.C0C7S;
import com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkInviteListFragmentV2;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes51.dex */
public class ALambdaS7S1210000_5 extends Lambda implements Function1 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S1210000_5 aLambdaS7S1210000_5, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig inviteFriendByIM = (IMiddlewareHostSocial.InviteFriendsConfig) obj;
        Intrinsics.checkNotNullParameter(inviteFriendByIM, "$this$inviteFriendByIM");
        C0C7S.LIZJ(inviteFriendByIM, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getNickName(), (IRoom) ((Ref.ObjectRef) aLambdaS7S1210000_5.l1).element, true, false, false, aLambdaS7S1210000_5.z3, aLambdaS7S1210000_5.s0, "");
        inviteFriendByIM.setUserListFilter(((BaseTalkInviteListFragmentV2) aLambdaS7S1210000_5.l2).r);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS7S1210000_5 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS7S1210000_5.invoke$1(kotlin.jvm.internal.ALambdaS7S1210000_5, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S1210000_5(Ref.ObjectRef objectRef, Ref.ObjectRef<IRoom> objectRef2, boolean z, String str, BaseTalkInviteListFragmentV2 baseTalkInviteListFragmentV2) {
        super(1);
        this.$t = baseTalkInviteListFragmentV2;
        this.l1 = objectRef;
        this.z3 = objectRef2;
        this.s0 = z;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S1210000_5(BaseOrderSongViewModel baseOrderSongViewModel, BaseOrderSongViewModel baseOrderSongViewModel2, boolean z, String str, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = baseOrderSongViewModel;
        this.z3 = baseOrderSongViewModel2;
        this.s0 = z;
        this.l1 = str;
    }
}
