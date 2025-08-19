package com.ss.android.ugc.aweme.feed.danmaku;

import X.C0WZ0;
import X.C0WZ1;
import X.C0X8M;
import X.C0X8U;
import X.C0X8V;
import X.C0X8W;
import X.C0X8X;
import X.C0X8Y;
import X.C409450Fum;
import X.C409460Fun;
import X.C829100WXp;
import X.C831660Wd7;
import X.C847930X8a;
import X.C847960X8d;
import X.C848150X8w;
import X.InterfaceC831630Wd4;
import Y.AObserverS250S0100000_20;
import android.os.Handler;
import android.text.TextPaint;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSingleVideoCloseAb;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes14.dex */
public final class DanmakuConfig implements InterfaceC831630Wd4 {
    public static final Lazy<Float> LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(ReportExperiment.MASK_REPORT));
    public static final TextPaint LJIILL = new TextPaint(5);
    public static final HashMap<String, DanmakuConfig> LJIILLIIL = new HashMap<>();
    public final String LIZ;
    public QLiveData<Boolean> LIZIZ;
    public C0X8Y LIZJ;
    public final QLiveData<Boolean> LIZLLL;
    public final C847930X8a LJ;
    public final C831660Wd7 LJFF;
    public float LJI;
    public final C0X8U LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final C0X8V LJIIJ;
    public final C0X8W LJIIJJI;
    public final C0X8M LJIIL;
    public final Lazy LJIILIIL;

    @Override // X.InterfaceC831630Wd4
    public final QLiveData<Boolean> LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC831630Wd4
    public final C0X8M LIZLLL() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC831630Wd4
    public final C0X8U LJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC831630Wd4
    public final C0X8V LLJI() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC831630Wd4
    public final C0X8W getCommonConfig() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC831630Wd4
    public final String getKey() {
        return this.LIZ;
    }

    @Override // X.InterfaceC831630Wd4
    public final QLiveData<Boolean> LJII() {
        QLiveData<Boolean> qLiveData = this.LIZIZ;
        if (qLiveData == null) {
            return this.LJ;
        }
        return qLiveData;
    }

    @Override // X.InterfaceC831630Wd4
    public final QLiveData<Integer> LJI() {
        return (QLiveData) this.LJIILIIL.getValue();
    }

    public final void LIZ() {
        C0X8Y c0x8y = this.LIZJ;
        if (c0x8y != null) {
            C0X8X c0x8x = c0x8y.LJII;
            C0X8M c0x8m = this.LJIIL;
            c0x8x.LIZ = c0x8m.LIZ;
            c0x8x.LIZ(c0x8m.LIZIZ);
            MutableStateFlow<Integer> mutableStateFlow = c0x8y.LJIIIIZZ;
            mutableStateFlow.setValue(Integer.valueOf(mutableStateFlow.getValue().intValue() + 1));
        }
    }

    @Override // X.InterfaceC831630Wd4
    public final void LJIIIIZZ(Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        removeObserver(observer);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Wd7] */
    public DanmakuConfig(String str) {
        this.LIZ = str;
        new C847960X8d();
        this.LIZLLL = new QLiveData<>();
        this.LJ = new C847930X8a();
        this.LJFF = new QLiveData<C409460Fun>() { // from class: X.0Wd7
            @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData
            public final void setValue(C409460Fun c409460Fun) {
                if (!Intrinsics.areEqual(getValue(), c409460Fun)) {
                    super.setValue(c409460Fun);
                }
            }
        };
        this.LJI = 18.0f;
        this.LJII = new C0X8U(this);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy((DanmakuConfig$mHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "DanmakuConfig$mHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 328));
        this.LJIIJ = new C0X8V(this);
        this.LJIIJJI = new C0X8W(this);
        this.LJIIL = new C0X8M(this);
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(338));
    }

    public final void LIZIZ(C0X8Y c0x8y) {
        c0x8y.LIZIZ.setValue(Integer.valueOf((int) (this.LJIIJJI.LIZ * 255)));
        c0x8y.LIZJ.setValue(Float.valueOf(this.LJIIJ.LIZ));
        if (c0x8y.LIZ) {
            c0x8y.LIZLLL.setValue(Integer.valueOf(this.LJII.LIZ));
            c0x8y.LJ.setValue(Boolean.valueOf(this.LJII.LIZIZ));
        } else {
            c0x8y.LJFF.setValue(Float.valueOf(this.LJII.LIZJ));
        }
        c0x8y.LJI.setValue(Long.valueOf(this.LJII.LJ));
        C0X8X c0x8x = c0x8y.LJII;
        C0X8M c0x8m = this.LJIIL;
        c0x8x.LIZ = c0x8m.LIZ;
        c0x8x.LIZ(c0x8m.LIZIZ);
        MutableStateFlow<Integer> mutableStateFlow = c0x8y.LJIIIIZZ;
        mutableStateFlow.setValue(Integer.valueOf(mutableStateFlow.getValue().intValue() + 1));
        this.LIZJ = c0x8y;
    }

    @Override // X.InterfaceC831630Wd4
    public final boolean LJFF(String str) {
        HashMap<String, Long> map;
        Long l;
        if (!DanmakuSingleVideoCloseAb.LIZ()) {
            return Intrinsics.areEqual(LJII().getValue(), Boolean.TRUE);
        }
        boolean zAreEqual = Intrinsics.areEqual(LJII().getValue(), Boolean.TRUE);
        if (str == null) {
            return zAreEqual;
        }
        if (!zAreEqual) {
            return false;
        }
        QLiveData<C409450Fum> qLiveData = C0WZ0.LIZ;
        if (DanmakuSingleVideoCloseAb.LIZ() && (l = (map = C0WZ0.LIZIZ).get(str)) != null) {
            long jLongValue = l.longValue();
            AhaUtil.Companion.getClass();
            long j = C848150X8w.LIZ().LIZ;
            if (C0WZ0.LIZLLL != j) {
                C0WZ0.LIZLLL = j;
                C829100WXp.LIZ.storeLong("last_check_cache_time", j);
                Iterator it = new ArrayList(map.keySet()).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    HashMap<String, Long> map2 = C0WZ0.LIZIZ;
                    Long l2 = map2.get(next);
                    if (l2 == null || j - l2.longValue() > TimeUnit.DAYS.toMillis(7L)) {
                        map2.remove(next);
                    }
                }
                Schedulers.io().scheduleDirect(C0WZ1.a);
            }
            if (j - jLongValue <= TimeUnit.DAYS.toMillis(7L)) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC831630Wd4
    public final void LJIIIZ(LifecycleOwner owner, androidx.lifecycle.Observer<C409460Fun> observer, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        observe(owner, observer, z);
        if (!DanmakuSingleVideoCloseAb.LIZ()) {
            LJII().observe(owner, new AObserverS250S0100000_20(this, 7), z);
        } else {
            LJII().observe(owner, new AObserverS250S0100000_20(this, 8), z);
            C0WZ0.LIZ.observe(owner, new AObserverS250S0100000_20(this, 9), z);
        }
    }
}
