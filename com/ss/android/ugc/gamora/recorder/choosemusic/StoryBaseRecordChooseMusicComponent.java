package com.ss.android.ugc.gamora.recorder.choosemusic;

import X.AbstractC2274651Dts;
import X.C0GX3;
import X.C0RGH;
import X.C0RGR;
import X.C0RMI;
import X.C1AOH;
import X.C2268221DjV;
import X.C513600JyN;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680340Qfd;
import X.C680570Qg0;
import X.C681410QhM;
import X.C681680Qhn;
import X.C690470Qvy;
import X.C690480Qvz;
import X.C690490Qw0;
import X.C692300Qyv;
import X.C694510R5y;
import X.C699860RQn;
import X.C701330RWe;
import X.C701580RXd;
import X.C701690RXo;
import X.C705340Rer;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC683460Qkf;
import X.InterfaceC684500QmL;
import X.InterfaceC684770Qmm;
import X.InterfaceC685800QoR;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC688380Qsb;
import X.InterfaceC688550Qss;
import X.InterfaceC688630Qt0;
import X.InterfaceC689590QuY;
import X.InterfaceC690560Qw7;
import X.InterfaceC690730QwO;
import X.InterfaceC692890Qzs;
import X.InterfaceC694490R5w;
import X.InterfaceC730710Seg;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.property.FixSaveDraftMusicPlay;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMusic;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountDownComponent;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordStickerMusicChangeHandler;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.CameraMusic;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS48S1300000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class StoryBaseRecordChooseMusicComponent extends LogicComponent<C0RGR> implements C0RGR, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] L;
    public final boolean A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final C694510R5y<Unit> H;
    public final C694510R5y<Unit> I;

    /* renamed from: J, reason: collision with root package name */
    public final C692300Qyv<Boolean> f13978J;
    public final Lazy K;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final boolean c;
    public final boolean d;
    public final C690470Qvy e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680570Qg0 j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13979m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final C680340Qfd p;
    public final C690480Qvz q;
    public final C681410QhM r;
    public final C681680Qhn s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13980t;
    public final C680160QfL u;
    public final C680160QfL v;
    public final Lazy w;
    public final C680160QfL x;
    public final Lazy y;
    public Boolean z;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.C0RGR
    public final boolean isCancel() {
        return false;
    }

    @Override // X.C0RGR
    public final C692300Qyv Hh() {
        return this.f13978J;
    }

    @Override // X.C0RGR
    public final C694510R5y Wi() {
        return this.H;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.C0RGR
    public final C694510R5y h7() {
        return this.I;
    }

    @Override // X.C0RGR
    public final C690470Qvy u1() {
        return this.e;
    }

    @Override // X.C0RGR
    public final void gc() {
        this.f13978J.LJFF(Boolean.TRUE);
    }

    public final InterfaceC685810QoS A0() {
        return (InterfaceC685810QoS) this.u.getValue(this, L[15]);
    }

    @Override // X.C0RGR
    public final C692300Qyv<Boolean> Aj0() {
        return (C692300Qyv) this.D.getValue();
    }

    public final InterfaceC687510QrC B0() {
        return (InterfaceC687510QrC) this.f13979m.getValue(this, L[7]);
    }

    public final InterfaceC688630Qt0 D0() {
        return (InterfaceC688630Qt0) this.j.getValue(this, L[4]);
    }

    public final StoryRecordChooseMusicScene E0() {
        return (StoryRecordChooseMusicScene) this.G.getValue();
    }

    @Override // X.C0RGR
    public final void Eh() {
        this.e.LJIIIIZZ.LJI(Boolean.TRUE);
    }

    @Override // X.C0RGR
    public final C692300Qyv<Boolean> JN0() {
        return (C692300Qyv) this.C.getValue();
    }

    @Override // X.C0RGR
    public final void P9() {
        this.e.LJIIJ.LJI(null);
    }

    @Override // X.C0RGR
    public final C0RGH Xv0() {
        return (C0RGH) this.B.getValue();
    }

    @Override // X.C0RGR
    public final C692300Qyv<Boolean> ea() {
        return (C692300Qyv) this.E.getValue();
    }

    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.f.getValue(this, L[0]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.o.getValue(this, L[9]);
    }

    @Override // X.C0RGR
    public final void h3() {
        E0().LLJZIJLIL(null, "gesture");
    }

    @Override // X.C0RGR
    public final void k4() {
        Intrinsics.areEqual(this.f13978J.getValue(), (Object) null);
    }

    public final ICaptureSessionService<AwemeCaptureSessionKey> l0() {
        return (ICaptureSessionService) this.y.getValue();
    }

    @Override // X.C0RGR
    public final C692300Qyv<Boolean> rx() {
        return (C692300Qyv) this.F.getValue();
    }

    public final InterfaceC689590QuY x0() {
        return (InterfaceC689590QuY) this.k.getValue(this, L[5]);
    }

    public final InterfaceC690560Qw7 z0() {
        return (InterfaceC690560Qw7) this.g.getValue(this, L[1]);
    }

    @Override // X.C0RGR
    public final void U8() {
        IMediaController.DefaultImpls.stopPrePlay$default(l0().getMediaController(), null, 1, null);
        getShortVideoContext().b.q = false;
    }

    @Override // X.C0RGR
    public final void cJ() {
        l0().getEffectController().pauseEffectAudio(false);
        l0().getEffectController().LJJIJIIJIL(true);
    }

    @Override // X.C0RGR
    public final void p8() {
        s0(C701690RXo.LJ().LIZ);
        this.e.LJIIIZ.LJFF(Boolean.FALSE);
    }

    public final boolean t0() {
        CommentVideoModel commentVideoModel;
        if (getShortVideoContext().LJLLLL() || ((C701330RWe.LJJJJ(getShortVideoContext()) && !C701330RWe.LJJLI(getShortVideoContext())) || (C701330RWe.LJJJJ(getShortVideoContext()) && (commentVideoModel = getShortVideoContext().s) != null && commentVideoModel.getType() == 5))) {
            return true;
        }
        return false;
    }

    public final boolean u0() {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraMusic music;
        Creation creation = getShortVideoContext().U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (music = feature.getMusic()) != null) {
            return Intrinsics.areEqual(music.getDisableStartPreplay(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean N0() {
        C692300Qyv c692300QyvHe0;
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) findReadyComponent(this, InterfaceC688630Qt0.class);
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) findReadyComponent(this, InterfaceC692890Qzs.class);
        if (interfaceC688630Qt0 != null && interfaceC688630Qt0.Zm0() && !u0() && !getShortVideoContext().LJLLLL()) {
            if (interfaceC692890Qzs == null || (c692300QyvHe0 = interfaceC692890Qzs.he0()) == null || !Intrinsics.areEqual(c692300QyvHe0.getValue(), Boolean.TRUE) || getShortVideoContext().LJI().size() <= 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0RGR
    public final void S7() {
        IMediaController mediaController = l0().getMediaController();
        IMediaController.DefaultImpls.stopPrePlay$default(mediaController, null, 1, null);
        mediaController.LJJLIIIJLJLI(0L, 0L, "", false);
        mediaController.LJJJJI(false);
        InterfaceC688630Qt0 interfaceC688630Qt0D0 = D0();
        if (interfaceC688630Qt0D0 != null) {
            interfaceC688630Qt0D0.kh();
        }
        getShortVideoContext().e = 0;
        getShortVideoContext().b.f12347t = 0;
        getShortVideoContext().b.j.V3();
        getShortVideoContext().LJLLI(null);
        InterfaceC688630Qt0 interfaceC688630Qt0D02 = D0();
        if (interfaceC688630Qt0D02 != null) {
            interfaceC688630Qt0D02.Cv(C690490Qw0.LIZ);
        }
        if (!getShortVideoContext().b.k) {
            this.I.LJI(Unit.INSTANCE);
        }
        if (!getShortVideoContext().b.w) {
            ((InterfaceC692890Qzs) this.h.getValue(this, L[2])).b71(getShortVideoContext().b.x, false);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "cameraApi", "getCameraApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "newBottomRootApi", "getNewBottomRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "recordLogic", "getRecordLogic()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "smartScanComponent", "getSmartScanComponent()Lcom/ss/android/ugc/gamora/recorder/smartscan/api/ISmartScanApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "dockBarApiComponent", "getDockBarApiComponent()Lcom/ss/android/ugc/gamora/recorder/dockbar/DockBarApiComponent;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "commentStickerComponent", "getCommentStickerComponent()Lcom/ss/android/ugc/aweme/commentsticker/CommentStickerComponent;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "activityRegistry", "getActivityRegistry()Lcom/ss/android/ugc/tools/view/activity/AVListenableActivityRegistry;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "musicRootApi", "getMusicRootApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/groupedfeatureapi/RecordMusicRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(StoryBaseRecordChooseMusicComponent.class, "delegateLogicActivity", "getDelegateLogicActivity()Lcom/ss/android/ugc/aweme/shortvideo/record/IDelegateLogicActivity;", 0);
        Reflection.property1(propertyReference1Impl18);
        L = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        AVMusic aVMusic;
        AVMusic aVMusic2;
        C705340Rer<Unit> c705340RerHf;
        int i;
        super.onCreate();
        ObjectContainer objectContainer = this.b;
        FragmentActivity activity = getActivity();
        ShortVideoContext shortVideoContext = getShortVideoContext();
        C680340Qfd c680340Qfd = this.p;
        KProperty<Object>[] kPropertyArr = L;
        new RecordStickerMusicChangeHandler(objectContainer, activity, this, shortVideoContext, (InterfaceC688550Qss) c680340Qfd.getValue(this, kPropertyArr[10]), this, x0(), B0());
        this.e.LJIIJJI.observe(this, new AObjectS286S0100000_16(this, 649));
        if (this.c) {
            AbstractC2274651Dts abstractC2274651Dts = this.a;
            if (StudioCreateCameraSpecificationsRecord.LIZ()) {
                i = R.id.e0i;
            } else {
                i = R.id.voj;
            }
            abstractC2274651Dts.add(i, E0(), "RecordChooseMusicScene");
        }
        C692300Qyv<Boolean> c692300QyvEa = ea();
        if (c692300QyvEa != null) {
            c692300QyvEa.observe(this, new AObjectS286S0100000_16(this, 650));
        }
        boolean zLIZ = StudioCreateCameraSpecificationsRecord.LIZ();
        if (!u0()) {
            whenReady(this, InterfaceC688630Qt0.class, new ALambdaS86S0110000_16(this, zLIZ, 50));
        }
        this.e.LJIIIIZZ.observe(this, new AObjectS286S0100000_16(this, 651));
        this.e.LIZ.observe(this, new AObjectS286S0100000_16(this, 652));
        z0().Vd1().observe(this, new AObjectS286S0100000_16(this, 653));
        InterfaceC689590QuY interfaceC689590QuYX0 = x0();
        if (interfaceC689590QuYX0 != null) {
            interfaceC689590QuYX0.R0().observe(this, new AObjectS286S0100000_16(this, 654));
        }
        InterfaceC687510QrC interfaceC687510QrCB0 = B0();
        if (interfaceC687510QrCB0 != null) {
            interfaceC687510QrCB0.D11().observe(this, new AObjectS286S0100000_16(this, 655));
        }
        if (this.b.LIZLLL(InterfaceC684500QmL.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, 1245));
        }
        if (this.b.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC692890Qzs.class, new ALambdaS86S0110000_16(this, zLIZ, 49));
        }
        if (!Intrinsics.areEqual(getShortVideoContext().getEditReportModel().getShootWay(), "single_song")) {
            whenReady(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 1246));
        }
        if (((Boolean) FixSaveDraftMusicPlay.LIZ.getValue()).booleanValue() && this.b.LIZLLL(InterfaceC688630Qt0.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 1243));
        }
        if (!getShortVideoContext().LJLLLL() && !TextUtils.equals(getShortVideoContext().f12357Y.getShootWay(), "upload_anchor") && (aVMusic = C701690RXo.LJ().LIZ) != null) {
            s0(aVMusic);
            this.e.LJFF.LJFF(Boolean.FALSE);
            if (getShortVideoContext() != null) {
                ShortVideoContext shortVideoContext2 = getShortVideoContext();
                if (shortVideoContext2.G2 && !shortVideoContext2.H2) {
                    Activity activity2 = this.a.getActivity();
                    Intrinsics.checkNotNull(activity2);
                    if (!C699860RQn.LJIIJJI((Effect) activity2.getIntent().getParcelableExtra("first_sticker"))) {
                        getShortVideoContext().H2 = true;
                        za(1);
                        InterfaceC688380Qsb interfaceC688380Qsb = (InterfaceC688380Qsb) this.r.getValue(this, kPropertyArr[12]);
                        if (interfaceC688380Qsb != null) {
                            interfaceC688380Qsb.be();
                        }
                        InterfaceC688380Qsb interfaceC688380Qsb2 = (InterfaceC688380Qsb) this.r.getValue(this, kPropertyArr[12]);
                        if (interfaceC688380Qsb2 != null && (c705340RerHf = interfaceC688380Qsb2.Hf()) != null) {
                            c705340RerHf.observe(this, new AObjectS286S0100000_16(this, 674));
                        }
                        InterfaceC684770Qmm interfaceC684770Qmm = (InterfaceC684770Qmm) findReadyComponent(this, InterfaceC684770Qmm.class);
                        if (interfaceC684770Qmm != null) {
                            interfaceC684770Qmm.be();
                            C705340Rer<Unit> c705340RerHf2 = interfaceC684770Qmm.Hf();
                            if (c705340RerHf2 != null) {
                                c705340RerHf2.observe(this, new AObjectS286S0100000_16(this, 675));
                            }
                        }
                        if ((Intrinsics.areEqual("prop_reuse", getShortVideoContext().getEditReportModel().getShootWay()) || Intrinsics.areEqual("prop_page", getShortVideoContext().getEditReportModel().getShootWay())) && (aVMusic2 = C701690RXo.LJ().LIZ) != null) {
                            Activity activity3 = this.a.getActivity();
                            Intrinsics.checkNotNull(activity3);
                            Effect effect = (Effect) activity3.getIntent().getParcelableExtra("first_sticker");
                            if (effect != null) {
                                CreativeMonitorExperiment.LJII("prop_music_show", new ALambdaS239S0300000_16(this, aVMusic2, effect, 356));
                            }
                        }
                    }
                }
            }
            String shootWay = getShortVideoContext().getEditReportModel().getShootWay();
            AVChallenge aVChallengeLJIJ = getShortVideoContext().LJIJ();
            if (aVChallengeLJIJ == null) {
                aVChallengeLJIJ = C701580RXd.LIZ;
            }
            if (TextUtils.equals(shootWay, "challenge") && aVChallengeLJIJ != null && aVChallengeLJIJ.isCommerce) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("shoot_way", shootWay);
                    String str = aVChallengeLJIJ.cid;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.put("challenge_id", str);
                    String mid = aVMusic.getMid();
                    if (mid != null) {
                        str2 = mid;
                    }
                    jSONObject.put("sticker_id", str2);
                    TerminalMonitor.monitorStatusRate("autoselected_music_monitor", 0, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.ga.rec1.cho.sto48", "moautsel1mu", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            getShortVideoContext().d = aVMusic.getMusicId();
            getShortVideoContext().getEditReportModel().setOriginalFromMusicId(aVMusic.getMusicId());
        }
    }

    @Override // X.C0RGR
    public final void Ki(boolean z) {
        E0().Ki(z);
    }

    public final void s0(AVMusic aVMusic) {
        this.e.LJI.LJFF(aVMusic);
    }

    @Override // X.C0RGR
    public final void za(Integer num) {
        this.e.LJIIJ.LJI(num);
    }

    @Override // X.C0RGR
    public final void xe(AVChooseMusicResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        ((C0RMI) this.K.getValue()).LIZIZ(result);
    }

    @Override // X.C0RGR
    public final void A6(AVMusic music) {
        InterfaceC730710Seg interfaceC730710Seg;
        MutableLiveData<Boolean> mutableLiveDataN51;
        Intrinsics.checkNotNullParameter(music, "music");
        if (C701330RWe.LJIILJJIL(getShortVideoContext()) && (interfaceC730710Seg = (InterfaceC730710Seg) this.v.getValue(this, L[16])) != null && (mutableLiveDataN51 = interfaceC730710Seg.n51()) != null) {
            mutableLiveDataN51.observe(this, new C513600JyN(new ALambdaS489S0200000_16(this, music, 407)));
        }
    }

    public final boolean F0(boolean z) {
        C692300Qyv c692300QyvHe0;
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) ((InterfaceC419010GOi) objLJII).B41(InterfaceC692890Qzs.class);
        if (interfaceC692890Qzs == null) {
            return false;
        }
        C692300Qyv c692300QyvHe02 = interfaceC692890Qzs.he0();
        if (c692300QyvHe02 != null) {
            if (!Intrinsics.areEqual(c692300QyvHe02.getValue(), Boolean.TRUE)) {
                if (interfaceC692890Qzs == null) {
                    return false;
                }
                c692300QyvHe0 = interfaceC692890Qzs.he0();
                if (c692300QyvHe0 == null) {
                }
            }
        } else {
            c692300QyvHe0 = interfaceC692890Qzs.he0();
            if ((c692300QyvHe0 == null && Intrinsics.areEqual(c692300QyvHe0.getValue(), Boolean.TRUE)) || this.e.LIZ.getValue().getFirst().booleanValue() == z) {
                return false;
            }
        }
        return true;
    }

    public final void I0(String toTag) {
        CommentVideoModel commentVideoModel;
        Intrinsics.checkNotNullParameter(toTag, "toTag");
        if ((TextUtils.equals(toTag, C2268221DjV.LIZIZ().getString(R.string.__res_0x7f117445)) && !C701330RWe.LJJLI(getShortVideoContext())) || TextUtils.equals(toTag, C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11743a)) || TextUtils.equals(toTag, C2268221DjV.LIZIZ().getString(R.string.__res_0x7f117439)) || (TextUtils.equals(toTag, C2268221DjV.LIZIZ().getString(R.string.__res_0x7f117445)) && (commentVideoModel = getShortVideoContext().s) != null && commentVideoModel.getType() == 5)) {
            Boolean bool = Boolean.FALSE;
            G50(null, bool, bool, false);
        } else {
            if (getShortVideoContext().LJLLLL()) {
                return;
            }
            Boolean bool2 = Boolean.TRUE;
            G50(null, bool2, bool2, false);
        }
    }

    @Override // X.C0RGR
    public final void T5(boolean z) {
        String name;
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        Intrinsics.checkNotNull(c1aohLJLJLLL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.port.in.IAnotherMusicService");
        if (!z) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                name = topActivity.getClass().getName();
            } else {
                name = null;
            }
            c1aohLJLJLLL.LJIJI();
            if (!Intrinsics.areEqual(name, "com.ss.android.ugc.aweme.choosemusic.activity.ChooseMusicActivity")) {
                CountDownComponent countDownComponent = (CountDownComponent) findReadyComponent(this, CountDownComponent.class);
                if (countDownComponent != null && countDownComponent.UY0()) {
                    return;
                }
                InterfaceC683460Qkf interfaceC683460Qkf = (InterfaceC683460Qkf) findReadyComponent(this, InterfaceC683460Qkf.class);
                if (interfaceC683460Qkf != null && interfaceC683460Qkf.LJJII()) {
                    return;
                }
            } else {
                return;
            }
        }
        l0().getMediaController().LJJIIJ();
        getShortVideoContext().b.q = true;
    }

    public StoryBaseRecordChooseMusicComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = true;
        this.d = true;
        this.e = new C690470Qvy(null);
        this.f = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.j = new C680570Qg0(diContainer);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.f13979m = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.n = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.o = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.p = new C680340Qfd(diContainer);
        this.q = new C690480Qvz(diContainer);
        this.r = new C681410QhM(diContainer);
        this.s = new C681680Qhn(diContainer);
        this.f13980t = C680170QfM.LIZIZ(diContainer, C0GX3.class);
        this.u = C680170QfM.LIZIZ(diContainer, InterfaceC685810QoS.class);
        this.v = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1200));
        this.x = C680170QfM.LIZIZ(diContainer, InterfaceC694490R5w.class);
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1196));
        this.A = StudioCreateCameraSpecificationsRecord.LIZ();
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1204));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(842));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(841));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(844));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(843));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1205));
        this.H = new C694510R5y<>();
        this.I = new C694510R5y<>();
        this.f13978J = new C692300Qyv<>(null);
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1199));
    }

    @Override // X.C0RGR
    public final void qe0(AVMusic aVMusic, String str, AVChooseMusicResult chooseMusicResult) {
        Intrinsics.checkNotNullParameter(chooseMusicResult, "chooseMusicResult");
        whenReady(this, InterfaceC688630Qt0.class, new ALambdaS48S1300000_16(aVMusic, this, str, chooseMusicResult, 8));
        if (aVMusic == null) {
            this.I.LJI(Unit.INSTANCE);
        } else {
            this.H.LJI(Unit.INSTANCE);
        }
        if (!getShortVideoContext().b.w) {
            ((InterfaceC692890Qzs) this.h.getValue(this, L[2])).b71(getShortVideoContext().b.x, false);
        }
    }

    @Override // X.C0RGR
    public final void A7(boolean z, String str, AVMusic aVMusic, String str2) {
        if (z) {
            s0(null);
        } else {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            s0(aVMusic);
            this.e.LJ.LJI(null);
        }
    }

    @Override // X.C0RGR
    public final void G50(Boolean bool, Boolean bool2, Boolean bool3, boolean z) {
        CameraComposer camera;
        CameraMusic music;
        InterfaceC688630Qt0 interfaceC688630Qt0D0;
        FaceStickerBean currentSticker;
        if (u0()) {
            return;
        }
        if (!N0() || ((interfaceC688630Qt0D0 = D0()) != null && (currentSticker = interfaceC688630Qt0D0.getCurrentSticker()) != null && currentSticker.isBusi())) {
            Creation creation = getShortVideoContext().U6;
            if (creation != null && (camera = creation.getCamera()) != null && (music = camera.getMusic()) != null && Intrinsics.areEqual(music.getUiVisible(), Boolean.FALSE)) {
                bool = Boolean.FALSE;
            }
            if (t0()) {
                bool = Boolean.FALSE;
            }
            if (getShortVideoContext().W4 && getShortVideoContext().u1 && this.d) {
                bool = Boolean.FALSE;
            }
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                if (F0(zBooleanValue)) {
                    this.e.LIZ.LJFF(TuplesKt.to(Boolean.valueOf(zBooleanValue), Boolean.valueOf(z)));
                }
            }
            if (bool2 != null) {
                this.e.LIZJ.LJFF(Boolean.valueOf(bool2.booleanValue()));
            }
            if (bool3 != null) {
                this.e.LIZIZ.LJFF(Boolean.valueOf(bool3.booleanValue()));
            }
        }
    }
}
