package kotlin.jvm.internal;

import X.C07A9;
import X.C07AJ;
import X.C1704906fE;
import X.C2513809mP;
import X.C2556109tE;
import X.C941030aUE;
import X.InterfaceC1679906bC;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.UserContext;
import com.bytedance.android.live.user.UserServiceWidget;
import com.bytedance.android.live.user.api.event.UpdateUserReason;
import com.bytedance.android.live.user.monitor.DataType;
import com.bytedance.android.live.user.monitor.EndType;
import com.bytedance.android.livesdk.chatroom.replay.paid.privilegeClarity.ReplayPrivilegeClarityManager;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS17S0310000_3 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0310000_3 aLambdaS17S0310000_3, Object obj) {
        User user;
        IBaseUser iBaseUser = (IBaseUser) obj;
        C07AJ c07aj = (C07AJ) aLambdaS17S0310000_3.l0;
        if (c07aj != null) {
            c07aj.LIZIZ(DataType.RequestSuccess, Boolean.TRUE);
        }
        if (!((UserServiceWidget) aLambdaS17S0310000_3.l2).isViewValid()) {
            C07AJ c07aj2 = (C07AJ) aLambdaS17S0310000_3.l0;
            if (c07aj2 != null) {
                c07aj2.LIZ(EndType.IsViewValid);
            }
        } else if ((iBaseUser instanceof User) && (user = (User) iBaseUser) != null) {
            UserContext userContextJg = ((UserServiceWidget) aLambdaS17S0310000_3.l2).Jg();
            if (userContextJg != null) {
                userContextJg.al1(user, (UpdateUserReason) aLambdaS17S0310000_3.l1, (C07AJ) aLambdaS17S0310000_3.l0, aLambdaS17S0310000_3.z3);
            }
            UserContext userContextJg2 = ((UserServiceWidget) aLambdaS17S0310000_3.l2).Jg();
            if (userContextJg2 != null) {
                UpdateUserReason updateReason = (UpdateUserReason) aLambdaS17S0310000_3.l1;
                Intrinsics.checkNotNullParameter(updateReason, "updateReason");
                userContextJg2.g.onNext(new C07A9(user, updateReason));
            }
        } else {
            C07AJ c07aj3 = (C07AJ) aLambdaS17S0310000_3.l0;
            if (c07aj3 != null) {
                c07aj3.LIZ(EndType.RespIsNotUser);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S0310000_3 aLambdaS17S0310000_3, Object obj) {
        int i;
        Observable<List<EpisodeGroup>> playList;
        C941030aUE c941030aUE = (C941030aUE) obj;
        T t2 = c941030aUE.data;
        if (t2 != 0) {
            ((Function1) aLambdaS17S0310000_3.l1).invoke(t2);
            if (aLambdaS17S0310000_3.z3) {
                ReplayPrivilegeClarityManager replayPrivilegeClarityManager = (ReplayPrivilegeClarityManager) aLambdaS17S0310000_3.l2;
                T data = c941030aUE.data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                PaidLivePingV2Response paidLivePingV2Response = (PaidLivePingV2Response) data;
                replayPrivilegeClarityManager.getClass();
                if (paidLivePingV2Response.c == 2) {
                    i = 1;
                } else {
                    i = 0;
                }
                C2556109tE c2556109tELJI = replayPrivilegeClarityManager.LJI();
                if (c2556109tELJI != null) {
                    C2513809mP c2513809mP = c2556109tELJI.d;
                    if (c2513809mP != null) {
                        c2513809mP.b = i;
                        c2513809mP.c = paidLivePingV2Response.f;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("refreshDataToOutSide! delivery : ");
                    sb.append(paidLivePingV2Response.f);
                    sb.append(" , viewRight: ");
                    sb.append(i);
                    replayPrivilegeClarityManager.LJIIIZ(StringBuilderCache.release(sb));
                }
                InterfaceC1679906bC interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(replayPrivilegeClarityManager.a.LIZLLL);
                if (interfaceC1679906bCLIZ != null && (playList = interfaceC1679906bCLIZ.getPlayList()) != null) {
                    RxUtilKt.LJII(playList, new ALambdaS109S0101000_3(i, paidLivePingV2Response, 2));
                }
                if (replayPrivilegeClarityManager.LJIIIIZZ()) {
                    replayPrivilegeClarityManager.LJIIJJI();
                    replayPrivilegeClarityManager.LIZ("", new ALambdaS834S0100000_3(replayPrivilegeClarityManager, 145));
                }
            }
        } else {
            ((Function0) aLambdaS17S0310000_3.l0).invoke();
            ALogger.i("PaidReplayLogTag", "ping response -> null response");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0310000_3(C07AJ c07aj, UserServiceWidget userServiceWidget, UpdateUserReason updateUserReason, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c07aj;
        this.l2 = userServiceWidget;
        this.l1 = updateUserReason;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S0310000_3(Function1 function1, Function1<? super PaidLivePingV2Response, Unit> function12, boolean z, ReplayPrivilegeClarityManager replayPrivilegeClarityManager, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = function1;
        this.z3 = function12;
        this.l2 = z;
        this.l0 = replayPrivilegeClarityManager;
    }
}
