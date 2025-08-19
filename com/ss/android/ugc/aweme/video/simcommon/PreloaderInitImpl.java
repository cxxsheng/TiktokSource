package com.ss.android.ugc.aweme.video.simcommon;

import X.C01VX;
import X.C1291970jcG;
import X.C1295630jiA;
import X.InterfaceC20056613Sv;
import Y.AConsumerS114S0100000_27;
import Y.AConsumerS185S0000000_27;
import Y.AFunctionS234S0000000_27;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.video.preload.api.IPreloaderInit;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Objects;

/* loaded from: classes21.dex */
public class PreloaderInitImpl implements IPreloaderInit {
    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderInit
    public final /* synthetic */ void afterInitSync() {
        IPreloaderInit.CC.$default$afterInitSync(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderInit
    public final /* synthetic */ void beforeInitAsync() {
        IPreloaderInit.CC.$default$beforeInitAsync(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderInit
    public final /* synthetic */ void beforeInitSync() {
        IPreloaderInit.CC.$default$beforeInitSync(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderInit
    public void afterInitAsync() {
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Observable observableDistinctUntilChanged = Observable.merge(appMonitor.getActivityStoppedOb(), appMonitor.getActivityStartedOb()).map(new AFunctionS234S0000000_27(1)).observeOn(Schedulers.io()).distinctUntilChanged();
        InterfaceC20056613Sv interfaceC20056613SvLIZ = C01VX.LIZ();
        Objects.requireNonNull(interfaceC20056613SvLIZ);
        observableDistinctUntilChanged.subscribe(new AConsumerS114S0100000_27(interfaceC20056613SvLIZ, 81), new AConsumerS185S0000000_27(9));
        C1295630jiA.LIZLLL();
        if (PlayerSettingCenter.getNetworkChangeListener()) {
            C1291970jcG.LIZ.LJ();
        }
    }

    public static /* synthetic */ Boolean lambda$afterInitAsync$0(Activity activity) {
        return Boolean.valueOf(AppMonitor.INSTANCE.isAppBackground());
    }
}
