package kotlin.jvm.internal;

import X.C0MRZ;
import X.C1AYN;
import X.C1AYO;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketBusinessCode;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketOpenStatus;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketDetailViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketViewModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS3S1210100_46 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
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

    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS3S1210100_46 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S1210100_46.invoke$0(kotlin.jvm.internal.ALambdaS3S1210100_46, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1210100_46 aLambdaS3S1210100_46, Object obj) {
        long receivedAmount;
        Object objValueOf;
        String bizMsg;
        RedPacketOpenResponse it = (RedPacketOpenResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRedPacket: response=");
        sb.append(it);
        C0MRZ.LIZJ("RedPacketDetailViewModel", StringBuilderCache.release(sb));
        LiveData liveData = (LiveData) ((RedPacketDetailViewModel) aLambdaS3S1210100_46.l2).l.getValue();
        Boolean bool = Boolean.FALSE;
        liveData.setValue(bool);
        ((LiveData) ((RedPacketDetailViewModel) aLambdaS3S1210100_46.l2).j.getValue()).setValue(it);
        ((RedPacketDetailViewModel) aLambdaS3S1210100_46.l2).ol1(it.LJLIL());
        int iLJJZZI = it.LJJZZI();
        if (iLJJZZI == RedPacketOpenStatus.SUCCESS.getValue()) {
            if (it.LJJLIIIJLLLLLLLZ() == RedPacketBusinessCode.OPEN_AUTH_VERIFY.getValue()) {
                ((Function1) aLambdaS3S1210100_46.l1).invoke(bool);
            } else {
                ((Function1) aLambdaS3S1210100_46.l1).invoke(Boolean.TRUE);
            }
        } else if (iLJJZZI == RedPacketOpenStatus.ALREADY_RECEIVED.getValue()) {
            ((Function1) aLambdaS3S1210100_46.l1).invoke(Boolean.TRUE);
        } else {
            ((Function1) aLambdaS3S1210100_46.l1).invoke(bool);
        }
        C1AYO c1ayoPl1 = ((RedPacketDetailViewModel) aLambdaS3S1210100_46.l2).pl1(it.LJLIL());
        c1ayoPl1.LJIL = 0;
        c1ayoPl1.LJJ = "令";
        RedPacketInfo redPacketInfoLJLIL = it.LJLIL();
        if (redPacketInfoLJLIL != null) {
            receivedAmount = redPacketInfoLJLIL.getReceivedAmount();
        } else {
            receivedAmount = 0;
        }
        c1ayoPl1.LJIJJLI = receivedAmount;
        c1ayoPl1.LJIJJ = it.LJJLIIIJLLLLLLLZ();
        c1ayoPl1.LJIJI = it.LJJZZI();
        if (!aLambdaS3S1210100_46.z3) {
            Pair[] pairArr = new Pair[4];
            Message message = ((RedPacketDetailViewModel) aLambdaS3S1210100_46.l2).e.LIZLLL;
            String str = "";
            if (message == null) {
                objValueOf = "";
            } else {
                objValueOf = Long.valueOf(message.getSender());
            }
            pairArr[0] = TuplesKt.to("from_user_id", objValueOf);
            pairArr[1] = TuplesKt.to("error_code", String.valueOf(it.LJJLIIIJLLLLLLLZ()));
            String bizMsg2 = it.getBizMsg();
            if (bizMsg2 != null && StringExtKt.isNotNullOrEmpty(bizMsg2)) {
                bizMsg = it.getBizMsg();
            } else {
                bizMsg = it.status_msg;
                if (bizMsg == null) {
                    bizMsg = "";
                }
            }
            pairArr[2] = TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, bizMsg);
            pairArr[3] = TuplesKt.to("cover_name", "fixed");
            C1AYN.LJIJI("chat_redpacket_window_openbutton_result", c1ayoPl1, MapsKt__MapsKt.mapOf(pairArr));
            String str2 = aLambdaS3S1210100_46.s0;
            if (str2 != null) {
                str = str2;
            }
            c1ayoPl1.LJJ = str;
            C1AYN.LJIJI("im_redpacket_recvpae_kouling_send_click", c1ayoPl1, null);
        }
        RedPacketDetailViewModel redPacketDetailViewModel = (RedPacketDetailViewModel) aLambdaS3S1210100_46.l2;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS3S1210100_46.j4;
        int iLJJLIIIJLLLLLLLZ = it.LJJLIIIJLLLLLLLZ();
        String bizMsg3 = it.getBizMsg();
        redPacketDetailViewModel.getClass();
        RedPacketViewModel.nl1(it, c1ayoPl1, "/aweme/v1/im/redpacket/open/", jCurrentTimeMillis, iLJJLIIIJLLLLLLLZ, bizMsg3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS3S1210100_46) (LINE:100859904) kotlin.jvm.internal.ALambdaS3S1210100_46.$t int, block:B:2:0x0000 */
    public ALambdaS3S1210100_46(RedPacketDetailViewModel redPacketDetailViewModel, RedPacketDetailViewModel redPacketDetailViewModel2, Function1<? super Boolean, Unit> function1, boolean z, String str, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l2 = redPacketDetailViewModel;
        this.l1 = redPacketDetailViewModel2;
        this.z3 = function1;
        this.s0 = z;
        this.j4 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS3S1210100_46) (LINE:100925440) kotlin.jvm.internal.ALambdaS3S1210100_46.$t int, block:B:2:0x0000 */
    public ALambdaS3S1210100_46(Function1 function1, Function1<? super Boolean, Unit> function12, boolean z, RedPacketDetailViewModel redPacketDetailViewModel, String str, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = function1;
        this.z3 = function12;
        this.l2 = z;
        this.s0 = redPacketDetailViewModel;
        this.j4 = str;
    }
}
