package com.ss.android.ugc.luckybird.pendant.feature.photoflow;

import X.C208400kR;
import X.C3175014w;
import Y.AConsumerS110S0100000_23;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.luckybird.api.IPhotoFlowAbility;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS148S1100000_23;
import kotlin.jvm.internal.ALambdaS41S2100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PhotoFlowPlayerComponent implements IPhotoFlowAbility {
    public static volatile PhotoFlowPlayerComponent LJII;
    public long LIZ;
    public Disposable LIZIZ;
    public Disposable LIZJ;
    public Disposable LIZLLL;
    public long LJ;
    public final Set<String> LJFF = new LinkedHashSet();
    public final String LJI = "PhotoFlowPlayerComponent";

    public static PhotoFlowPlayerComponent LIZIZ() {
        if (LJII == null) {
            synchronized (PhotoFlowPlayerComponent.class) {
                if (LJII == null) {
                    LJII = new PhotoFlowPlayerComponent();
                }
            }
        }
        return LJII;
    }

    public static IPhotoFlowAbility LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPhotoFlowAbility.class, false);
        if (serviceFromMap != null) {
            return (IPhotoFlowAbility) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.luckybird.api.IPhotoFlowAbility
    public final void LJJIIZI(String str) {
        String str2 = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartPlayInsInner ");
        sb.append(this.LJ);
        ALog.i(str2, StringBuilderCache.release(sb));
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        if (str != null && this.LJFF.contains(str)) {
            ALog.i(this.LJI, "same insInner not count");
            return;
        }
        if (this.LJ <= 0) {
            this.LJ = C208400kR.LIZ();
        }
        IncentivePendantPresenter.LIZ.getClass();
        IncentivePendantPresenter.LJIILLIIL("feed_ins_fullpage", true);
        this.LIZLLL = Observable.interval(1L, TimeUnit.SECONDS).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS41S2100000_23(str, this, "feed_ins_fullpage", 1), 78), new AConsumerS110S0100000_23((Function1) PhotoFlowPlayerComponent$onStartPlayInsInner$2.INSTANCE, 78));
    }

    @Override // com.ss.android.ugc.luckybird.api.IPhotoFlowAbility
    public final void LJJIII(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this.LIZ >= C3175014w.LIZ()) {
            return;
        }
        ALog.i(this.LJI, "onStartPlayInsFeed");
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LIZJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        long longValue = ABManager.getInstance().getLongValue(true, "feed_dual_single_count_limit", 31744, 30L);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.LIZIZ = Observable.timer(longValue, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS148S1100000_23(this, tag, 13), 78), new AConsumerS110S0100000_23((Function1) PhotoFlowPlayerComponent$onStartPlayInsFeed$2.INSTANCE, 78));
        IncentivePendantPresenter.LIZ.getClass();
        IncentivePendantPresenter.LJIILLIIL("photo_flow", true);
        this.LIZJ = Observable.interval(1L, timeUnit).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS148S1100000_23(this, tag, 14), 78));
    }

    @Override // com.ss.android.ugc.luckybird.api.IPhotoFlowAbility
    public final void LJIIL(String tag, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        String str = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopPlayInsFeed ");
        sb.append(z);
        ALog.i(str, StringBuilderCache.release(sb));
        if (z) {
            this.LIZ = 0L;
        }
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
            this.LIZIZ = null;
        }
        Disposable disposable2 = this.LIZJ;
        if (disposable2 != null) {
            disposable2.dispose();
            this.LIZJ = null;
        }
        IncentivePendantPresenter.LIZ.getClass();
        IncentivePendantPresenter.LJIILLIIL("photo_flow", false);
    }

    @Override // com.ss.android.ugc.luckybird.api.IPhotoFlowAbility
    public final void LJJIJ(String tag, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        String str = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopPlayInsInner ");
        sb.append(z);
        ALog.i(str, StringBuilderCache.release(sb));
        IncentivePendantPresenter.LIZ.getClass();
        IncentivePendantPresenter.LJIILLIIL("feed_ins_fullpage", false);
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        if (!z) {
            this.LJ = C208400kR.LIZ();
        }
    }
}
