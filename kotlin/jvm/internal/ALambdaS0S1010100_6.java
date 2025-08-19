package kotlin.jvm.internal;

import X.C0CB7;
import X.C12M5;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS0S1010100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public String s0;
    public boolean z1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1010100_6 aLambdaS0S1010100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS0S1010100_6.s0;
        boolean z = aLambdaS0S1010100_6.z1;
        long j = aLambdaS0S1010100_6.j2;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIFFI(str, z, j, c12m5);
        C0CB7.LJJIL(aLambdaS0S1010100_6.s0, null, aLambdaS0S1010100_6.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1010100_6 aLambdaS0S1010100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS0S1010100_6.s0;
        boolean z = aLambdaS0S1010100_6.z1;
        long j = aLambdaS0S1010100_6.j2;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIFFI(str, z, j, c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S1010100_6 aLambdaS0S1010100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS0S1010100_6.s0;
        boolean z = aLambdaS0S1010100_6.z1;
        long j = aLambdaS0S1010100_6.j2;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIFFI(str, z, j, c12m5);
        C0CB7.LJJIL(aLambdaS0S1010100_6.s0, null, aLambdaS0S1010100_6.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1010100_6 aLambdaS0S1010100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS0S1010100_6.s0;
        if (str == null) {
            str = "";
        }
        boolean z = aLambdaS0S1010100_6.z1;
        long j = aLambdaS0S1010100_6.j2;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIFFI(str, z, j, c12m5);
        C0CB7.LJJIL(aLambdaS0S1010100_6.s0, null, aLambdaS0S1010100_6.z1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1010100_6(String str, boolean z, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
        this.j2 = j;
    }
}
