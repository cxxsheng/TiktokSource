package com.bytedance.android.livesdk.slideuptip;

import X.AbstractC272200Aet;
import X.C1664506Wy;
import X.C2515909mk;
import X.InterfaceC273820AhV;
import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;

/* loaded from: classes52.dex */
public final class LiveSlideUpTipsGuideStrategy implements InterfaceC273820AhV {
    public Function0<Unit> LIZ;
    public String LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public final TransmitHandler LJFF;
    public AbstractC272200Aet LJI;
    public final CompositeDisposable LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public long[] LJIIJJI;
    public final Lazy LJIIL;
    public boolean LJIILIIL;
    public C2515909mk LJIILJJIL;
    public boolean LJIILL;

    @Override // X.InterfaceC273820AhV
    public final boolean LIZ() {
        return this.LJIILIIL;
    }

    public final boolean LJFF() {
        String str;
        C2515909mk c2515909mk = this.LJIILJJIL;
        if (c2515909mk != null && c2515909mk.b && (str = c2515909mk.d) != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public LiveSlideUpTipsGuideStrategy() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveSlideUpTipsGuideStrategy_<init>_uiHandler");
        this.LJFF = transmitHandler;
        this.LJII = new CompositeDisposable();
        this.LJIIIZ = true;
        this.LJIIJJI = new long[8];
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(337));
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.slideuptip.LiveSlideUpTipsGuideStrategy.LIZLLL():void");
    }

    public static void LIZJ(String str) {
        ALogger.i("LiveSlideUpTipsGuideStrategy", str);
    }

    public final void LJ(String str) {
        this.LJIILJJIL = null;
        this.LJII.clear();
        QmiHandler.removeCallbacksAndMessages2(this.LJFF, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetStatus ");
        sb.append(str);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LIZIZ(String str, String str2, AbstractC272200Aet abstractC272200Aet, Bundle bundle) {
        this.LJI = abstractC272200Aet;
        this.LIZIZ = str;
        this.LIZJ = str2;
        if (bundle != null) {
            bundle.getInt("live.intent.extra.POSITION", 0);
        }
        long j = 0;
        if (bundle != null) {
            j = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
        }
        this.LIZLLL = j;
        if (((Boolean) this.LJIIL.getValue()).booleanValue()) {
            RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1664506Wy.class).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 649), 411), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(257), 411)), this.LJII);
        }
    }
}
