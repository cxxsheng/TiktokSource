package defpackage;

import X.C1631590sS2;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.config.LIVE_KTV_SING_FPS;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;

/* loaded from: classes8.dex */
public final class KaraokeLyricTimer {
    public static final long LJFF = ((Number) KtvSettingHelper.LJJIL.getValue()).longValue();
    public static final long LJI = LIVE_KTV_SING_FPS.INSTANCE.getValue().intValue();
    public static final int LJII = 50;
    public final Function1<? super Long, Unit> LIZ;
    public Disposable LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(0));

    public final void LIZLLL() {
        Disposable disposable = this.LIZIZ;
        if (disposable == null || disposable.isDisposed()) {
            this.LIZIZ = C1631590sS2.LIZIZ(0L, LJI, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 0), 0));
        }
    }

    public KaraokeLyricTimer(Function1<? super Long, Unit> function1) {
        this.LIZ = function1;
    }

    public final void LIZIZ(Long l) {
        Disposable disposable = this.LIZIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        if (l != null) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS540S0200000_15(this, l, 0));
        }
    }

    public final void LIZJ(Long l) {
        long jLongValue;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = this.LIZJ;
        }
        this.LIZLLL = 0L;
        this.LIZJ = jLongValue;
        LIZLLL();
    }

    public final void LIZ(long j) {
        if (j > 0) {
            long j2 = j - this.LIZJ;
            if (Math.abs(j2) < ((Number) this.LJ.getValue()).intValue()) {
                return;
            }
            long jAbs = Math.abs(j2);
            long j3 = LJFF;
            if (jAbs <= j3 && j2 <= j3 / 5) {
                this.LIZLLL = j2;
            } else {
                this.LIZLLL = 0L;
                this.LIZJ = j;
            }
        }
        LIZLLL();
    }
}
