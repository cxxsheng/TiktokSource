package kotlin.jvm.internal;

import X.C20300514Oq;
import X.C2238841CdD;
import X.C2340811GdI;
import X.C2340821GdJ;
import X.C2343131Gh2;
import X.InterfaceC2340831GdK;
import android.os.SystemClock;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS2S3100100_51 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S3100100_51 aLambdaS2S3100100_51, Object obj) {
        Throwable th = (Throwable) obj;
        C2340811GdI.LJI(aLambdaS2S3100100_51.s2, SystemClock.elapsedRealtime() - aLambdaS2S3100100_51.j4, false, "0", th, C2340811GdI.LIZ(aLambdaS2S3100100_51.s0), null, aLambdaS2S3100100_51.s1, null, null, 1664);
        LiveGoodShelvesShowAndClickTrackerKt.sendCardShowErrorLog("202");
        HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_card_api_fail");
        InterfaceC2340831GdK interfaceC2340831GdK = (InterfaceC2340831GdK) aLambdaS2S3100100_51.l3;
        if (interfaceC2340831GdK != null) {
            interfaceC2340831GdK.onFailed(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S3100100_51 aLambdaS2S3100100_51, Object obj) {
        Throwable th = (Throwable) obj;
        C2340821GdJ.LJI(aLambdaS2S3100100_51.s2, SystemClock.elapsedRealtime() - aLambdaS2S3100100_51.j4, false, "0", th, C2340821GdJ.LIZ(aLambdaS2S3100100_51.s0), null, aLambdaS2S3100100_51.s1, null, null, 1664);
        C2343131Gh2.LJIIL("202");
        C2238841CdD.LIZ(new C20300514Oq("live_life_card_api_fail"));
        InterfaceC2340831GdK interfaceC2340831GdK = (InterfaceC2340831GdK) aLambdaS2S3100100_51.l3;
        if (interfaceC2340831GdK != null) {
            interfaceC2340831GdK.onFailed(th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S3100100_51(long j, String str, String str2, String str3, InterfaceC2340831GdK interfaceC2340831GdK, int i) {
        super(1);
        this.$t = i;
        this.j4 = j;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l3 = interfaceC2340831GdK;
    }
}
