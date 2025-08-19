package com.bytedance.kmp.live.ug.livetab.skylight;

import X.C1F8P;
import X.C370440EXn;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public final class LiveTabTimeRefreshViewModel extends ViewModel {
    public final LiveTabSkylightViewModel a;
    public final String b;
    public Job c;
    public final long d;
    public long e;
    public boolean f;
    public boolean g;
    public boolean h;

    public final void Yk1() {
        Job job = this.c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.c = null;
        this.a.getClass();
        LiveTabSkylightViewModel.LJIILL("cancel timer refresh");
    }

    public final void Zk1() {
        long j;
        this.h = true;
        if (this.f) {
            this.f = false;
            return;
        }
        long jLIZIZ = C1F8P.LIZ().LIZIZ() - this.e;
        LiveTabSkylightEnvironment liveTabSkylightEnvironment = this.a.LIZIZ.LIZIZ;
        if (liveTabSkylightEnvironment != null) {
            j = liveTabSkylightEnvironment.LJI;
        } else {
            j = this.d;
        }
        if (jLIZIZ <= j) {
            al1();
        } else {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LiveTabTimeRefreshViewModel$onPageVisible$1(this, null), 3, null);
        }
    }

    public final void al1() {
        Yk1();
        if (!this.h) {
            C370440EXn.LIZJ(this.b, "page invisible, disable start timer refresh");
        } else {
            this.c = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LiveTabTimeRefreshViewModel$startTimeRefresh$1(this, null), 3, null);
        }
    }

    public LiveTabTimeRefreshViewModel(LiveTabSkylightViewModel skylightVM) {
        Intrinsics.checkNotNullParameter(skylightVM, "skylightVM");
        this.a = skylightVM;
        this.b = "LiveTabTimeRefreshViewModel";
        this.d = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.f = true;
        this.g = true;
    }
}
