package com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.monitor;

import X.C13WO;
import X.InterfaceC20134313jW;
import Y.AConsumerS127S0100000_40;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class OfflineModeLoadMoreMonitor {
    public static Disposable LIZ;

    public static void LIZ(InterfaceC20134313jW longBlockListener) {
        long j;
        Intrinsics.checkNotNullParameter(longBlockListener, "longBlockListener");
        C13WO.LIZ("LoadMoreMonitor onloadMore, start monitor");
        Disposable disposable = LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            j = 10;
        } else {
            j = 3;
        }
        LIZ = Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(longBlockListener, 69), 28));
    }
}
