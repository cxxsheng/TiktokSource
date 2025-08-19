package kotlin.jvm.internal;

import X.C1263480isJ;
import X.C1274950jAo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public class ALambdaS27S0000100_27 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S0000100_27 aLambdaS27S0000100_27, Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0000100_27(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S0000100_27 aLambdaS27S0000100_27, Object obj) {
        try {
            String serverDeviceId = TeaAgent.getServerDeviceId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video_feedback_click:");
            sb.append(serverDeviceId);
            sb.append('_');
            sb.append(aLambdaS27S0000100_27.j0);
            C1274950jAo.LIZ(StringBuilderCache.release(sb), C1263480isJ.LIZIZ().LIZ(), 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.HomeLaunchServiceImpl$videoFeedbackAction$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }
}
