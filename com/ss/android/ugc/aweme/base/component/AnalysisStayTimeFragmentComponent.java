package com.ss.android.ugc.aweme.base.component;

import X.C0M3Z;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.analysis.AnalysisProvider;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AnalysisStayTimeFragmentComponent implements ByteXGenericLifecycleObserver {
    public final boolean a;
    public long b;
    public final WeakReference<AnalysisProvider> c;
    public C0M3Z d;
    public IEvent e;
    public Map<String, String> f;
    public final boolean g;
    public boolean h;

    public interface IEvent {
        void onTimeStart();

        void onTimeStop();

        void sendEvent(long j);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    public final Analysis LIZ() {
        AnalysisProvider analysisProvider;
        WeakReference<AnalysisProvider> weakReference = this.c;
        if (weakReference == null || (analysisProvider = weakReference.get()) == null) {
            return null;
        }
        return analysisProvider.getAnalysis();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (this.h) {
            if (!this.a || this.g) {
                LIZJ();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.h) {
            if (!this.a || this.g) {
                this.b = System.currentTimeMillis();
                IEvent iEvent = this.e;
                if (iEvent != null) {
                    iEvent.onTimeStart();
                }
            }
        }
    }

    public final void LIZJ() {
        if (this.b != -1) {
            final long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
            if (jCurrentTimeMillis > 100 && LIZ() != null) {
                Analysis analysisLIZ = LIZ();
                Intrinsics.checkNotNull(analysisLIZ);
                if (!TextUtils.isEmpty(analysisLIZ.getLabelName())) {
                    Analysis analysisLIZ2 = LIZ();
                    Intrinsics.checkNotNull(analysisLIZ2);
                    final String labelName = analysisLIZ2.getLabelName();
                    Task.call(new Callable() { // from class: X.0M3Y
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            StayTimeEvent stayTimeEvent = new StayTimeEvent();
                            stayTimeEvent.LJJJJZ = String.valueOf(jCurrentTimeMillis);
                            stayTimeEvent.LIZJ = labelName;
                            Map<String, String> map = this.f;
                            if (map != null) {
                                for (Map.Entry<String, String> entry : map.entrySet()) {
                                    stayTimeEvent.LIZLLL(entry.getKey(), entry.getValue());
                                }
                            }
                            C0M3Z c0m3z = this.d;
                            if (c0m3z != null) {
                                Intrinsics.checkNotNull(c0m3z);
                                c0m3z.LLLLLLLLLL(stayTimeEvent);
                            }
                            AnalysisStayTimeFragmentComponent.IEvent iEvent = this.e;
                            if (iEvent != null) {
                                iEvent.sendEvent(jCurrentTimeMillis);
                                iEvent.onTimeStop();
                                return iEvent;
                            }
                            stayTimeEvent.post();
                            return null;
                        }
                    }, MobClickHelper.getExecutorService());
                }
            }
            this.b = -1L;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnalysisStayTimeFragmentComponent(Fragment f) {
        this(f, true, false, null);
        Intrinsics.checkNotNullParameter(f, "f");
    }

    public final void LIZIZ(boolean z) {
        this.h = z;
        if (z && (!this.a || this.g)) {
            this.b = System.currentTimeMillis();
            IEvent iEvent = this.e;
            if (iEvent != null) {
                iEvent.onTimeStart();
                return;
            }
            return;
        }
        LIZJ();
    }

    public /* synthetic */ AnalysisStayTimeFragmentComponent(Fragment fragment, boolean z) {
        this(fragment, z, false, null);
    }

    public AnalysisStayTimeFragmentComponent(Fragment f, boolean z, boolean z2, AnalysisProvider analysisProvider) {
        Intrinsics.checkNotNullParameter(f, "f");
        this.a = z2;
        this.b = -1L;
        this.g = true;
        this.h = z;
        if (f instanceof AnalysisProvider) {
            Intrinsics.checkNotNull(f, "null cannot be cast to non-null type com.ss.android.ugc.aweme.analysis.AnalysisProvider");
            this.c = new WeakReference<>(f);
        }
        if (analysisProvider != null) {
            this.c = new WeakReference<>(analysisProvider);
        }
        f.getLifecycle().addObserver(this);
    }
}
