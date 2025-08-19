package kotlin.jvm.internal;

import X.C1139710feg;
import X.C21379918ew;
import X.C802602y5;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimerNG;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class ALambdaS47S0100100_19 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S0100100_19 aLambdaS47S0100100_19, Object obj) {
        UserLiveStatus userLiveStatus = (UserLiveStatus) obj;
        if (userLiveStatus == null) {
            userLiveStatus = new UserLiveStatus();
            userLiveStatus.LJFF(aLambdaS47S0100100_19.j1);
            userLiveStatus.setRoomId(0L);
            userLiveStatus.setLiveStatus(0);
        }
        ((Function1) aLambdaS47S0100100_19.l0).invoke(userLiveStatus);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS47S0100100_19 aLambdaS47S0100100_19, Object obj) {
        ((RewardedAdTimerNG) aLambdaS47S0100100_19.l0).LJ(aLambdaS47S0100100_19.j1, RewardedAdTimerNG.UpdateType.DEFAULT);
        if (((RewardedAdTimerNG) aLambdaS47S0100100_19.l0).LIZ()) {
            Disposable disposable = ((RewardedAdTimerNG) aLambdaS47S0100100_19.l0).LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            ((RewardedAdTimerNG) aLambdaS47S0100100_19.l0).LIZLLL = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S0100100_19 aLambdaS47S0100100_19, Object obj) {
        Integer numLIZ;
        Integer numLIZ2;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZLLL()) {
            C21379918ew.LIZLLL(0, "push", "", System.currentTimeMillis() - aLambdaS47S0100100_19.j1, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request suc, next req time = ");
            C802602y5 c802602y5 = (C802602y5) c1139710feg.LIZ();
            if (c802602y5 != null) {
                numLIZ = c802602y5.LIZ();
            } else {
                numLIZ = null;
            }
            sb.append(numLIZ);
            ALog.i("AssistantPushTask", StringBuilderCache.release(sb));
            C802602y5 c802602y52 = (C802602y5) c1139710feg.LIZ();
            if (c802602y52 != null && (numLIZ2 = c802602y52.LIZ()) != null) {
                ((Keva) aLambdaS47S0100100_19.l0).storeLong("next_req_time", numLIZ2.intValue());
            }
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS47S0100100_19.j1;
            int iLIZIZ = c1139710feg.LIZIZ();
            String strLIZJ = c1139710feg.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            C21379918ew.LIZLLL(iLIZIZ, "push", strLIZJ, jCurrentTimeMillis, false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request error, msg is ");
            sb2.append(c1139710feg.LIZJ());
            ALog.i("AssistantPushTask", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0100100_19(RewardedAdTimerNG rewardedAdTimerNG, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = rewardedAdTimerNG;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS47S0100100_19) (LINE:50528256) kotlin.jvm.internal.ALambdaS47S0100100_19.$t int, block:B:2:0x0000 */
    public ALambdaS47S0100100_19(Function1 function1, Function1<? super UserLiveStatus, Unit> function12, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.j1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S0100100_19(long j, Keva keva, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = keva;
    }
}
