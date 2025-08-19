package com.ss.android.ugc.aweme.o.oseekbar.presenter;

import X.AbstractC1362670lSI;
import X.C09DR;
import X.C1366150lXu;
import X.C1366190lXy;
import X.C1366240lY3;
import X.C1398990mOs;
import X.C2337008yz;
import X.C2337208z1;
import X.C2337708z6;
import X.C846600X2x;
import X.InterfaceC1366030lXi;
import X.InterfaceC1366170lXw;
import X.InterfaceC1366250lY4;
import X.InterfaceC1399020mOv;
import X.InterfaceC1684230tow;
import X.InterfaceC1684690tpg;
import X.InterfaceC1689750txq;
import Y.AObjectS162S0100000_24;
import Y.AObjectS166S0100000_29;
import android.os.Build;
import android.widget.SeekBar;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.o.oseekbar.model.FramePreviewConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.presenter.OSeekbarPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.util.AdapterAccessibleSeekSettings;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import com.ss.android.ugc.aweme.o.oseekbar.view.SeekBarState;
import com.ss.android.ugc.aweme.o.oseekbar.viewmodel.OSeekbarTrackEvent;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class OSeekbarPresenter extends AbstractC1362670lSI {
    public final C1366240lY3 A;
    public final AObjectS162S0100000_24 B;
    public final AObjectS166S0100000_29 C;
    public final AObjectS166S0100000_29 D;
    public SeekbarConfig E;
    public C1366150lXu i;
    public InterfaceC1366170lXw j;
    public OSeekBar k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f11467m;
    public IPlayerManager n;
    public String o;
    public long p;
    public long q;
    public long r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11468t;
    public final C1398990mOs u;
    public final AObjectS166S0100000_29 v;
    public final AObjectS166S0100000_29 w;
    public final AObjectS166S0100000_29 x;
    public final AObjectS166S0100000_29 y;
    public final AObjectS166S0100000_29 z;

    public final InterfaceC1684230tow W() {
        C2337208z1 c2337208z1T = T();
        if (c2337208z1T != null) {
            return c2337208z1T.l;
        }
        return null;
    }

    public final void Z() {
        OSeekBar oSeekBar;
        if (!this.l && (oSeekBar = this.k) != null) {
            int max = oSeekBar.getMax();
            if (Build.VERSION.SDK_INT >= 24) {
                this.h.getSeekbarConfig().getClass();
            }
            OSeekBar oSeekBar2 = this.k;
            if (oSeekBar2 != null) {
                oSeekBar2.setProgress(max);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter
    public final void U() {
        NextLiveData<List<Integer>> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<C2337008yz> nextLiveData3;
        C2337208z1 c2337208z1T = T();
        if (c2337208z1T != null && (nextLiveData3 = c2337208z1T.f) != null) {
            nextLiveData3.observe(getQContext().lifecycleOwner(), this.C, this.h.e);
        }
        C2337208z1 c2337208z1T2 = T();
        if (c2337208z1T2 != null && (nextLiveData2 = c2337208z1T2.g) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), this.B, this.h.e);
        }
        C2337208z1 c2337208z1T3 = T();
        if (c2337208z1T3 != null && (nextLiveData = c2337208z1T3.j) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), this.D, this.h.e);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Pair<String, Long>> mutableLiveData;
        NextLiveData<SeekBarState.Action> nextLiveData;
        NextLiveData<Long> nextLiveData2;
        NextLiveData<C2337708z6> nextLiveData3;
        NextLiveData<C1366190lXy> nextLiveData4;
        NextLiveData<Boolean> nextLiveData5;
        NextLiveData<C2337008yz> nextLiveData6;
        C09DR player;
        super.onUnBind();
        OSeekBar oSeekBar = this.k;
        if (oSeekBar != null) {
            oSeekBar.setProgress(0);
        }
        this.q = 0L;
        this.r = 0L;
        OSeekBar oSeekBar2 = this.k;
        if (oSeekBar2 != null) {
            C1398990mOs listener = this.u;
            Intrinsics.checkNotNullParameter(listener, "listener");
            C846600X2x c846600X2x = oSeekBar2.E;
            c846600X2x.getClass();
            ((ArrayList) c846600X2x.a).remove(listener);
        }
        OSeekBar oSeekBar3 = this.k;
        if (oSeekBar3 != null) {
            ((ArrayList) oSeekBar3.E.a).clear();
        }
        OSeekBar oSeekBar4 = this.k;
        if (oSeekBar4 != null) {
            ((ArrayList) oSeekBar4.G.LIZ).clear();
        }
        InterfaceC1684230tow interfaceC1684230towW = W();
        if (interfaceC1684230towW != null && (player = interfaceC1684230towW.getPlayer()) != null) {
            player.LLJIJIL((InterfaceC1689750txq) this.s.getValue());
        }
        InterfaceC1399020mOv interfaceC1399020mOv = this.c;
        if (interfaceC1399020mOv != null) {
            interfaceC1399020mOv.LIZJ((InterfaceC1684690tpg) this.f11468t.getValue());
        }
        C2337208z1 c2337208z1T = T();
        if (c2337208z1T != null && (nextLiveData6 = c2337208z1T.f) != null) {
            nextLiveData6.removeObserver(this.C);
        }
        C2337208z1 c2337208z1T2 = T();
        if (c2337208z1T2 != null && (nextLiveData5 = c2337208z1T2.g) != null) {
            nextLiveData5.removeObserver(this.B);
        }
        C2337208z1 c2337208z1T3 = T();
        if (c2337208z1T3 != null && (nextLiveData4 = c2337208z1T3.d) != null) {
            nextLiveData4.removeObserver(this.v);
        }
        C2337208z1 c2337208z1T4 = T();
        if (c2337208z1T4 != null && (nextLiveData3 = c2337208z1T4.e) != null) {
            nextLiveData3.removeObserver(this.w);
        }
        C2337208z1 c2337208z1T5 = T();
        if (c2337208z1T5 != null && (nextLiveData2 = c2337208z1T5.f1308m) != null) {
            nextLiveData2.removeObserver(this.x);
        }
        C2337208z1 c2337208z1T6 = T();
        if (c2337208z1T6 != null && (nextLiveData = c2337208z1T6.h) != null) {
            nextLiveData.removeObserver(this.z);
        }
        C2337208z1 c2337208z1T7 = T();
        if (c2337208z1T7 != null && (mutableLiveData = c2337208z1T7.n) != null) {
            mutableLiveData.removeObserver(this.y);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0lY3] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0mOs] */
    public OSeekbarPresenter(final OSeekbarConfig config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(this, config, 47));
        this.f11468t = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(this, config, 46));
        this.u = new SeekBar.OnSeekBarChangeListener() { // from class: X.0mOs
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                int progress;
                C2337208z1 c2337208z1T;
                NextLiveData<C1366190lXy> nextLiveData;
                NextLiveData<C2337008yz> nextLiveData2;
                this.a.l = true;
                C2337008yz c2337008yz = new C2337008yz();
                boolean z = seekBar instanceof OSeekBar;
                c2337008yz.LIZ = OSeekbarTrackEvent.START_TOUCH;
                C2337208z1 c2337208z1T2 = this.a.T();
                if (c2337208z1T2 != null && (nextLiveData2 = c2337208z1T2.a) != null) {
                    nextLiveData2.setValue(c2337008yz);
                }
                OSeekbarPresenter oSeekbarPresenter = this.a;
                OSeekBar oSeekBar = oSeekbarPresenter.k;
                if (oSeekBar != null) {
                    progress = oSeekBar.getProgress();
                } else {
                    progress = 0;
                }
                oSeekbarPresenter.f11467m = progress;
                FramePreviewConfig framePreviewConfig = config.getFramePreviewConfig();
                if (framePreviewConfig != null && framePreviewConfig.h) {
                    OSeekbarPresenter oSeekbarPresenter2 = this.a;
                    if (oSeekbarPresenter2.f11467m == 0 && (c2337208z1T = oSeekbarPresenter2.T()) != null && (nextLiveData = c2337208z1T.d) != null) {
                        C1366190lXy c1366190lXy = new C1366190lXy();
                        c1366190lXy.LIZ = 0;
                        c1366190lXy.LIZIZ = true;
                        nextLiveData.postValue(c1366190lXy);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x00b4  */
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onStopTrackingTouch(android.widget.SeekBar r7) {
                /*
                    r6 = this;
                    com.ss.android.ugc.aweme.o.oseekbar.presenter.OSeekbarPresenter r0 = r6.a
                    r2 = 0
                    r0.l = r2
                    com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig r0 = r2
                    com.ss.android.ugc.aweme.o.oseekbar.model.TotalSeekbarConfig r0 = r0.getSeekbarConfig()
                    boolean r0 = r0.LJIIIZ
                    r5 = 0
                    r3 = 1
                    if (r0 != 0) goto L25
                    com.ss.android.ugc.aweme.o.oseekbar.presenter.OSeekbarPresenter r4 = r6.a
                    com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar r1 = r4.k
                    if (r1 == 0) goto L25
                    com.ss.android.ugc.aweme.video.IPlayerManager r0 = r4.n
                    if (r0 == 0) goto L81
                    boolean r0 = r0.isPlaying()
                    if (r0 != 0) goto Lb4
                L21:
                    r0 = 0
                L22:
                    r1.setEnableTimeOut(r0)
                L25:
                    X.08yz r5 = new X.08yz
                    r5.<init>()
                    boolean r0 = r7 instanceof com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar
                    com.ss.android.ugc.aweme.o.oseekbar.viewmodel.OSeekbarTrackEvent r0 = com.ss.android.ugc.aweme.o.oseekbar.viewmodel.OSeekbarTrackEvent.END_TOUCH
                    r5.LIZ = r0
                    com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig r0 = r2
                    com.ss.android.ugc.aweme.o.oseekbar.model.TimeDescConfig r0 = r0.getTimeDescConfig()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.j
                    if (r0 != r3) goto L5c
                    com.ss.android.ugc.aweme.o.oseekbar.presenter.OSeekbarPresenter r0 = r6.a
                    X.08z1 r0 = r0.T()
                    if (r0 == 0) goto L5c
                    com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0lXy> r4 = r0.d
                    if (r4 == 0) goto L5c
                    X.0lXy r1 = new X.0lXy
                    r1.<init>()
                    if (r7 == 0) goto L7f
                    int r0 = r7.getProgress()
                L53:
                    r1.LIZ = r0
                    r1.LIZIZ = r3
                    r1.LIZLLL = r2
                    r4.setValue(r1)
                L5c:
                    com.ss.android.ugc.aweme.o.oseekbar.presenter.OSeekbarPresenter r0 = r6.a
                    X.08z1 r0 = r0.T()
                    if (r0 == 0) goto L6b
                    com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.08yz> r0 = r0.a
                    if (r0 == 0) goto L6b
                    r0.setValue(r5)
                L6b:
                    com.ss.android.ugc.aweme.o.oseekbar.presenter.OSeekbarPresenter r3 = r6.a
                    long r0 = android.os.SystemClock.elapsedRealtime()
                    r3.p = r0
                    com.ss.android.ugc.aweme.o.oseekbar.presenter.OSeekbarPresenter r0 = r6.a
                    if (r7 == 0) goto L7b
                    int r2 = r7.getProgress()
                L7b:
                    r0.Y(r2)
                    return
                L7f:
                    r0 = 0
                    goto L53
                L81:
                    X.0mOv r0 = r4.c
                    if (r0 == 0) goto L9e
                    X.0mOw r0 = r0.getPlayControl()
                    if (r0 == 0) goto L9e
                    com.ss.android.ugc.aweme.o.oseekbar.presenter.OSeekbarPresenter r0 = r6.a
                    X.0mOv r0 = r0.c
                    if (r0 == 0) goto Lb4
                    X.0mOw r0 = r0.getPlayControl()
                    if (r0 == 0) goto Lb4
                    boolean r0 = r0.isPlaying()
                    if (r0 != 0) goto Lb4
                    goto L21
                L9e:
                    com.ss.android.ugc.aweme.o.oseekbar.presenter.OSeekbarPresenter r0 = r6.a
                    X.0tow r0 = r0.W()
                    if (r0 == 0) goto Lb0
                    X.09DR r0 = r0.getPlayer()
                    if (r0 == 0) goto Lb0
                    com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r5 = r0.getPlayerState()
                Lb0:
                    com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r0 = com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState.STATE_PLAYING
                    if (r5 != r0) goto L21
                Lb4:
                    r0 = 1
                    goto L22
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1398990mOs.onStopTrackingTouch(android.widget.SeekBar):void");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                NextLiveData<C1366190lXy> nextLiveData;
                NextLiveData<C1366190lXy> nextLiveData2;
                OSeekbarPresenter oSeekbarPresenter = this.a;
                if (oSeekbarPresenter.l) {
                    C2337208z1 c2337208z1T = oSeekbarPresenter.T();
                    if (c2337208z1T != null && (nextLiveData2 = c2337208z1T.d) != null) {
                        C1366190lXy c1366190lXy = new C1366190lXy();
                        c1366190lXy.LIZ = i;
                        c1366190lXy.LIZIZ = true;
                        c1366190lXy.LIZLLL = false;
                        nextLiveData2.setValue(c1366190lXy);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("seekbar progress change by drag: ");
                    sb.append(i);
                    StringBuilderCache.release(sb);
                } else {
                    if (z) {
                        Lazy lazy = AdapterAccessibleSeekSettings.LIZ;
                        if (((Boolean) AdapterAccessibleSeekSettings.LIZ.getValue()).booleanValue()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("seekbar progress change not by drag but from user: ");
                            sb2.append(i);
                            StringBuilderCache.release(sb2);
                            this.a.Y(i);
                        }
                    }
                    C2337208z1 c2337208z1T2 = this.a.T();
                    if (c2337208z1T2 != null && (nextLiveData = c2337208z1T2.d) != null) {
                        C1366190lXy c1366190lXy2 = new C1366190lXy();
                        c1366190lXy2.LIZ = i;
                        c1366190lXy2.LIZIZ = false;
                        c1366190lXy2.LIZLLL = false;
                        nextLiveData.setValue(c1366190lXy2);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("seekbar progress change: ");
                    sb3.append(i);
                    StringBuilderCache.release(sb3);
                }
                this.a.h.getSeekbarConfig().getClass();
            }
        };
        this.v = new AObjectS166S0100000_29(this, 174);
        this.w = new AObjectS166S0100000_29(this, 176);
        this.x = new AObjectS166S0100000_29(this, 170);
        this.y = new AObjectS166S0100000_29(this, 173);
        this.z = new AObjectS166S0100000_29(this, 171);
        this.A = new InterfaceC1366250lY4() { // from class: X.0lY3
            @Override // X.InterfaceC1366250lY4
            public final void LIZ(int i) {
                NextLiveData<C1366190lXy> nextLiveData;
                C1366190lXy value;
                OSeekBar oSeekBar;
                C2337208z1 c2337208z1T = this.LIZ.T();
                if (c2337208z1T != null && (nextLiveData = c2337208z1T.d) != null && (value = nextLiveData.getValue()) != null) {
                    int i2 = value.LIZ;
                    if (i == 0) {
                        OSeekBar oSeekBar2 = this.LIZ.k;
                        if ((oSeekBar2 != null && oSeekBar2.getProgress() == i2) || (oSeekBar = this.LIZ.k) == null) {
                            return;
                        }
                        oSeekBar.setProgress(i2);
                    }
                }
            }
        };
        this.B = new AObjectS162S0100000_24(this, 88);
        this.C = new AObjectS166S0100000_29(this, 172);
        this.D = new AObjectS166S0100000_29(this, 175);
    }

    public final void X(long j) {
        long jLongValue;
        InterfaceC1366030lXi interfaceC1366030lXi;
        NextLiveData<Long> nextLiveData;
        Long value;
        C2337208z1 c2337208z1T = T();
        if (c2337208z1T != null && (nextLiveData = c2337208z1T.f1308m) != null && (value = nextLiveData.getValue()) != null) {
            jLongValue = value.longValue();
        } else {
            jLongValue = -1;
        }
        OISeekbarModel oISeekbarModel = this.a;
        if (oISeekbarModel instanceof InterfaceC1366030lXi) {
            interfaceC1366030lXi = (InterfaceC1366030lXi) oISeekbarModel;
        } else {
            interfaceC1366030lXi = null;
        }
        if (interfaceC1366030lXi != null) {
            Long lValueOf = Long.valueOf(interfaceC1366030lXi.LIZIZ());
            if (lValueOf.longValue() > 0) {
                jLongValue = lValueOf.longValue();
            }
        }
        if (jLongValue <= 0) {
            return;
        }
        if (j > jLongValue) {
            j = jLongValue;
        }
        OSeekBar oSeekBar = this.k;
        if (oSeekBar != null) {
            oSeekBar.setSecondaryProgress((int) j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(int r10) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.oseekbar.presenter.OSeekbarPresenter.Y(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x02e8  */
    @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel r11) {
        /*
            Method dump skipped, instructions count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.oseekbar.presenter.OSeekbarPresenter.V(com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel):void");
    }
}
