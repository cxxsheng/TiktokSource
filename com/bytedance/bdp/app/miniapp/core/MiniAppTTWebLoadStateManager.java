package com.bytedance.bdp.app.miniapp.core;

import X.C0JMZ;
import X.C483300Iqb;
import X.C494850JMa;
import X.C494860JMb;
import X.InterfaceC494870JMc;
import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.core.MiniAppTTWebLoadStateManager;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebLoadListener;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.activity.TTWebViewLoadingActivity;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS109S1000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class MiniAppTTWebLoadStateManager {
    public static int LJ;
    public static int LJI;
    public static volatile int LJIIIZ;
    public static InterfaceC494870JMc LJIILJJIL;
    public static final MiniAppTTWebLoadStateManager LIZ = new MiniAppTTWebLoadStateManager();
    public static final SparseArray<C0JMZ> LIZIZ = new SparseArray<>();
    public static final AtomicInteger LIZJ = new AtomicInteger(10);
    public static final Object LIZLLL = new Object();
    public static volatile int LJFF = -1;
    public static String LJII = "";
    public static final AtomicBoolean LJIIIIZZ = new AtomicBoolean(true);
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(80));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(81));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(78));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(79));
    public static final C494850JMa LJIILL = new IBdpTTWebLoadListener() { // from class: X.0JMa
        @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebLoadListener
        public final void onDecompress() {
            BdpLogger.i("TTWebLoadStateManager", "load callback decompress");
            synchronized (MiniAppTTWebLoadStateManager.LIZLLL) {
                MiniAppTTWebLoadStateManager.LJ = 101;
                MiniAppTTWebLoadStateManager.LJFF = 100;
            }
        }

        @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebLoadListener
        public final void onDex2Oat() {
            BdpLogger.i("TTWebLoadStateManager", "load callback dex2oat");
            synchronized (MiniAppTTWebLoadStateManager.LIZLLL) {
                MiniAppTTWebLoadStateManager.LJ = 102;
            }
        }

        @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebLoadListener
        public final void onSuccess() {
            BdpLogger.i("TTWebLoadStateManager", "load callback success");
            synchronized (MiniAppTTWebLoadStateManager.LIZLLL) {
                MiniAppTTWebLoadStateManager.LJ = CameraPositionSearchWaitTime.DEFAULT;
            }
            MiniAppTTWebLoadStateManager miniAppTTWebLoadStateManager = MiniAppTTWebLoadStateManager.LIZ;
            miniAppTTWebLoadStateManager.getClass();
            InterfaceC494870JMc interfaceC494870JMc = MiniAppTTWebLoadStateManager.LJIILJJIL;
            if (interfaceC494870JMc != null) {
                interfaceC494870JMc.onResult(CameraPositionSearchWaitTime.DEFAULT, null);
            }
            miniAppTTWebLoadStateManager.getClass();
            MiniAppTTWebLoadStateManager.LJIILJJIL = null;
        }

        @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebLoadListener
        public final void onDownloadProgress(long j, long j2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load callback process, downloaded: ");
            sb.append(j);
            sb.append(", total: ");
            sb.append(j2);
            BdpLogger.i("TTWebLoadStateManager", StringBuilderCache.release(sb));
            synchronized (MiniAppTTWebLoadStateManager.LIZLLL) {
                MiniAppTTWebLoadStateManager.LJFF = (int) ((j / j2) * 100);
            }
        }

        @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebLoadListener
        public final void onFail(int i, String str) {
            String str2;
            int i2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load callback fail: ");
            sb.append(i);
            sb.append(", reason: ");
            sb.append(str);
            BdpLogger.e("TTWebLoadStateManager", StringBuilderCache.release(sb));
            synchronized (MiniAppTTWebLoadStateManager.LIZLLL) {
                MiniAppTTWebLoadStateManager.LJI = i;
                if (str != null) {
                    str2 = str;
                } else {
                    str2 = "unknown";
                }
                MiniAppTTWebLoadStateManager.LJII = str2;
                if (i >= 0) {
                    i2 = -2;
                } else {
                    i2 = -3;
                }
                MiniAppTTWebLoadStateManager.LJ = i2;
            }
            MiniAppTTWebLoadStateManager miniAppTTWebLoadStateManager = MiniAppTTWebLoadStateManager.LIZ;
            miniAppTTWebLoadStateManager.getClass();
            InterfaceC494870JMc interfaceC494870JMc = MiniAppTTWebLoadStateManager.LJIILJJIL;
            if (interfaceC494870JMc != null) {
                interfaceC494870JMc.onResult(MiniAppTTWebLoadStateManager.LJ, str);
            }
            miniAppTTWebLoadStateManager.getClass();
            MiniAppTTWebLoadStateManager.LJIILJJIL = null;
        }
    };
    public static final C494860JMb LJIILLIIL = new IBdpTTWebLoadListener() { // from class: X.0JMb
        @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebLoadListener
        public final void onDecompress() {
        }

        @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebLoadListener
        public final void onDex2Oat() {
        }

        @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebLoadListener
        public final void onDownloadProgress(long j, long j2) {
        }

        @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebLoadListener
        public final void onFail(int i, String str) {
        }

        @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebLoadListener
        public final void onSuccess() {
        }
    };

    public static final class State implements Parcelable {
        public static final Parcelable.Creator<State> CREATOR = new Parcelable.Creator<State>() { // from class: X.0IZk
            @Override // android.os.Parcelable.Creator
            public final MiniAppTTWebLoadStateManager.State[] newArray(int i) {
                return new MiniAppTTWebLoadStateManager.State[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MiniAppTTWebLoadStateManager.State createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MiniAppTTWebLoadStateManager.State(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString());
            }
        };
        public final int a;
        public final int b;
        public final int c;
        public final String d;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), this.d};
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof State) {
                return CheckNpe.checkEqual(((State) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("MiniAppTTWebLoadStateManager$State:%s,%s,%s,%s", LIZ());
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel out, int i) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeInt(this.a);
            out.writeInt(this.b);
            out.writeInt(this.c);
            out.writeString(this.d);
        }

        public State() {
            this(0, 0, 0, "");
        }

        public State(int i, int i2, int i3, String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = msg;
        }
    }

    public static State LIZ() {
        State state;
        synchronized (LIZLLL) {
            int i = LJ;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 101) {
                            if (i != 102) {
                                if (i != 200) {
                                    state = new State(LJ, LJI, 0, LJII);
                                } else {
                                    state = new State(CameraPositionSearchWaitTime.DEFAULT, 0, 0, "succeed");
                                }
                            } else {
                                state = new State(102, 0, 0, "dex2oating");
                            }
                        } else {
                            state = new State(101, 0, 0, "decompressing");
                        }
                    } else {
                        state = new State(2, 0, 0, "pull_settings");
                    }
                } else {
                    state = new State(1, LJFF, LJIIIZ, "downloading");
                }
            } else {
                state = new State(0, 0, 0, "init");
            }
        }
        return state;
    }

    public final void openTTWebViewLoadingActivity(Context context, C0JMZ listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        int iIncrementAndGet = LIZJ.incrementAndGet();
        LIZIZ.put(iIncrementAndGet, listener);
        Intent intent = new Intent(context, (Class<?>) TTWebViewLoadingActivity.class);
        intent.putExtra("callback_id", iIncrementAndGet);
        intent.addFlags(805437440);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    public static void LIZIZ(String processName, InterfaceC494870JMc interfaceC494870JMc) {
        boolean z;
        Intrinsics.checkNotNullParameter(processName, "processName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryDownloadTTWebView, process: ");
        sb.append(processName);
        BdpLogger.i("TTWebLoadStateManager", StringBuilderCache.release(sb));
        int i = LJ;
        if (i == 0 || i == -2 || i == -4) {
            synchronized (LIZLLL) {
                int i2 = LJ;
                if (i2 != 0 && i2 != -2 && i2 != -4) {
                    z = false;
                } else {
                    LJ = 2;
                    z = true;
                }
            }
            if (z) {
                if (LJIIIIZZ.compareAndSet(true, false)) {
                    BdpLogger.i("TTWebLoadStateManager", "try pull settings");
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C483300Iqb c483300Iqb = C483300Iqb.b;
                    Lazy lazy = LJIIJJI;
                    boolean zPullSettings = c483300Iqb.pullSettings(((Number) lazy.getValue()).intValue());
                    LJIIIZ = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                    BdpLogger.i("TTWebLoadStateManager", "pull settings res: " + zPullSettings + "  duration: " + LJIIIZ + " ms timeout: " + ((Number) lazy.getValue()).intValue() + " s");
                    if (!zPullSettings && !((Boolean) LJIILIIL.getValue()).booleanValue()) {
                        synchronized (LIZLLL) {
                            LJ = -4;
                        }
                        interfaceC494870JMc.onResult(-4, "pull settings fail");
                        return;
                    }
                    if (!c483300Iqb.isFeatureSupport(4)) {
                        BdpLogger.i("TTWebLoadStateManager", "featureHotReload on MainProcess: false");
                        synchronized (LIZLLL) {
                            LJ = -5;
                        }
                        if (((Boolean) LJIIL.getValue()).booleanValue()) {
                            BdpLogger.i("TTWebLoadStateManager", "settings disable , try download kernel only");
                            interfaceC494870JMc.onResult(LJ, null);
                            c483300Iqb.tryDownloadKernel(true, LJIILLIIL, processName);
                            return;
                        }
                        interfaceC494870JMc.onResult(-5, "disallow hot reload");
                        return;
                    }
                }
                BdpLogger.i("TTWebLoadStateManager", "tryDownloadKernel");
                LJFF = -1;
                synchronized (LIZLLL) {
                    LJ = 1;
                }
                LJIILJJIL = interfaceC494870JMc;
                if (!StringsKt__StringsKt.contains$default((CharSequence) processName, (CharSequence) ":miniapp", false, 2, (Object) null)) {
                    BdpPool.postIOQuickly(new ALambdaS109S1000000_11(processName, 4));
                    return;
                } else {
                    C483300Iqb.b.tryDownloadKernel(true, LJIILL, processName);
                    return;
                }
            }
        }
        interfaceC494870JMc.onResult(100, "ignore");
        BdpLogger.i("TTWebLoadStateManager", "skipDownloadKernel, currentState: " + LJ);
    }
}
