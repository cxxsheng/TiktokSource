package com.ss.android.ugc.pendant_base.presenter.photo_flow;

import X.C208400kR;
import X.C3175014w;
import X.InterfaceC1137700fbR;
import Y.AConsumerS110S0100000_23;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter;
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
public final class PhotoFlowPlayerComponent implements InterfaceC1137700fbR {
    public final VideoCountPresenter a;
    public long b;
    public Disposable c;
    public Disposable d;
    public Disposable e;
    public long f;
    public final Set<String> g;
    public final String h;

    public PhotoFlowPlayerComponent(VideoCountPresenter videoCountPresenter) {
        Intrinsics.checkNotNullParameter(videoCountPresenter, "videoCountPresenter");
        this.a = videoCountPresenter;
        this.g = new LinkedHashSet();
        this.h = "PhotoFlowPlayerComponent";
    }

    @Override // X.InterfaceC1137700fbR
    public final void LJJIIZI(String str) {
        String str2 = this.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartPlayInsInner ");
        sb.append(this.f);
        ALog.i(str2, StringBuilderCache.release(sb));
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        if (str != null && this.g.contains(str)) {
            ALog.i(this.h, "same insInner not count");
            return;
        }
        if (this.f <= 0) {
            this.f = C208400kR.LIZ();
        }
        this.a.m("feed_ins_fullpage", "feed_ins_fullpage");
        this.e = Observable.interval(1L, TimeUnit.SECONDS).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS41S2100000_23(str, this, "feed_ins_fullpage", 2), 79), new AConsumerS110S0100000_23((Function1) PhotoFlowPlayerComponent$onStartPlayInsInner$2.INSTANCE, 79));
    }

    @Override // X.InterfaceC1137700fbR
    public final void LJJIII(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this.b >= C3175014w.LIZ()) {
            return;
        }
        ALog.i(this.h, "onStartPlayInsFeed");
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.d;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.a.m(tag, "feed_double_column");
        long longValue = ABManager.getInstance().getLongValue(true, "feed_dual_single_count_limit", 31744, 30L);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.c = Observable.timer(longValue, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS148S1100000_23(this, tag, 15), 79), new AConsumerS110S0100000_23((Function1) PhotoFlowPlayerComponent$onStartPlayInsFeed$2.INSTANCE, 79));
        this.d = Observable.interval(1L, timeUnit).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS148S1100000_23(this, tag, 16), 79));
    }

    @Override // X.InterfaceC1137700fbR
    public final void LJIIL(String tag, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        String str = this.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopPlayInsFeed ");
        sb.append(z);
        ALog.i(str, StringBuilderCache.release(sb));
        if (z) {
            this.b = 0L;
        }
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
            this.c = null;
        }
        Disposable disposable2 = this.d;
        if (disposable2 != null) {
            disposable2.dispose();
            this.d = null;
        }
        this.a.n(tag, "feed_double_column");
    }

    @Override // X.InterfaceC1137700fbR
    public final void LJJIJ(String tag, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        String str = this.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopPlayInsInner ");
        sb.append(z);
        ALog.i(str, StringBuilderCache.release(sb));
        this.a.n(tag, "feed_ins_fullpage");
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        if (!z) {
            this.f = C208400kR.LIZ();
        }
    }
}
