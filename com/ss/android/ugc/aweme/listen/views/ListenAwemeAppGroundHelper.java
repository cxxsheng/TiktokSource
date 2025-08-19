package com.ss.android.ugc.aweme.listen.views;

import X.C1400400mR9;
import X.C20206713vC;
import Y.AConsumerS127S0100000_40;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ListenAwemeAppGroundHelper {
    public final FragmentActivity LIZ;
    public final C20206713vC LIZIZ;
    public final ListenAwemeNewPlayer LIZJ;
    public final Lazy LIZLLL;
    public Disposable LJ;
    public Disposable LJFF;
    public final NextLiveData<Boolean> LJI;

    public final void LIZ() {
        this.LIZIZ.LIZJ();
        this.LJI.setValue(Boolean.TRUE);
        C1400400mR9 c1400400mR9 = (C1400400mR9) this.LIZLLL.getValue();
        if (c1400400mR9 != null && c1400400mR9.d && !this.LIZJ.LJII()) {
            ALog.d("ListenAwemeAppGroundHelper", "回到听视频页面，恢复播放");
            C1400400mR9 c1400400mR92 = (C1400400mR9) this.LIZLLL.getValue();
            if (c1400400mR92 != null) {
                c1400400mR92.d = false;
            }
            this.LIZJ.LJIIJJI();
        }
    }

    public final void LIZIZ() {
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        this.LJFF = appMonitor.getActivityResumedOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 178), 53));
        this.LJ = appMonitor.getActivityStartedOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 179), 53));
    }

    public ListenAwemeAppGroundHelper(FragmentActivity fragmentActivity, C20206713vC serviceConnection, ListenAwemeNewPlayer player, Fragment fragment) {
        Intrinsics.checkNotNullParameter(serviceConnection, "serviceConnection");
        Intrinsics.checkNotNullParameter(player, "player");
        this.LIZ = fragmentActivity;
        this.LIZIZ = serviceConnection;
        this.LIZJ = player;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(fragment, 448));
        NextLiveData<Boolean> nextLiveData = new NextLiveData<>();
        this.LJI = nextLiveData;
        nextLiveData.postValue(Boolean.TRUE);
    }
}
