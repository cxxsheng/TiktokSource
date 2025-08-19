package com.ss.android.ugc.aweme.compliance.protection.timingclose;

import X.C08CG;
import X.C09A6;
import X.C1317600kHb;
import X.C1318380kIr;
import X.C1318390kIs;
import X.C1318490kJ2;
import X.C1318770kJU;
import X.C1318780kJV;
import X.C1318800kJX;
import X.C1318820kJZ;
import X.C1318850kJc;
import X.C1318870kJe;
import X.C1318880kJf;
import X.C20092213cj;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.api.event.TeenageModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.CountDownDispatcher;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.CountDownState;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state.CountDownCancelToken;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state.CountDownTaskType;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.large_font_mode_impl.service.ElderModeServiceImpl;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class TimingCloseManager {
    public static CountDownDispatcher LIZIZ;
    public static final TimingCloseManager LIZ = new TimingCloseManager();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(238));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(242));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(ReportExperiment.MASK_REPORT));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(237));

    public static C1318380kIr LIZIZ() {
        long jLIZJ;
        Long lValueOf;
        CountDownDispatcher countDownDispatcher = LIZIZ;
        if (countDownDispatcher != null) {
            int i = C1318820kJZ.LIZ[countDownDispatcher.LJIILIIL.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("当前处于 ");
                            sb.append(countDownDispatcher.LJIILIIL);
                            sb.append(" 期间，该倒计时任务剩余 ");
                            C1318800kJX c1318800kJX = countDownDispatcher.LJIILJJIL;
                            if (c1318800kJX != null) {
                                lValueOf = Long.valueOf(c1318800kJX.LIZJ());
                            } else {
                                lValueOf = null;
                            }
                            sb.append(lValueOf);
                            sb.append(" 毫秒，但功能倒计时时间为 0");
                            C1318880kJf.LIZ(StringBuilderCache.release(sb));
                            return new C1318380kIr(TimeUnit.SECONDS.convert(countDownDispatcher.LIZ, TimeUnit.MILLISECONDS), 0L, true, countDownDispatcher.LJFF);
                        }
                        return C1318390kIs.LIZ();
                    }
                    return new C1318380kIr(0L, 0L, true, countDownDispatcher.LJFF);
                }
                C1318800kJX c1318800kJX2 = countDownDispatcher.LJIILJJIL;
                if (c1318800kJX2 != null) {
                    jLIZJ = c1318800kJX2.LIZJ();
                } else {
                    jLIZJ = 0;
                }
                long j = countDownDispatcher.LIZ;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                return new C1318380kIr(timeUnit.convert(j, timeUnit2), timeUnit.convert(jLIZJ, timeUnit2), true, countDownDispatcher.LJFF);
            }
            long jConvert = TimeUnit.SECONDS.convert(countDownDispatcher.LIZ, TimeUnit.MILLISECONDS);
            return new C1318380kIr(jConvert, jConvert, true, countDownDispatcher.LJFF);
        }
        return C1318390kIs.LIZ();
    }

    @Subscribe
    public final void onGuestModeChangeEvent(GuestModeChangeEvent guestModeChangeEvent) {
        String str;
        if (guestModeChangeEvent != null) {
            LIZ(CountDownCancelToken.GUEST_MODE_STATE_CHANGED);
            StringBuilder sb = StringBuilderCache.get();
            if (guestModeChangeEvent.getStatus()) {
                str = "打开";
            } else {
                str = "关闭";
            }
            sb.append(str);
            sb.append("基本模式，定时任务取消");
            C1318880kJf.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Subscribe
    public final void onTeenModeChangeEvent(TeenageModeChangeEvent teenageModeChangeEvent) {
        String str;
        if (teenageModeChangeEvent != null) {
            LIZ(CountDownCancelToken.TEEN_MODE_STATE_CHANGED);
            StringBuilder sb = StringBuilderCache.get();
            if (teenageModeChangeEvent.getStatus()) {
                str = "打开";
            } else {
                str = "关闭";
            }
            sb.append(str);
            sb.append("未成年人模式，定时任务取消");
            C1318880kJf.LIZ(StringBuilderCache.release(sb));
        }
    }

    public final void LIZ(CountDownCancelToken token) {
        Intrinsics.checkNotNullParameter(token, "token");
        ElderModeServiceImpl.LJFF().LIZ((C1318870kJe) LIZJ.getValue());
        HomepageComplexServiceImpl.LIZ().LJIIL((C1318780kJV) LJFF.getValue());
        AccountProxyService.userService().removeUserChangeListener((C1318490kJ2) LIZLLL.getValue());
        EventBusWrapper.unregister(this);
        C08CG.LIZ(AFLambdaS326S0000000_28.get$arr$(241));
        if (LIZIZ != null) {
            EventBusWrapper.post(new C09A6(false));
        }
        CountDownDispatcher countDownDispatcher = LIZIZ;
        if (countDownDispatcher != null) {
            countDownDispatcher.LIZ(token);
        }
        LIZIZ = null;
        C1318770kJU.LIZ(C1318390kIs.LIZ());
    }

    public final void LIZJ(long j, TimingCloseType type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (PortraitSupportTimingCloseExp.LIZ()) {
            if ((type == TimingCloseType.STABLE_TIME || type == TimingCloseType.CUSTOM_TIME) && j <= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startCountDownTask 任务时间无效 ");
                sb.append(j);
                C1318880kJf.LIZ(StringBuilderCache.release(sb));
                return;
            }
        } else if (j <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startCountDownTask 任务时间无效 ");
            sb2.append(j);
            C1318880kJf.LIZ(StringBuilderCache.release(sb2));
            return;
        }
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
        c1317600kHb.LIZ();
        C1318850kJc c1318850kJc = c1317600kHb.LJJIL;
        if (c1318850kJc == null) {
            C1318880kJf.LIZ("startCountDownTask 未拉到配置，定时关闭功能无法启动");
            return;
        }
        if (!c1318850kJc.LIZLLL()) {
            C1318880kJf.LIZ("startCountDownTask 实验控制功能不生效");
            return;
        }
        ElderModeServiceImpl.LJFF().LJ((C1318870kJe) LIZJ.getValue());
        HomepageComplexServiceImpl.LIZ().LJIILJJIL((C1318780kJV) LJFF.getValue());
        AccountProxyService.userService().addUserChangeListener((C1318490kJ2) LIZLLL.getValue());
        EventBusWrapper.register(this);
        C08CG.LIZ(AFLambdaS326S0000000_28.get$arr$(239));
        CountDownDispatcher countDownDispatcher = LIZIZ;
        if (countDownDispatcher != null) {
            countDownDispatcher.LIZ(CountDownCancelToken.HAS_NEW_COUNT_DOWN_TASK);
        }
        CountDownDispatcher countDownDispatcher2 = new CountDownDispatcher(1000 * j, c1318850kJc.LJIIJ(), c1318850kJc.LJIIIZ() * 1000, 1000 * c1318850kJc.LIZ(), c1318850kJc.LIZJ(), type, str, AFLambdaS386S0000000_28.get$arr$(49));
        if (PortraitSupportTimingCloseExp.LIZ() && countDownDispatcher2.LJFF == TimingCloseType.PLAY_OVER) {
            C20092213cj c20092213cj = C20092213cj.b;
            c20092213cj.LJI(countDownDispatcher2.LJIIZILJ);
            c20092213cj.LJFF(countDownDispatcher2.LJIIZILJ);
            countDownDispatcher2.LJIILIIL = CountDownState.PLAY_OVER;
        } else {
            C1318800kJX c1318800kJX = countDownDispatcher2.LJIILJJIL;
            if (c1318800kJX != null) {
                c1318800kJX.LIZIZ(CountDownCancelToken.HAS_NEW_COUNT_DOWN_TASK);
            }
            C1318800kJX c1318800kJX2 = new C1318800kJX(countDownDispatcher2.LIZ, countDownDispatcher2.LJIIIIZZ, CountDownTaskType.COUNTDOWN, countDownDispatcher2.LJIILLIIL);
            c1318800kJX2.LJFF();
            countDownDispatcher2.LJIILJJIL = c1318800kJX2;
            countDownDispatcher2.LJIILIIL = CountDownState.COUNTDOWN;
        }
        LIZIZ = countDownDispatcher2;
        if (j > 0) {
            C1318880kJf.LIZ = j;
            C1318880kJf.LIZIZ = type.ordinal();
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("timing_close_data", 1);
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("pre_timing_close_time", C1318880kJf.LIZ);
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("pre_timing_close_type", C1318880kJf.LIZIZ);
        }
        EventBusWrapper.post(new C09A6(true));
    }
}
