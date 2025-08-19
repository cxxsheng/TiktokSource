package com.ss.android.ugc.aweme.feed.volume;

import X.C13KE;
import X.C13KG;
import X.C199926134f;
import Y.AConsumerS114S0100000_27;
import Y.AFunctionS472S0100000_40;
import android.media.AudioManager;
import android.os.Build;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.FeedSmartVolumeV2Exp;
import com.ss.android.ugc.aweme.interfaces.IBootTypeChangeListener;
import com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* loaded from: classes36.dex */
public final class FeedSmartVolumeManagerV2 implements IBootTypeChangeListener {
    public static final FeedSmartVolumeManagerV2 LIZ = new FeedSmartVolumeManagerV2();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(257));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(403));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(404));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((FeedSmartVolumeManagerV2$speakerMaxVolumeDb$2) new Function0<Float>() { // from class: com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2$speakerMaxVolumeDb$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            float streamVolumeDb;
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.vol.FeedSmartVolumeManagerV2$speakerMaxVolumeDb$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
                streamVolumeDb = FeedSmartVolumeManagerV2.LJFF().getStreamVolumeDb(3, FeedSmartVolumeManagerV2.LJIIIZ(), 2);
            } else {
                streamVolumeDb = -1.0f;
            }
            return Float.valueOf(streamVolumeDb);
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((FeedSmartVolumeManagerV2$speakerMinVolumeDb$2) new Function0<Float>() { // from class: com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2$speakerMinVolumeDb$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            float streamVolumeDb;
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.vol.FeedSmartVolumeManagerV2$speakerMinVolumeDb$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
                streamVolumeDb = FeedSmartVolumeManagerV2.LJFF().getStreamVolumeDb(3, ((Number) FeedSmartVolumeManagerV2.LIZLLL.getValue()).intValue(), 2);
            } else {
                streamVolumeDb = -1.0f;
            }
            return Float.valueOf(streamVolumeDb);
        }
    });
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy((FeedSmartVolumeManagerV2$speakerVolumeDbArray$2) new Function0<List<Float>>() { // from class: com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2$speakerVolumeDbArray$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<Float> invoke() {
            ArrayList arrayList = new ArrayList();
            if (Build.VERSION.SDK_INT >= 28) {
                FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
                int iIntValue = ((Number) FeedSmartVolumeManagerV2.LIZLLL.getValue()).intValue();
                while (true) {
                    FeedSmartVolumeManagerV2 feedSmartVolumeManagerV22 = FeedSmartVolumeManagerV2.LIZ;
                    if (iIntValue > FeedSmartVolumeManagerV2.LJIIIZ()) {
                        break;
                    }
                    try {
                        arrayList.add(Float.valueOf(FeedSmartVolumeManagerV2.LJFF().getStreamVolumeDb(3, iIntValue, 2)));
                        iIntValue++;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.vol.FeedSmartVolumeManagerV2$speakerVolumeDbArray$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
            return arrayList;
        }
    });
    public static final BehaviorSubject<Integer> LJII;
    public static final BehaviorSubject<Integer> LJIIIIZZ;
    public static final BehaviorSubject<Integer> LJIIIZ;
    public static final Lazy LJIIJ;
    public static int LJIIJJI;
    public static final Lazy LJIIL;
    public static final Lazy LJIILIIL;
    public static final Lazy LJIILJJIL;
    public static final Lazy LJIILL;
    public static final Lazy LJIILLIIL;
    public static volatile long LJIIZILJ;
    public static volatile Pair<Boolean, Integer> LJIJ;
    public static final Keva LJIJI;
    public static final Lazy LJIJJ;
    public static final Lazy LJIJJLI;
    public static final Lazy LJIL;
    public static final Lazy LJJ;
    public static volatile int LJJI;
    public static volatile boolean LJJIFFI;
    public static boolean LJJII;
    public static volatile Disposable LJJIII;

    public static AudioManager LJFF() {
        return (AudioManager) LIZIZ.getValue();
    }

    public static int LJI() {
        return ((Number) LJIIL.getValue()).intValue();
    }

    public static int LJII() {
        return ((Number) LJIILLIIL.getValue()).intValue();
    }

    public static int LJIIIZ() {
        return ((Number) LIZJ.getValue()).intValue();
    }

    public static float LJIIJJI() {
        return ((Number) LJIJJLI.getValue()).floatValue();
    }

    public static float LJIILIIL() {
        return ((Number) LJIJJ.getValue()).floatValue();
    }

    public static int LJIIJ() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(LJFF(), 3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.vol.fee49", "gstr1vo", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    public static int LIZLLL() {
        try {
            if (!LJFF().isWiredHeadsetOn() && !LJFF().isBluetoothScoOn()) {
                if (!LJFF().isBluetoothA2dpOn()) {
                    return 0;
                }
                return 1;
            }
            return 1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.vol.fee49", "chhea1seplu3in", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.13KC] */
    public static void LIZIZ() {
        if (PlayerSettingCenter.getFeedSmartVolumeLowPower().LIZIZ()) {
            boolean z = true;
            if (PlayerSettingCenter.getFeedSmartVolumeLowPower().LJI() == 1 && !LJJII) {
                LJJII = true;
                final BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
                Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
                Observable observableDistinctUntilChanged = behaviorSubjectCreate.observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).distinctUntilChanged();
                final AFLambdaS398S0000000_40 aFLambdaS398S0000000_40 = AFLambdaS398S0000000_40.get$arr$(63);
                Observable map = observableDistinctUntilChanged.filter(new Predicate(aFLambdaS398S0000000_40) { // from class: X.13KF
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS398S0000000_40, "function");
                        this.a = aFLambdaS398S0000000_40;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                }).map(new AFunctionS472S0100000_40(AFLambdaS398S0000000_40.get$arr$(64), 14));
                final AFLambdaS378S0000000_20 aFLambdaS378S0000000_20 = AFLambdaS378S0000000_20.get$arr$(134);
                map.filter(new Predicate(aFLambdaS378S0000000_20) { // from class: X.13KF
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS378S0000000_20, "function");
                        this.a = aFLambdaS378S0000000_20;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                }).flatMap(new AFunctionS472S0100000_40(AFLambdaS398S0000000_40.get$arr$(65), 14)).subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS398S0000000_40.get$arr$(67), 49));
                IPowerThermalTransmitter powerThermalTransmitter = ISimPlayerService.Companion.get().getPowerThermalTransmitter();
                if (powerThermalTransmitter != 0) {
                    powerThermalTransmitter.LJIIL(new C13KG() { // from class: X.13KC
                        @Override // X.C13KG
                        public final void LIZ(int i, int i2) {
                            boolean z2;
                            if (i < PlayerSettingCenter.getLowPowerThresholdPowerMode().intValue() && i2 < PlayerSettingCenter.getLowPowerThresholdThermal().intValue()) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            behaviorSubjectCreate.onNext(Boolean.valueOf(z2));
                        }
                    });
                    if (powerThermalTransmitter.LJ() < PlayerSettingCenter.getLowPowerThresholdPowerMode().intValue() && powerThermalTransmitter.LJIIJ() < PlayerSettingCenter.getLowPowerThresholdThermal().intValue()) {
                        z = false;
                    }
                    behaviorSubjectCreate.onNext(Boolean.valueOf(z));
                }
            }
        }
    }

    static {
        BehaviorSubject<Integer> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(0);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        LJII = behaviorSubjectCreateDefault;
        BehaviorSubject<Integer> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(0);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        LJIIIIZZ = behaviorSubjectCreateDefault2;
        BehaviorSubject<Integer> behaviorSubjectCreateDefault3 = BehaviorSubject.createDefault(0);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault3, "createDefault(...)");
        LJIIIZ = behaviorSubjectCreateDefault3;
        LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(460));
        LJIIJJI = -1;
        LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(461));
        LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(462));
        LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(464));
        LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(465));
        LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(463));
        LJIIZILJ = -1L;
        LJIJI = Keva.getRepo("feed_smart_volume_repo");
        LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(469));
        LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(468));
        LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(466));
        LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(467));
        LJJI = -1;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IBootTypeChangeListener
    public final void onBootTypeChanged(int i) throws JSONException {
        if (i != 2) {
            if (i == 3) {
                LJIIIZ.onNext(0);
                LIZ(i);
                return;
            }
            return;
        }
        LJIIIIZZ.onNext(0);
    }

    public static int LJIIIIZZ(String str) {
        Keva keva = LJIJI;
        if (keva.getLong("open_exp_timestamp", 0L) < FeedSmartVolumeV2Exp.LIZ().LJIJI()) {
            keva.storeLong("open_exp_timestamp", FeedSmartVolumeV2Exp.LIZ().LJIJI());
            keva.storeInt("cold_launch_quit_cnt", 0);
            keva.storeInt("hot_launch_quit_cnt", 0);
            return 0;
        }
        return keva.getInt(str, 0);
    }

    public static void LJIILL(int i) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(LJFF(), 3, i, 0);
            LJIJ = new Pair<>(Boolean.TRUE, Integer.valueOf(i));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.vol.fee49", "sestr1vo", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x02a0, code lost:
    
        r6 = r0;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LIZ(int):void");
    }

    public static float LJIIL(FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2, int i) {
        float fLJIIIZ;
        feedSmartVolumeManagerV2.getClass();
        try {
            fLJIIIZ = (i * 1.0f) / LJIIIZ();
            try {
                fLJIIIZ = (MathKt__MathJVMKt.roundToInt(fLJIIIZ * r1) * 1.0f) / ((float) Math.pow(10.0d, 2));
                return fLJIIIZ;
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.vol.fee49", "gvopct", "java/lang/Throwable", ProfileManager.VERSION);
                return fLJIIIZ;
            }
        } catch (Throwable th2) {
            th = th2;
            fLJIIIZ = -1.0f;
        }
    }

    public static float LJIILJJIL(float f, float f2) {
        return Math.min(FeedSmartVolumeV2Exp.LIZ().LJIILL(), Math.max(FeedSmartVolumeV2Exp.LIZ().LJIIZILJ(), Math.min(f + FeedSmartVolumeV2Exp.LIZ().LJIILJJIL(), Math.max(f - FeedSmartVolumeV2Exp.LIZ().LJIILIIL(), f2))));
    }

    public static void LJ(int i, int i2) {
        int iLJIIIIZZ;
        int iLJIIIIZZ2;
        if (FeedSmartVolumeV2Exp.LIZ().LJJIIJ() != 2) {
            return;
        }
        if (i == 1) {
            if (i2 <= ((Number) LJIILIIL.getValue()).intValue() || (iLJIIIIZZ2 = LJIIIIZZ("cold_launch_quit_cnt")) >= LJII()) {
                return;
            }
            int i3 = iLJIIIIZZ2 + 1;
            LJIJI.storeInt("cold_launch_quit_cnt", i3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkQuitLaunchAdjust bootType ");
            sb.append(i);
            sb.append(" cnt ");
            sb.append(i3);
            StringBuilderCache.release(sb);
            return;
        }
        if (i != 3 || i2 <= ((Number) LJIILL.getValue()).intValue() || (iLJIIIIZZ = LJIIIIZZ("hot_launch_quit_cnt")) >= LJII()) {
            return;
        }
        int i4 = iLJIIIIZZ + 1;
        LJIJI.storeInt("hot_launch_quit_cnt", i4);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkQuitLaunchAdjust bootType ");
        sb2.append(i);
        sb2.append(" cnt ");
        sb2.append(i4);
        StringBuilderCache.release(sb2);
    }

    public static void LIZJ(float f, float f2, List list, boolean z) {
        float fLJIILJJIL;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C13KE c13ke = (C13KE) it.next();
                if (c13ke.LIZIZ() <= f && f < c13ke.LIZ()) {
                    if (z) {
                        if (c13ke.LIZLLL() <= 0.0f && c13ke.LIZLLL() >= 0.0f) {
                            return;
                        } else {
                            fLJIILJJIL = LJIILJJIL(f2, c13ke.LIZLLL() + f2);
                        }
                    } else {
                        fLJIILJJIL = LJIILJJIL(f2, c13ke.LIZJ());
                    }
                    SystemClock.elapsedRealtime();
                    int iLJIIIZ = (int) (fLJIILJJIL * LJIIIZ());
                    LJIIJJI = iLJIIIZ;
                    LJIILL(iLJIIIZ);
                    if (FeedSmartVolumeV2Exp.LIZ().LJFF() > 0) {
                        C199926134f.LJIIL("__ver3_boot_volume_last_adjust_time", System.currentTimeMillis());
                        return;
                    }
                    return;
                }
            }
        }
    }
}
