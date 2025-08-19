package kotlin.jvm.internal;

import X.C0CB7;
import X.C0CFJ;
import X.C12M5;
import X.C1621630sBy;
import X.InterfaceC299540Bht;
import android.os.SystemClock;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkEnterChannelResponse;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS5S0100200_6 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public long j2;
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
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0100200_6 aLambdaS5S0100200_6, Object obj) throws JSONException {
        ((C0CFJ) aLambdaS5S0100200_6.l0).LIZIZ = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS5S0100200_6.j2;
        long j2 = aLambdaS5S0100200_6.j1;
        String str = ((C12M5) obj).logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LLD(j, j2, str);
        C0CB7.LJJJJJL(aLambdaS5S0100200_6.j2, System.currentTimeMillis() - aLambdaS5S0100200_6.j1, null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0100200_6 aLambdaS5S0100200_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((C0CFJ) aLambdaS5S0100200_6.l0).LIZIZ = false;
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS5S0100200_6.j2;
        long j2 = aLambdaS5S0100200_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LL(j, th, j2);
        C0CB7.LJJJJJL(aLambdaS5S0100200_6.j2, System.currentTimeMillis() - aLambdaS5S0100200_6.j1, th, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS5S0100200_6 aLambdaS5S0100200_6, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.e("GuestLinkApiManager", "enterChannel failed", th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        InterfaceC299540Bht interfaceC299540Bht = (InterfaceC299540Bht) aLambdaS5S0100200_6.l0;
        if (interfaceC299540Bht != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS5S0100200_6.j2;
            Intrinsics.checkNotNull(th);
            interfaceC299540Bht.LJIJI(jElapsedRealtime, th, aLambdaS5S0100200_6.j1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S0100200_6 aLambdaS5S0100200_6, Object obj) {
        C12M5<? extends IGuestLinkEnterChannelResponse> c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChannel success duration: ");
        sb.append(SystemClock.elapsedRealtime() - aLambdaS5S0100200_6.j2);
        sb.append(", logId: ");
        sb.append(c12m5.logId);
        ALogger.i("GuestLinkApiManager", StringBuilderCache.release(sb));
        InterfaceC299540Bht interfaceC299540Bht = (InterfaceC299540Bht) aLambdaS5S0100200_6.l0;
        if (interfaceC299540Bht != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS5S0100200_6.j2;
            Intrinsics.checkNotNull(c12m5);
            interfaceC299540Bht.LJIIJ(jElapsedRealtime, c12m5, aLambdaS5S0100200_6.j1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0100200_6(InterfaceC299540Bht interfaceC299540Bht, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC299540Bht;
        this.j2 = j;
        this.j1 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0100200_6(C0CFJ c0cfj, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0cfj;
        this.j2 = j;
        this.j1 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0100200_6(long j, InterfaceC299540Bht interfaceC299540Bht, long j2, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = interfaceC299540Bht;
        this.j1 = j2;
    }
}
