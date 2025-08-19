package kotlin.jvm.internal;

import X.C1038503v2;
import X.C1127440fKt;
import X.C1139710feg;
import X.C1141860fi9;
import X.C21031085q;
import X.C21032085r;
import X.C779860Ubl;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.manager.RedPacketLandingManager;
import com.ss.android.ugc.incentive_social.experiment.UGSocialBigFontExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class ALambdaS9S1000100_25 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public String s0;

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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S1000100_25 aLambdaS9S1000100_25, Object obj) {
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS9S1000100_25.j1;
        RedPacketLandingManager redPacketLandingManager = RedPacketLandingManager.LIZ;
        RedPacketLandingManager.LIZIZ();
        RedPacketLandingManager.LIZJ = false;
        String str = aLambdaS9S1000100_25.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String message = th.getMessage();
        if (message != null) {
            str2 = message;
        }
        C1141860fi9.LJ(str, "red_packet_for_landing", false, jCurrentTimeMillis, -1, str2, null, 64);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S1000100_25 aLambdaS9S1000100_25, Object obj) {
        Throwable th = (Throwable) obj;
        C1127440fKt c1127440fKt = C1127440fKt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("actualGetTaskConf token:");
        sb.append(aLambdaS9S1000100_25.s0);
        sb.append(" e:");
        sb.append(th);
        c1127440fKt.LIZ("PayTributeTaskManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21031085q.LIZ(-1, System.currentTimeMillis() - aLambdaS9S1000100_25.j1, "/luckycat/crossover/v1/general_get_timer_task_conf/", StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS9S1000100_25 aLambdaS9S1000100_25, Object obj) {
        C1139710feg c1139710feg = (C1139710feg) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedFissionIncentiveExit errorNumber:");
        sb.append(c1139710feg.LIZIZ());
        sb.append(" err_tips:");
        sb.append(c1139710feg.LIZJ());
        C779860Ubl.LIZJ("WechatGoldExitRules", StringBuilderCache.release(sb));
        String str = aLambdaS9S1000100_25.s0;
        int iLIZIZ = c1139710feg.LIZIZ();
        String strLIZJ = c1139710feg.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        C21032085r.LIZ(iLIZIZ, System.currentTimeMillis() - aLambdaS9S1000100_25.j1, str, strLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS9S1000100_25 aLambdaS9S1000100_25, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doneSocialTask error:");
        sb.append(th);
        C779860Ubl.LIZIZ("SocialGoldRulesManager", StringBuilderCache.release(sb));
        if (UGSocialBigFontExperiment.LIZIZ()) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试", null, null, 0, true, null, false, 220, null);
        } else {
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试");
        }
        String str = aLambdaS9S1000100_25.s0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS9S1000100_25.j1, str, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S1000100_25 aLambdaS9S1000100_25, Object obj) {
        String strLIZ;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZLLL() && c1139710feg.LIZ() != null) {
            C1038503v2 c1038503v2 = (C1038503v2) c1139710feg.LIZ();
            String strLIZ2 = null;
            if (c1038503v2 != null) {
                strLIZ = c1038503v2.LIZ();
            } else {
                strLIZ = null;
            }
            if (!TextUtils.isEmpty(strLIZ)) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                C1038503v2 c1038503v22 = (C1038503v2) c1139710feg.LIZ();
                if (c1038503v22 != null) {
                    strLIZ2 = c1038503v22.LIZ();
                }
                DuxToast.showText(applicationContext, strLIZ2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("助力成功 number:");
            sb.append(c1139710feg.LIZIZ());
            sb.append("--");
            sb.append(c1139710feg.LIZ());
            C779860Ubl.LIZJ("DyliteGoldWechatTaskServiceImpl", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("助力失败 error:");
            sb2.append(c1139710feg.LIZIZ());
            sb2.append("--");
            sb2.append(c1139710feg.LIZ());
            C779860Ubl.LIZJ("DyliteGoldWechatTaskServiceImpl", StringBuilderCache.release(sb2));
            if (!TextUtils.isEmpty(c1139710feg.LIZJ())) {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), c1139710feg.LIZJ());
            } else {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试");
            }
        }
        String str = aLambdaS9S1000100_25.s0;
        int iLIZIZ = c1139710feg.LIZIZ();
        String strLIZJ = c1139710feg.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        C21032085r.LIZ(iLIZIZ, System.currentTimeMillis() - aLambdaS9S1000100_25.j1, str, strLIZJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1000100_25(long j, String str, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1000100_25(String str, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j1 = j;
    }
}
