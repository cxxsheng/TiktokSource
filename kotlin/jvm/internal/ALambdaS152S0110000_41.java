package kotlin.jvm.internal;

import X.C05GF;
import X.InterpolatorC2369251Hi4;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import com.bytedance.im.core.internal.db.splitdb.migrate.SplitDBMigrateManager;
import com.bytedance.im.core.internal.mi.RetryMessageCenter;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.task.activation.LuckyActivationTask;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.LuckyCoinPendantView;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ALambdaS152S0110000_41 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS152S0110000_41 aLambdaS152S0110000_41) {
        ((LuckyCoinPendantView) aLambdaS152S0110000_41.l0).LJII();
        ((LuckyCoinPendantView) aLambdaS152S0110000_41.l0).LJIIIZ(aLambdaS152S0110000_41.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS152S0110000_41 aLambdaS152S0110000_41) {
        boolean z;
        if (!aLambdaS152S0110000_41.z1 && !((SplitDBMigrateManager) aLambdaS152S0110000_41.l0).getIMDBHelper().isEncrypt()) {
            z = false;
        } else {
            z = true;
        }
        ((SplitDBMigrateManager) aLambdaS152S0110000_41.l0).getIMPerfMonitor().D3("need_use_split_db", "0", z, aLambdaS152S0110000_41.z1, "", true, new LinkedHashMap());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS152S0110000_41 aLambdaS152S0110000_41) {
        if (aLambdaS152S0110000_41.z1) {
            ((RetryMessageCenter) aLambdaS152S0110000_41.l0).getIMMsgDaoDelegate().markUnSendFail();
            RetryMessageCenter retryMessageCenter = (RetryMessageCenter) aLambdaS152S0110000_41.l0;
            if (!retryMessageCenter.getSPUtils().V3()) {
                retryMessageCenter.getSPUtils().a.putBoolean("opt_filter_sending_msg", true);
            }
        } else if (((RetryMessageCenter) aLambdaS152S0110000_41.l0).g3() > 0) {
            ((RetryMessageCenter) aLambdaS152S0110000_41.l0).getIMMsgDaoDelegate().markUnSendFail(((RetryMessageCenter) aLambdaS152S0110000_41.l0).g3());
            RetryMessageCenter retryMessageCenter2 = (RetryMessageCenter) aLambdaS152S0110000_41.l0;
            if (!retryMessageCenter2.getSPUtils().V3()) {
                retryMessageCenter2.getSPUtils().a.putBoolean("opt_filter_sending_msg", true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS152S0110000_41 aLambdaS152S0110000_41) throws JSONException {
        ((LuckyActivationTask) aLambdaS152S0110000_41.l0).LJIIJ();
        if (aLambdaS152S0110000_41.z1) {
            ((LuckyActivationTask) aLambdaS152S0110000_41.l0).LJIJJLI();
            LuckyActivationTask luckyActivationTask = (LuckyActivationTask) aLambdaS152S0110000_41.l0;
            C05GF c05gf = luckyActivationTask.LJIIIIZZ;
            if (c05gf != null) {
                c05gf.setScaleX(0.0f);
                C05GF c05gf2 = luckyActivationTask.LJIIIIZZ;
                if (c05gf2 != null) {
                    c05gf2.setScaleY(0.0f);
                }
                C05GF c05gf3 = luckyActivationTask.LJIIIIZZ;
                if (c05gf3 != null) {
                    c05gf3.setVisibility(0);
                }
                ObjectAnimator scaleSmallXAnimator = ObjectAnimator.ofFloat(luckyActivationTask.LJIIIIZZ, "scaleX", 0.0f, 1.1f, 1.0f);
                Intrinsics.checkExpressionValueIsNotNull(scaleSmallXAnimator, "scaleSmallXAnimator");
                scaleSmallXAnimator.setDuration(300L);
                ObjectAnimator scaleSmallYAnimator = ObjectAnimator.ofFloat(luckyActivationTask.LJIIIIZZ, "scaleY", 0.0f, 1.1f, 1.0f);
                Intrinsics.checkExpressionValueIsNotNull(scaleSmallYAnimator, "scaleSmallYAnimator");
                scaleSmallYAnimator.setDuration(300L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(scaleSmallXAnimator, scaleSmallYAnimator);
                animatorSet.setInterpolator(new InterpolatorC2369251Hi4() { // from class: X.1Hi6
                    {
                        PointF pointF = this.LIZIZ;
                        pointF.x = 0.42f;
                        pointF.y = 0.0f;
                        PointF pointF2 = this.LIZJ;
                        pointF2.x = 0.58f;
                        pointF2.y = 1.0f;
                    }
                });
                animatorSet.start();
            }
        } else {
            C05GF c05gf4 = ((LuckyActivationTask) aLambdaS152S0110000_41.l0).LJIIIIZZ;
            if (c05gf4 != null) {
                c05gf4.setVisibility(0);
                ((LuckyActivationTask) aLambdaS152S0110000_41.l0).LJIJJLI();
            }
        }
        ((LuckyActivationTask) aLambdaS152S0110000_41.l0).LJIILL = true;
        JSONObject jSONObjectLJIIJJI = ((LuckyActivationTask) aLambdaS152S0110000_41.l0).LJIIJJI("widget_collapsed", "");
        jSONObjectLJIIJJI.put("params_for_activity", "ug_activity");
        LuckyDogAppLog.onAppLogEvent("dplan_task_show", jSONObjectLJIIJJI);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S0110000_41(LuckyActivationTask luckyActivationTask, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = luckyActivationTask;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S0110000_41(LuckyCoinPendantView luckyCoinPendantView, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = luckyCoinPendantView;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S0110000_41(boolean z, SplitDBMigrateManager splitDBMigrateManager, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = splitDBMigrateManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S0110000_41(boolean z, RetryMessageCenter retryMessageCenter, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = retryMessageCenter;
    }
}
