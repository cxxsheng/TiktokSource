package kotlin.jvm.internal;

import X.C1272670j78;
import X.C1273190j7y;
import X.C1318500kJ3;
import X.C393401Yb;
import X.C819590Vyk;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.FeedbackManager;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public class ALambdaS77S0201000_27 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS77S0201000_27 aLambdaS77S0201000_27, Object obj) {
        int i;
        Throwable th = (Throwable) obj;
        ((C1318500kJ3) aLambdaS77S0201000_27.l1).LJIIIIZZ.setValue(((Aweme) aLambdaS77S0201000_27.l0).getAid());
        if (aLambdaS77S0201000_27.i2 == 1) {
            i = R.string.__res_0x7f112497;
        } else {
            i = R.string.__res_0x7f11b4dc;
        }
        FragmentActivity activity = ((C1318500kJ3) aLambdaS77S0201000_27.l1).LIZIZ.getActivity();
        if (activity != null) {
            C819590Vyk.LJFF(activity, th, i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS77S0201000_27 aLambdaS77S0201000_27, Object obj) {
        boolean z;
        try {
            boolean zLIZ = C393401Yb.LIZ();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (C393401Yb.LIZ == null) {
                C393401Yb.LIZ = Keva.getRepo("scalpel_repo");
            }
            C393401Yb.LIZ.storeLong("key_scalpel_enable_time", jCurrentTimeMillis);
            String str = FeedbackManager.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scalpel status: ");
            sb.append(zLIZ);
            CrashlyticsWrapper.log(3, str, StringBuilderCache.release(sb));
            if (zLIZ) {
                C1273190j7y c1273190j7y = C1272670j78.LIZ;
                int i = aLambdaS77S0201000_27.i2;
                if (((Ref.IntRef) aLambdaS77S0201000_27.l0).element == 2) {
                    z = true;
                } else {
                    z = false;
                }
                C1272670j78.LIZIZ(i, z);
            }
            if (((Ref.IntRef) aLambdaS77S0201000_27.l0).element == 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("卡顿反馈时间: ");
                sb2.append(new Date((long) ((XReadableMap) aLambdaS77S0201000_27.l1).getDouble("feedbackTime")));
                CrashlyticsWrapper.log(3, str, StringBuilderCache.release(sb2));
                FeedbackManager.LIZ.getClass();
                FeedbackManager.LIZIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mai.FeedbackManager$callback$1$onReceiveJsEvent$1$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            String str2 = FeedbackManager.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("feedbackId ");
            sb3.append(aLambdaS77S0201000_27.i2);
            sb3.append(" error");
            CrashlyticsWrapper.log(3, str2, StringBuilderCache.release(sb3));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0201000_27(C1318500kJ3 c1318500kJ3, Aweme aweme, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c1318500kJ3;
        this.l0 = aweme;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0201000_27(int i, Ref.IntRef intRef, XReadableMap xReadableMap, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = intRef;
        this.l1 = xReadableMap;
    }
}
