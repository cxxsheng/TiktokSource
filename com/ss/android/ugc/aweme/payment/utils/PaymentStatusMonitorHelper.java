package com.ss.android.ugc.aweme.payment.utils;

import X.C1695330u6q;
import X.C1695420u6z;
import X.InterfaceC1684530tpQ;
import Y.AConsumerS120S0100000_33;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS101S0110000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PaymentStatusMonitorHelper implements InterfaceC1684530tpQ {
    public final C1695330u6q LIZ;
    public final Map<String, String> LIZIZ;
    public final String LIZJ;
    public Activity LIZLLL;
    public Disposable LJ;
    public Disposable LJFF;
    public boolean LJI;
    public boolean LJII;

    @Override // X.InterfaceC1684530tpQ
    public final void LIZ() {
        LIZJ(false);
        LIZIZ(false);
    }

    public final boolean LJ() {
        C1695420u6z c1695420u6z;
        C1695330u6q c1695330u6q = this.LIZ;
        if (c1695330u6q == null || (c1695420u6z = c1695330u6q.LJI) == null || !c1695420u6z.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1684530tpQ
    public final void reset() {
        this.LIZLLL = null;
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJFF;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LJI = false;
        this.LJII = false;
    }

    public final String LIZLLL() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentStatusMonitorHelper[");
        sb.append(hashCode());
        sb.append("][");
        C1695330u6q c1695330u6q = this.LIZ;
        Integer num = null;
        if (c1695330u6q != null) {
            str = c1695330u6q.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("][");
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 != null) {
            num = c1695330u6q2.LIZLLL;
        }
        sb.append(num);
        sb.append("][");
        sb.append(this.LIZJ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(boolean z) {
        ALog.i(LIZLLL(), "checkPaymentBusinessManagerStatus: start");
        if (!LJ()) {
            ALog.i(LIZLLL(), "checkPaymentBusinessManagerStatus: return cuz not in payment scene");
            return;
        }
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ = Observable.timer(1000L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS101S0110000_33(this, z, 3), 66));
    }

    public final void LIZIZ(boolean z) {
        ALog.i(LIZLLL(), "checkForbidRecordStatus: start");
        if (!LJ()) {
            ALog.i(LIZLLL(), "checkForbidRecordStatus: return cuz not in payment scene");
            return;
        }
        if (this.LIZLLL == null) {
            ALog.i(LIZLLL(), "checkForbidRecordStatus: return cuz activity is null");
            return;
        }
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJFF = Observable.timer(1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS101S0110000_33(this, z, 2), 66));
    }

    public PaymentStatusMonitorHelper(Activity activity, C1695330u6q c1695330u6q, String entranceKey, Map extraCategory) {
        Intrinsics.checkNotNullParameter(extraCategory, "extraCategory");
        Intrinsics.checkNotNullParameter(entranceKey, "entranceKey");
        this.LIZ = c1695330u6q;
        this.LIZIZ = extraCategory;
        this.LIZJ = entranceKey;
        this.LIZLLL = activity;
    }
}
