package com.ss.android.ugc.aweme.music.uipack.panel.cut;

import X.C0OBU;
import X.C0R66;
import X.C0SGB;
import X.C0SGC;
import X.C0SGD;
import X.C0SHC;
import X.C0XNL;
import X.C14IP;
import X.C1758460vkf;
import X.C1DNM;
import X.C1DQ3;
import X.C1DQ4;
import X.C1DQS;
import X.C1DRO;
import X.C21293018Ej;
import X.C2259811DQi;
import X.C2259861DQn;
import X.C2259881DQp;
import X.C2259921DQt;
import X.C705960Rfr;
import X.C715660RvV;
import X.InterfaceC1406810mbU;
import X.InterfaceC20148213ll;
import X.InterfaceC2250071CvK;
import X.InterfaceC2259841DQl;
import X.InterfaceC2259851DQm;
import X.InterfaceC2259871DQo;
import X.InterfaceC2261261DVx;
import X.InterfaceC706000Rfv;
import X.InterfaceC706080Rg3;
import X.InterfaceC720970S9s;
import X.InterfaceC722480SFn;
import X.InterpolatorC1392700mEj;
import Y.ACallableS4S1001000_44;
import Y.AContinuationS677S0100000_29;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.ClimaxClip;
import com.ss.android.ugc.aweme.music.model.CutMusicParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicTrimState;
import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView;
import com.ss.android.ugc.aweme.music.uipack.panel.cut.view.CutMusicScrollTrimView;
import com.ss.android.ugc.aweme.music.uipack.panel.cut.view.MusicTrimCheckBox;
import com.ss.android.ugc.aweme.mute.api.IVoiceSceneService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class MusicTrimPanelView implements InterfaceC720970S9s, View.OnClickListener, InterfaceC706000Rfv {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public String F;
    public String G;
    public AppCompatActivity H;
    public final Lazy H0;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11392J;
    public BreakPointUpdate K;
    public boolean L;
    public final boolean L0;
    public C1DQ4 M;
    public DoubleBallLoadingDialog N;

    /* renamed from: O, reason: collision with root package name */
    public final C1DRO f11393O;
    public InterfaceC2259871DQo P;
    public C0SGD Q;
    public InterfaceC2259841DQl R;
    public Function3<? super Boolean, ? super Long, ? super Boolean, Unit> S;
    public Function7<? super Integer, ? super Integer, ? super Boolean, ? super Boolean, ? super Boolean, ? super Long, ? super Boolean, Unit> T;
    public C0SGC U;
    public C0SGB V;
    public final C2259861DQn W;

    /* renamed from: X, reason: collision with root package name */
    public final C2259811DQi f11394X;

    /* renamed from: Y, reason: collision with root package name */
    public C2259881DQp f11395Y;
    public final boolean Z;
    public View a;
    public DuxTextView b;
    public DuxTextView c;
    public DuxTextView d;
    public CutMusicScrollTrimView e;
    public DuxTextView f;
    public MusicTrimCheckBox g;
    public MusicTrimCheckBox h;
    public MusicTrimCheckBox i;
    public boolean j;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f11396m;
    public MusicBuzModel n;
    public AVMusicWaveBean o;
    public boolean p;
    public boolean r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11397t;
    public boolean v;
    public boolean w;
    public boolean z;
    public long k = -1;
    public boolean q = true;
    public boolean s = true;
    public int u = 60000;
    public MusicTrimState x = new MusicTrimState(0, 0, 0, 0);
    public MusicTrimState y = new MusicTrimState(0, 0, 0, 0);
    public MusicEditMobParams I = new MusicEditMobParams.Builder().LIZ();

    @Override // X.InterfaceC720970S9s
    public final void LIZ() {
    }

    @Override // X.InterfaceC720970S9s
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC720970S9s
    public final void LJIJI() {
    }

    @Override // X.InterfaceC720970S9s
    public final void LJII() {
        this.u = 60000;
    }

    @Override // X.InterfaceC720970S9s
    public final boolean LJIIJ() {
        if (this.z && this.r) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC720970S9s
    public final void onDestroy() {
        InterfaceC2259871DQo interfaceC2259871DQo = this.P;
        if (interfaceC2259871DQo != null) {
            interfaceC2259871DQo.LIZIZ(this.W);
        }
        if (this.Z && this.L0) {
            ((IVoiceSceneService) this.H0.getValue()).LIZIZ(this.f11395Y);
        }
    }

    public final C1758460vkf LJJIFFI() {
        MusicBuzModel musicBuzModel = this.n;
        if (musicBuzModel != null) {
            if (LJIIJ()) {
                return new C1758460vkf(true, this.x.getStartTime(), musicBuzModel.getPresenterDuration(), musicBuzModel.getDuration(), this.l);
            }
            return new C1758460vkf(false, 0, musicBuzModel.getPresenterDuration(), musicBuzModel.getDuration(), this.l);
        }
        return null;
    }

    public final void LJJIJIL() {
        int duration;
        MusicTrimCheckBox musicTrimCheckBox = this.h;
        MusicTrimCheckBox musicTrimCheckBox2 = null;
        if (musicTrimCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loopPlay");
            musicTrimCheckBox = null;
        }
        if (musicTrimCheckBox.getChecked() != this.z) {
            MusicTrimCheckBox musicTrimCheckBox3 = this.h;
            if (musicTrimCheckBox3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loopPlay");
            } else {
                musicTrimCheckBox2 = musicTrimCheckBox3;
            }
            musicTrimCheckBox2.setChecked(this.z);
        }
        boolean zLJIIJ = LJIIJ();
        C1DQ4 c1dq4 = this.M;
        if (c1dq4 != null) {
            c1dq4.LJIIJ = zLJIIJ;
            if (zLJIIJ) {
                duration = this.l;
            } else {
                MusicBuzModel musicBuzModel = this.n;
                if (musicBuzModel != null) {
                    duration = musicBuzModel.getDuration();
                } else {
                    duration = 0;
                }
            }
            c1dq4.LJIIIZ = duration;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1DQn] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1DQi] */
    public MusicTrimPanelView() {
        boolean z = false;
        DuxWindowAdaptManager.INSTANCE.getClass();
        this.K = new BreakPointUpdate(1, DuxWindowAdaptManager.LJIIIZ(), DuxWindowAdaptManager.LJIIJ(), DuxWindowAdaptManager.LJI(null));
        this.f11393O = new C1DRO(z, z, z, null, 15);
        this.W = new InterfaceC706080Rg3() { // from class: X.1DQn
            @Override // X.InterfaceC706080Rg3
            public final boolean LIZ(int i) {
                MusicTrimPanelView musicTrimPanelView = this.LIZ;
                if (musicTrimPanelView.L && i == 4) {
                    musicTrimPanelView.LJIJJLI();
                    return true;
                }
                return false;
            }
        };
        this.f11394X = new InterfaceC2261261DVx() { // from class: X.1DQi
            @Override // X.InterfaceC2261261DVx
            public final void onScrollStart() {
                MusicTrimPanelView musicTrimPanelView = this.LIZ;
                if (musicTrimPanelView.B) {
                    musicTrimPanelView.LJJIIZ(true);
                }
                MusicTrimPanelView musicTrimPanelView2 = this.LIZ;
                if (musicTrimPanelView2.D) {
                    musicTrimPanelView2.LJJIIZI();
                }
            }

            @Override // X.InterfaceC2261261DVx
            public final void LIZ(MusicTrimState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                MusicTrimPanelView musicTrimPanelView = this.LIZ;
                if (musicTrimPanelView.L) {
                    musicTrimPanelView.x = state;
                    musicTrimPanelView.j = true;
                    musicTrimPanelView.LJJIJIIJIL();
                    MusicTrimPanelView musicTrimPanelView2 = this.LIZ;
                    InterfaceC2259841DQl interfaceC2259841DQl = musicTrimPanelView2.R;
                    if (interfaceC2259841DQl != null) {
                        interfaceC2259841DQl.LIZJ(musicTrimPanelView2.x.getStartTime(), this.LIZ.x.getEndTime() - this.LIZ.x.getStartTime(), this.LIZ.v);
                    }
                    MusicTrimPanelView musicTrimPanelView3 = this.LIZ;
                    C1DQ4 c1dq4 = musicTrimPanelView3.M;
                    if (c1dq4 != null) {
                        c1dq4.LJ(musicTrimPanelView3.x.getStartTime(), this.LIZ.x.getEndTime(), true, null);
                    }
                }
            }
        };
        MuteModeService muteModeService = MuteModeService.LIZIZ;
        this.Z = muteModeService.LJIJJ();
        this.H0 = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(391));
        this.L0 = muteModeService.LJII();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.music.uipack.panel.cut.view.CutMusicScrollTrimView r1 = r3.e
            r2 = 0
            if (r1 != 0) goto Lb
            java.lang.String r0 = "cutMusicLayout"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r2
        Lb:
            com.ss.android.ugc.aweme.music.model.MusicTrimState r0 = r3.y
            r1.setInitTrimState(r0)
            boolean r0 = r3.E
            r3.D = r0
            java.lang.String r0 = r3.G
            r3.F = r0
            com.ss.android.ugc.aweme.music.model.MusicTrimState r0 = r3.y
            r3.x = r0
            boolean r0 = r3.A
            r3.z = r0
            boolean r0 = r3.C
            r3.B = r0
            com.ss.android.ugc.aweme.music.uipack.panel.cut.view.MusicTrimCheckBox r1 = r3.i
            if (r1 != 0) goto L2e
            java.lang.String r0 = "applyWholeMusic"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r2
        L2e:
            boolean r0 = r3.C
            r1.setChecked(r0)
            com.ss.android.ugc.aweme.music.model.MusicTrimState r0 = r3.y
            int r1 = r0.getStartTime()
            com.ss.android.ugc.aweme.music.model.MusicTrimState r0 = r3.x
            int r0 = r0.getStartTime()
            if (r1 != r0) goto L52
            boolean r1 = r3.z
            com.ss.android.ugc.aweme.music.uipack.panel.cut.view.MusicTrimCheckBox r0 = r3.h
            if (r0 != 0) goto L5e
            java.lang.String r0 = "loopPlay"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L4c:
            boolean r0 = r2.getChecked()
            if (r1 == r0) goto L59
        L52:
            com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean r1 = r3.o
            int r0 = r3.f11396m
            r3.LJJIJL(r1, r0)
        L59:
            r0 = 0
            r3.LJJIIJZLJL(r0, r0)
            return
        L5e:
            r2 = r0
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView.LJIJJLI():void");
    }

    public final AVMusicWaveBean LJJI() {
        IMusicExternalServiceKt.LIZ().LJIIJ().d("MusicTrimPanelView --- getDefaultWaveBeanNewStyle");
        this.p = true;
        int iLJJII = LJJII();
        float[] fArr = {0.15f, 0.3f, 0.5f, 0.8f, 0.4f, 0.65f, 0.25f, 0.4f, 0.5f, 0.25f};
        float[] fArr2 = new float[iLJJII];
        for (int i = 0; i < iLJJII; i++) {
            fArr2[i] = fArr[i % 10];
        }
        AVMusicWaveBean aVMusicWaveBean = new AVMusicWaveBean();
        aVMusicWaveBean.setMusicWavePointArray(fArr2);
        return aVMusicWaveBean;
    }

    @Override // X.InterfaceC720970S9s
    public final void hide() {
        C1DQ4 c1dq4;
        if (!this.L || !this.f11392J) {
            return;
        }
        this.L = false;
        C0SGD c0sgd = this.Q;
        if (c0sgd != null) {
            c0sgd.LIZ(false);
        }
        C1DQ4 c1dq42 = this.M;
        View view = null;
        if (c1dq42 != null) {
            c1dq42.LIZ(null);
        }
        C1DQ4 c1dq43 = this.M;
        if (c1dq43 != null) {
            c1dq43.pause();
        }
        if (((Boolean) CreateEnableFixTrimPanelRelease.LIZ.getValue()).booleanValue() && (c1dq4 = this.M) != null) {
            c1dq4.release();
        }
        View view2 = this.a;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDragLayout");
        } else {
            view = view2;
        }
        view.setVisibility(4);
        if (this.Z && this.L0) {
            ((IVoiceSceneService) this.H0.getValue()).LIZIZ(this.f11395Y);
        }
    }

    @Override // X.InterfaceC706000Rfv
    public final void play() {
        List<String> urlList;
        String urlKey;
        C14IP c14ip = new C14IP();
        MusicBuzModel musicBuzModel = this.n;
        if (musicBuzModel != null) {
            c14ip.LJII = musicBuzModel.getMusic().getMid();
            UrlModel playUrl = musicBuzModel.getMusic().getPlayUrl();
            if (playUrl != null) {
                urlList = playUrl.getUrlList();
            } else {
                urlList = null;
            }
            c14ip.LIZIZ = urlList;
            UrlModel playUrl2 = musicBuzModel.getMusic().getPlayUrl();
            if (playUrl2 != null) {
                urlKey = playUrl2.getUrlKey();
            } else {
                urlKey = null;
            }
            c14ip.LJIIIIZZ = urlKey;
            c14ip.LJFF = musicBuzModel.getDuration();
            if (!musicBuzModel.isOnlineMusic()) {
                musicBuzModel.isLocalMusic();
            }
            String localPath = musicBuzModel.getLocalPath();
            if (localPath != null && StringsKt__StringsJVMKt.startsWith$default(localPath, "http", false, 2, null)) {
                c14ip.LIZ = null;
            } else {
                c14ip.LIZ = musicBuzModel.getLocalPath();
            }
            C1DQ4 c1dq4 = this.M;
            if (c1dq4 != null) {
                c1dq4.LJIIJ(this.x.getStartTime(), this.x.getEndTime(), c14ip, true);
            }
        }
    }

    public final void LJJIIZI() {
        Music music;
        ClimaxClip climaxClip;
        MusicTrimCheckBox musicTrimCheckBox = null;
        if (this.D) {
            this.D = false;
            MusicTrimCheckBox musicTrimCheckBox2 = this.g;
            if (musicTrimCheckBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendClip");
                musicTrimCheckBox2 = null;
            }
            musicTrimCheckBox2.setChecked(false);
            LJJIJIIJI(null);
            return;
        }
        MusicBuzModel musicBuzModel = this.n;
        if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null && (climaxClip = music.getClimaxClip()) != null) {
            int startPoint = climaxClip.getStartPoint();
            CutMusicScrollTrimView cutMusicScrollTrimView = this.e;
            if (cutMusicScrollTrimView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutMusicLayout");
                cutMusicScrollTrimView = null;
            }
            float f = startPoint / this.f11396m;
            RecyclerView recyclerView = cutMusicScrollTrimView.h;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("waveView");
                recyclerView = null;
            }
            Duration.Companion companion = Duration.Companion;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(Duration.m3342divLRDsOJo(DurationKt.toDuration(cutMusicScrollTrimView.getMusicLength(), DurationUnit.MILLISECONDS), cutMusicScrollTrimView.m944getTimePerPixelUwyO8pc()) * f);
            RecyclerView recyclerView2 = cutMusicScrollTrimView.h;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("waveView");
                recyclerView2 = null;
            }
            recyclerView.smoothScrollBy(iRoundToInt - recyclerView2.computeHorizontalScrollOffset(), 0, cutMusicScrollTrimView.K, ReportExperiment.MASK_REPORT);
        }
        this.D = true;
        MusicTrimCheckBox musicTrimCheckBox3 = this.g;
        if (musicTrimCheckBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendClip");
        } else {
            musicTrimCheckBox = musicTrimCheckBox3;
        }
        musicTrimCheckBox.setChecked(true);
        LJJIJIIJI(this.n);
    }

    public final void LJJIJLIJ() {
        boolean z;
        IMusicExternalServiceKt.LIZ().LJIIJ().d("MusicTrimPanelView --- updateMusicWaveView");
        MusicBuzModel musicBuzModel = this.n;
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OLD_DRAFT avMusicIsNull:");
        boolean z2 = false;
        if (musicBuzModel == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        c1dqsLJIIJ.d(StringBuilderCache.release(sb));
        if (musicBuzModel == null) {
            return;
        }
        if (musicBuzModel.getPresenterDuration() <= 0) {
            musicBuzModel.getMusic().setShootDuration(Integer.valueOf(C2259921DQt.LIZIZ(musicBuzModel.getMusic().getPath())));
            musicBuzModel.getMusic().setDuration(C2259921DQt.LIZIZ(musicBuzModel.getMusic().getPath()));
        }
        C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("OLD_DRAFT musicWaveBeanIsNull:");
        if (this.o == null) {
            z2 = true;
        }
        sb2.append(z2);
        c1dqsLJIIJ2.d(StringBuilderCache.release(sb2));
        AVMusicWaveBean aVMusicWaveBean = this.o;
        if (aVMusicWaveBean != null && C21293018Ej.LIZ(aVMusicWaveBean.getMusicWavePointArray())) {
            LJJIJL(this.o, musicBuzModel.getPresenterDuration());
            if (this.p && this.f11396m < ABManager.getInstance().getIntValue(true, "music_wave_data_music_duration_max_limit", 31744, 6) * 60 * 1000) {
                LJJIJ(musicBuzModel);
                return;
            }
            return;
        }
        LJJIJ(musicBuzModel);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJII() {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView.LJJII():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL() {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView.LJJIJIIJIL():void");
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [X.1DQp] */
    @Override // X.InterfaceC720970S9s
    public final void show() {
        int i;
        int i2;
        Music music;
        ClimaxClip climaxClip;
        InterfaceC2259841DQl interfaceC2259841DQl;
        if (this.L || !this.f11392J) {
            return;
        }
        MusicTrimCheckBox musicTrimCheckBox = this.i;
        View view = null;
        if (musicTrimCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applyWholeMusic");
            musicTrimCheckBox = null;
        }
        musicTrimCheckBox.setChecked(false);
        MusicBuzModel musicBuzModel = this.n;
        if (musicBuzModel != null && (interfaceC2259841DQl = this.R) != null) {
            int startTime = this.x.getStartTime();
            musicBuzModel.getPresenterDuration();
            interfaceC2259841DQl.LIZIZ(musicBuzModel, startTime);
        }
        LJJIJIIJIL();
        CutMusicScrollTrimView cutMusicScrollTrimView = this.e;
        if (cutMusicScrollTrimView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutMusicLayout");
            cutMusicScrollTrimView = null;
        }
        cutMusicScrollTrimView.setInitTrimState(this.x);
        MusicTrimCheckBox musicTrimCheckBox2 = this.h;
        if (musicTrimCheckBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loopPlay");
            musicTrimCheckBox2 = null;
        }
        int i3 = 8;
        if (this.r) {
            i = 0;
        } else {
            i = 8;
        }
        musicTrimCheckBox2.setVisibility(i);
        MusicTrimCheckBox musicTrimCheckBox3 = this.i;
        if (musicTrimCheckBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applyWholeMusic");
            musicTrimCheckBox3 = null;
        }
        if (this.s) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        musicTrimCheckBox3.setVisibility(i2);
        MusicBuzModel musicBuzModel2 = this.n;
        if (musicBuzModel2 != null && (music = musicBuzModel2.getMusic()) != null && (climaxClip = music.getClimaxClip()) != null) {
            int startPoint = climaxClip.getStartPoint() + this.l;
            MusicTrimCheckBox musicTrimCheckBox4 = this.g;
            if (musicTrimCheckBox4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendClip");
                musicTrimCheckBox4 = null;
            }
            if (!this.f11397t && !this.r && startPoint <= this.f11396m) {
                i3 = 0;
            }
            musicTrimCheckBox4.setVisibility(i3);
        } else {
            MusicTrimCheckBox musicTrimCheckBox5 = this.g;
            if (musicTrimCheckBox5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendClip");
                musicTrimCheckBox5 = null;
            }
            musicTrimCheckBox5.setVisibility(8);
        }
        MusicTrimCheckBox musicTrimCheckBox6 = this.h;
        if (musicTrimCheckBox6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loopPlay");
            musicTrimCheckBox6 = null;
        }
        if (musicTrimCheckBox6.getChecked() != this.z) {
            MusicTrimCheckBox musicTrimCheckBox7 = this.h;
            if (musicTrimCheckBox7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loopPlay");
                musicTrimCheckBox7 = null;
            }
            musicTrimCheckBox7.setChecked(this.z);
        }
        MusicTrimCheckBox musicTrimCheckBox8 = this.i;
        if (musicTrimCheckBox8 != null) {
            if (musicTrimCheckBox8.getChecked() != this.B) {
                MusicTrimCheckBox musicTrimCheckBox9 = this.i;
                if (musicTrimCheckBox9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("applyWholeMusic");
                    musicTrimCheckBox9 = null;
                }
                musicTrimCheckBox9.setChecked(this.B);
            }
            MusicTrimCheckBox musicTrimCheckBox10 = this.i;
            if (musicTrimCheckBox10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("applyWholeMusic");
                musicTrimCheckBox10 = null;
            }
            this.C = musicTrimCheckBox10.getChecked();
        }
        if (this.s) {
            MusicTrimCheckBox musicTrimCheckBox11 = this.i;
            if (musicTrimCheckBox11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("applyWholeMusic");
                musicTrimCheckBox11 = null;
            }
            LJJIIJ(musicTrimCheckBox11.getChecked());
        }
        this.L = true;
        C0SGD c0sgd = this.Q;
        if (c0sgd != null) {
            c0sgd.LIZ(true);
        }
        View view2 = this.a;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDragLayout");
            view2 = null;
        }
        view2.setVisibility(0);
        AppCompatActivity appCompatActivity = this.H;
        if (appCompatActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            appCompatActivity = null;
        }
        float fDip2Px = UIUtils.dip2Px(appCompatActivity, 253.0f);
        View view3 = this.a;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDragLayout");
        } else {
            view = view3;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", fDip2Px, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC1392700mEj());
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
        if (this.M != null) {
            play();
        }
        if (this.Z && this.L0) {
            if (this.f11395Y == null) {
                this.f11395Y = new InterfaceC2250071CvK() { // from class: X.1DQp
                    @Override // X.InterfaceC2250071CvK
                    public final int LIZ() {
                        return 6;
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final boolean LIZIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC2250081CvL
                    public final void LIZJ(InterfaceC2250071CvK interfaceC2250071CvK) {
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final int LIZLLL() {
                        return 2;
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final String getSceneId() {
                        return "MusicPanelCutView";
                    }
                };
            }
            ((IVoiceSceneService) this.H0.getValue()).LIZ(this.f11395Y);
        }
    }

    @Override // X.InterfaceC720970S9s
    public final void LJFF(boolean z) {
        this.v = z;
    }

    @Override // X.InterfaceC720970S9s
    public final void LJIIZILJ(boolean z) {
        this.f11397t = z;
    }

    @Override // X.InterfaceC720970S9s
    public final void LJIJ(boolean z) {
        this.w = z;
    }

    @Override // X.InterfaceC720970S9s
    public final void LIZLLL(C0SGB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.V = listener;
    }

    @Override // X.InterfaceC720970S9s
    public final void LJI(C0SGC listenerOn) {
        Intrinsics.checkNotNullParameter(listenerOn, "listenerOn");
        this.U = listenerOn;
    }

    @Override // X.InterfaceC720970S9s
    public final void LJIILIIL(C0SGD listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.Q = listener;
    }

    @Override // X.InterfaceC720970S9s
    public final void LJIILLIIL(InterfaceC2259841DQl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.R = listener;
    }

    @Override // X.InterfaceC720970S9s
    public final void LIZJ(boolean z) {
        int i;
        if (!this.f11392J) {
            return;
        }
        this.r = z;
        MusicTrimCheckBox musicTrimCheckBox = this.h;
        if (musicTrimCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loopPlay");
            musicTrimCheckBox = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        musicTrimCheckBox.setVisibility(i);
    }

    @Override // X.InterfaceC720970S9s
    public final void LJ(boolean z) {
        int i;
        if (!this.f11392J) {
            return;
        }
        MusicTrimCheckBox musicTrimCheckBox = this.g;
        if (musicTrimCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendClip");
            musicTrimCheckBox = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        musicTrimCheckBox.setVisibility(i);
    }

    @Override // X.InterfaceC720970S9s
    public final void LJIIIIZZ(boolean z) {
        int i;
        if (!this.f11392J) {
            return;
        }
        this.s = z;
        MusicTrimCheckBox musicTrimCheckBox = this.i;
        if (musicTrimCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applyWholeMusic");
            musicTrimCheckBox = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        musicTrimCheckBox.setVisibility(i);
    }

    @Override // X.InterfaceC720970S9s
    public final void LJIIL(boolean z) {
        if (!this.f11392J) {
            return;
        }
        this.D = z;
        MusicTrimCheckBox musicTrimCheckBox = this.g;
        if (musicTrimCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendClip");
            musicTrimCheckBox = null;
        }
        musicTrimCheckBox.setChecked(z);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIL(this, view);
        } else {
            OperateMonitor.onClick(view, MusicTrimPanelView.class.getName());
            LJIL(this, view);
        }
    }

    public static void LJJIJIIJI(MusicBuzModel musicBuzModel) {
        C1DNM c1dnmLIZLLL = IMusicExternalServiceKt.LIZ().LIZLLL(IMusicExternalService.SPKey.ChooseMusic);
        if (musicBuzModel != null && musicBuzModel.getMusic() != null) {
            if (c1dnmLIZLLL != null) {
                String mid = musicBuzModel.getMusic().getMid();
                if (mid == null) {
                    mid = "";
                }
                c1dnmLIZLLL.LIZ(mid);
                return;
            }
            return;
        }
        if (c1dnmLIZLLL == null) {
            return;
        }
        c1dnmLIZLLL.LIZ("null");
    }

    @Override // X.InterfaceC720970S9s
    public final void LJIIJJI(int i) {
        if (!this.f11392J || i < 0) {
            return;
        }
        IMusicExternalServiceKt.LIZ().LJIIJ().d("MusicTrimPanelView --- updateVideoLength");
        if (this.f11397t) {
            i = this.u;
        }
        if (this.l != i) {
            this.p = true;
        }
        this.l = i;
        LJJIJLIJ();
    }

    public final void LJJIIJ(boolean z) {
        this.B = z;
        if (z) {
            this.x = new MusicTrimState(0, this.f11396m, 0, UserPublishActiveness.INVALID_VALUE);
            CutMusicScrollTrimView cutMusicScrollTrimView = this.e;
            if (cutMusicScrollTrimView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutMusicLayout");
                cutMusicScrollTrimView = null;
            }
            cutMusicScrollTrimView.D1();
        }
        C0SGB c0sgb = this.V;
        if (c0sgb != null) {
            c0sgb.LIZ(this.x.getStartTime(), z);
        }
        LJJIJIIJIL();
    }

    public final void LJJIJ(final MusicBuzModel musicBuzModel) {
        if (musicBuzModel == null) {
            return;
        }
        String localPath = musicBuzModel.getLocalPath();
        if (localPath == null || localPath.length() == 0 || !new File(localPath).exists()) {
            localPath = musicBuzModel.getMusic().getPath();
        }
        if (localPath != null && localPath.length() != 0 && new File(localPath).exists()) {
            LJJIII(localPath, musicBuzModel);
            return;
        }
        IMusicExternalServiceKt.LIZ().LJIIJ().d("MusicTrimPanelView --- downloadMusicAndGetWaveData");
        final InterfaceC2259851DQm interfaceC2259851DQmLJ = IMusicExternalServiceKt.LIZ().LJ();
        if (interfaceC2259851DQmLJ != null && interfaceC2259851DQmLJ.LIZLLL()) {
            UrlModel playUrl = musicBuzModel.getMusic().getPlayUrl();
            String simpleName = MusicTrimPanelView.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            interfaceC2259851DQmLJ.LIZJ(playUrl, simpleName, new InterfaceC722480SFn() { // from class: X.1DPU
                @Override // X.InterfaceC722480SFn
                public final void onStart() {
                    AppCompatActivity appCompatActivity = this.LIZ.H;
                    if (appCompatActivity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                        appCompatActivity = null;
                    }
                    final MusicTrimPanelView musicTrimPanelView = this.LIZ;
                    final MusicBuzModel musicBuzModel2 = musicBuzModel;
                    TimonTransmit.android_app_Activity_runOnUiThread(appCompatActivity, new Runnable() { // from class: X.1DPN
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MusicTrimPanelView musicTrimPanelView2 = musicTrimPanelView;
                            AppCompatActivity appCompatActivity2 = musicTrimPanelView2.H;
                            if (appCompatActivity2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("activity");
                                appCompatActivity2 = null;
                            }
                            String mid = musicBuzModel2.getMusic().getMid();
                            if (mid == null) {
                                mid = "";
                            }
                            C1343890ky0 c1343890ky0 = DoubleBallLoadingDialog.Companion;
                            DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
                            C1DPQ c1dpq = new C1DPQ(musicTrimPanelView2, mid);
                            c1343890ky0.getClass();
                            DoubleBallLoadingDialog doubleBallLoadingDialogLIZIZ = C1343890ky0.LIZIZ(appCompatActivity2, cancelType, c1dpq);
                            musicTrimPanelView2.N = doubleBallLoadingDialogLIZIZ;
                            Intrinsics.checkNotNull(doubleBallLoadingDialogLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.uipack.DoubleBallLoadingDialog");
                            doubleBallLoadingDialogLIZIZ.setIndeterminate(false);
                        }
                    });
                }

                @Override // X.InterfaceC722480SFn
                public final void LIZ(String str) {
                    if (str != null) {
                        this.LIZ.LJJIII(str, musicBuzModel);
                    }
                }

                @Override // X.InterfaceC722480SFn
                public final void onFinish(String str) {
                    String urlKey;
                    MusicBuzModel musicBuzModel2 = musicBuzModel;
                    InterfaceC2259851DQm interfaceC2259851DQm = interfaceC2259851DQmLJ;
                    UrlModel playUrl2 = musicBuzModel2.getMusic().getPlayUrl();
                    if (playUrl2 != null) {
                        urlKey = playUrl2.getUrlKey();
                    } else {
                        urlKey = null;
                    }
                    musicBuzModel2.setLocalPath(interfaceC2259851DQm.LIZIZ(str, urlKey));
                }

                @Override // X.InterfaceC722480SFn
                public final void onError(String str, String str2) {
                    AppCompatActivity appCompatActivity = this.LIZ.H;
                    if (appCompatActivity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                        appCompatActivity = null;
                    }
                    final MusicTrimPanelView musicTrimPanelView = this.LIZ;
                    TimonTransmit.android_app_Activity_runOnUiThread(appCompatActivity, new Runnable() { // from class: X.1DPR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MusicTrimPanelView musicTrimPanelView2 = musicTrimPanelView;
                            musicTrimPanelView2.getClass();
                            MapModeKtxKt.runOnUiThread(musicTrimPanelView2, 0L, new ALambdaS879S0100000_48(musicTrimPanelView2, 347));
                        }
                    });
                }
            });
            return;
        }
        this.f11393O.LIZIZ(musicBuzModel, false, new InterfaceC20148213ll() { // from class: X.1DPT
            @Override // X.InterfaceC20148213ll
            public final void onCancel() {
            }

            @Override // X.InterfaceC20148213ll
            public final void onStart() {
                AppCompatActivity appCompatActivity = this.LIZ.H;
                if (appCompatActivity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                    appCompatActivity = null;
                }
                final MusicTrimPanelView musicTrimPanelView = this.LIZ;
                final MusicBuzModel musicBuzModel2 = musicBuzModel;
                TimonTransmit.android_app_Activity_runOnUiThread(appCompatActivity, new Runnable() { // from class: X.1DPO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MusicTrimPanelView musicTrimPanelView2 = musicTrimPanelView;
                        AppCompatActivity appCompatActivity2 = musicTrimPanelView2.H;
                        if (appCompatActivity2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("activity");
                            appCompatActivity2 = null;
                        }
                        String mid = musicBuzModel2.getMusic().getMid();
                        if (mid == null) {
                            mid = "";
                        }
                        C1343890ky0 c1343890ky0 = DoubleBallLoadingDialog.Companion;
                        DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
                        C1DPQ c1dpq = new C1DPQ(musicTrimPanelView2, mid);
                        c1343890ky0.getClass();
                        DoubleBallLoadingDialog doubleBallLoadingDialogLIZIZ = C1343890ky0.LIZIZ(appCompatActivity2, cancelType, c1dpq);
                        musicTrimPanelView2.N = doubleBallLoadingDialogLIZIZ;
                        Intrinsics.checkNotNull(doubleBallLoadingDialogLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.uipack.DoubleBallLoadingDialog");
                        doubleBallLoadingDialogLIZIZ.setIndeterminate(false);
                    }
                });
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZIZ(DownloadException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                AppCompatActivity appCompatActivity = this.LIZ.H;
                if (appCompatActivity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                    appCompatActivity = null;
                }
                final MusicTrimPanelView musicTrimPanelView = this.LIZ;
                TimonTransmit.android_app_Activity_runOnUiThread(appCompatActivity, new Runnable() { // from class: X.1DPS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MusicTrimPanelView musicTrimPanelView2 = musicTrimPanelView;
                        musicTrimPanelView2.getClass();
                        MapModeKtxKt.runOnUiThread(musicTrimPanelView2, 0L, new ALambdaS879S0100000_48(musicTrimPanelView2, 347));
                    }
                });
            }

            @Override // X.InterfaceC20148213ll
            public final void onProgress(final int i) {
                AppCompatActivity appCompatActivity = this.LIZ.H;
                if (appCompatActivity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                    appCompatActivity = null;
                }
                final MusicTrimPanelView musicTrimPanelView = this.LIZ;
                TimonTransmit.android_app_Activity_runOnUiThread(appCompatActivity, new Runnable() { // from class: X.1DPP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DoubleBallLoadingDialog doubleBallLoadingDialog;
                        MusicTrimPanelView musicTrimPanelView2 = musicTrimPanelView;
                        int i2 = i;
                        DoubleBallLoadingDialog doubleBallLoadingDialog2 = musicTrimPanelView2.N;
                        if (doubleBallLoadingDialog2 != null) {
                            Intrinsics.checkNotNull(doubleBallLoadingDialog2);
                            doubleBallLoadingDialog2.setProgress(i2);
                            if (i2 >= 98 && (doubleBallLoadingDialog = musicTrimPanelView2.N) != null) {
                                Intrinsics.checkNotNull(doubleBallLoadingDialog);
                                doubleBallLoadingDialog.setCancelable(true);
                            }
                        }
                    }
                });
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                musicBuzModel.setLocalPath(musicFile);
                this.LIZ.LJJIII(musicFile, musicBuzModel);
            }
        });
    }

    @Override // X.InterfaceC720970S9s
    public final void LJIILJJIL(float f) {
        boolean z;
        if (!this.f11392J) {
            return;
        }
        CutMusicScrollTrimView cutMusicScrollTrimView = this.e;
        if (cutMusicScrollTrimView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutMusicLayout");
            cutMusicScrollTrimView = null;
        }
        if (f > 0.0f) {
            if (!cutMusicScrollTrimView.f11401t && !cutMusicScrollTrimView.u) {
                RecyclerView recyclerView = cutMusicScrollTrimView.h;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    recyclerView = null;
                }
                if (!recyclerView.isAnimating()) {
                    RecyclerView recyclerView2 = cutMusicScrollTrimView.h;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("waveView");
                        recyclerView2 = null;
                    }
                    if (recyclerView2.getScrollState() == 0) {
                        RecyclerView recyclerView3 = cutMusicScrollTrimView.h;
                        if (recyclerView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("waveView");
                            recyclerView3 = null;
                        }
                        if (!recyclerView3.isComputingLayout() && System.currentTimeMillis() - cutMusicScrollTrimView.F >= 500) {
                            List<Float> list = cutMusicScrollTrimView.b;
                            if (list == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("data");
                                list = null;
                            }
                            double size = list.size();
                            long j = cutMusicScrollTrimView.d;
                            Duration.Companion companion = Duration.Companion;
                            double dM3342divLRDsOJo = size * (f + Duration.m3342divLRDsOJo(j, DurationKt.toDuration(cutMusicScrollTrimView.getMusicLength(), DurationUnit.MILLISECONDS)));
                            RecyclerView recyclerView4 = cutMusicScrollTrimView.h;
                            if (recyclerView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("waveView");
                                recyclerView4 = null;
                            }
                            int childCount = recyclerView4.getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView4, i);
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.uipack.panel.cut.view.MusicWave");
                                C0OBU c0obu = (C0OBU) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                                RecyclerView recyclerView5 = cutMusicScrollTrimView.h;
                                if (recyclerView5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                                    recyclerView5 = null;
                                }
                                int childAdapterPosition = recyclerView5.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                if (childAdapterPosition != -1) {
                                    float f2 = (float) (dM3342divLRDsOJo - childAdapterPosition);
                                    if (f2 > 0.0f) {
                                        if (c0obu.getInBorder()) {
                                            float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(f2, 1.0f);
                                            if (c0obu.getProgressValue() == fCoerceAtMost) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            boolean z2 = !z;
                                            c0obu.setProgressValue(fCoerceAtMost);
                                            if (z2) {
                                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.postInvalidate();
                                            }
                                        }
                                    } else if (cutMusicScrollTrimView.g2(c0obu)) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.postInvalidate();
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        cutMusicScrollTrimView.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00d9  */
    @Override // X.InterfaceC720970S9s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C0SHB r11) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView.LJIILL(X.0SHB):void");
    }

    public final void LJJIIZ(boolean z) {
        String str;
        String str2;
        Music music;
        C1DQ4 c1dq4;
        MusicTrimCheckBox musicTrimCheckBox = this.i;
        String mid = null;
        if (musicTrimCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applyWholeMusic");
            musicTrimCheckBox = null;
        }
        MusicTrimCheckBox musicTrimCheckBox2 = this.i;
        if (musicTrimCheckBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applyWholeMusic");
            musicTrimCheckBox2 = null;
        }
        musicTrimCheckBox.setChecked(!musicTrimCheckBox2.getChecked());
        MusicTrimCheckBox musicTrimCheckBox3 = this.i;
        if (musicTrimCheckBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applyWholeMusic");
            musicTrimCheckBox3 = null;
        }
        boolean checked = musicTrimCheckBox3.getChecked();
        LJJIIJ(checked);
        if (checked && (c1dq4 = this.M) != null) {
            c1dq4.LJ(0, this.f11396m, true, null);
        }
        if (!z) {
            MusicEditMobParams params = this.I;
            MusicBuzModel musicBuzModel = this.n;
            if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null) {
                mid = music.getMid();
            }
            Intrinsics.checkNotNullParameter(params, "params");
            C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
            HashMap map = new HashMap();
            map.put("shoot_way", params.LIZJ);
            map.put("creation_id", params.LIZ);
            map.put("content_source", params.LIZIZ);
            map.put("content_type", params.LIZLLL);
            map.put("music_edited_from", params.LJI);
            map.put("enter_from", params.LJ.invoke());
            if (Intrinsics.areEqual(params.LIZLLL, "multi_photo")) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("is_multi_content", str);
            if (mid == null) {
                mid = "";
            }
            map.put("music_id", mid);
            if (checked) {
                str2 = "on";
            } else {
                str2 = "off";
            }
            map.put("to_status", str2);
            c1dqsLJIIJ.onEventV3("photo_use_full_song", map);
        }
    }

    public final void LJJIII(String str, final MusicBuzModel musicBuzModel) {
        IMusicExternalServiceKt.LIZ().LJIIJ().d("MusicTrimPanelView --- getWaveData");
        Task.callInBackground(new ACallableS4S1001000_44(str, LJJII(), 1)).continueWith(new AContinuationS677S0100000_29(new InterfaceC1406810mbU() { // from class: X.1DQh
            @Override // X.InterfaceC1406810mbU
            public final void LIZ(AVMusicWaveBean aVMusicWaveBean) {
                Integer numValueOf;
                String musicPath;
                String localPath;
                String musicPath2;
                String path;
                String musicPath3;
                Music music;
                UrlModel playUrl;
                Music music2;
                float[] musicWavePointArray;
                C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MusicTrimPanelView --- getWaveData onFinish musicWavePointArray size=");
                String strLIZJ = null;
                if (aVMusicWaveBean != null && (musicWavePointArray = aVMusicWaveBean.getMusicWavePointArray()) != null) {
                    numValueOf = Integer.valueOf(musicWavePointArray.length);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                c1dqsLJIIJ.d(StringBuilderCache.release(sb));
                if (aVMusicWaveBean != null) {
                    musicPath = aVMusicWaveBean.getMusicPath();
                } else {
                    musicPath = null;
                }
                MusicBuzModel musicBuzModel2 = this.LIZ.n;
                if (musicBuzModel2 != null) {
                    localPath = musicBuzModel2.getLocalPath();
                } else {
                    localPath = null;
                }
                if (!Intrinsics.areEqual(musicPath, localPath)) {
                    if (aVMusicWaveBean != null) {
                        musicPath2 = aVMusicWaveBean.getMusicPath();
                    } else {
                        musicPath2 = null;
                    }
                    MusicBuzModel musicBuzModel3 = this.LIZ.n;
                    if (musicBuzModel3 != null && (music2 = musicBuzModel3.getMusic()) != null) {
                        path = music2.getPath();
                    } else {
                        path = null;
                    }
                    if (!Intrinsics.areEqual(musicPath2, path)) {
                        if (aVMusicWaveBean != null) {
                            musicPath3 = aVMusicWaveBean.getMusicPath();
                        } else {
                            musicPath3 = null;
                        }
                        MusicBuzModel musicBuzModel4 = this.LIZ.n;
                        if (musicBuzModel4 != null && (music = musicBuzModel4.getMusic()) != null && (playUrl = music.getPlayUrl()) != null) {
                            strLIZJ = C2259911DQs.LIZJ(playUrl);
                        }
                        if (!Intrinsics.areEqual(musicPath3, strLIZJ)) {
                            return;
                        }
                    }
                }
                MusicTrimPanelView musicTrimPanelView = this.LIZ;
                musicTrimPanelView.p = false;
                musicTrimPanelView.o = aVMusicWaveBean;
                MapModeKtxKt.runOnUiThread(musicTrimPanelView, 0L, new ALambdaS879S0100000_48(musicTrimPanelView, 347));
                this.LIZ.LJJIJL(aVMusicWaveBean, musicBuzModel.getPresenterDuration());
            }
        }, 7), Task.UI_THREAD_EXECUTOR);
    }

    public final void LJJIIJZLJL(boolean z, boolean z2) {
        MusicTrimState musicTrimState;
        MusicBuzModel musicBuzModel;
        hide();
        MusicTrimState musicTrimState2 = this.x;
        this.y = musicTrimState2;
        if (z && (musicBuzModel = this.n) != null) {
            musicBuzModel.setMusicTrimState(musicTrimState2);
        }
        boolean z3 = this.v;
        boolean z4 = this.D;
        String str = this.F;
        if (str == null) {
            str = "";
        }
        boolean z5 = this.z;
        boolean z6 = this.w;
        boolean z7 = this.j;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
        MusicBuzModel musicBuzModel2 = this.n;
        if (musicBuzModel2 != null) {
            musicTrimState = musicBuzModel2.getMusicTrimState();
        } else {
            musicTrimState = null;
        }
        C715660RvV c715660RvV = new C715660RvV(z3, z4, str, z5, z6, z7, jCurrentTimeMillis, musicTrimState, z2);
        if (z) {
            MusicTrimState musicTrimState3 = this.x;
            this.y = musicTrimState3;
            this.A = this.z;
            InterfaceC2259841DQl interfaceC2259841DQl = this.R;
            if (interfaceC2259841DQl != null) {
                interfaceC2259841DQl.LIZLLL(musicTrimState3.getStartTime(), this.x.getEndTime() - this.x.getStartTime(), c715660RvV);
            }
            Function7<? super Integer, ? super Integer, ? super Boolean, ? super Boolean, ? super Boolean, ? super Long, ? super Boolean, Unit> function7 = this.T;
            if (function7 != null) {
                function7.invoke(Integer.valueOf(this.x.getStartTime()), Integer.valueOf(this.x.getEndTime() - this.x.getStartTime()), Boolean.valueOf(this.z), Boolean.valueOf(this.B), Boolean.valueOf(this.j), Long.valueOf(System.currentTimeMillis() - this.k), Boolean.valueOf(z2));
                return;
            }
            return;
        }
        InterfaceC2259841DQl interfaceC2259841DQl2 = this.R;
        if (interfaceC2259841DQl2 != null) {
            interfaceC2259841DQl2.LIZ(c715660RvV);
        }
        Function3<? super Boolean, ? super Long, ? super Boolean, Unit> function3 = this.S;
        if (function3 == null) {
            return;
        }
        function3.invoke(Boolean.valueOf(this.j), Long.valueOf(System.currentTimeMillis() - this.k), Boolean.valueOf(c715660RvV.LJIIIIZZ));
    }

    public final void LJJIJL(AVMusicWaveBean aVMusicWaveBean, int i) {
        AVMusicWaveBean aVMusicWaveBeanCopy;
        float[] musicWavePointArray;
        IMusicExternalServiceKt.LIZ().LJIIJ().d("MusicTrimPanelView --- updateMusicWaveData");
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SoundLoop, updateMusicWaveData musicLength = ");
        sb.append(i);
        sb.append(" videoLength = ");
        sb.append(this.l);
        c1dqsLJIIJ.d(StringBuilderCache.release(sb));
        IMusicExternalServiceKt.LIZ().LJIIJ().LIZJ((MusicTrimPanelView$updateMusicWaveData$1) new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView$updateMusicWaveData$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                Map<String, String> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                it.put(Scene.SCENE_SERVICE, "MusicTrimPanelView");
                it.put("status", ProfileManager.VERSION);
                return Unit.INSTANCE;
            }
        });
        CutMusicScrollTrimView cutMusicScrollTrimView = null;
        if (aVMusicWaveBean != null) {
            aVMusicWaveBeanCopy = aVMusicWaveBean.copy();
        } else {
            aVMusicWaveBeanCopy = null;
        }
        if (aVMusicWaveBeanCopy != null) {
            musicWavePointArray = aVMusicWaveBeanCopy.getMusicWavePointArray();
        } else {
            musicWavePointArray = null;
        }
        if (C21293018Ej.LIZ(musicWavePointArray)) {
            CutMusicScrollTrimView cutMusicScrollTrimView2 = this.e;
            if (cutMusicScrollTrimView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutMusicLayout");
                cutMusicScrollTrimView2 = null;
            }
            Intrinsics.checkNotNull(aVMusicWaveBeanCopy);
            cutMusicScrollTrimView2.X1(aVMusicWaveBeanCopy, LJJIFFI(), this.p);
        } else {
            CutMusicScrollTrimView cutMusicScrollTrimView3 = this.e;
            if (cutMusicScrollTrimView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutMusicLayout");
                cutMusicScrollTrimView3 = null;
            }
            cutMusicScrollTrimView3.X1(LJJI(), LJJIFFI(), true);
        }
        CutMusicScrollTrimView cutMusicScrollTrimView4 = this.e;
        if (cutMusicScrollTrimView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutMusicLayout");
        } else {
            cutMusicScrollTrimView = cutMusicScrollTrimView4;
        }
        cutMusicScrollTrimView.setInitTrimState(this.x);
    }

    public static void LJIL(MusicTrimPanelView musicTrimPanelView, View view) {
        String str;
        String mid;
        String str2;
        Music music;
        musicTrimPanelView.getClass();
        String simpleName = null;
        if (view != null) {
            Integer numValueOf = Integer.valueOf(view.getId());
            boolean z = false;
            if (numValueOf != null) {
                if (numValueOf.intValue() != R.id.wtl && numValueOf.intValue() != R.id.ru4) {
                    if (numValueOf.intValue() == R.id.c2l) {
                        musicTrimPanelView.LJIJJLI();
                    } else if (numValueOf.intValue() == R.id.vk__res_0x7f0a8d8e) {
                        musicTrimPanelView.j = true;
                        musicTrimPanelView.LJJIIZI();
                    } else if (numValueOf.intValue() == R.id.p8d) {
                        musicTrimPanelView.j = true;
                        MusicTrimCheckBox musicTrimCheckBox = musicTrimPanelView.h;
                        if (musicTrimCheckBox == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("loopPlay");
                            musicTrimCheckBox = null;
                        }
                        MusicTrimCheckBox musicTrimCheckBox2 = musicTrimPanelView.h;
                        if (musicTrimCheckBox2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("loopPlay");
                            musicTrimCheckBox2 = null;
                        }
                        musicTrimCheckBox.setChecked(!musicTrimCheckBox2.getChecked());
                        MusicTrimCheckBox musicTrimCheckBox3 = musicTrimPanelView.h;
                        if (musicTrimCheckBox3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("loopPlay");
                            musicTrimCheckBox3 = null;
                        }
                        if (musicTrimCheckBox3.getChecked()) {
                            musicTrimPanelView.x = new MusicTrimState(0, musicTrimPanelView.f11396m, 0, 0);
                        } else {
                            musicTrimPanelView.x = new MusicTrimState(0, musicTrimPanelView.l, 0, 0);
                        }
                        MusicTrimCheckBox musicTrimCheckBox4 = musicTrimPanelView.h;
                        if (musicTrimCheckBox4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("loopPlay");
                            musicTrimCheckBox4 = null;
                        }
                        musicTrimPanelView.z = musicTrimCheckBox4.getChecked();
                        musicTrimPanelView.LJJIJIIJIL();
                        musicTrimPanelView.LJJIJIL();
                        C1758460vkf c1758460vkfLJJIFFI = musicTrimPanelView.LJJIFFI();
                        if (c1758460vkfLJJIFFI != null) {
                            CutMusicScrollTrimView cutMusicScrollTrimView = musicTrimPanelView.e;
                            if (cutMusicScrollTrimView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cutMusicLayout");
                                cutMusicScrollTrimView = null;
                            }
                            cutMusicScrollTrimView.e2(c1758460vkfLJJIFFI);
                        }
                        C0SGC c0sgc = musicTrimPanelView.U;
                        if (c0sgc != null) {
                            MusicTrimCheckBox musicTrimCheckBox5 = musicTrimPanelView.h;
                            if (musicTrimCheckBox5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("loopPlay");
                                musicTrimCheckBox5 = null;
                            }
                            c0sgc.LIZ(musicTrimCheckBox5.getChecked());
                        }
                        C1DQ4 c1dq4 = musicTrimPanelView.M;
                        if (c1dq4 != null) {
                            c1dq4.LJ(0, musicTrimPanelView.x.getEndTime(), true, null);
                        }
                        MusicEditMobParams params = musicTrimPanelView.I;
                        MusicTrimCheckBox musicTrimCheckBox6 = musicTrimPanelView.h;
                        if (musicTrimCheckBox6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("loopPlay");
                            musicTrimCheckBox6 = null;
                        }
                        boolean checked = musicTrimCheckBox6.getChecked();
                        MusicBuzModel musicBuzModel = musicTrimPanelView.n;
                        if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null) {
                            mid = music.getMid();
                        } else {
                            mid = null;
                        }
                        Intrinsics.checkNotNullParameter(params, "params");
                        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
                        HashMap map = new HashMap();
                        map.put("creation_id", params.LIZ);
                        map.put("content_source", params.LIZIZ);
                        map.put("content_type", params.LIZLLL);
                        map.put("shoot_way", params.LIZJ);
                        map.put("music_edited_from", params.LJI);
                        map.put("enter_from", params.LJ.invoke());
                        if (checked) {
                            str2 = "on";
                        } else {
                            str2 = "off";
                        }
                        map.put("to_status", str2);
                        if (mid == null) {
                            mid = "";
                        }
                        map.put("music_id", mid);
                        c1dqsLJIIJ.onEventV3("click_loop_sound", map);
                    } else if (numValueOf.intValue() == R.id.a20) {
                        musicTrimPanelView.j = true;
                        musicTrimPanelView.LJJIIZ(false);
                    }
                } else {
                    if (musicTrimPanelView.v) {
                        str = "lyricsticker";
                    } else {
                        str = "recommend_music";
                    }
                    musicTrimPanelView.F = str;
                    if (view.getId() == R.id.ru4) {
                        z = true;
                    }
                    musicTrimPanelView.LJJIIJZLJL(true, z);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(musicTrimPanelView.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.cut2.mus108", "com_ss_android_ugc_aweme_music_uipack_panel_cut_MusicTrimPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x0343  */
    @Override // X.InterfaceC720970S9s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(android.view.ViewGroup r18, X.InterfaceC2259871DQo r19, X.C0SHC r20) {
        /*
            Method dump skipped, instructions count: 855
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView.LJIJJ(android.view.ViewGroup, X.1DQo, X.0SHC):void");
    }

    public final void LJJ(boolean z, int i, boolean z2, boolean z3, String str) {
        int i2;
        this.D = z;
        this.F = str;
        if (this.f11397t) {
            i2 = this.f11396m;
            int i3 = this.u;
            if (i2 > i3) {
                i2 = i3;
            }
        } else if (z2) {
            i2 = this.f11396m;
        } else {
            i2 = this.l;
        }
        MusicTrimState musicTrimState = new MusicTrimState(i, i2 + i, 0, 0);
        this.x = musicTrimState;
        this.z = z3;
        this.B = false;
        this.y = musicTrimState;
        this.E = this.D;
        this.G = this.F;
        this.A = z3;
        this.r = z2;
    }

    @Override // X.InterfaceC706000Rfv
    public final void LJIIIZ(MusicBuzModel musicBuzModel, View view, Activity activity, int i, CutMusicParams cutMusicParams, Function3 cancelCallBack, Function7 chooseCallBack, C705960Rfr c705960Rfr) {
        boolean z;
        ComponentActivity componentActivity;
        C1DQ4 c1dq4;
        Music music;
        Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(cutMusicParams, "cutMusicParams");
        Intrinsics.checkNotNullParameter(cancelCallBack, "cancelCallBack");
        Intrinsics.checkNotNullParameter(chooseCallBack, "chooseCallBack");
        this.l = i;
        this.n = musicBuzModel;
        if (!this.f11397t && musicBuzModel.getPresenterDuration() < i - 1000 && (i <= 60000 || (music = musicBuzModel.getMusic()) == null || !music.isPgc() || musicBuzModel.getVideoDuration() > 60000)) {
            z = true;
        } else {
            z = false;
        }
        CutMusicParams cutMusicParamsLIZ = CutMusicParams.LIZ(cutMusicParams, z);
        LJIJJ((ViewGroup) view, c705960Rfr, new C0SHC(musicBuzModel, null, i, cutMusicParamsLIZ.LIZJ(), cutMusicParamsLIZ.LJI(), cutMusicParamsLIZ.LJFF(), false, cutMusicParamsLIZ.LJII(), cutMusicParamsLIZ.LIZLLL(), true, false, cutMusicParamsLIZ.LJ()));
        this.S = cancelCallBack;
        this.T = chooseCallBack;
        View view2 = null;
        if (this.s) {
            this.B = cutMusicParams.LIZLLL();
            MusicTrimCheckBox musicTrimCheckBox = this.i;
            if (musicTrimCheckBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("applyWholeMusic");
                musicTrimCheckBox = null;
            }
            musicTrimCheckBox.setChecked(this.B);
        }
        if (((Boolean) CreateEnableFixTrimPanelRelease.LIZ.getValue()).booleanValue() && (c1dq4 = this.M) != null) {
            c1dq4.release();
        }
        this.M = new C1DQ4(new C1DQ3("trim_panel_player"));
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 282);
        LJJIJIL();
        C1DQ4 c1dq42 = this.M;
        if (c1dq42 != null) {
            c1dq42.LJIIJJI = this.l;
            c1dq42.LIZJ = aLambdaS932S0100000_48;
        }
        if ((activity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activity) != null) {
            View view3 = this.a;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDragLayout");
            } else {
                view2 = view3;
            }
            C0R66.LIZLLL(view2, componentActivity).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1DQ6
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    } else if (event == Lifecycle.Event.ON_PAUSE) {
                        onPause();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    C1DQ4 c1dq43;
                    MusicTrimPanelView musicTrimPanelView = this.a;
                    if (musicTrimPanelView.L && (c1dq43 = musicTrimPanelView.M) != null) {
                        c1dq43.LIZIZ();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    C1DQ4 c1dq43;
                    MusicTrimPanelView musicTrimPanelView = this.a;
                    if (musicTrimPanelView.L && (c1dq43 = musicTrimPanelView.M) != null) {
                        c1dq43.resume();
                    }
                }
            });
        }
        show();
    }
}
