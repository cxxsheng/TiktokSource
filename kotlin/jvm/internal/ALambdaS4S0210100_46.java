package kotlin.jvm.internal;

import X.C0MRZ;
import X.C1AYN;
import X.C1AYO;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketViewModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS4S0210100_46 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0210100_46 aLambdaS4S0210100_46, Object obj) {
        long receivedAmount;
        Object objValueOf;
        String bizMsg;
        String strRl1;
        String stickerId;
        RedPacketOpenResponse it = (RedPacketOpenResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRedPacket: response=");
        sb.append(it);
        C0MRZ.LIZJ("RedPacketOpenViewModel", StringBuilderCache.release(sb));
        ((RedPacketOpenViewModel) aLambdaS4S0210100_46.l1).vl1().setValue(Boolean.FALSE);
        ((RedPacketOpenViewModel) aLambdaS4S0210100_46.l1).tl1().setValue(it);
        C1AYO c1ayoPl1 = ((RedPacketOpenViewModel) aLambdaS4S0210100_46.l1).pl1(0, it.LJJLIIIJLLLLLLLZ());
        if (!aLambdaS4S0210100_46.z2) {
            RedPacketOpenViewModel redPacketOpenViewModel = (RedPacketOpenViewModel) aLambdaS4S0210100_46.l1;
            RedPacketCoverInfo redPacketCoverInfo = (RedPacketCoverInfo) aLambdaS4S0210100_46.l0;
            RedPacketInfo redPacketInfoLJLIL = it.LJLIL();
            if (redPacketInfoLJLIL != null) {
                receivedAmount = redPacketInfoLJLIL.getReceivedAmount();
            } else {
                receivedAmount = 0;
            }
            c1ayoPl1.LJIJJLI = receivedAmount;
            c1ayoPl1.LJIJI = it.LJJZZI();
            Pair[] pairArr = new Pair[5];
            Message message = redPacketOpenViewModel.e.LIZLLL;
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
            if (redPacketCoverInfo != null && (stickerId = redPacketCoverInfo.getStickerId()) != null) {
                str = stickerId;
            }
            pairArr[3] = TuplesKt.to("effect_id", str);
            if (redPacketCoverInfo == null || (strRl1 = redPacketCoverInfo.getCoverName()) == null) {
                strRl1 = redPacketOpenViewModel.rl1();
            }
            pairArr[4] = TuplesKt.to("cover_name", strRl1);
            C1AYN.LJIJI("chat_redpacket_window_openbutton_result", c1ayoPl1, MapsKt__MapsKt.mapOf(pairArr));
        }
        RedPacketOpenViewModel redPacketOpenViewModel2 = (RedPacketOpenViewModel) aLambdaS4S0210100_46.l1;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS4S0210100_46.j3;
        int iLJJLIIIJLLLLLLLZ = it.LJJLIIIJLLLLLLLZ();
        String bizMsg3 = it.getBizMsg();
        redPacketOpenViewModel2.getClass();
        RedPacketViewModel.nl1(it, c1ayoPl1, "/aweme/v1/im/redpacket/open/", jCurrentTimeMillis, iLJJLIIIJLLLLLLLZ, bizMsg3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS4S0210100_46 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS4S0210100_46.invoke$0(kotlin.jvm.internal.ALambdaS4S0210100_46, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0210100_46(RedPacketOpenViewModel redPacketOpenViewModel, boolean z, long j, RedPacketCoverInfo redPacketCoverInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = redPacketOpenViewModel;
        this.z2 = z;
        this.j3 = j;
        this.l0 = redPacketCoverInfo;
    }
}
