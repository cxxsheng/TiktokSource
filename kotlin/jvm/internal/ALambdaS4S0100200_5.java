package kotlin.jvm.internal;

import X.C0PRG;
import X.C12M5;
import X.C1621630sBy;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS4S0100200_5 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0100200_5 aLambdaS4S0100200_5, Object obj) {
        long jLongValue;
        C12M5 c12m5 = (C12M5) obj;
        Long lRemove = ((KtvComponentOrderSongViewModel) aLambdaS4S0100200_5.l0).S.remove(Long.valueOf(aLambdaS4S0100200_5.j1));
        if (lRemove != null) {
            jLongValue = lRemove.longValue();
        } else {
            jLongValue = aLambdaS4S0100200_5.j2;
        }
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiChorusPreAddSong, System.currentTimeMillis() - jLongValue, c12m5.logId, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0100200_5 aLambdaS4S0100200_5, Object obj) {
        long jLongValue;
        Throwable th = (Throwable) obj;
        Long lRemove = ((KtvComponentOrderSongViewModel) aLambdaS4S0100200_5.l0).S.remove(Long.valueOf(aLambdaS4S0100200_5.j1));
        if (lRemove != null) {
            jLongValue = lRemove.longValue();
        } else {
            jLongValue = aLambdaS4S0100200_5.j2;
        }
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiChorusPreAddSong, System.currentTimeMillis() - jLongValue, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0100200_5(KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvComponentOrderSongViewModel;
        this.j1 = j;
        this.j2 = j2;
    }
}
