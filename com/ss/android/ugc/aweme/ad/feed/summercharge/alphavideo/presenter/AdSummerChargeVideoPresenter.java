package com.ss.android.ugc.aweme.ad.feed.summercharge.alphavideo.presenter;

import X.C08OV;
import X.C1572920qvP;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C21390518ge;
import X.C21393618h9;
import X.C21406018j9;
import X.C21406118jA;
import X.C21406218jB;
import X.C21406318jC;
import X.C21406618jF;
import X.C21410718ju;
import X.C415601cl;
import X.C951690alQ;
import X.InterfaceC21406518jE;
import X.InterfaceC21406918jI;
import X.InterfaceC21407118jK;
import X.InterfaceC2335641GNz;
import Y.AObjectS181S0100000_44;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.feed.summercharge.alphavideo.presenter.AdSummerChargeVideoPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdSummerChargeVideoPresenter extends QPresenter implements InterfaceC2335641GNz {
    public C21406118jA a;
    public Context b;
    public Fragment c;
    public FragmentActivity d;
    public C21406318jC e;
    public C1673740tY1 f;
    public ViewGroup g;
    public C21393618h9 h;
    public C21406618jF i;
    public boolean j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8498m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C21406018j9 f8499t;
    public final C21406218jB u;
    public final AObjectS181S0100000_44 v;

    public final void T() {
        InterfaceC21406518jE interfaceC21406518jE;
        C21406118jA c21406118jA = this.a;
        if (c21406118jA != null && (interfaceC21406518jE = c21406118jA.j) != null) {
            interfaceC21406518jE.LIZLLL(null);
        }
        C415601cl.LIZ(new ALambdaS875S0100000_44(this, 122));
    }

    public final void U() {
        List<String> list;
        if (this.h != null) {
            return;
        }
        Context context = this.b;
        LifecycleOwner lifecycleOwner = this.c;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.d;
        }
        ViewGroup viewGroup = this.g;
        C21406118jA c21406118jA = this.a;
        if (c21406118jA != null) {
            list = c21406118jA.e;
        } else {
            list = null;
        }
        this.h = new C21393618h9(context, lifecycleOwner, viewGroup, list, 48);
    }

    public final void V() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPausePlay: playerController, ");
        C21406618jF c21406618jF = this.i;
        if (c21406618jF != null) {
            numValueOf = Integer.valueOf(c21406618jF.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        AdALogHelper.LIZIZ("AdSummerChargeVideo", StringBuilderCache.release(sb));
        C21406618jF c21406618jF2 = this.i;
        if (c21406618jF2 != null) {
            c21406618jF2.pause();
        }
    }

    public final void W() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releasePlayerController, existed: ");
        if (this.i != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        AdALogHelper.LIZIZ("AdSummerChargeVideo", StringBuilderCache.release(sb));
        C21406618jF c21406618jF = this.i;
        if (c21406618jF != null) {
            c21406618jF.LIZJ(this.g);
        }
        C21406618jF c21406618jF2 = this.i;
        if (c21406618jF2 != null) {
            c21406618jF2.release();
        }
        this.i = null;
        this.h = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA;
        AdALogHelper.LIZIZ("AdSummerChargeVideo", "onUnBind");
        if (this.c != null && (c1673740tY1 = this.f) != null && (c1673830tYA = c1673740tY1.d) != null) {
            c1673830tYA.removeObserver((Observer) this.n.getValue());
        }
        C21393618h9 c21393618h9 = this.h;
        if (c21393618h9 != null) {
            C21406618jF c21406618jF = c21393618h9.LJI;
            if (c21406618jF != null) {
                c21406618jF.release();
            }
            c21393618h9.LJI = null;
        }
        this.h = null;
        this.a = null;
        this.e = null;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.18j9] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.18jB] */
    public AdSummerChargeVideoPresenter() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "AdSummerChargeVideoPresenter_<init>_handlerMain");
        this.f8498m = -1;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 125));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 120));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 123));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 124));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 136));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 137));
        this.f8499t = new InterfaceC21407118jK() { // from class: X.18j9
            @Override // X.InterfaceC21407118jK
            public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZLLL() {
                C1572920qvP c1572920qvP;
                C21406118jA c21406118jA = this.LIZ.a;
                if (c21406118jA != null && (c1572920qvP = c21406118jA.i) != null) {
                    C21390518ge.LJFF("othershow", UGCMonitor.TYPE_VIDEO, c1572920qvP, C21390518ge.LIZLLL());
                }
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZ() {
                QArchLiveData<Integer> qArchLiveData;
                AdSummerChargeVideoPresenter adSummerChargeVideoPresenter = this.LIZ;
                adSummerChargeVideoPresenter.getClass();
                AdALogHelper.LIZIZ("AdSummerChargeVideo", "onPlayComplete");
                if (adSummerChargeVideoPresenter.f8498m != 3) {
                    adSummerChargeVideoPresenter.f8498m = 3;
                    C21406318jC c21406318jC = adSummerChargeVideoPresenter.e;
                    if (c21406318jC != null && (qArchLiveData = c21406318jC.c) != null) {
                        qArchLiveData.postValue(3);
                    }
                }
                adSummerChargeVideoPresenter.T();
            }
        };
        this.u = new InterfaceC21406918jI() { // from class: X.18jB
            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception exc, String str) {
            }

            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String str, String str2, boolean z) {
                C1572920qvP c1572920qvP;
                if (!z) {
                    C21406118jA c21406118jA = this.LIZ.a;
                    if (c21406118jA != null) {
                        c1572920qvP = c21406118jA.i;
                    } else {
                        c1572920qvP = null;
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    C21390518ge.LJ(c1572920qvP, str2);
                }
            }
        };
        this.v = new AObjectS181S0100000_44(this, 31);
    }

    public final void LIZLLL() {
        boolean z;
        C21406618jF c21406618jF;
        View view;
        C21406618jF c21406618jFObtain;
        AdALogHelper.LIZIZ("AdSummerChargeVideo", "startPlay");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initPlayerController, existed: ");
        if (this.i != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        AdALogHelper.LIZIZ("AdSummerChargeVideo", StringBuilderCache.release(sb));
        C1572920qvP c1572920qvP = null;
        if (this.i == null) {
            U();
            C21393618h9 c21393618h9 = this.h;
            if (c21393618h9 != null) {
                c21406618jFObtain = c21393618h9.obtain();
            } else {
                c21406618jFObtain = null;
            }
            this.i = c21406618jFObtain;
            if (c21406618jFObtain != null) {
                c21406618jFObtain.e = this.f8499t;
                c21406618jFObtain.f = this.u;
                c21406618jFObtain.LJFF(this, 300L);
            }
        }
        if (this.i != null) {
            AdALogHelper.LIZIZ("AdSummerChargeVideo", "startPlay:: ok");
            C21406618jF c21406618jF2 = this.i;
            if ((c21406618jF2 == null || (view = c21406618jF2.getView()) == null || view.getParent() == null) && (c21406618jF = this.i) != null) {
                c21406618jF.LIZ(this.g);
            }
            C21406618jF c21406618jF3 = this.i;
            if (c21406618jF3 != null) {
                c21406618jF3.LIZLLL();
                return;
            }
            return;
        }
        AdALogHelper.LIZIZ("AdSummerChargeVideo", "startPlay:: player not ready");
        C21406118jA c21406118jA = this.a;
        if (c21406118jA != null) {
            c1572920qvP = c21406118jA.i;
        }
        C21390518ge.LJ(c1572920qvP, "cache_not_success");
    }

    public final void X(long j) {
        if (j >= 0) {
            C21406618jF c21406618jF = this.i;
            if (c21406618jF != null) {
                c21406618jF.seekTo((int) j);
            }
            C21406618jF c21406618jF2 = this.i;
            if (c21406618jF2 != null) {
                c21406618jF2.resume();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C21406118jA c21406118jA;
        FragmentActivity fragmentActivity;
        ViewGroup viewGroup;
        String str;
        C1673740tY1 c1673740tY1;
        C1673830tYA<Integer> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        AdALogHelper.LIZIZ("AdSummerChargeVideo", "onBind");
        C21406318jC c21406318jC = null;
        if (qModel instanceof C21406118jA) {
            c21406118jA = (C21406118jA) qModel;
        } else {
            c21406118jA = null;
        }
        this.a = c21406118jA;
        if (c21406118jA == null) {
            AdALogHelper.LIZIZ("AdSummerChargeVideo", "onBind return");
            return;
        }
        this.b = c21406118jA.a;
        Fragment fragment = c21406118jA.b;
        this.c = fragment;
        this.d = c21406118jA.c;
        if ((fragment == null || C951690alQ.LIZ(fragment, null, true) == null) && (fragmentActivity = this.d) != null) {
            C951690alQ.LIZIZ(fragmentActivity, null, true);
        }
        this.f = C08OV.LIZ(this.c, 6);
        View viewRootView = getQContext().getUiManager().rootView();
        if (viewRootView instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewRootView;
        } else {
            viewGroup = null;
        }
        this.g = viewGroup;
        Fragment fragment2 = this.c;
        if (fragment2 != null) {
            C1673740tY1 c1673740tY12 = this.f;
            if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.d) != null) {
                c1673830tYA2.observe(fragment2, (Observer) this.n.getValue(), false);
            }
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment2, null, true);
            if (viewModelProviderLIZ != null) {
                c21406318jC = (C21406318jC) viewModelProviderLIZ.get(C21406318jC.class);
            }
            this.e = c21406318jC;
        }
        C21406118jA c21406118jA2 = this.a;
        if (c21406118jA2 != null && c21406118jA2.f && !c21406118jA2.g && (c1673740tY1 = this.f) != null && (c1673830tYA = c1673740tY1.f3616m) != null) {
            Fragment fragment3 = this.c;
            Intrinsics.checkNotNull(fragment3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            c1673830tYA.observe(fragment3, this.v, false);
        }
        C21406118jA c21406118jA3 = this.a;
        if (c21406118jA3 != null) {
            List<String> list = c21406118jA3.e;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (c21406118jA3.f) {
                str = "40071";
            } else {
                str = "40001";
            }
            linkedHashMap.put("ad_rit", str);
            linkedHashMap.put("AdSummerChargeTraceLogModel", c21406118jA3.i);
            C21410718ju.LJFF(list, linkedHashMap, C21390518ge.LIZ);
        }
    }

    @Override // X.InterfaceC2335641GNz
    public final void onProgress(long j) {
        C21406318jC c21406318jC = this.e;
        if (c21406318jC == null) {
            return;
        }
        if (0 <= j && j < 1001) {
            if (this.f8498m != 0) {
                this.f8498m = 0;
                c21406318jC.c.postValue(0);
                return;
            }
            return;
        }
        if (1000 <= j && j < 3001) {
            if (this.f8498m == 1) {
                return;
            }
            this.f8498m = 1;
            c21406318jC.c.postValue(1);
            this.l = 0;
            this.k = true;
            return;
        }
        if (PageSessionHandleDelay.DEFAULT > j || j >= 4001 || !this.k) {
            return;
        }
        if (this.l < 2) {
            X(1000L);
            this.l++;
            return;
        }
        if (this.f8498m != 2) {
            this.f8498m = 2;
            c21406318jC.c.postValue(2);
            C415601cl.LIZ(new ALambdaS875S0100000_44(this, BuildConfig.VERSION_CODE));
        }
        C415601cl.LIZ(new ALambdaS875S0100000_44(this, 122));
    }
}
