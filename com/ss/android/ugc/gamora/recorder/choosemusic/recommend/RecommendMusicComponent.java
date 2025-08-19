package com.ss.android.ugc.gamora.recorder.choosemusic.recommend;

import X.C0RGI;
import X.C0RGR;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680720QgF;
import X.C690470Qvy;
import X.C690510Qw2;
import X.C692300Qyv;
import X.C694510R5y;
import X.C701690RXo;
import X.InterfaceC2199741AwL;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC683460Qkf;
import X.InterfaceC686520Qpb;
import X.InterfaceC688630Qt0;
import X.InterfaceC690560Qw7;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.musicStream.EffectMusicUseStreamDownload;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.choosemusic.play.PlayState;
import com.ss.android.ugc.gamora.recorder.choosemusic.play.RecordPlayerMusicController;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS1003S0100000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecommendMusicComponent extends LogicComponent<InterfaceC686520Qpb> implements InterfaceC686520Qpb, InterfaceC680210QfQ {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13983t;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680720QgF c;
    public final C680150QfK d;
    public final C690510Qw2 e;
    public final C680160QfL f;
    public final C694510R5y<C0RGI> g;
    public final C694510R5y<Boolean> h;
    public final C694510R5y<PlayState> i;
    public final C694510R5y<Unit> j;
    public final C694510R5y<Unit> k;
    public C0RGI l;

    /* renamed from: m, reason: collision with root package name */
    public RecordPlayerMusicController f13984m;
    public final Map<String, AVMusic> n;
    public String o;
    public long p;
    public final boolean q;
    public boolean r;
    public final MutableLiveData<Integer> s;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC686520Qpb
    public final Map<String, AVMusic> H6() {
        return this.n;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.b.getValue(this, f13983t[0]);
    }

    public final C0RGR t0() {
        return (C0RGR) this.e.getValue(this, f13983t[3]);
    }

    public final RecordPlayerMusicController u0() {
        RecordPlayerMusicController recordPlayerMusicController = this.f13984m;
        if (recordPlayerMusicController != null) {
            return recordPlayerMusicController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recordPlayMusicController");
        return null;
    }

    public final ICaptureSessionService<AwemeCaptureSessionKey> l0() {
        return ((InterfaceC690560Qw7) this.d.getValue(this, f13983t[2])).l0();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        RecordPlayerMusicController recordPlayerMusicControllerU0 = u0();
        if (recordPlayerMusicControllerU0.LIZLLL) {
            recordPlayerMusicControllerU0.LIZ().onDestroy();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        RecordPlayerMusicController recordPlayerMusicControllerU0 = u0();
        if (recordPlayerMusicControllerU0.LIZLLL) {
            recordPlayerMusicControllerU0.LIZ().pause();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (Intrinsics.areEqual(this.h.LIZLLL(), Boolean.TRUE)) {
            RecordPlayerMusicController recordPlayerMusicControllerU0 = u0();
            if (recordPlayerMusicControllerU0.LIZLLL) {
                recordPlayerMusicControllerU0.LIZ().resume();
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecommendMusicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecommendMusicComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecommendMusicComponent.class, "cameraApi", "getCameraApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecommendMusicComponent.class, "chooseMusicApiComponent", "getChooseMusicApiComponent()Lcom/ss/android/ugc/gamora/recorder/choosemusic/ChooseMusicApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecommendMusicComponent.class, "recordMusicPanelApi", "getRecordMusicPanelApi()Lcom/ss/android/ugc/gamora/recorder/musicpanel/RecordMusicPanelApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        f13983t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void s0() {
        C690470Qvy c690470QvyU1;
        C692300Qyv<Integer> c692300Qyv;
        Integer value;
        C690470Qvy c690470QvyU12;
        C692300Qyv<Integer> c692300Qyv2;
        C0RGR c0rgrT0 = t0();
        if (c0rgrT0 != null && (c690470QvyU1 = c0rgrT0.u1()) != null && (c692300Qyv = c690470QvyU1.LJII) != null && (value = c692300Qyv.getValue()) != null && value.intValue() == -10) {
            C0RGR c0rgrT02 = t0();
            if (c0rgrT02 != null && (c690470QvyU12 = c0rgrT02.u1()) != null && (c692300Qyv2 = c690470QvyU12.LJII) != null) {
                c692300Qyv2.LJFF(Integer.MIN_VALUE);
            }
            u0().LIZ().LIZLLL(null, this.o);
            this.o = null;
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        boolean z;
        C690470Qvy c690470QvyU1;
        C692300Qyv<AVMusic> c692300Qyv;
        C690470Qvy c690470QvyU12;
        C692300Qyv<AVMusic> c692300Qyv2;
        C690470Qvy c690470QvyU13;
        C692300Qyv<AVMusic> c692300Qyv3;
        C692300Qyv c692300QyvNA;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraMusic music;
        super.onCreate();
        AVPerformance.a.step("av_video_record_init", "RecommendMusicComponent#onCreateStart");
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        RecordPlayerMusicController recordPlayerMusicController = new RecordPlayerMusicController((FragmentActivity) activityLJ, new ALambdaS1003S0100000_16(this, 17), new ALambdaS953S0100000_16(this, BuildConfig.VERSION_CODE));
        InterfaceC2199741AwL interfaceC2199741AwL = new InterfaceC2199741AwL() { // from class: X.0RGF
            @Override // X.InterfaceC2199741AwL
            public final void LIZ() {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this.LIZ, 1210));
            }

            @Override // X.InterfaceC2199741AwL
            public final void LIZIZ() {
                C0RGR c0rgrT0 = this.LIZ.t0();
                if (c0rgrT0 != null) {
                    c0rgrT0.A7(true, "", null, "");
                }
            }
        };
        if (recordPlayerMusicController.LIZLLL) {
            recordPlayerMusicController.LIZ().LIZIZ(interfaceC2199741AwL);
        } else {
            recordPlayerMusicController.LJ = interfaceC2199741AwL;
        }
        this.f13984m = recordPlayerMusicController;
        boolean zAreEqual = Intrinsics.areEqual(getShortVideoContext().getEditReportModel().getShootWay(), "single_song");
        Creation creation = getShortVideoContext().U6;
        if ((creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (music = feature.getMusic()) == null || !Intrinsics.areEqual(music.getDisableStartPreplay(), Boolean.TRUE)) && !getShortVideoContext().LJLLLL() && !getShortVideoContext().b.k) {
            z = false;
        } else {
            z = true;
        }
        AVMusic value = null;
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) ((InterfaceC419010GOi) objLJII).B41(InterfaceC692890Qzs.class);
        if ((interfaceC692890Qzs == null || (c692300QyvNA = interfaceC692890Qzs.nA()) == null || !Intrinsics.areEqual(c692300QyvNA.getValue(), Boolean.TRUE)) && !zAreEqual && !z) {
            this.s.observe(this, new AObjectS286S0100000_16(this, 677));
        }
        if (this.a.LIZLLL(InterfaceC688630Qt0.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 1248));
        }
        C0RGR c0rgrT0 = t0();
        if (c0rgrT0 != null && (c690470QvyU13 = c0rgrT0.u1()) != null && (c692300Qyv3 = c690470QvyU13.LJI) != null) {
            value = c692300Qyv3.getValue();
        }
        C0RGR c0rgrT02 = t0();
        if (c0rgrT02 != null && (c690470QvyU12 = c0rgrT02.u1()) != null && (c692300Qyv2 = c690470QvyU12.LJI) != null) {
            c692300Qyv2.observe(this, new AObjectS286S0100000_16(this, 681));
        }
        C0RGR c0rgrT03 = t0();
        if (c0rgrT03 != null && (c690470QvyU1 = c0rgrT03.u1()) != null && (c692300Qyv = c690470QvyU1.LJI) != null) {
            c692300Qyv.LJFF(value);
        }
        this.h.observe(this, new AObjectS286S0100000_16(this, 682));
        this.g.observe(this, new AObjectS286S0100000_16(this, 683));
        this.j.observe(this, new AObjectS286S0100000_16(this, 684));
        this.k.observe(this, new AObjectS286S0100000_16(this, 676));
    }

    public RecommendMusicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.c = new C680720QgF(diContainer);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.e = new C690510Qw2(diContainer);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC683460Qkf.class);
        this.g = new C694510R5y<>();
        this.h = new C694510R5y<>();
        this.i = new C694510R5y<>();
        this.j = new C694510R5y<>();
        this.k = new C694510R5y<>();
        this.n = new LinkedHashMap();
        this.p = -1L;
        this.q = EffectMusicUseStreamDownload.LIZ();
        this.s = new MutableLiveData<>();
    }

    public final void x0(C0RGI c0rgi) {
        InterfaceC688630Qt0 interfaceC688630Qt0;
        Effect currentEffect;
        AVMusic aVMusic;
        if (C701690RXo.LJ().LIZ == null || ((aVMusic = C701690RXo.LJ().LIZ) != null && aVMusic.getMusicPriority() <= -10)) {
            C680720QgF c680720QgF = this.c;
            KProperty<?>[] kPropertyArr = f13983t;
            InterfaceC688630Qt0 interfaceC688630Qt02 = (InterfaceC688630Qt0) c680720QgF.getValue(this, kPropertyArr[1]);
            if (interfaceC688630Qt02 != null && interfaceC688630Qt02.getCurrentEffect() != null && (interfaceC688630Qt0 = (InterfaceC688630Qt0) this.c.getValue(this, kPropertyArr[1])) != null && (currentEffect = interfaceC688630Qt0.getCurrentEffect()) != null && !currentEffect.isBusiness() && getShortVideoContext().LJI().size() == 0) {
                InterfaceC683460Qkf interfaceC683460Qkf = (InterfaceC683460Qkf) this.f.getValue(this, kPropertyArr[4]);
                if (interfaceC683460Qkf != null && interfaceC683460Qkf.LJJII()) {
                    return;
                }
                this.g.LJI(c0rgi);
                C701690RXo.LJ().LJIIJJI = false;
            }
        }
    }
}
