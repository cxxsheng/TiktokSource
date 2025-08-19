package kotlin.jvm.internal;

import X.C04YG;
import X.C1600500rdt;
import X.C1724606iP;
import X.C1756906nc;
import X.C1781006rV;
import X.InterfaceC1162704Zy;
import X.InterfaceC1773006qD;
import X.InterfaceC1910607Tp;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.vs_impl.message.BusinessMsgView;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidReplayInteractAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayPrivilegeClarityScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.kmp.live.bean.follow.FollowInfo;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public class ALambdaS85S1200000_3 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS85S1200000_3 aLambdaS85S1200000_3, Object obj) {
        ((Boolean) obj).booleanValue();
        ((PaidReplayInteractAbility) aLambdaS85S1200000_3.l2).rk0((Map) aLambdaS85S1200000_3.l1, aLambdaS85S1200000_3.s0, true, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS85S1200000_3 aLambdaS85S1200000_3, Object obj) {
        ((Boolean) obj).booleanValue();
        ((PaidReplayPrivilegeClarityScene) aLambdaS85S1200000_3.l2).LLFFF(aLambdaS85S1200000_3.s0, (Map) aLambdaS85S1200000_3.l1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS85S1200000_3 aLambdaS85S1200000_3, Object obj) {
        ((Boolean) obj).booleanValue();
        ((PaidReplayPrivilegeClarityScene) aLambdaS85S1200000_3.l2).LLFFF(aLambdaS85S1200000_3.s0, (Map) aLambdaS85S1200000_3.l1, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS85S1200000_3 aLambdaS85S1200000_3, Object obj) {
        ((Boolean) obj).booleanValue();
        InterfaceC1910607Tp interfaceC1910607TpLJJJJIZL = ((PaidReplayRoomScene) aLambdaS85S1200000_3.l2).LJJJJIZL();
        if (interfaceC1910607TpLJJJJIZL != null) {
            interfaceC1910607TpLJJJJIZL.rk0((Map) aLambdaS85S1200000_3.l1, aLambdaS85S1200000_3.s0, true, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS85S1200000_3 aLambdaS85S1200000_3, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessMsgView businessMsgView = (BusinessMsgView) aLambdaS85S1200000_3.l2;
        if (businessMsgView.k) {
            Uri uriLIZ = businessMsgView.a.LIZ(aLambdaS85S1200000_3.s0);
            if (uriLIZ != null) {
                C1724606iP.LIZ().handleSchema(((BusinessMsgView) aLambdaS85S1200000_3.l2).getContext(), uriLIZ);
            }
            InterfaceC1773006qD interfaceC1773006qDLJIIJ = C1756906nc.LJIIJ();
            if (interfaceC1773006qDLJIIJ != null) {
                interfaceC1773006qDLJIIJ.LIZLLL("activity_ad_click", "comment_screen", (BusinessConfigure) aLambdaS85S1200000_3.l1, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS85S1200000_3 aLambdaS85S1200000_3, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Uri uriLIZ = ((C1600500rdt) aLambdaS85S1200000_3.l2).LIZJ.LIZ(aLambdaS85S1200000_3.s0);
        if (uriLIZ != null) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(view.getContext(), uriLIZ);
        }
        InterfaceC1773006qD interfaceC1773006qDLJIIJ = C1756906nc.LJIIJ();
        if (interfaceC1773006qDLJIIJ != null) {
            interfaceC1773006qDLJIIJ.LIZLLL("activity_ad_click", "comment_screen", (BusinessConfigure) aLambdaS85S1200000_3.l1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS85S1200000_3 aLambdaS85S1200000_3, Object obj) {
        long j;
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        DataCenter value;
        User owner;
        User userFrom = User.from((IBaseUser) obj);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, ((Number) ((Ref.ObjectRef) aLambdaS85S1200000_3.l2).element).longValue(), 1);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) != null && (value = interfaceC1162704ZyYl1.getValue()) != null) {
            Room room = (Room) value.get("data_room");
            if (room != null && (owner = room.getOwner()) != null) {
                owner.setFollowInfo(userFrom.getFollowInfo());
            }
            if (value != null) {
                value.lambda$put$1("data_is_followed", Boolean.valueOf(userFrom.isFollowing()));
            }
        }
        C1781006rV c1781006rV = (C1781006rV) aLambdaS85S1200000_3.l1;
        String str = aLambdaS85S1200000_3.s0;
        FollowInfo followInfo = new FollowInfo();
        com.bytedance.android.live.base.model.user.FollowInfo followInfo2 = userFrom.getFollowInfo();
        if (followInfo2 != null) {
            j = followInfo2.followStatus;
        } else {
            j = 0;
        }
        followInfo.LIZ = j;
        c1781006rV.LIZ(str, followInfo);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS85S1200000_3(Ref.ObjectRef objectRef, Ref.ObjectRef<Long> objectRef2, C1781006rV c1781006rV, String str) {
        super(1);
        this.$t = str;
        this.l2 = objectRef;
        this.l1 = objectRef2;
        this.s0 = c1781006rV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S1200000_3(C1600500rdt c1600500rdt, String str, BusinessConfigure businessConfigure, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1600500rdt;
        this.s0 = str;
        this.l1 = businessConfigure;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS85S1200000_3(PaidReplayInteractAbility paidReplayInteractAbility, PaidReplayInteractAbility paidReplayInteractAbility2, Map<String, String> map, String str) {
        super(1);
        this.$t = str;
        this.l2 = paidReplayInteractAbility;
        this.l1 = paidReplayInteractAbility2;
        this.s0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S1200000_3(BusinessMsgView businessMsgView, String str, BusinessConfigure businessConfigure, int i) {
        super(1);
        this.$t = i;
        this.l2 = businessMsgView;
        this.s0 = str;
        this.l1 = businessConfigure;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS85S1200000_3(PaidReplayPrivilegeClarityScene paidReplayPrivilegeClarityScene, PaidReplayPrivilegeClarityScene paidReplayPrivilegeClarityScene2, String str, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = paidReplayPrivilegeClarityScene;
        this.s0 = paidReplayPrivilegeClarityScene2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS85S1200000_3(PaidReplayRoomScene paidReplayRoomScene, PaidReplayRoomScene paidReplayRoomScene2, Map<String, String> map, String str) {
        super(1);
        this.$t = str;
        this.l2 = paidReplayRoomScene;
        this.l1 = paidReplayRoomScene2;
        this.s0 = map;
    }
}
