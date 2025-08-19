package com.ss.android.ugc.aweme.shortvideo.ckbeauty;

import X.C0QNS;
import X.C0RF8;
import X.C0RFB;
import X.C0RFF;
import X.C0RFG;
import X.C0TM4;
import X.C0TM6;
import X.C1369600ldT;
import X.C1391150mCE;
import X.C1391640mD1;
import X.C1391680mD5;
import X.C1391850mDM;
import X.C1391890mDQ;
import X.C19929112rW;
import X.C2274291DtI;
import X.C515260K2n;
import X.C530450KkS;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C690830QwY;
import X.C694510R5y;
import X.C694950R7q;
import X.C701010RUy;
import X.C703930Rca;
import X.InterfaceC1373870lkM;
import X.InterfaceC1392410mEG;
import X.InterfaceC383470Ety;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC689590QuY;
import X.InterfaceC690840QwZ;
import X.InterfaceC692890Qzs;
import X.InterfaceC698290RKm;
import Y.AObjectS286S0100000_16;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.api.ComposeProcessType;
import com.ss.android.ugc.aweme.core.BeautyCategoryGender;
import com.ss.android.ugc.aweme.property.ToolDisableBeautyLog;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraBeauty;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.male.CKBeautyMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS120S0101000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class CKRecordBeautyComponent extends C0RFG<InterfaceC690840QwZ> implements InterfaceC690840QwZ {
    public static final /* synthetic */ KProperty<Object>[] C;
    public final Lazy A;
    public final C694510R5y<Boolean> B;
    public final ObjectContainer l;

    /* renamed from: m, reason: collision with root package name */
    public final CKRecordBeautyComponent f12368m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12369t;
    public final Lazy u;
    public boolean v;
    public int w;
    public boolean x;
    public volatile boolean y;
    public CKRecordBeautyEffectOperationApi z;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f12368m;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.l;
    }

    @Override // X.C0RFG
    public final InterfaceC698290RKm u0() {
        return CkBeautyDataGlobalFetcherDelegate.LIZ;
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.n.getValue(this, C[0]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.o.getValue(this, C[1]);
    }

    @Override // X.InterfaceC690840QwZ
    public final MutableLiveData q5() {
        return (MutableLiveData) this.s.getValue();
    }

    @Override // X.C0RFG, X.InterfaceC690860Qwb
    public final void r9() {
        getShortVideoContext().T2.setMobBeautyManualChanged(true);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        ((IEffectController) this.r.getValue()).LJJLIIIJL((MessageCenter.Listener) this.f12369t.getValue());
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        ((IEffectController) this.r.getValue()).LJJIFFI((MessageCenter.Listener) this.f12369t.getValue());
    }

    @Override // X.C0RFG
    public final InterfaceC1373870lkM s0() {
        CKRecordBeautyEffectOperationApi cKRecordBeautyEffectOperationApi = new CKRecordBeautyEffectOperationApi(getCameraApiComponent().l0().getEffectController(), new ALambdaS847S0100000_16(this, 440));
        this.z = cKRecordBeautyEffectOperationApi;
        return cKRecordBeautyEffectOperationApi;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CKRecordBeautyComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CKRecordBeautyComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CKRecordBeautyComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CKRecordBeautyComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        C = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.C0RFG, com.bytedance.als.LogicComponent
    public final void onCreate() {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        CKBeautyMonitor cKBeautyMonitor = (CKBeautyMonitor) this.u.getValue();
        cKBeautyMonitor.LIZIZ().put("node_start_fetch_first_frame", Long.valueOf(System.currentTimeMillis() - cKBeautyMonitor.LIZ));
        super.onCreate();
        if (this.a.LJ) {
            if (Intrinsics.areEqual(getCameraApiComponent().oS0().getValue(), Boolean.TRUE)) {
                getCameraApiComponent().l0().getEffectController().LJJLIIIJJI(new C0RF8(this));
            } else {
                getCameraApiComponent().vJ().observe(this, new AObjectS286S0100000_16(this, 163));
            }
        }
        if (this.l.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.l, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 414));
        }
        x0().LIZ().LIZ.LJIIJ().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyComponent$initObserver$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C701010RUy) obj).LIZ;
            }
        }).observe(this, Lifecycle.State.STARTED, AFLambdaS371S0000000_16.get$arr$(185));
        getCameraApiComponent().oS0().observe(this, new AObjectS286S0100000_16(this, 167));
        x0().LIZ().LIZIZ(this, new ALambdaS900S0100000_16(this, 418), true);
        getCameraApiComponent().IW().observe(this, new AObjectS286S0100000_16(this, 168));
        getCameraApiComponent().Dx().observe(this, new AObjectS286S0100000_16(this, 169));
        getCameraApiComponent().LB().observe(this, new AObjectS286S0100000_16(this, 170));
        x0().LIZIZ().Cg().observe(this, new C515260K2n(new ALambdaS900S0100000_16(this, 421)));
        LiveData<C0QNS> liveDataFg = x0().LIZIZ().Fg();
        if (liveDataFg != null) {
            liveDataFg.observe(this, new C515260K2n(AFLambdaS371S0000000_16.get$arr$(184)));
        }
        x0().LIZIZ().Eg().observe(this, new C515260K2n(new ALambdaS900S0100000_16(this, 417)));
        getCameraApiComponent().od1().observe(this, new AObjectS286S0100000_16(this, 165));
        getCameraApiComponent().oS0().observe(this, new AObjectS286S0100000_16(this, 166));
        if (!((Boolean) ToolDisableBeautyLog.LIZ.getValue()).booleanValue()) {
            InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
            CKBeautyLog.LIZ = new InterfaceC1392410mEG() { // from class: X.0RF9
                @Override // X.InterfaceC1392410mEG
                public final void d(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "BeautyData", msg);
                }

                @Override // X.InterfaceC1392410mEG
                public final void e(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C1G59.LJII(C1339120kqJ.LIZIZ, "BeautyData", msg);
                }
            };
        }
        if (CKRecordBeautyApiComponentKt.LIZIZ(getShortVideoContext())) {
            CKRecordBeautyEffectOperationApi cKRecordBeautyEffectOperationApi = this.z;
            final FeatureCameraBeauty beauty = null;
            if (cKRecordBeautyEffectOperationApi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ckBeautyEffectOperationApi");
                cKRecordBeautyEffectOperationApi = null;
            }
            final AFLambdaS314S0000000_16 aFLambdaS314S0000000_16 = AFLambdaS314S0000000_16.get$arr$(486);
            Creation creation = getShortVideoContext().U6;
            if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null) {
                beauty = feature.getBeauty();
            }
            C0RFF c0rff = new C0RFF(aFLambdaS314S0000000_16, beauty) { // from class: X.0RFE
                public final Function0<Boolean> LIZ;
                public final FeatureCameraBeauty LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS314S0000000_16, "_hook");
                    this.LIZ = aFLambdaS314S0000000_16;
                    this.LIZIZ = beauty;
                }

                @Override // X.C0RFF
                public final void LIZ(List<C700880RUl> nodeCKBeauties, ComposeProcessType type) {
                    FeatureCameraBeauty featureCameraBeauty;
                    Intrinsics.checkNotNullParameter(nodeCKBeauties, "nodeCKBeauties");
                    Intrinsics.checkNotNullParameter(type, "type");
                    if (this.LIZ.invoke().booleanValue() && type == ComposeProcessType.SET && (featureCameraBeauty = this.LIZIZ) != null && featureCameraBeauty.getAdjustValue() != null) {
                        for (C700880RUl c700880RUl : nodeCKBeauties) {
                            Float f = c700880RUl.LJFF;
                            if (f != null) {
                                float fFloatValue = f.floatValue();
                                Float adjustValue = this.LIZIZ.getAdjustValue();
                                Intrinsics.checkNotNull(adjustValue);
                                c700880RUl.LJFF = Float.valueOf(fFloatValue * adjustValue.floatValue());
                            }
                        }
                    }
                }
            };
            cKRecordBeautyEffectOperationApi.getClass();
            cKRecordBeautyEffectOperationApi.LIZLLL = c0rff;
        }
    }

    @Override // X.C0RFG, X.InterfaceC690860Qwb
    public final void J8(List<C1391680mD5> list) {
        super.J8(list);
        ShortVideoContext shortVideoContext = getShortVideoContext();
        BeautifySegmentInfo beautifySegmentInfoLIZ = C0TM4.LIZ((C0TM6) this.i.getValue());
        beautifySegmentInfoLIZ.setBeautyLoaded(Intrinsics.areEqual(this.B.LIZLLL(), Boolean.TRUE));
        C690830QwY.LIZ.getClass();
        beautifySegmentInfoLIZ.setBeautySwitch(C690830QwY.LIZ());
        shortVideoContext.T2 = beautifySegmentInfoLIZ;
    }

    public final void A0(BeautyCategoryGender beautyCategoryGender) {
        final int i;
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeGenderInfo ");
        sb.append(beautyCategoryGender.getFlag());
        ToolsLogUtil.i(c530450KkS, "ckBeauty", StringBuilderCache.release(sb));
        String strName = beautyCategoryGender.name();
        PortraitCenterService.LJIIJ.getClass();
        String strLIZJ = C19929112rW.LIZ().LIZJ("m_gender_3");
        if (strLIZJ == null && Intrinsics.areEqual(strName, "MALE")) {
            i = -2;
        } else if (strLIZJ == null && Intrinsics.areEqual(strName, "FEMALE")) {
            i = 2;
        } else if (Intrinsics.areEqual(strLIZJ, "male") && Intrinsics.areEqual(strName, "FEMALE")) {
            i = -1;
        } else if (Intrinsics.areEqual(strLIZJ, "female") && Intrinsics.areEqual(strName, "MALE")) {
            i = 1;
        } else {
            i = 0;
        }
        CreativeMonitorExperiment.LJII("beauty_adjust_value", new ALambdaS120S0101000_16(i, this, 3));
        if (!CKRecordBeautyApiComponentKt.LIZIZ(getShortVideoContext())) {
            CKRecordBeautyEffectOperationApi cKRecordBeautyEffectOperationApi = this.z;
            if (cKRecordBeautyEffectOperationApi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ckBeautyEffectOperationApi");
                cKRecordBeautyEffectOperationApi = null;
            }
            final AFLambdaS314S0000000_16 aFLambdaS314S0000000_16 = AFLambdaS314S0000000_16.get$arr$(485);
            C0RFF c0rff = new C0RFF(aFLambdaS314S0000000_16, i) { // from class: X.0RFD
                public final Function0<Boolean> LIZ;
                public final int LIZIZ;
                public final String LIZJ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS314S0000000_16, "_hook");
                    this.LIZ = aFLambdaS314S0000000_16;
                    this.LIZIZ = i;
                    this.LIZJ = "6864470020357886472";
                }

                @Override // X.C0RFF
                public final void LIZ(List<C700880RUl> nodeCKBeauties, ComposeProcessType type) {
                    Float f;
                    Float fValueOf;
                    Intrinsics.checkNotNullParameter(nodeCKBeauties, "nodeCKBeauties");
                    Intrinsics.checkNotNullParameter(type, "type");
                    if (this.LIZ.invoke().booleanValue() && type == ComposeProcessType.SET) {
                        for (C700880RUl c700880RUl : nodeCKBeauties) {
                            if (Intrinsics.areEqual(c700880RUl.LIZLLL, this.LIZJ) && (f = c700880RUl.LJFF) != null) {
                                float fFloatValue = f.floatValue();
                                int i2 = this.LIZIZ;
                                if ((i2 / 100.0f) + fFloatValue > 1.0f) {
                                    fValueOf = Float.valueOf(1.0f);
                                } else if ((i2 / 100.0f) + fFloatValue < 0.0f) {
                                    fValueOf = Float.valueOf(0.0f);
                                } else {
                                    fValueOf = Float.valueOf(fFloatValue + (i2 / 100.0f));
                                }
                                c700880RUl.LJFF = fValueOf;
                            }
                        }
                    }
                }
            };
            cKRecordBeautyEffectOperationApi.getClass();
            cKRecordBeautyEffectOperationApi.LIZLLL = c0rff;
        }
        x0().LIZIZ().Dg(beautyCategoryGender);
    }

    @Override // X.C0RFG, X.InterfaceC690860Qwb
    public final void i6(String itemId) {
        List list;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        if (this.e.LJI && (list = (List) oW().LIZIZ().getValue()) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1391640mD1 c1391640mD1LIZIZ = ((C1391680mD5) it.next()).LIZIZ(itemId);
                if (c1391640mD1LIZIZ != null && c1391640mD1LIZIZ.LJIIZILJ() && !c1391640mD1LIZIZ.LJIILIIL() && !c1391640mD1LIZIZ.LJIILLIIL() && !c1391640mD1LIZIZ.LJ.LIZ) {
                    String name = c1391640mD1LIZIZ.LIZ.getName();
                    if (((View) this.A.getValue()).getParent() == null) {
                        C703930Rca c703930RcaOf1 = getCameraApiComponent().Of1();
                        View view = (View) this.A.getValue();
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        layoutParams.bottomMargin = (int) UIUtils.dip2Px(C2274291DtI.LJFF(this), 10.0f);
                        C694950R7q.LIZ(c703930RcaOf1, view, layoutParams);
                    }
                    ((C1369600ldT) this.A.getValue()).LIZ(name, "风格");
                }
            }
        }
        super.i6(itemId);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKRecordBeautyComponent(C1391850mDM abBeautyConfig, C1391890mDQ providerConfig, C0RFB c0rfb, Boolean bool, C1391150mCE viewConfig, ObjectContainer diContainer) {
        super(abBeautyConfig, providerConfig, c0rfb, bool, viewConfig);
        Intrinsics.checkNotNullParameter(abBeautyConfig, "abBeautyConfig");
        Intrinsics.checkNotNullParameter(providerConfig, "providerConfig");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.l = diContainer;
        this.f12368m = this;
        this.n = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.o = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 441));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(484));
        this.f12369t = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 442));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 439));
        this.x = true;
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 443));
        this.B = new C694510R5y<>();
    }
}
