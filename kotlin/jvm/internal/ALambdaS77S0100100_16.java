package kotlin.jvm.internal;

import X.C690180QvV;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.live.LiveTabMobHelper;
import com.ss.android.ugc.aweme.shortvideo.shootmode.LiveBottomTabMob;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class ALambdaS77S0100100_16 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS77S0100100_16 aLambdaS77S0100100_16) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("ui_frame_done_duration", String.valueOf(((C690180QvV) aLambdaS77S0100100_16.l0).LIZLLL - aLambdaS77S0100100_16.j1));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS77S0100100_16 aLambdaS77S0100100_16) {
        ShortVideoContext shortVideoContext = ((LiveBottomTabMob) aLambdaS77S0100100_16.l0).b;
        LiveTabMobHelper.LIZLLL(aLambdaS77S0100100_16.j1, shortVideoContext.getEditReportModel().getShootWay(), shortVideoContext.F, shortVideoContext.getEditReportModel().getEnterFrom());
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        String str = shortVideoContext.F;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("shoot_way", shootWay);
            jSONObject.put("creation_id", str);
            TerminalMonitor.monitorStatusRate("ttlive_record_live_tab_show", 0, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.l.liv99", "moreclivtabs", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.l.liv99", "moreclivtabs", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0100100_16(LiveBottomTabMob liveBottomTabMob, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveBottomTabMob;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0100100_16(C690180QvV c690180QvV, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = c690180QvV;
        this.j1 = j;
    }
}
