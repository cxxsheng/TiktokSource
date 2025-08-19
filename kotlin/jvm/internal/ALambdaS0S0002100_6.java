package kotlin.jvm.internal;

import X.C12M5;
import X.C1621630sBy;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS0S0002100_6 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public int i1;
    public long j2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0002100_6 aLambdaS0S0002100_6, Object obj) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS0S0002100_6.i1;
        int i = aLambdaS0S0002100_6.i0;
        long j2 = aLambdaS0S0002100_6.j2;
        String str = ((C12M5) obj).logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJL(i, j, j2, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0002100_6 aLambdaS0S0002100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS0S0002100_6.i1;
        int i = aLambdaS0S0002100_6.i0;
        long j2 = aLambdaS0S0002100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJZ(i, j, j2, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0002100_6 aLambdaS0S0002100_6, Object obj) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS0S0002100_6.i1;
        int i = aLambdaS0S0002100_6.i0;
        long j2 = aLambdaS0S0002100_6.j2;
        String str = ((C12M5) obj).logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJL(i, j, j2, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0002100_6(int i, int i2, long j, int i3) {
        super(1);
        this.$t = i3;
        this.i1 = i;
        this.i0 = i2;
        this.j2 = j;
    }
}
