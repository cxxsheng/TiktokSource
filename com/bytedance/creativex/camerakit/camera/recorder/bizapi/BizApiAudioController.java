package com.bytedance.creativex.camerakit.camera.recorder.bizapi;

import X.C0R6G;
import X.C1761900vqD;
import X.C1762890vro;
import X.C1763090vs8;
import X.C705490Rf6;
import X.C705580RfF;
import X.InterfaceC1761380vpN;
import X.InterfaceC1762900vrp;
import X.InterfaceC1767010vyS;
import X.InterfaceC691860QyD;
import Y.ACallableS422S0100000_35;
import bolts.Task;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VEAudioCapture;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VERecorderCommonCallBack;
import com.ss.android.vesdk.algorithm.VEAudioAlgorithmParam;
import com.ss.android.vesdk.audio.VEAudioCaptureListener;
import com.ss.android.vesdk.audio.VEAudioDataInterface;
import com.ss.android.vesdk.constants.VETrackType;
import com.ss.android.vesdk.filterparam.VEAudioLoudnessBalanceFilter;
import com.ss.android.vesdk.filterparam.VEBlurFilterParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BizApiAudioController implements IAudioController {
    public final IVERecorderBusiness LIZ;
    public final BizApiRecorderSettingsHolder LIZIZ;
    public final VEAudioCapture LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public VEAudioDataInterface LJFF;
    public InterfaceC1767010vyS LJI;
    public InterfaceC691860QyD LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final C1761900vqD LJIIJ;

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final InterfaceC691860QyD LIZ() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final boolean LIZLLL() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final boolean LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final int getMicState() {
        return this.LIZJ.getMicState();
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final boolean LJII() {
        if (!this.LJIIIZ && !this.LJIIIIZZ) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final void startAudioCapture() {
        InterfaceC1762900vrp micControl;
        if (this.LIZLLL && !this.LJ && this.LJFF != null) {
            C705580RfF.LIZ.logD("VEBusinessApi startAudioCapture");
            this.LIZJ.start(null);
            VEAudioDataInterface vEAudioDataInterface = this.LJFF;
            if (vEAudioDataInterface != null && (micControl = this.LIZ.getMicControl()) != null) {
                micControl.LJJLIIJ(vEAudioDataInterface);
            }
            this.LJ = true;
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final void LJIILIIL(InterfaceC691860QyD interfaceC691860QyD) {
        this.LJII = interfaceC691860QyD;
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS) {
        this.LJI = interfaceC1767010vyS;
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final void LJIIJ(C0R6G device) {
        Intrinsics.checkNotNullParameter(device, "device");
        VEAudioCapture vEAudioCapture = this.LIZJ;
        if (vEAudioCapture != null) {
            vEAudioCapture.setAudioDevice(device);
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final int removeTrackAlgorithm(int i) {
        return this.LIZ.getAlgorithmControl().LJJIIJ(i);
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final int removeTrackFilter(int i) {
        InterfaceC1761380vpN modelControl = this.LIZ.getModelControl();
        if (modelControl != null) {
            return modelControl.removeTrackFilter(i);
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final int LIZJ(double d) {
        VEAudioLoudnessBalanceFilter vEAudioLoudnessBalanceFilter = new VEAudioLoudnessBalanceFilter();
        vEAudioLoudnessBalanceFilter.targetLoudness = d;
        InterfaceC1761380vpN modelControl = this.LIZ.getModelControl();
        if (modelControl != null) {
            return modelControl.LJJIJIIJI("track_mic", VETrackType.AudioTrack, vEAudioLoudnessBalanceFilter, 0, UserPublishActiveness.INVALID_VALUE);
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final void LJ(TokenCert tokenCert) {
        C705580RfF.LIZ.logD("VEBusinessApi stopAudioCapture");
        InterfaceC1762900vrp micControl = this.LIZ.getMicControl();
        if (micControl != null) {
            micControl.LJJLIIJ(null);
        }
        this.LIZJ.stop(tokenCert);
        this.LJ = false;
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final int LJIIIZ(VEAudioAlgorithmParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZ.getAlgorithmControl().LJJJJJL(VETrackType.AudioTrack, "track_mic", param);
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final boolean addAudioCaptureListener(VEAudioCaptureListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(this, "<this>");
        VEAudioCapture vEAudioCapture = this.LIZJ;
        if (vEAudioCapture != null) {
            return vEAudioCapture.addCaptureListener(listener);
        }
        return false;
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final boolean removeAudioCaptureListener(VEAudioCaptureListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(this, "<this>");
        VEAudioCapture vEAudioCapture = this.LIZJ;
        if (vEAudioCapture != null) {
            return vEAudioCapture.removeCaptureListener(listener);
        }
        return false;
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final void LJFF(TokenCert tokenCert) {
        if (getMicState() <= 2 && this.LJ) {
            C705580RfF.LIZ.logD("VEBusinessApi stopAudioRecorder");
            this.LIZ.getMicControl().LJJI();
            this.LIZ.getMicControl().LJJLIIJ(null);
            this.LIZJ.stop(tokenCert);
            this.LJ = false;
        }
        this.LJIIIIZZ = false;
        InterfaceC1767010vyS interfaceC1767010vyS = this.LJI;
        if (interfaceC1767010vyS != null) {
            interfaceC1767010vyS.LJIIIZ();
        }
        InterfaceC1767010vyS interfaceC1767010vyS2 = this.LJI;
        if (interfaceC1767010vyS2 != null) {
            interfaceC1767010vyS2.LJIIJJI();
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final void LJIIJJI(TokenCert tokenCert) {
        if (!this.LJ) {
            C705580RfF.LIZ.logD("VEBusinessApi startAudioRecorder");
            LJI(tokenCert, true);
            this.LIZJ.start(tokenCert);
            this.LIZ.getMicControl().LJJLIIJ(this.LJFF);
            this.LIZ.getMicControl().LJJIJIL();
            this.LJ = true;
        }
        this.LJIIIIZZ = true;
        InterfaceC1767010vyS interfaceC1767010vyS = this.LJI;
        if (interfaceC1767010vyS != null) {
            interfaceC1767010vyS.LIZ();
        }
        InterfaceC1767010vyS interfaceC1767010vyS2 = this.LJI;
        if (interfaceC1767010vyS2 != null) {
            interfaceC1767010vyS2.LJIIJ();
        }
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final void LJIIL(TokenCert tokenCert) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("policyPlaceholder: ");
        sb.append(tokenCert);
        C705490Rf6.LIZ("ACTION_NAME_RELEASE_AUDIO_CAPTURE", StringBuilderCache.release(sb));
        VEAudioCapture vEAudioCapture = this.LIZJ;
        vEAudioCapture.release(tokenCert);
        vEAudioCapture.removeCaptureListener(this.LJFF);
        VEAudioDataInterface vEAudioDataInterface = this.LJFF;
        if (vEAudioDataInterface != null) {
            vEAudioDataInterface.release();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0vqD] */
    public BizApiAudioController(IVERecorderBusiness recBizApi, BizApiRecorderSettingsHolder settingsHolder) {
        Intrinsics.checkNotNullParameter(recBizApi, "recBizApi");
        Intrinsics.checkNotNullParameter(settingsHolder, "settingsHolder");
        this.LIZ = recBizApi;
        this.LIZIZ = settingsHolder;
        this.LIZJ = new VEAudioCapture();
        this.LJIIIZ = true;
        this.LJIIJ = new VERecorderCommonCallBack() { // from class: X.0vqD
            @Override // com.ss.android.vesdk.VERecorderCommonCallBack
            public final void onError(int i, int i2, double d, String str) {
            }

            @Override // com.ss.android.vesdk.VERecorderCommonCallBack
            public final void onInfo(int i, int i2, double d, String str, Object obj) {
                if (i == VEInfo.TE_INFO_CLEAR_ALL_FRAG_DONE_NOTIFY || i == VEInfo.TE_INFO_DELETE_LAST_FRAG_DONE_NOTIFY) {
                    Task.call(new ACallableS422S0100000_35(this.a, 4), Task.UI_THREAD_EXECUTOR);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054 A[Catch: all -> 0x00ad, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0006, B:7:0x0010, B:8:0x0014, B:15:0x0044, B:19:0x0054, B:21:0x0058, B:23:0x005c, B:26:0x007d, B:28:0x008d, B:29:0x0090, B:30:0x009d, B:32:0x00a1, B:33:0x00a4, B:35:0x00a8), top: B:41:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1 A[Catch: all -> 0x00ad, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0006, B:7:0x0010, B:8:0x0014, B:15:0x0044, B:19:0x0054, B:21:0x0058, B:23:0x005c, B:26:0x007d, B:28:0x008d, B:29:0x0090, B:30:0x009d, B:32:0x00a1, B:33:0x00a4, B:35:0x00a8), top: B:41:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8 A[Catch: all -> 0x00ad, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0006, B:7:0x0010, B:8:0x0014, B:15:0x0044, B:19:0x0054, B:21:0x0058, B:23:0x005c, B:26:0x007d, B:28:0x008d, B:29:0x0090, B:30:0x009d, B:32:0x00a1, B:33:0x00a4, B:35:0x00a8), top: B:41:0x0001 }] */
    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJI(com.bytedance.bpea.basics.Cert r9, boolean r10) {
        /*
            r8 = this;
            monitor-enter(r8)
            X.0QyD r0 = r8.LJII     // Catch: java.lang.Throwable -> Lad
            r4 = 0
            if (r0 == 0) goto L3a
            boolean r0 = r0.LIZ(r10)     // Catch: java.lang.Throwable -> Lad
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> Lad
            if (r7 == 0) goto L3b
            boolean r5 = r7.booleanValue()     // Catch: java.lang.Throwable -> Lad
        L14:
            X.0RfF r6 = X.C705580RfF.LIZ     // Catch: java.lang.Throwable -> Lad
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = "VEBusinessApi enableAudioRecorder, isEnableMic -> "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lad
            boolean r0 = r8.LIZLLL     // Catch: java.lang.Throwable -> Lad
            r1.append(r0)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = ", origin status -> "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lad
            r1.append(r10)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = ", current status -> "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lad
            r1.append(r5)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = ", is delegated -> "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lad
            goto L3d
        L3a:
            r7 = r4
        L3b:
            r5 = r10
            goto L14
        L3d:
            r3 = 1
            r2 = 0
            if (r7 == 0) goto L43
            r0 = 1
            goto L44
        L43:
            r0 = 0
        L44:
            r1.append(r0)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lad
            r6.LIZ(r0)     // Catch: java.lang.Throwable -> Lad
            boolean r0 = r8.LIZLLL     // Catch: java.lang.Throwable -> Lad
            if (r0 != r5) goto L54
            monitor-exit(r8)
            return
        L54:
            r8.LJIIIZ = r5     // Catch: java.lang.Throwable -> Lad
            if (r0 == r5) goto L7a
            r8.LIZLLL = r5     // Catch: java.lang.Throwable -> Lad
            if (r5 == 0) goto L7d
            com.ss.android.vesdk.audio.VEAudioDataInterface r1 = new com.ss.android.vesdk.audio.VEAudioDataInterface     // Catch: java.lang.Throwable -> Lad
            r1.<init>()     // Catch: java.lang.Throwable -> Lad
            r8.LJFF = r1     // Catch: java.lang.Throwable -> Lad
            com.ss.android.vesdk.VEAudioCapture r0 = r8.LIZJ     // Catch: java.lang.Throwable -> Lad
            r0.addCaptureListener(r1)     // Catch: java.lang.Throwable -> Lad
            com.ss.android.vesdk.VEAudioCaptureSettings$Builder r0 = new com.ss.android.vesdk.VEAudioCaptureSettings$Builder     // Catch: java.lang.Throwable -> Lad
            r0.<init>()     // Catch: java.lang.Throwable -> Lad
            r0.setAudioDataStore(r3)     // Catch: java.lang.Throwable -> Lad
            com.ss.android.vesdk.VEAudioCaptureSettings r1 = r0.build()     // Catch: java.lang.Throwable -> Lad
            com.ss.android.vesdk.VEAudioCapture r0 = r8.LIZJ     // Catch: java.lang.Throwable -> Lad
            r0.init(r1)     // Catch: java.lang.Throwable -> Lad
            goto Lab
        L7a:
            if (r5 != 0) goto Lab
            goto L9d
        L7d:
            com.ss.android.vesdk.VEAudioCapture r1 = r8.LIZJ     // Catch: java.lang.Throwable -> Lad
            com.ss.android.vesdk.audio.VEAudioDataInterface r0 = r8.LJFF     // Catch: java.lang.Throwable -> Lad
            r1.removeCaptureListener(r0)     // Catch: java.lang.Throwable -> Lad
            com.ss.android.vesdk.VEAudioCapture r0 = r8.LIZJ     // Catch: java.lang.Throwable -> Lad
            r0.release(r9)     // Catch: java.lang.Throwable -> Lad
            com.ss.android.vesdk.audio.VEAudioDataInterface r0 = r8.LJFF     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto L90
            r0.release()     // Catch: java.lang.Throwable -> Lad
        L90:
            r8.LJFF = r4     // Catch: java.lang.Throwable -> Lad
            com.ss.android.vesdk.IVERecorderBusiness r0 = r8.LIZ     // Catch: java.lang.Throwable -> Lad
            X.0vrp r0 = r0.getMicControl()     // Catch: java.lang.Throwable -> Lad
            r0.LJJLIIJ(r4)     // Catch: java.lang.Throwable -> Lad
            r8.LJ = r2     // Catch: java.lang.Throwable -> Lad
        L9d:
            X.0vyS r0 = r8.LJI     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto La4
            r0.LJIIIZ()     // Catch: java.lang.Throwable -> Lad
        La4:
            X.0vyS r0 = r8.LJI     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto Lab
            r0.LJIIJJI()     // Catch: java.lang.Throwable -> Lad
        Lab:
            monitor-exit(r8)
            return
        Lad:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiAudioController.LJI(com.bytedance.bpea.basics.Cert, boolean):void");
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final int addBlurTrackFilter(VEBlurFilterParam param, int i, int i2) {
        Intrinsics.checkNotNullParameter(param, "param");
        InterfaceC1761380vpN modelControl = this.LIZ.getModelControl();
        if (modelControl != null) {
            return modelControl.LJIJ(i, i2, param);
        }
        return -1;
    }

    @Override // com.ss.android.ugc.asve.recorder.audio.IAudioController
    public final void LJIILJJIL(final boolean z, final boolean z2, final boolean z3, final boolean z4) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBusinessApi useAudioGraphOutput useOutPut=");
        sb.append(z);
        sb.append(", useGraph=");
        sb.append(z2);
        sb.append(", useMicIn=");
        sb.append(z3);
        sb.append(", useBgm=");
        sb.append(z4);
        c705580RfF.logD(StringBuilderCache.release(sb));
        if (z3) {
            this.LIZ.addCommonCallBack(this.LJIIJ);
        } else {
            this.LIZ.removeCommonCallBack(this.LJIIJ);
        }
        this.LIZIZ.LIZLLL(new Function1<C1763090vs8, Unit>() { // from class: com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiAudioController$useAudioGraphOutput$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1763090vs8 c1763090vs8) {
                C1763090vs8 it = c1763090vs8;
                Intrinsics.checkNotNullParameter(it, "it");
                boolean z5 = z;
                C1762890vro c1762890vro = it.LIZ;
                c1762890vro.LIZ = z5;
                c1762890vro.LIZIZ = z2;
                c1762890vro.LIZJ = z3;
                c1762890vro.LIZLLL = z4;
                return Unit.INSTANCE;
            }
        });
    }
}
