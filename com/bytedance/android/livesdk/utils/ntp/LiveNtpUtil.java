package com.bytedance.android.livesdk.utils.ntp;

import X.C1631590sS2;
import X.C662850PsW;
import Y.AConsumerS180S0000000_15;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.utils.TimeUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class LiveNtpUtil {
    public static volatile LiveNtpUtil LIZJ;
    public final C662850PsW LIZ;
    public final Disposable LIZIZ;

    public static long currentTimeMillis() {
        if (LIZJ != null && LIZJ.LIZ != null && LIZJ.LIZ.LIZLLL) {
            C662850PsW c662850PsW = LIZJ.LIZ;
            if (!c662850PsW.LIZLLL) {
                return TimeUtil.LIZJ();
            }
            return c662850PsW.LJ + (SystemClock.elapsedRealtime() - c662850PsW.LJFF);
        }
        return TimeUtil.LIZJ();
    }

    public static void ensureInitialized(Context context) {
        if (LIZJ == null) {
            synchronized (LiveNtpUtil.class) {
                if (LIZJ == null) {
                    LIZJ = new LiveNtpUtil(context);
                }
            }
        }
    }

    public LiveNtpUtil(Context context) {
        C662850PsW c662850PsW;
        String value = new SettingKey<String>() { // from class: X.0PsX
        }.getValue();
        if (TextUtils.isEmpty(value)) {
            return;
        }
        synchronized (C662850PsW.class) {
            if (C662850PsW.LJI == null) {
                C662850PsW.LJI = new C662850PsW(value);
                C662850PsW.LJII = context.getApplicationContext();
            }
            c662850PsW = C662850PsW.LJI;
        }
        this.LIZ = c662850PsW;
        this.LIZIZ = C1631590sS2.LIZLLL(60L, TimeUnit.MINUTES).take(2147483647L).subscribeOn(Schedulers.computation()).map(new Function() { // from class: X.0Psw
            /* JADX WARN: Removed duplicated region for block: B:53:0x010d  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x011d  */
            @Override // io.reactivex.functions.Function
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object apply(java.lang.Object r24) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 290
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C663110Psw.apply(java.lang.Object):java.lang.Object");
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS180S0000000_15(11), new AConsumerS180S0000000_15(12));
    }
}
