package kotlin.jvm.internal;

import X.C0C7H;
import X.C0CB7;
import X.C12M5;
import X.C1621630sBy;
import X.C307100Bu5;
import X.C307110Bu6;
import X.InterfaceC313220C9l;
import X.InterfaceC313400CAd;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.manager.MultiLinkGuestManager;
import com.bytedance.android.live.liveinteract.videotalk.themecompetition.ThemedCompetitionWidget;
import com.bytedance.android.livesdk.chatroom.model.IUpdatePerformerResponse;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS2S1110100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public String s0;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1110100_6 aLambdaS2S1110100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        ((MultiLinkGuestManager) aLambdaS2S1110100_6.l1).d = false;
        C0C7H.LJIIJ().LJIILL(0);
        if (aLambdaS2S1110100_6.z2) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119d1d));
        }
        InteractLinkFullLinkMonitor.LJIL(System.currentTimeMillis() - aLambdaS2S1110100_6.j3, aLambdaS2S1110100_6.s0, c12m5.logId);
        C0CB7.LJFF(System.currentTimeMillis() - aLambdaS2S1110100_6.j3, aLambdaS2S1110100_6.s0);
        List<InterfaceC313220C9l> list = ((MultiLinkGuestManager) aLambdaS2S1110100_6.l1).o;
        String str = aLambdaS2S1110100_6.s0;
        boolean z = aLambdaS2S1110100_6.z2;
        Iterator<InterfaceC313220C9l> it = list.iterator();
        while (it.hasNext()) {
            it.next().LLLIIIIL(str, z);
        }
        InterfaceC313400CAd interfaceC313400CAd = ((MultiLinkGuestManager) aLambdaS2S1110100_6.l1).a.a;
        if (interfaceC313400CAd != null && interfaceC313400CAd.LIZ().LLIIIILZ().LJ) {
            interfaceC313400CAd.LIZ().LLD();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1110100_6 aLambdaS2S1110100_6, Object obj) throws JSONException {
        int i;
        String str;
        long jLongValue;
        long jCurrentTimeMillis;
        Long performStartTime;
        C12M5 response = (C12M5) obj;
        if (aLambdaS2S1110100_6.z2) {
            i = R.string.__res_0x7f11b149;
        } else {
            i = R.string.__res_0x7f11b14b;
        }
        ToastUtil.centerToast(i);
        if (!aLambdaS2S1110100_6.z2) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            IUpdatePerformerResponse iUpdatePerformerResponse = (IUpdatePerformerResponse) response.LIZJ;
            if (iUpdatePerformerResponse != null && (performStartTime = iUpdatePerformerResponse.getPerformStartTime()) != null) {
                jCurrentTimeMillis = performStartTime.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            long j = (jCurrentTimeMillis2 - jCurrentTimeMillis) / 1000;
            C307110Bu6 c307110Bu6 = C307100Bu5.LIZ;
            C307100Bu5.LIZ(Long.valueOf(j), aLambdaS2S1110100_6.s0, ((ThemedCompetitionWidget) aLambdaS2S1110100_6.l1).isAnchor(), aLambdaS2S1110100_6.z2);
        }
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        boolean z = aLambdaS2S1110100_6.z2;
        long j2 = aLambdaS2S1110100_6.j3;
        Intrinsics.checkNotNull(response);
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        if (z) {
            str = "perform";
        } else {
            str = "cancel";
        }
        Long performStartTime2 = ((IUpdatePerformerResponse) response.LIZJ).getPerformStartTime();
        if (performStartTime2 != null) {
            jLongValue = performStartTime2.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject.put("action_type", str);
        if (!z) {
            jSONObject.put("perform_duration", (System.currentTimeMillis() - jLongValue) / 1000);
        }
        TalkRoomBusinessFullLinkMonitor.LJJLIIIIJ(LinkMonitorData.ThemedCompetitionUpdatePerformerApiMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j2), response.logId, jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1110100_6(MultiLinkGuestManager multiLinkGuestManager, boolean z, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = multiLinkGuestManager;
        this.z2 = z;
        this.s0 = str;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1110100_6(boolean z, ThemedCompetitionWidget themedCompetitionWidget, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = themedCompetitionWidget;
        this.s0 = str;
        this.j3 = j;
    }
}
