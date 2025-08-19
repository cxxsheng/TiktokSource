package kotlin.jvm.internal;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS8S0300100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0300100_6 aLambdaS8S0300100_6, Object obj) throws JSONException {
        long jLongValue;
        ((LinkUserInfoCenterV2) aLambdaS8S0300100_6.l2).LJIIL((ILinkerMessageBridge) aLambdaS8S0300100_6.l0);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) aLambdaS8S0300100_6.l0;
        Long l = (Long) aLambdaS8S0300100_6.l1;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        long j = aLambdaS8S0300100_6.j3;
        TalkRoomBusinessFullLinkMonitor.WrdsStatusType wrdsStatusType = TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Timeout;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLLL(iLinkerMessageBridge, jLongValue, j, wrdsStatusType);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S0300100_6 aLambdaS8S0300100_6, Object obj) {
        ((Function1) aLambdaS8S0300100_6.l1).invoke(Boolean.FALSE);
        String str = String.format("%d change %s to %s", Arrays.copyOf(new Object[]{Long.valueOf(aLambdaS8S0300100_6.j3), ((ToolbarBroadcastFunction) aLambdaS8S0300100_6.l0).name(), ((ToolbarBroadcastFunction) aLambdaS8S0300100_6.l2).name()}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.e("ToolbarBroadcastStatus", str, (Throwable) obj);
        ToastUtil.centerToast(R.string.__res_0x7f11b083, 1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        if (r4.j.size() < r4.d) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        r4.j.remove(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
    
        r4.j.add(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS8S0300100_6 r7, java.lang.Object r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS8S0300100_6.invoke$0(kotlin.jvm.internal.ALambdaS8S0300100_6, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0300100_6(LinkUserInfoCenterV2 linkUserInfoCenterV2, ILinkerMessageBridge iLinkerMessageBridge, Long l, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = linkUserInfoCenterV2;
        this.l0 = iLinkerMessageBridge;
        this.l1 = l;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS8S0300100_6) (LINE:84082695) kotlin.jvm.internal.ALambdaS8S0300100_6.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS8S0300100_6(Function1 function1, Function1<? super Boolean, Unit> function12, long j, ToolbarBroadcastFunction toolbarBroadcastFunction, ToolbarBroadcastFunction toolbarBroadcastFunction2) {
        Object obj;
        super(1);
        this.$t = toolbarBroadcastFunction2;
        this.l1 = function1;
        this.j3 = function12;
        this.l0 = obj;
        this.l2 = toolbarBroadcastFunction;
    }
}
