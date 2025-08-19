package com.ss.android.ugc.aweme.privewedit;

import X.C0S1H;
import X.C0S1W;
import X.C0S22;
import X.C0S24;
import X.C0S2C;
import X.C0S6L;
import X.C0S6O;
import X.C1369560ldP;
import X.C1776250wDM;
import X.C1DWL;
import X.C1G59;
import X.C692300Qyv;
import X.C694510R5y;
import X.C701690RXo;
import X.C717060Rxl;
import X.C717610Rye;
import X.C718700S0z;
import X.C718920S1v;
import X.C721530SBw;
import X.HandlerC285110Azi;
import X.InterfaceC713140RrR;
import X.InterfaceC716300RwX;
import X.InterfaceC718980S2b;
import X.InterfaceC730870Sew;
import Y.AObjectS155S0100000_17;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.port.internal.ShareMsgParam;
import com.ss.android.ugc.aweme.privewedit.ImageEditPreviewComponent;
import com.ss.android.ugc.aweme.property.DuetAEC;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent;
import com.ss.android.ugc.aweme.shortvideo.preview.PreviewComponentConfigure;
import com.ss.android.ugc.aweme.shortvideo.publish.SmartCompileModelSetting;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.tools.infini.core.audio.player.LifecycleAwareMusicPlayer;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.filterparam.VEComposerFilterParam;
import com.ss.ugc.clientai.core.api.SmartService;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.VEPreviewParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VEVideoEditorMultiEditImpl;
import dmt.av.video.editorfactory.VEVideoEditorMusicEffectImpl;
import dmt.av.video.editorfactory.VEVideoEditorMvImpl;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes10.dex */
public final class ImageEditPreviewComponent extends EditPreviewComponent<InterfaceC716300RwX> implements InterfaceC716300RwX {
    public final HandlerC285110Azi C2;
    public final MutableLiveData<C721530SBw> C3;
    public final MutableLiveData<VEPreviewMusicParams> G2;
    public final MutableLiveData<Boolean> G3;
    public final MutableLiveData H2;
    public final MutableLiveData<Unit> H3;
    public final MutableLiveData<Pair<Float, Integer>> P2;
    public final MutableLiveData<Unit> P3;
    public final MutableLiveData T2;
    public final Lazy V2;
    public final MutableLiveData<Unit> V3;
    public final MutableLiveData<Unit> b4;
    public final VEPreviewParams g2;
    public final MutableLiveData<C717610Rye> k4;
    public final MutableLiveData<Unit> l4;
    public final MutableLiveData<Pair<Boolean, Boolean>> m4;
    public final MutableLiveData<Boolean> n4;
    public final boolean o3;
    public final C694510R5y<ShareMsgParam> o4;
    public final Lazy p2;
    public final MutableLiveData<Unit> p4;
    public final MutableLiveData<Unit> q4;
    public final HashMap<String, Integer> u2;
    public C718920S1v v2;
    public boolean x2;
    public C0S2C y2;

    @Override // X.InterfaceC716300RwX
    public final void Lm() {
    }

    @Override // X.InterfaceC716300RwX
    public final long Si0() {
        return -1L;
    }

    @Override // X.InterfaceC716300RwX
    public final void TE() {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final void s0(C0S24 c0s24) {
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData Cl() {
        return this.H2;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final boolean D0() {
        return this.o3;
    }

    @Override // X.InterfaceC716300RwX
    public final C694510R5y F10() {
        return this.o4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData LLIILZL() {
        return this.T2;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData NE() {
        return this.k4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData QQ() {
        return this.V3;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData T71() {
        return this.C3;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData W41() {
        return this.l4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData cH0() {
        return this.n4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData oA() {
        return this.m4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData si0() {
        return this.b4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData uo() {
        return this.p4;
    }

    @Override // X.InterfaceC716300RwX
    public final MutableLiveData yO0() {
        return this.q4;
    }

    @Override // X.InterfaceC716300RwX
    public final void EA0() {
        this.H3.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void G0() {
        this.q4.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void LQ() {
        this.V3.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void Oj1() {
        this.P3.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void Vt0() {
        this.b4.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void quitPage() {
        this.l4.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void vW() {
        this.p4.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716300RwX
    public final void xU0() {
        this.G3.setValue(Boolean.FALSE);
    }

    public final VideoPublishEditModel W0() {
        return (VideoPublishEditModel) this.p2.getValue();
    }

    public final LifecycleAwareMusicPlayer X0() {
        return (LifecycleAwareMusicPlayer) this.V2.getValue();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.C2.postDelayed(new Runnable() { // from class: X.0S1z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Yz0();
            }
        }, 300L);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final void O0() {
        I0().observe(this, new AObjectS155S0100000_17(this, 10));
        I0().observe(this, new C718700S0z());
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onStart() {
        C0S1H c0s1hE0;
        C0S2C c0s2c = this.y2;
        if (c0s2c != null && c0s2c.LIZIZ() && (c0s1hE0 = E0()) != null) {
            c0s1hE0.LJIIZILJ();
        }
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        SmartService smartService;
        if (SettingsManager.getInstance().getBooleanValue("enable_close_smart_compile_engine_after_init_outer", false) && (smartService = (SmartService) SmartCompileModelSetting.LIZ.getValue()) != null) {
            smartService.LIZLLL("close", null);
        }
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final VEVideoEditor x0() {
        VEVideoEditor vEVideoEditorLIZ = C717060Rxl.LIZ(W0().getVideoEditorType(), this.e.LJFF);
        vEVideoEditorLIZ.LJIJI = new InterfaceC730870Sew() { // from class: X.0S1s
            @Override // X.InterfaceC730870Sew
            public final void LJIILLIIL() {
                MvCreateVideoData mvCreateVideoData;
                this.LIZ.W0();
                ImageEditPreviewComponent imageEditPreviewComponent = this.LIZ;
                if (imageEditPreviewComponent.W0().isMvThemeVideoType() && (mvCreateVideoData = imageEditPreviewComponent.W0().mvCreateVideoData) != null) {
                    C535750Kt0.LIZ(null, mvCreateVideoData.isUseRGBAMode);
                }
                UploadSpeedProbe.LIZJ();
                this.LIZ.getClass();
                SmartCompileModelSetting.LIZIZ();
                C2268221DjV.LIZ().getPublishService().LJIIZILJ();
                this.LIZ.S.postValue(Unit.INSTANCE);
            }
        };
        VEEditor.setEnableRefaComposer(this.e.LJFF.LIZJ);
        return vEVideoEditorLIZ;
    }

    /* JADX WARN: Type inference failed for: r0v51, types: [X.0S1v] */
    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final int P0() {
        VEVideoEditor vEVideoEditorSA;
        VEVideoEditor vEVideoEditorSA2;
        AVPerformance aVPerformance = AVPerformance.a;
        aVPerformance.step("av_video_edit_first_frame", "VEEditor#initStart");
        try {
            int iP0 = super.P0();
            EditorMobHelper.LJFF(W0().getDraftType(), iP0, null);
            C0S1W autoEnhanceParams = this.g2.getAutoEnhanceParams();
            Intrinsics.checkNotNullExpressionValue(autoEnhanceParams, "getAutoEnhanceParams(...)");
            if (autoEnhanceParams.LIZ) {
                this.v2 = new VECommonCallback() { // from class: X.0S1v
                    @Override // com.ss.android.vesdk.VECommonCallback
                    public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                        VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
                    }

                    @Override // com.ss.android.vesdk.VECommonCallback
                    public final void onCallback(int i, int i2, float f, String str) {
                        boolean z;
                        if (i == 4119 && !this.LIZ.T1) {
                            ImageEditPreviewComponent imageEditPreviewComponent = this.LIZ;
                            if (i2 == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            imageEditPreviewComponent.a1(z, true);
                        }
                    }
                };
                VEVideoEditor vEVideoEditorSA3 = sA();
                if (vEVideoEditorSA3 != null) {
                    C0S1H c0s1hLJJ = vEVideoEditorSA3.LJJ();
                    C718920S1v c718920S1v = this.v2;
                    Intrinsics.checkNotNull(c718920S1v);
                    c0s1hLJJ.LJJJI(c718920S1v);
                }
                VEVideoEditor vEVideoEditorSA4 = sA();
                if (vEVideoEditorSA4 != null) {
                    vEVideoEditorSA4.LJJ().LJJJLIIL(autoEnhanceParams.LIZIZ);
                }
                VEVideoEditor vEVideoEditorSA5 = sA();
                if (vEVideoEditorSA5 != null) {
                    vEVideoEditorSA5.LJJ().LJJZZI();
                }
                this.C2.postDelayed(new Runnable() { // from class: X.0S1x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.T1 = true;
                        this.a.a1(false, false);
                    }
                }, TimeUnit.SECONDS.toMillis(2L));
            }
            if (W0().mvCreateVideoPicGenMode != 2) {
                W0();
            }
            if (!(sA() instanceof VEVideoEditorMusicEffectImpl) && !(sA() instanceof VEVideoEditorMvImpl)) {
                if (sA() instanceof VEVideoEditorMultiEditImpl) {
                    VEVideoEditor vEVideoEditorSA6 = sA();
                    if (vEVideoEditorSA6 != null) {
                        vEVideoEditorSA6.LJJ().LLIILII(0, 0, this.g2.getVolume());
                    }
                } else {
                    String[] audioPaths = this.g2.getAudioPaths();
                    if (audioPaths != null && audioPaths.length == 1 && (vEVideoEditorSA2 = sA()) != null) {
                        C0S1H c0s1hLJJ2 = vEVideoEditorSA2.LJJ();
                        float volume = this.g2.getVolume();
                        if (W0().getEditDuetModel().getSuccessEnableAEC() && ((W0().isDuet() && DuetAEC.LIZ()) || W0().isReaction())) {
                            volume *= W0().getEditDuetModel().getSuggestHumanVolume();
                        }
                        c0s1hLJJ2.LLIILII(0, 0, volume);
                    }
                }
            } else {
                VEVideoEditor vEVideoEditorSA7 = sA();
                if (vEVideoEditorSA7 != null) {
                    vEVideoEditorSA7.LJJ().LLIILII(0, 1, this.g2.getMusicVolume());
                }
            }
            if ((this.g2.isFastImport() || this.g2.isCutSameType()) && (vEVideoEditorSA = sA()) != null) {
                C0S1H c0s1hLJJ3 = vEVideoEditorSA.LJJ();
                VEVideoEditor vEVideoEditorSA8 = sA();
                Intrinsics.checkNotNull(vEVideoEditorSA8);
                int iLLILII = vEVideoEditorSA8.LJJ().LLILII();
                VEVideoEditor vEVideoEditorSA9 = sA();
                Intrinsics.checkNotNull(vEVideoEditorSA9);
                c0s1hLJJ3.LLIILII(iLLILII, vEVideoEditorSA9.LJJ().LJJIJIIJI(), this.g2.getVolume());
            }
            aVPerformance.step("av_video_edit_first_frame", "VEEditor#initEnd");
            return iP0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pri2.ima82", "inviedi", "java/lang/Throwable", ProfileManager.VERSION);
            EditorMobHelper.LJFF(W0().getDraftType(), -1, th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x01c3  */
    @Override // X.InterfaceC716300RwX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yz0() {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privewedit.ImageEditPreviewComponent.Yz0():void");
    }

    @Override // X.InterfaceC716300RwX
    public final void tA0(C0S6O callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.y2 = callback;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final void XL0(VEVolumeChangeOp volumeChangeOp) {
        Intrinsics.checkNotNullParameter(volumeChangeOp, "volumeChangeOp");
        LifecycleAwareMusicPlayer lifecycleAwareMusicPlayerX0 = X0();
        float f = volumeChangeOp.mVolume;
        lifecycleAwareMusicPlayerX0.LJI(f, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final void e9(boolean z) {
        super.e9(z);
        this.u2.clear();
    }

    @Override // X.InterfaceC716300RwX
    public final void iK0(ShareMsgParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.o4.LJI(param);
    }

    @Override // X.InterfaceC716300RwX
    public final void sE(C721530SBw model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.C3.setValue(model);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final InterfaceC718980S2b u0(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return C0S22.LIZ(tag);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final boolean fG0(VEPreviewMusicParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.p1.setValue(params);
        if (params.a == null) {
            X0().LIZLLL();
            X0().e = false;
            return true;
        }
        int i = params.b;
        int i2 = params.c + i;
        X0().LJII();
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null) {
            MusicBuzModel musicBuzModelLIZIZ = C1DWL.LIZIZ(aVMusic);
            if (!TextUtils.isEmpty(musicBuzModelLIZIZ.getLocalPath())) {
                String localPath = musicBuzModelLIZIZ.getLocalPath();
                Boolean boolValueOf = null;
                if (localPath != null) {
                    boolValueOf = Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default(localPath, "http", false, 2, null));
                }
                Intrinsics.checkNotNull(boolValueOf);
                if (!boolValueOf.booleanValue()) {
                    musicBuzModelLIZIZ.setMusicType(MusicBuzModel.MusicType.LOCAL);
                }
            }
            X0().LJ(musicBuzModelLIZIZ, i, i2, true);
            if (Intrinsics.areEqual(W0().getEditMusicModel().getSelectedFrom(), "edit_page_auto_load")) {
                MusicServiceV2Impl.LIZJ().LJIJJ().LIZLLL(W0().getEditMusicModel().getSelectedFrom(), musicBuzModelLIZIZ);
            }
        }
        X0().LJI(W0().musicVolume, W0().musicVolume);
        return true;
    }

    @Override // X.InterfaceC716300RwX
    public final void Ci(boolean z, boolean z2) {
        this.m4.setValue(TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(z2)));
    }

    public final void a1(boolean z, boolean z2) {
        String str;
        VEVideoEditor vEVideoEditorSA;
        if (!this.x2) {
            this.x2 = true;
            this.T.postValue(Boolean.valueOf(z));
            C718920S1v c718920S1v = this.v2;
            if (c718920S1v != null && (vEVideoEditorSA = sA()) != null) {
                vEVideoEditorSA.LJJ().LLIIIZ(c718920S1v);
            }
            if (z2) {
                str = "receive dld done event";
            } else {
                str = "not receive dld done event";
            }
            C1G59.LIZJ(C1776250wDM.LIZIZ, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, X.InterfaceC716520Rwt
    public final void sV0(FilterBean filterBean, FilterBean filterBean2, float f) {
        final C0S1H value;
        if (filterBean != null && filterBean2 != null && (value = N0().getValue()) != null) {
            if (this.e.LIZ.invoke().booleanValue()) {
                InterfaceC713140RrR interfaceC713140RrR = new InterfaceC713140RrR() { // from class: X.0Rum
                    @Override // X.InterfaceC713140RrR
                    public final float LIZ(FilterBean filterBean3) {
                        Intrinsics.checkNotNullParameter(filterBean3, "filterBean");
                        float fLIZLLL = C1369560ldP.LIZLLL(filterBean3);
                        if (fLIZLLL == 0.0f) {
                            C0S1H c0s1h = value;
                            String filterFolder = filterBean3.getFilterFolder();
                            Intrinsics.checkNotNullExpressionValue(filterFolder, "getFilterFolder(...)");
                            return c0s1h.LIZ(filterFolder);
                        }
                        return fLIZLLL;
                    }
                };
                InterfaceC718980S2b value2 = F0().getValue();
                Intrinsics.checkNotNull(value2);
                float fLIZLLL = C0S6L.LIZLLL(filterBean, value2, interfaceC713140RrR);
                InterfaceC718980S2b value3 = F0().getValue();
                Intrinsics.checkNotNull(value3);
                Z0(value, filterBean, filterBean2, f, fLIZLLL, C0S6L.LIZLLL(filterBean2, value3, interfaceC713140RrR));
                return;
            }
            Z0(value, filterBean, filterBean2, f, 0.0f, 0.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditPreviewComponent(ObjectContainer diContainer, VEPreviewParams params, Function1<? super PreviewComponentConfigure, Unit> function1) {
        boolean z;
        super(diContainer, params, function1, 8);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g2 = params;
        this.p2 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(diContainer, 405));
        boolean z2 = true;
        if (W0().getVideoEditorType() == 6) {
            z = true;
        } else {
            z = false;
        }
        this.u2 = new HashMap<>();
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "ImageEditPreviewComponent_<init>_safeHandler");
        this.C2 = handlerC285110Azi;
        MutableLiveData<VEPreviewMusicParams> mutableLiveData = new MutableLiveData<>();
        this.G2 = mutableLiveData;
        this.H2 = mutableLiveData;
        MutableLiveData<Pair<Float, Integer>> mutableLiveData2 = new MutableLiveData<>();
        this.P2 = mutableLiveData2;
        this.T2 = mutableLiveData2;
        this.V2 = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(this, diContainer, 16));
        if (z && params.getRecordData().isMultiEditRetake()) {
            z2 = false;
        }
        this.o3 = z2;
        this.C3 = new MutableLiveData<>();
        this.G3 = new MutableLiveData<>();
        this.H3 = new MutableLiveData<>();
        this.P3 = new MutableLiveData<>();
        this.V3 = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        new C692300Qyv(bool);
        this.b4 = new MutableLiveData<>();
        this.k4 = new MutableLiveData<>();
        this.l4 = new MutableLiveData<>();
        this.m4 = new MutableLiveData<>(TuplesKt.to(bool, bool));
        this.n4 = new MutableLiveData<>(bool);
        this.o4 = new C694510R5y<>();
        this.p4 = new MutableLiveData<>();
        this.q4 = new MutableLiveData<>();
    }

    public final void b1(C0S1H c0s1h, String str, String str2, float f, int i) {
        VEComposerFilterParam vEComposerFilterParam = new VEComposerFilterParam();
        vEComposerFilterParam.autoDump = true;
        vEComposerFilterParam.updateMultiComposerNodes(new String[]{str, str2}, new String[]{"leftSlidePosition", "rightSlidePosition"}, new float[]{f, f});
        c0s1h.updateTrackFilterParam(i, vEComposerFilterParam);
    }

    public final void Z0(C0S1H c0s1h, FilterBean filterBean, FilterBean filterBean2, float f, float f2, float f3) {
        float fAbs;
        if (filterBean == null || filterBean2 == null) {
            return;
        }
        boolean zLJ = C1369560ldP.LJ(filterBean);
        boolean zLJ2 = C1369560ldP.LJ(filterBean2);
        if (zLJ && zLJ2) {
            String filterFolder = filterBean.getFilterFolder();
            String filterFolder2 = filterBean2.getFilterFolder();
            if (f < 0.0f) {
                fAbs = Math.abs(f);
            } else {
                fAbs = 1 - f;
            }
            if (Math.abs(f) < 0.05f) {
                if (f <= 0.0f) {
                    fAbs = 0.0f;
                } else {
                    fAbs = 1.0f;
                }
            }
            VEVideoEditor vEVideoEditorSA = sA();
            if (vEVideoEditorSA != null) {
                int iLJIILLIIL = vEVideoEditorSA.LJIILLIIL();
                if (fAbs == 0.0f) {
                    if (this.u2.containsKey(filterFolder)) {
                        Intrinsics.checkNotNull(filterFolder);
                        Intrinsics.checkNotNull(filterFolder2);
                        b1(c0s1h, filterFolder, filterFolder2, 0.0f, iLJIILLIIL);
                        VEComposerFilterParam vEComposerFilterParam = new VEComposerFilterParam();
                        vEComposerFilterParam.autoDump = true;
                        vEComposerFilterParam.removeComposerNodes(new String[]{filterBean.getFilterFolder()});
                        c0s1h.updateTrackFilterParam(iLJIILLIIL, vEComposerFilterParam);
                        this.u2.remove(filterFolder);
                        return;
                    }
                    return;
                }
                if (fAbs == 1.0f) {
                    if (!this.u2.containsKey(filterFolder2)) {
                        return;
                    }
                    Intrinsics.checkNotNull(filterFolder);
                    Intrinsics.checkNotNull(filterFolder2);
                    b1(c0s1h, filterFolder, filterFolder2, 1.0f, iLJIILLIIL);
                    VEComposerFilterParam vEComposerFilterParam2 = new VEComposerFilterParam();
                    vEComposerFilterParam2.autoDump = true;
                    vEComposerFilterParam2.removeComposerNodes(new String[]{filterBean2.getFilterFolder()});
                    c0s1h.updateTrackFilterParam(iLJIILLIIL, vEComposerFilterParam2);
                    this.u2.remove(filterFolder2);
                    return;
                }
                if (!this.u2.containsKey(filterFolder)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(filterFolder);
                    sb.append(":leftSlidePosition:0");
                    String strRelease = StringBuilderCache.release(sb);
                    VEComposerFilterParam vEComposerFilterParam3 = new VEComposerFilterParam();
                    vEComposerFilterParam3.autoDump = true;
                    vEComposerFilterParam3.appendComposerNodesWithTag(new String[]{strRelease}, new String[]{""});
                    c0s1h.updateTrackFilterParam(iLJIILLIIL, vEComposerFilterParam3);
                    vEComposerFilterParam3.updateMultiComposerNodes(new String[]{filterFolder}, new String[]{C1369560ldP.LIZJ(filterBean)}, new float[]{f2});
                    c0s1h.updateTrackFilterParam(iLJIILLIIL, vEComposerFilterParam3);
                    this.u2.put(filterFolder, 1);
                }
                if (!this.u2.containsKey(filterFolder2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(filterFolder2);
                    sb2.append(":rightSlidePosition:1");
                    String strRelease2 = StringBuilderCache.release(sb2);
                    VEComposerFilterParam vEComposerFilterParam4 = new VEComposerFilterParam();
                    vEComposerFilterParam4.autoDump = true;
                    vEComposerFilterParam4.appendComposerNodesWithTag(new String[]{strRelease2}, new String[]{""});
                    c0s1h.updateTrackFilterParam(iLJIILLIIL, vEComposerFilterParam4);
                    vEComposerFilterParam4.updateMultiComposerNodes(new String[]{filterFolder2}, new String[]{C1369560ldP.LIZJ(filterBean2)}, new float[]{f3});
                    c0s1h.updateTrackFilterParam(iLJIILLIIL, vEComposerFilterParam4);
                    this.u2.put(filterFolder2, 2);
                }
                Intrinsics.checkNotNull(filterFolder);
                Intrinsics.checkNotNull(filterFolder2);
                b1(c0s1h, filterFolder, filterFolder2, fAbs, iLJIILLIIL);
            }
        }
    }
}
