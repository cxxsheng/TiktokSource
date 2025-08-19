package kotlin.jvm.internal;

import X.C0CB7;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomAnchorWidget;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS1S1202100_6 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public int i4;
    public long j5;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1202100_6 aLambdaS1S1202100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        int iIntValue = 0;
        ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS1S1202100_6.l2).Z4 = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS1S1202100_6.i3;
        int i2 = aLambdaS1S1202100_6.i4;
        Integer num = (Integer) aLambdaS1S1202100_6.l1;
        if (num != null) {
            iIntValue = num.intValue();
        }
        String str = aLambdaS1S1202100_6.s0;
        if (str == null) {
            str = "";
        }
        long j = aLambdaS1S1202100_6.j5;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLJ(i, i2, iIntValue, str, j, th);
        C0CB7.LJLLJ(aLambdaS1S1202100_6.i3, aLambdaS1S1202100_6.i4, th, (Integer) aLambdaS1S1202100_6.l1);
        ExceptionUtils.handleException(((MultiLinkVideoTalkRoomGuestWidget) aLambdaS1S1202100_6.l2).context, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1202100_6 aLambdaS1S1202100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        MultiLinkVideoTalkRoomAnchorWidget multiLinkVideoTalkRoomAnchorWidget = (MultiLinkVideoTalkRoomAnchorWidget) aLambdaS1S1202100_6.l2;
        int iIntValue = 0;
        multiLinkVideoTalkRoomAnchorWidget.z = false;
        multiLinkVideoTalkRoomAnchorWidget.C = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS1S1202100_6.i3;
        int i2 = aLambdaS1S1202100_6.i4;
        Integer num = (Integer) aLambdaS1S1202100_6.l1;
        if (num != null) {
            iIntValue = num.intValue();
        }
        String str = aLambdaS1S1202100_6.s0;
        if (str == null) {
            str = "";
        }
        long j = aLambdaS1S1202100_6.j5;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLJ(i, i2, iIntValue, str, j, th);
        C0CB7.LJLLJ(aLambdaS1S1202100_6.i3, aLambdaS1S1202100_6.i4, th, (Integer) aLambdaS1S1202100_6.l1);
        ExceptionUtils.handleException(((MultiLinkVideoTalkRoomAnchorWidget) aLambdaS1S1202100_6.l2).context, th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1202100_6(MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget, int i, int i2, Integer num, String str, long j, int i3) {
        super(1);
        this.$t = i3;
        this.l2 = multiLinkVideoTalkRoomGuestWidget;
        this.i3 = i;
        this.i4 = i2;
        this.l1 = num;
        this.s0 = str;
        this.j5 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1202100_6(MultiLinkVideoTalkRoomAnchorWidget multiLinkVideoTalkRoomAnchorWidget, int i, int i2, Integer num, String str, long j, int i3) {
        super(1);
        this.$t = i3;
        this.l2 = multiLinkVideoTalkRoomAnchorWidget;
        this.i3 = i;
        this.i4 = i2;
        this.l1 = num;
        this.s0 = str;
        this.j5 = j;
    }
}
