package com.ss.android.ugc.aweme.shortvideo.ratio;

import X.AbstractC684070Qle;
import X.C08VT;
import X.C0K32;
import X.C0R8I;
import X.C0RA3;
import X.C0RA8;
import X.C0RAC;
import X.C0RAO;
import X.C0RSH;
import X.C1339120kqJ;
import X.C1496380ovx;
import X.C1G59;
import X.C2274291DtI;
import X.C2311791FUg;
import X.C2311801FUh;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C681310QhC;
import X.C684060Qld;
import X.C684080Qlf;
import X.C686210Qp6;
import X.C687530QrE;
import X.C692300Qyv;
import X.C694510R5y;
import X.C695360R9f;
import X.C695380R9h;
import X.C695440R9n;
import X.C695450R9o;
import X.C695460R9p;
import X.C695480R9r;
import X.C695500R9t;
import X.C695510R9u;
import X.C695530R9w;
import X.C701330RWe;
import X.C703930Rca;
import X.C705360Ret;
import X.C739390Ssg;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC685800QoR;
import X.InterfaceC687040QqR;
import X.InterfaceC687510QrC;
import X.InterfaceC688550Qss;
import X.InterfaceC688630Qt0;
import X.InterfaceC688720Qt9;
import X.InterfaceC688790QtG;
import X.InterfaceC689590QuY;
import X.InterfaceC690280Qvf;
import X.InterfaceC690560Qw7;
import X.InterfaceC691920QyJ;
import X.InterfaceC695430R9m;
import X.InterfaceC695550R9y;
import X.InterfaceC699930RQu;
import X.InterfaceC700340RSj;
import X.InterfaceC703850RcS;
import Y.AConsumerS103S0100000_16;
import Y.AObjectS286S0100000_16;
import android.animation.Animator;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.creativex.camerakit.camera.session.recorder.ContextExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.property.EnableRecordChangeRatioRemember;
import com.ss.android.ugc.aweme.property.SingleCreationLazyMaskView;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.property.ToolLowEndLazyUiComponent;
import com.ss.android.ugc.aweme.property.ToolsRecordFixSocialCameraChangePreview;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraRatio;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.setting.CameraKitEnableVEBusinessApi;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2;
import com.ss.android.ugc.aweme.shortvideo.record.AnimType;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.component.BusinessSessionDataContainer;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VESize;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS108S0201000_16;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordRatioComponentV2 extends LogicComponent<RecordRatioApiComponent> implements RecordRatioApiComponent, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] V0;
    public volatile AwemeCaptureSessionKey A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public C695360R9f E;
    public C695360R9f F;
    public C695360R9f G;
    public C695360R9f H;
    public final AObjectS286S0100000_16 H0;
    public C695360R9f I;

    /* renamed from: J, reason: collision with root package name */
    public int f12504J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy L0;
    public Disposable M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f12505O;
    public final Lazy P;
    public boolean P0;
    public final Lazy Q;
    public final Lazy R;
    public boolean S;
    public final C695460R9p T;
    public final RecordRatioComponentV2$frameListener$1 U;
    public final RecordRatioComponentV2$frameVECommonCallback$1 V;
    public final RecordRatioComponentV2$surfaceVECommonCallback$1 W;

    /* renamed from: X, reason: collision with root package name */
    public final C695440R9n f12506X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f12507Y;
    public boolean Z;
    public final ObjectContainer a;
    public final RecordRatioComponentV2 b;
    public final C680150QfK c;
    public final CompositeDisposable d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12508m;
    public final C680160QfL n;
    public final List<Function0<Unit>> o;
    public final Set<InterfaceC695550R9y> p;
    public boolean q;
    public boolean r;
    public final C694510R5y<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final C694510R5y f12509t;
    public final C694510R5y<AwemeCaptureSessionKey> u;
    public final C694510R5y v;
    public final C694510R5y<Unit> w;
    public final C694510R5y x;
    public volatile Bitmap y;
    public AnimType z;

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final C694510R5y GA() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final C694510R5y Vc1() {
        return this.f12509t;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final C694510R5y Yz() {
        return this.x;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final float Au() {
        return U0();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final int MR() {
        return W0();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final int Zw0() {
        return T0();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        ia0();
    }

    public final BusinessSessionDataContainer E0() {
        return (BusinessSessionDataContainer) this.C.getValue();
    }

    public final InterfaceC690560Qw7 F0() {
        return (InterfaceC690560Qw7) this.c.getValue(this, V0[0]);
    }

    public final boolean I0() {
        return ((Boolean) this.R.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final String Kc1() {
        return String.valueOf(N0());
    }

    public final PublishSubject<C695500R9t> O0() {
        Object value = this.L.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PublishSubject) value;
    }

    public final C0RSH P0() {
        return (C0RSH) this.B.getValue();
    }

    public final InterfaceC695430R9m V0() {
        return (InterfaceC695430R9m) this.f12508m.getValue();
    }

    public final InterfaceC687510QrC X0() {
        return (InterfaceC687510QrC) this.k.getValue(this, V0[7]);
    }

    public final boolean Z0() {
        return ((Boolean) this.f12505O.getValue()).booleanValue();
    }

    public final boolean a1() {
        return ((Boolean) this.P.getValue()).booleanValue();
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.e.getValue(this, V0[1]);
    }

    public final ICaptureSessionService<AwemeCaptureSessionKey> l0() {
        return (ICaptureSessionService) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final boolean mg0() {
        return V0().LIZ();
    }

    public final C0RA8<AwemeCaptureSessionKey> N0() {
        InterfaceC700340RSj<KEY> session;
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0 = l0();
        if (iCaptureSessionServiceL0 != null && (session = iCaptureSessionServiceL0.getSession()) != 0) {
            return session.getKey();
        }
        return null;
    }

    public final int T0() {
        InterfaceC700340RSj<KEY> session;
        ICaptureSessionContext sessionContext;
        PreviewSize previewSize;
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0 = l0();
        if (iCaptureSessionServiceL0 != null && (session = iCaptureSessionServiceL0.getSession()) != 0 && (sessionContext = session.getSessionContext()) != null && (previewSize = sessionContext.LIZIZ) != null) {
            return previewSize.getHeight();
        }
        return OpenOptimizeTakePhotoMaxH.OPTION_H;
    }

    public final int W0() {
        InterfaceC700340RSj<KEY> session;
        ICaptureSessionContext sessionContext;
        PreviewSize previewSize;
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0 = l0();
        if (iCaptureSessionServiceL0 != null && (session = iCaptureSessionServiceL0.getSession()) != 0 && (sessionContext = session.getSessionContext()) != null && (previewSize = sessionContext.LIZIZ) != null) {
            return previewSize.getWidth();
        }
        return OpenOptimizeTakePhotoMaxW.OPTION_W;
    }

    public final void B0() {
        int i = C695450R9o.LIZ[this.z.ordinal()];
        if (i != 1) {
            if (i == 2) {
                s0();
                F0().K8(m1(U0()), true, true);
                return;
            }
            return;
        }
        s0();
    }

    public final boolean D0() {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraRatio ratio;
        Creation creation = getShortVideoContext().U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (ratio = feature.getRatio()) != null) {
            return Intrinsics.areEqual(ratio.getRememberLast(), Boolean.TRUE);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final Pair<Float, Float> H20() {
        return TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(l0().getSession().getSessionContext().getTranslate().getTranslateY() / AVScreenAdaptPresenter.LIZ.LIZ()));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final Ratio M40() {
        PreviewRatio previewRatio;
        InterfaceC700340RSj<KEY> session;
        ICaptureSessionContext sessionContext;
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0 = F0().l0();
        if (iCaptureSessionServiceL0 == null || (session = iCaptureSessionServiceL0.getSession()) == 0 || (sessionContext = session.getSessionContext()) == null || (previewRatio = sessionContext.LJ) == null) {
            previewRatio = PreviewRatio.RATIO_9_TO_16;
        }
        return C0RA3.LIZ(previewRatio);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final C695360R9f RK0() {
        if (a1()) {
            return Q0(N0(), l0().getSession().getSessionContext(), C701330RWe.LJJJZ(getShortVideoContext()));
        }
        return F0().ef1().LIZ(N0());
    }

    public final float U0() {
        InterfaceC700340RSj<KEY> session;
        ICaptureSessionContext sessionContext;
        PreviewRatio previewRatio;
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0 = l0();
        if (iCaptureSessionServiceL0 != null && (session = iCaptureSessionServiceL0.getSession()) != 0 && (sessionContext = session.getSessionContext()) != null && (previewRatio = sessionContext.LJ) != null) {
            return previewRatio.getRatio();
        }
        return PreviewRatio.RATIO_9_TO_16.getRatio();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final void ia0() {
        VEDisplaySettings vEDisplaySettingsLJJJJZI;
        if (a1() && (vEDisplaySettingsLJJJJZI = l0().getMediaController().LJJJJZI()) != null && vEDisplaySettingsLJJJJZI.getRenderSize() != null) {
            l0().getMediaController().LJIILJJIL(new ALambdaS900S0100000_16(this, 518));
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final void Bn() {
        C2311801FUh c2311801FUhLIZIZ;
        ISettingsItem settingItem;
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0 = l0();
        if (iCaptureSessionServiceL0 != null) {
            String tag = iCaptureSessionServiceL0.getSession().getKey().toString();
            Ratio ratio = C0RA3.LIZ(iCaptureSessionServiceL0.getSession().getSessionContext().LJ);
            boolean zD0 = D0();
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(ratio, "ratio");
            if ((!((Boolean) EnableRecordChangeRatioRemember.LIZ.getValue()).booleanValue() && !zD0) || (c2311801FUhLIZIZ = C2311791FUg.LIZIZ()) == null || (settingItem = c2311801FUhLIZIZ.getSettingItem(CameraSettingsKey.RecordRatio)) == null) {
                return;
            }
            settingItem.saveValue(ratio.toString(), tag);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        super.onDestroy();
        V0().remove();
        this.d.clear();
        ((ArrayList) this.o).clear();
        this.p.clear();
        if (RecordRatioUtils.LIZIZ(getShortVideoContext())) {
            InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) this.i.getValue(this, V0[5]);
            if (interfaceC689590QuY != null && (c694510R5yR0 = interfaceC689590QuY.R0()) != null) {
                c694510R5yR0.LIZ(this.H0);
            }
            InterfaceC687510QrC interfaceC687510QrCX0 = X0();
            if (interfaceC687510QrCX0 != null && (c692300QyvD11 = interfaceC687510QrCX0.D11()) != null) {
                c692300QyvD11.LIZ((C08VT) this.L0.getValue());
            }
        }
        Disposable disposable = this.M;
        if (disposable != null) {
            disposable.dispose();
        }
        if (a1()) {
            F0().l0().getIRecorder().getRecorderCallbackRegistry().LJII(this.T);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordRatioComponentV2.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordRatioComponentV2.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordRatioComponentV2.class, "recordUIComponent", "getRecordUIComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordRatioComponentV2.class, "recordRootApiComponent", "getRecordRootApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/camera/RecordRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordRatioComponentV2.class, "switchRootApi", "getSwitchRootApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RecordRatioComponentV2.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(RecordRatioComponentV2.class, "newBottomTabRootApi", "getNewBottomTabRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(RecordRatioComponentV2.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(RecordRatioComponentV2.class, "recordLogicCallbackApi", "getRecordLogicCallbackApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        V0 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    public final void s0() {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" current Session :");
        sb.append(N0());
        C1G59.LJIILJJIL(c1339120kqJ, "Photo 3:4", StringBuilderCache.release(sb));
        getShortVideoContext().b.d = W0();
        getShortVideoContext().b.e = T0();
        InterfaceC691920QyJ interfaceC691920QyJEp = F0().Ep();
        int i = getShortVideoContext().b.d;
        int i2 = getShortVideoContext().b.e;
        C705360Ret c705360Ret = (C705360Ret) interfaceC691920QyJEp;
        c705360Ret.LIZLLL = i;
        c705360Ret.LJ = i2;
        this.s.LJI(Unit.INSTANCE);
        if (RecordRatioUtils.LJI(null) || C701330RWe.LJJJZ(getShortVideoContext()) || Z0() || I0()) {
            n1(N0());
        }
        if (C701330RWe.LJJJZ(getShortVideoContext()) || Z0() || I0()) {
            if (U0() != 0.75f && U0() != 1.0f) {
                ToolsLogUtil.i(c1339120kqJ, "Photo 3:4", "change to 9:16");
                F0().l0().getEffectController().enable34To916RatioForEffectRender(false);
                C681310QhC c681310QhC = (C681310QhC) findReadyComponent(this, C681310QhC.class);
                if (c681310QhC != null) {
                    c681310QhC.Q51(true);
                    return;
                }
                return;
            }
            ToolsLogUtil.i(c1339120kqJ, "Photo 3:4", "change to 3:4");
            F0().l0().getEffectController().enable34To916RatioForEffectRender(false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("change to 3:4, have effect:");
            sb2.append(this.r);
            ToolsLogUtil.i(c1339120kqJ, "Photo 3:4", StringBuilderCache.release(sb2));
            F0().l0().getEffectController().enable34To916RatioForEffectRender(this.r);
            C681310QhC c681310QhC2 = (C681310QhC) findReadyComponent(this, C681310QhC.class);
            if (c681310QhC2 == null) {
                return;
            }
            c681310QhC2.Q51(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x0() {
        C692300Qyv c692300QyvD11;
        C687530QrE c687530QrE;
        C694510R5y c694510R5yR0;
        C686210Qp6 c686210Qp6;
        String str;
        this.f12507Y = true;
        if (RecordRatioUtils.LIZIZ(getShortVideoContext())) {
            C695380R9h c695380R9hLIZJ = RecordRatioUtils.LIZJ(C2274291DtI.LJ(this), getShortVideoContext());
            C695360R9f c695360R9f = c695380R9hLIZJ.LIZ;
            C695360R9f c695360R9f2 = c695380R9hLIZJ.LIZIZ;
            C695360R9f c695360R9f3 = c695380R9hLIZJ.LIZJ;
            C695360R9f c695360R9f4 = c695380R9hLIZJ.LIZLLL;
            int i = c695380R9hLIZJ.LJ;
            int i2 = c695380R9hLIZJ.LJFF;
            if (!Intrinsics.areEqual(this.G, c695360R9f3) || !Intrinsics.areEqual(this.F, c695360R9f) || !this.N) {
                this.N = true;
                this.G = c695360R9f3;
                this.F = c695360R9f;
                this.H = C695360R9f.LIZ(c695360R9f, 0, 0, 27);
                this.E = c695360R9f4;
                this.I = c695360R9f2;
                if (a1()) {
                    BusinessSessionDataContainer businessSessionDataContainerE0 = E0();
                    Map<? extends BusinessSessionDataContainer.MaskDataKey, ? extends C695360R9f> maskViewData = MapsKt__MapsKt.mapOf(TuplesKt.to(BusinessSessionDataContainer.MaskDataKey.MASK__16_9__NO_CORNER__ADAPT_SCREEN, c695360R9f3), TuplesKt.to(BusinessSessionDataContainer.MaskDataKey.MASK__4_3__NO_CORNER__ADAPT_SCREEN, C695360R9f.LIZ(c695360R9f, 0, 0, 27)), TuplesKt.to(BusinessSessionDataContainer.MaskDataKey.MASK__4_3__ADAPT_SCREEN, c695360R9f), TuplesKt.to(BusinessSessionDataContainer.MaskDataKey.MASK__4_3__CORNER__FIT_SCREEN, c695360R9f2), TuplesKt.to(BusinessSessionDataContainer.MaskDataKey.MASK__1_1__CORNER__FIT_SCREEN, c695360R9f4), TuplesKt.to(BusinessSessionDataContainer.MaskDataKey.MASK__4_3__NO_CORNER__FIT_SCREEN, C695360R9f.LIZ(c695360R9f2, 0, 0, 27)));
                    businessSessionDataContainerE0.getClass();
                    Intrinsics.checkNotNullParameter(maskViewData, "maskViewData");
                    businessSessionDataContainerE0.LIZJ.clear();
                    businessSessionDataContainerE0.LIZJ.putAll(maskViewData);
                    V0().show();
                    V0().LJ(RK0());
                } else {
                    BusinessSessionDataContainer businessSessionDataContainerE02 = E0();
                    AwemeCaptureSessionKey awemeCaptureSessionKey = AwemeCaptureSessionKey.RECORD_VIDEO;
                    AwemeCaptureSessionKey awemeCaptureSessionKey2 = AwemeCaptureSessionKey.QUICK_SHOOT;
                    AwemeCaptureSessionKey awemeCaptureSessionKey3 = AwemeCaptureSessionKey.TAKE_PHOTO;
                    AwemeCaptureSessionKey awemeCaptureSessionKey4 = AwemeCaptureSessionKey.TAKE_PHOTO_M;
                    Map<? extends C0RA8<AwemeCaptureSessionKey>, ? extends C695360R9f> maskViewData2 = MapsKt__MapsKt.mapOf(TuplesKt.to(awemeCaptureSessionKey, z0(this, awemeCaptureSessionKey)), TuplesKt.to(awemeCaptureSessionKey2, z0(this, awemeCaptureSessionKey2)), TuplesKt.to(awemeCaptureSessionKey3, z0(this, awemeCaptureSessionKey3)), TuplesKt.to(awemeCaptureSessionKey4, z0(this, awemeCaptureSessionKey4)));
                    businessSessionDataContainerE02.getClass();
                    Intrinsics.checkNotNullParameter(maskViewData2, "maskViewData");
                    businessSessionDataContainerE02.LIZIZ.clear();
                    businessSessionDataContainerE02.LIZIZ.putAll(maskViewData2);
                }
            }
            V0().LJFF(i, i2);
            F0().K8(M40(), true, true);
            if (this.Z) {
                InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) this.i.getValue(this, V0[5]);
                if (interfaceC689590QuY != null && (c694510R5yR0 = interfaceC689590QuY.R0()) != null && (c686210Qp6 = (C686210Qp6) c694510R5yR0.LIZLLL()) != null) {
                    Object obj = c686210Qp6.LJI;
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    b1(str, c686210Qp6.LIZJ);
                    this.Z = false;
                }
                InterfaceC687510QrC interfaceC687510QrCX0 = X0();
                if (interfaceC687510QrCX0 != null && (c692300QyvD11 = interfaceC687510QrCX0.D11()) != null && (c687530QrE = (C687530QrE) c692300QyvD11.getValue()) != null) {
                    b1(c687530QrE.LIZIZ.getUiTag(), c687530QrE.LIZ());
                    this.Z = false;
                    return;
                }
                return;
            }
            return;
        }
        V0().LJIJJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0R9v] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0R9s] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        Observable<C0RAC> observableObserveSessionContextRatioChangeEvent;
        Observable<C0RAC> observableFilter;
        Disposable disposableSubscribe;
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        C0RSH c0rshP0;
        MutableLiveData mutableLiveDataSa;
        super.onCreate();
        if (a1()) {
            C680160QfL c680160QfL = this.g;
            KProperty<?>[] kPropertyArr = V0;
            InterfaceC690280Qvf interfaceC690280Qvf = (InterfaceC690280Qvf) c680160QfL.getValue(this, kPropertyArr[3]);
            if (interfaceC690280Qvf != null) {
                interfaceC690280Qvf.di0();
            }
            InterfaceC688550Qss interfaceC688550Qss = (InterfaceC688550Qss) this.n.getValue(this, kPropertyArr[8]);
            if (interfaceC688550Qss != null && (mutableLiveDataSa = interfaceC688550Qss.sa()) != null) {
                mutableLiveDataSa.observe(this, new C0K32(new ALambdaS900S0100000_16(this, 515)));
            }
            InterfaceC685800QoR interfaceC685800QoR = (InterfaceC685800QoR) this.j.getValue(this, kPropertyArr[6]);
            if (interfaceC685800QoR != null) {
                interfaceC685800QoR.GT0(this.f12506X);
            }
        }
        if (C701330RWe.LJJJZ(getShortVideoContext()) || Z0() || I0()) {
            whenReady(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 516));
            if (RecordRatioUtils.LIZIZ(getShortVideoContext()) && ((U0() == 0.75f || U0() == 1.0f) && this.a.LIZLLL(C681310QhC.class))) {
                whenReadyOrThrowInternal(this.a, C681310QhC.class, new ALambdaS900S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
            }
        }
        if (RecordRatioUtils.LIZIZ(getShortVideoContext())) {
            ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0 = l0();
            if (iCaptureSessionServiceL0 != null) {
                Disposable disposableSubscribe2 = iCaptureSessionServiceL0.observeSessionContextChangeEvent().subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS489S0200000_16(this, (RecordRatioComponentV2) iCaptureSessionServiceL0, (ICaptureSessionService<AwemeCaptureSessionKey>) 204), 26));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                iCaptureSessionServiceL0.getCompositeDisposable().add(disposableSubscribe2);
                C0RSH c0rshP02 = P0();
                if (c0rshP02 != null && c0rshP02.LIZLLL() && (c0rshP0 = P0()) != null && c0rshP0.LIZ() == 1) {
                    Object value = this.K.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    Disposable disposableSubscribe3 = ((Observable) value).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 517), 26));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
                    this.d.add(disposableSubscribe3);
                }
            }
            InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) this.i.getValue(this, V0[5]);
            if (interfaceC689590QuY != null && (c694510R5yR0 = interfaceC689590QuY.R0()) != null) {
                c694510R5yR0.LJ(this.H0);
            }
            InterfaceC687510QrC interfaceC687510QrCX0 = X0();
            if (interfaceC687510QrCX0 != null && (c692300QyvD11 = interfaceC687510QrCX0.D11()) != null) {
                c692300QyvD11.LIZIZ((C08VT) this.L0.getValue());
            }
        }
        if (a1()) {
            F0().l0().getIRecorder().getRecorderCallbackRegistry().LJIIIIZZ(this.T);
        }
        if (SingleCreationLazyMaskView.LIZ()) {
            ((InterfaceC684500QmL) this.f.getValue(this, V0[2])).G40().observe(this, new AObjectS286S0100000_16(this, 207));
        } else {
            ((InterfaceC684500QmL) this.f.getValue(this, V0[2])).J40().observe(this, new AObjectS286S0100000_16(this, 208));
        }
        V0().LJI(new C0RAO() { // from class: X.0R9v
            @Override // X.C0RAO
            public final void LIZ(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // X.C0RAO
            public final void LIZJ(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // X.C0RAO
            public final void LIZLLL(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // X.C0RAO
            public final void LIZIZ(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.LIZ.s0();
            }
        });
        V0().LJIIJJI(new C0RAO() { // from class: X.0R9s
            @Override // X.C0RAO
            public final void LIZ(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // X.C0RAO
            public final void LIZJ(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // X.C0RAO
            public final void LIZLLL(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // X.C0RAO
            public final void LIZIZ(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.LIZ.F0().K8(RecordRatioComponentV2.m1(this.LIZ.U0()), true, true);
                this.LIZ.s0();
            }
        });
        V0().LJIILIIL(new ALambdaS843S0100000_12(this, 307));
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL02 = l0();
        if (iCaptureSessionServiceL02 != null && (observableObserveSessionContextRatioChangeEvent = iCaptureSessionServiceL02.observeSessionContextRatioChangeEvent()) != null && (observableFilter = observableObserveSessionContextRatioChangeEvent.filter(new C695530R9w(AFLambdaS371S0000000_16.get$arr$(220)))) != null && (disposableSubscribe = observableFilter.subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), 26))) != null) {
            this.d.add(disposableSubscribe);
        }
        getShortVideoContext().b.d = W0();
        getShortVideoContext().b.e = T0();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final void bb0(boolean z) {
        this.P0 = z;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final void SL0(C0R8I changeSessionListener) {
        Intrinsics.checkNotNullParameter(changeSessionListener, "changeSessionListener");
        this.p.add(changeSessionListener);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final void nD(Function6<? super C695360R9f, ? super C695360R9f, ? super Float, ? super Integer, ? super Integer, ? super Float, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        V0().LJIIIIZZ(listener);
    }

    public static Ratio m1(float f) {
        if (f == PreviewRatio.RATIO_9_TO_16.getRatio()) {
            return Ratio.RATIO_9_TO_16;
        }
        if (f == PreviewRatio.RATIO_3_TO_4.getRatio()) {
            return Ratio.RATIO_3_TO_4;
        }
        if (f == PreviewRatio.RATIO_1_TO_1.getRatio()) {
            return Ratio.RATIO_1_TO_1;
        }
        return Ratio.RATIO_9_TO_16;
    }

    public final void A0(boolean z) {
        long j;
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0;
        ICameraController cameraController;
        this.w.LJI(Unit.INSTANCE);
        if (z) {
            InterfaceC695430R9m interfaceC695430R9mV0 = V0();
            AnimType animType = this.z;
            if (!C701330RWe.LJJJZ(getShortVideoContext()) && !Z0() && !I0()) {
                j = 0;
            } else {
                j = 2000;
            }
            interfaceC695430R9mV0.LJIIIZ(animType, j, a1(), null);
            C0RSH c0rshP0 = P0();
            if ((c0rshP0 != null && c0rshP0.LIZLLL()) || a1() || (iCaptureSessionServiceL0 = l0()) == null || (cameraController = iCaptureSessionServiceL0.getCameraController()) == null) {
                return;
            }
            cameraController.LLLILZ(this.U);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final boolean Ni0(float f) {
        boolean z;
        C695360R9f c695360R9fRK0 = RK0();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pointInRatioSpace, y=");
        sb.append(f);
        sb.append(", topMaskHeight=");
        sb.append(c695360R9fRK0.LIZ);
        sb.append(", maskHeight=");
        sb.append(c695360R9fRK0.LIZIZ);
        sb.append(", ");
        float f2 = c695360R9fRK0.LIZ;
        if (f <= c695360R9fRK0.LIZIZ + f2 && f2 <= f) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        float f3 = c695360R9fRK0.LIZ;
        if (f <= c695360R9fRK0.LIZIZ + f3 && f3 <= f) {
            return true;
        }
        return false;
    }

    public final void c1(C695480R9r c695480R9r) {
        String uiTag;
        CameraShootMode cameraShootModeD2;
        if (ToolsRecordFixSocialCameraChangePreview.LIZ() && c695480R9r.LIZJ) {
            ShortVideoContext shortVideoContext = getShortVideoContext();
            InterfaceC687510QrC interfaceC687510QrCX0 = X0();
            if (interfaceC687510QrCX0 != null && (cameraShootModeD2 = interfaceC687510QrCX0.d2()) != null) {
                uiTag = cameraShootModeD2.getUiTag();
            } else {
                uiTag = null;
            }
            if (i1(shortVideoContext, uiTag)) {
                F0().CO0(C1496380ovx.LIZ("bpea-camera_tools_social_camera_switch"), true);
                PreviewSize previewSize = l0().getSession().getSessionContext().LIZJ;
                F0().l0().getCameraController().yi(new VESize(previewSize.getWidth(), previewSize.getHeight()));
            }
        }
    }

    public final void g1(String str) {
        IEffectController effectController;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordRatioComponentV2 => VEBlur, remove blur if Need, index: ");
        sb.append(this.f12504J);
        sb.append(", enterFrom: ");
        sb.append(str);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (this.f12504J != -1) {
            ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0 = l0();
            if (iCaptureSessionServiceL0 != null && (effectController = iCaptureSessionServiceL0.getEffectController()) != null) {
                effectController.removeVeBlurTrackWithIndex(this.f12504J);
            }
            InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("RecordRatioComponentV2 => VEBlur, actual remove blur if Need, index: ");
            sb2.append(this.f12504J);
            sb2.append(", enterFrom: ");
            sb2.append(str);
            sb2.append('}');
            interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
            this.f12504J = -1;
        }
    }

    public final void h1(int i) {
        IEffectController effectController;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordRatioComponentV2 => VEBlur, remove blur with index, index: ");
        sb.append(i);
        sb.append(", enterFrom: ");
        sb.append("animationSubjectOnNext");
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (i != -1) {
            ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0 = l0();
            if (iCaptureSessionServiceL0 != null && (effectController = iCaptureSessionServiceL0.getEffectController()) != null) {
                effectController.removeVeBlurTrackWithIndex(i);
            }
            InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("RecordRatioComponentV2 => VEBlur, actual remove blur with index, index: ");
            sb2.append(i);
            sb2.append(", enterFrom: ");
            sb2.append("animationSubjectOnNext");
            sb2.append('}');
            interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
            C695510R9u.LIZIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v72, types: [X.0R9p] */
    /* JADX WARN: Type inference failed for: r0v73, types: [com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2$frameListener$1] */
    /* JADX WARN: Type inference failed for: r0v74, types: [com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2$frameVECommonCallback$1] */
    /* JADX WARN: Type inference failed for: r0v75, types: [com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2$surfaceVECommonCallback$1] */
    /* JADX WARN: Type inference failed for: r0v76, types: [X.0R9n] */
    public RecordRatioComponentV2(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.d = new CompositeDisposable();
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC690280Qvf.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC688720Qt9.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 525));
        this.f12508m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 528));
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
        this.o = new ArrayList();
        this.p = new LinkedHashSet();
        this.q = true;
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.s = c694510R5y;
        this.f12509t = c694510R5y;
        C694510R5y<AwemeCaptureSessionKey> c694510R5y2 = new C694510R5y<>();
        this.u = c694510R5y2;
        this.v = c694510R5y2;
        C694510R5y<Unit> c694510R5y3 = new C694510R5y<>();
        this.w = c694510R5y3;
        this.x = c694510R5y3;
        this.z = AnimType.NONE;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 527));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 524));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 526));
        this.D = lazy;
        this.E = ((C695380R9h) lazy.getValue()).LIZLLL;
        this.F = ((C695380R9h) lazy.getValue()).LIZ;
        this.G = ((C695380R9h) lazy.getValue()).LIZJ;
        this.H = C695360R9f.LIZ(((C695380R9h) lazy.getValue()).LIZ, 0, 0, 27);
        this.I = ((C695380R9h) lazy.getValue()).LIZIZ;
        this.f12504J = -1;
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(541));
        this.L = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(543));
        this.f12505O = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(545));
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 530));
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 531));
        this.R = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(542));
        this.S = true;
        this.T = new InterfaceC688790QtG() { // from class: X.0R9p
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                if (i == VEInfo.TE_RECORD_INFO_ENGINE_START) {
                    ToolsLogUtil.i(C1339120kqJ.LIZIZ, "Photo 3:4", "ve engine start");
                    this.LIZ.S = true;
                } else {
                    if (i != VEInfo.TE_RECORD_INFO_ENGINE_STOP) {
                        return;
                    }
                    ToolsLogUtil.i(C1339120kqJ.LIZIZ, "Photo 3:4", "ve engine stop");
                    this.LIZ.S = false;
                }
            }
        };
        this.U = new InterfaceC703850RcS() { // from class: com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2$frameListener$1
            @Override // X.InterfaceC703850RcS
            public final void LIZJ() {
                ICameraController cameraController;
                C0RSH c0rshP0 = this.LIZ.P0();
                if (c0rshP0 != null && c0rshP0.LIZLLL()) {
                    this.LIZ.O0().onNext(new C695500R9t(this.LIZ.f12504J, true));
                } else {
                    InterfaceC695430R9m interfaceC695430R9mV0 = this.LIZ.V0();
                    RecordRatioComponentV2 recordRatioComponentV2 = this.LIZ;
                    interfaceC695430R9mV0.LJIIIZ(recordRatioComponentV2.z, 200L, recordRatioComponentV2.a1(), AFLambdaS314S0000000_16.get$arr$(544));
                }
                this.LIZ.V0().LJIJ(this.LIZ.z);
                ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0 = this.LIZ.l0();
                if (iCaptureSessionServiceL0 != null && (cameraController = iCaptureSessionServiceL0.getCameraController()) != null) {
                    cameraController.LLJJJJJIL(this);
                }
            }
        };
        this.V = new InterfaceC688790QtG() { // from class: com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2$frameVECommonCallback$1
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                if (i == VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN || (ToolsRecordFixSocialCameraChangePreview.LIZ() && i == VEInfo.TE_INFO_FIRST_FRAME_AFTER_SURFACE_CHANGED)) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS108S0201000_16(this.LIZ, i, this, 0));
                }
            }
        };
        this.W = new InterfaceC688790QtG() { // from class: com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2$surfaceVECommonCallback$1
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                int i3 = VEInfo.TE_INFO_FIRST_FRAME_AFTER_SURFACE_CHANGED;
                if (i == i3 || (ToolsRecordFixSocialCameraChangePreview.LIZ() && i == i3)) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS108S0201000_16(this.LIZ, i, this, 1));
                }
            }
        };
        this.f12506X = new InterfaceC687040QqR() { // from class: X.0R9n
            @Override // X.InterfaceC687040QqR
            public final boolean LIZ(CameraShootMode pre, CameraShootMode cur, boolean z) {
                Intrinsics.checkNotNullParameter(pre, "pre");
                Intrinsics.checkNotNullParameter(cur, "cur");
                boolean z2 = false;
                if (pre != cur && !z) {
                    if (this.LIZ.V0().LIZ() && !FamiliarRecordPageUtil.LJIIL(pre.getUiTag())) {
                        z2 = true;
                    }
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ratio intercept=");
                    sb.append(z2);
                    C1G59.LJIILJJIL(c1339120kqJ, "shoot_mode", StringBuilderCache.release(sb));
                }
                return z2;
            }
        };
        this.H0 = new AObjectS286S0100000_16(this, 206);
        this.L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 529));
        C703930Rca c703930RcaOf1 = F0().Of1();
        c703930RcaOf1.getFunctionApiMgr().LIZIZ(true, InterfaceC695430R9m.class, new ALambdaS900S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    }

    public final void n1(C0RA8<AwemeCaptureSessionKey> c0ra8) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (!SingleCreationLazyMaskView.LIZ() && !((ToolLowEndLazyUiComponent.Config) ToolLowEndLazyUiComponent.LIZIZ.getValue()).getEnable()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ViewGroup.LayoutParams layoutParams = F0().G().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            marginLayoutParams = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        } else {
            marginLayoutParams = null;
        }
        if (c0ra8 != AwemeCaptureSessionKey.TAKE_PHOTO_M && (!I0() || U0() == 0.5625f)) {
            AVScreenAdaptPresenter.LIZ.LIZJ(9, 16, F0().G());
            if (z && marginLayoutParams != null) {
                ViewGroup.LayoutParams layoutParams2 = F0().G().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                if (u0(marginLayoutParams, (ViewGroup.MarginLayoutParams) layoutParams2)) {
                    return;
                }
            }
            if (I0() && U0() == 0.5625f) {
                return;
            }
            if (CameraKitEnableVEBusinessApi.INSTANCE.enable()) {
                F0().l0().getIRecorder().getMediaController().LJJJLZIJ(F0().getSurface());
                return;
            } else {
                F0().l0().getIRecorder().LIZJ().LIZ(F0().getSurface(), F0().G().getLayoutParams().width, F0().G().getLayoutParams().height);
                return;
            }
        }
        AVScreenAdaptPresenter.LIZ.LJIILL(F0().G(), 9, 16, AVScreenAdaptPresenter.AdaptMODE.NEW_MOMENT, false);
        if (z && marginLayoutParams != null) {
            ViewGroup.LayoutParams layoutParams3 = F0().G().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            if (u0(marginLayoutParams, (ViewGroup.MarginLayoutParams) layoutParams3)) {
                return;
            }
        }
        if (CameraKitEnableVEBusinessApi.INSTANCE.enable()) {
            F0().l0().getIRecorder().getMediaController().LJJJLZIJ(F0().getSurface());
        } else {
            F0().l0().getIRecorder().LIZJ().LIZ(F0().getSurface(), F0().G().getLayoutParams().width, F0().G().getLayoutParams().height);
        }
    }

    public static boolean i1(ShortVideoContext shortVideoContext, String str) {
        if (FamiliarRecordPageUtil.LJIIL(str)) {
            return false;
        }
        FamiliarRecordPageUtil.LIZJ.getClass();
        if (Intrinsics.areEqual(str, FamiliarRecordPageUtil.LJIILL) || Intrinsics.areEqual(str, FamiliarRecordPageUtil.LJIILJJIL) || !shortVideoContext.Q6) {
            return false;
        }
        return true;
    }

    public static boolean u0(ViewGroup.MarginLayoutParams marginLayoutParams, ViewGroup.MarginLayoutParams marginLayoutParams2) {
        if (marginLayoutParams.width == marginLayoutParams2.width && marginLayoutParams.height == marginLayoutParams2.height && marginLayoutParams.leftMargin == marginLayoutParams2.leftMargin && marginLayoutParams.topMargin == marginLayoutParams2.topMargin && marginLayoutParams.rightMargin == marginLayoutParams2.rightMargin && marginLayoutParams.bottomMargin == marginLayoutParams2.bottomMargin) {
            return true;
        }
        return false;
    }

    public static void d1(RecordRatioComponentV2 recordRatioComponentV2, Function0 function0) {
        long j;
        if (recordRatioComponentV2.S) {
            Observable<Bitmap> observableShotScreenAndBlur = recordRatioComponentV2.l0().shotScreenAndBlur(360, 640);
            if (ToolsRecordFixSocialCameraChangePreview.LIZ() && recordRatioComponentV2.Z0()) {
                j = 1200;
            } else {
                j = 300;
            }
            Disposable disposableSubscribe = observableShotScreenAndBlur.timeout(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS489S0200000_16(function0, (Function0<Unit>) recordRatioComponentV2, (RecordRatioComponentV2) 205), 26), new AConsumerS103S0100000_16((Function1) new ALambdaS890S0100000_6(function0, (Function0<Unit>) 710), 26));
            if (disposableSubscribe != null) {
                recordRatioComponentV2.d.add(disposableSubscribe);
                return;
            }
            return;
        }
        CukaieManifest.LJFF().i("RecordRatioComponentV2 3:4, shotScreenAndBlur ve unready");
        function0.invoke();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0089, code lost:
    
        if (X.C0R9S.LIZ(com.ss.android.ugc.aweme.shortvideo.record.Ratio.RATIO_9_TO_16, r5.toString(), r4.D0()) == com.ss.android.ugc.aweme.shortvideo.record.Ratio.RATIO_3_TO_4) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008d, code lost:
    
        return r4.F;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a0, code lost:
    
        if (X.C0R9S.LIZ(com.ss.android.ugc.aweme.shortvideo.record.Ratio.RATIO_1_TO_1, r5.toString(), r4.D0()) == com.ss.android.ugc.aweme.shortvideo.record.Ratio.RATIO_3_TO_4) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C695360R9f z0(com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2 r4, com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey r5) {
        /*
            com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey r3 = com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey.TAKE_PHOTO_M
            if (r5 == r3) goto Le
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r4.getShortVideoContext()
            boolean r0 = X.C701330RWe.LJJJZ(r0)
            if (r0 == 0) goto L21
        Le:
            java.lang.String r2 = r5.toString()
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r1 = com.ss.android.ugc.aweme.shortvideo.record.Ratio.RATIO_1_TO_1
            boolean r0 = r4.D0()
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r0 = X.C0R9S.LIZ(r1, r2, r0)
            if (r0 != r1) goto L21
            X.0R9f r0 = r4.E
            return r0
        L21:
            if (r5 == r3) goto L33
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r4.getShortVideoContext()
            boolean r0 = X.C701330RWe.LJJJZ(r0)
            if (r0 != 0) goto L33
            boolean r0 = r4.I0()
            if (r0 == 0) goto L46
        L33:
            java.lang.String r2 = r5.toString()
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r1 = com.ss.android.ugc.aweme.shortvideo.record.Ratio.RATIO_3_TO_4
            boolean r0 = r4.D0()
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r0 = X.C0R9S.LIZ(r1, r2, r0)
            if (r0 != r1) goto L46
            X.0R9f r0 = r4.I
            return r0
        L46:
            boolean r0 = com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord.LIZ()
            if (r0 != 0) goto L69
            com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey r0 = com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey.QUICK_SHOOT
            if (r5 == r0) goto L54
            com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey r0 = com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey.TAKE_PHOTO
            if (r5 != r0) goto L69
        L54:
            java.lang.String r2 = r5.toString()
            boolean r1 = r4.D0()
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r0 = com.ss.android.ugc.aweme.shortvideo.record.Ratio.RATIO_9_TO_16
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r1 = X.C0R9S.LIZ(r0, r2, r1)
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r0 = com.ss.android.ugc.aweme.shortvideo.record.Ratio.RATIO_3_TO_4
            if (r1 != r0) goto L69
            X.0R9f r0 = r4.H
            return r0
        L69:
            boolean r0 = com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord.LIZ()
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey r0 = com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey.QUICK_SHOOT
            if (r5 == r0) goto L79
            com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey r0 = com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey.TAKE_PHOTO
            if (r5 == r0) goto L79
            if (r5 != r3) goto La3
        L79:
            java.lang.String r2 = r5.toString()
            boolean r1 = r4.D0()
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r0 = com.ss.android.ugc.aweme.shortvideo.record.Ratio.RATIO_9_TO_16
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r1 = X.C0R9S.LIZ(r0, r2, r1)
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r0 = com.ss.android.ugc.aweme.shortvideo.record.Ratio.RATIO_3_TO_4
            if (r1 != r0) goto La3
        L8b:
            X.0R9f r0 = r4.F
            return r0
        L8e:
            if (r5 != r3) goto La3
            java.lang.String r2 = r5.toString()
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r1 = com.ss.android.ugc.aweme.shortvideo.record.Ratio.RATIO_1_TO_1
            boolean r0 = r4.D0()
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r1 = X.C0R9S.LIZ(r1, r2, r0)
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r0 = com.ss.android.ugc.aweme.shortvideo.record.Ratio.RATIO_3_TO_4
            if (r1 != r0) goto La3
            goto L8b
        La3:
            X.0R9f r0 = r4.G
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2.z0(com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2, com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey):X.0R9f");
    }

    public final void b1(String str, boolean z) {
        AbstractC684070Qle abstractC684070QleQ1;
        AbstractC684070Qle abstractC684070QleQ12;
        AwemeCaptureSessionKey awemeCaptureSessionKey;
        boolean z2;
        InterfaceC688720Qt9 interfaceC688720Qt9 = (InterfaceC688720Qt9) findReadyComponent(this, InterfaceC688720Qt9.class);
        if (interfaceC688720Qt9 != null) {
            abstractC684070QleQ1 = interfaceC688720Qt9.Q1();
        } else {
            abstractC684070QleQ1 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(abstractC684070QleQ1, C684080Qlf.LIZ);
        boolean z3 = true;
        boolean z4 = !zAreEqual;
        InterfaceC688720Qt9 interfaceC688720Qt92 = (InterfaceC688720Qt9) this.h.getValue(this, V0[4]);
        if (interfaceC688720Qt92 != null) {
            abstractC684070QleQ12 = interfaceC688720Qt92.Q1();
        } else {
            abstractC684070QleQ12 = null;
        }
        if (Intrinsics.areEqual(abstractC684070QleQ12, C684060Qld.LIZ)) {
            awemeCaptureSessionKey = AwemeCaptureSessionKey.TAKE_PHOTO_M;
        } else if (Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f11742f))) {
            awemeCaptureSessionKey = AwemeCaptureSessionKey.QUICK_SHOOT;
        } else if (Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f117445)) || Intrinsics.areEqual(str, CameraShootMode.SHOOT_MODE_STORY_TEXT.getUiTag())) {
            awemeCaptureSessionKey = AwemeCaptureSessionKey.TAKE_PHOTO;
        } else if (Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f117446))) {
            awemeCaptureSessionKey = AwemeCaptureSessionKey.TAKE_PHOTO_M;
        } else if ((Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f11743c)) || Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f117423)) || Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f11744f)) || Intrinsics.areEqual(str, CameraShootMode.SHOOT_MODE_INSPIRE.getUiTag())) && a1()) {
            awemeCaptureSessionKey = AwemeCaptureSessionKey.NOT_USE_CAMERA;
        } else {
            awemeCaptureSessionKey = AwemeCaptureSessionKey.RECORD_VIDEO;
        }
        if (z && this.q && !z4) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!Intrinsics.areEqual(Kc1(), AwemeCaptureSessionKey.NOT_USE_CAMERA.toString()) && !Intrinsics.areEqual(str, CameraShootMode.SHOOT_MODE_LIVE.getUiTag())) {
            z3 = false;
        }
        t0(awemeCaptureSessionKey, z2, z3, null);
        this.q = false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent
    public final void cQ(Ratio ratio, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        this.q = false;
        if (!V0().LIZ() || !a1()) {
            if (function0 != null) {
                function0.invoke();
            }
            if (a1()) {
                d1(this, new ALambdaS541S0200000_16(this, ratio, 54));
            } else {
                ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0 = l0();
                if (iCaptureSessionServiceL0 != null) {
                    iCaptureSessionServiceL0.updateSession(C0RA3.LIZIZ(ratio));
                }
            }
            if (function02 != null) {
                function02.invoke();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C695360R9f Q0(X.C0RA8<com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey> r5, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext r6, boolean r7) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2.Q0(X.0RA8, com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext, boolean):X.0R9f");
    }

    public final void t0(AwemeCaptureSessionKey sessionKey, boolean z, boolean z2, Function0<Unit> function0) {
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0;
        InterfaceC700340RSj<KEY> session;
        ICaptureSessionContext sessionContext;
        InterfaceC700340RSj<KEY> session2;
        ICaptureSessionContext sessionContext2;
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordRatioComponentV2 changeSession: ");
        sb.append(sessionKey);
        sb.append(", isInitialize: ");
        sb.append(z);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        this.q = z;
        PhotoSessionCompanions photoSessionCompanionsNe0 = F0().Ne0();
        if (photoSessionCompanionsNe0 != null) {
            photoSessionCompanionsNe0.LJ = z;
        }
        if (N0() == sessionKey || (ToolsRecordFixSocialCameraChangePreview.LIZ() && sessionKey == this.A)) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Iterator<InterfaceC695550R9y> it = this.p.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(sessionKey.name());
        }
        this.A = sessionKey;
        if (function0 != null) {
            ((ArrayList) this.o).add(function0);
        }
        if (a1() && !z2 && (!z || !StudioCreateCameraSpecificationsRecord.LIZ())) {
            d1(this, new ALambdaS541S0200000_16(this, sessionKey, 52));
        } else {
            l0().switchSession(sessionKey);
            Iterator<InterfaceC695550R9y> it2 = this.p.iterator();
            while (it2.hasNext()) {
                it2.next().LIZ(sessionKey.name());
            }
        }
        if (z) {
            ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL02 = l0();
            if ((iCaptureSessionServiceL02 != null && (session2 = iCaptureSessionServiceL02.getSession()) != 0 && (sessionContext2 = session2.getSessionContext()) != null && ContextExtensionKt.LIZ(sessionContext2)) || ((iCaptureSessionServiceL0 = l0()) != null && (session = iCaptureSessionServiceL0.getSession()) != 0 && (sessionContext = session.getSessionContext()) != null && ContextExtensionKt.isRatio1_1(sessionContext))) {
                V0().show();
                if (RecordRatioUtils.LIZIZ(getShortVideoContext())) {
                    V0().LJ(RK0());
                } else {
                    V0().LIZLLL();
                }
                s0();
            }
        }
    }

    public static void k1(RecordRatioComponentV2 recordRatioComponentV2, C695360R9f c695360R9f, C695360R9f c695360R9f2, boolean z, boolean z2, Function1 function1, int i) {
        AFLambdaS371S0000000_16 aFLambdaS371S0000000_16;
        AnimType animType;
        AFLambdaS371S0000000_16 aFLambdaS371S0000000_162 = function1;
        boolean z3 = z2;
        boolean z4 = z;
        if ((i & 4) != 0) {
            z4 = true;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        if ((i & 16) != 0) {
            aFLambdaS371S0000000_162 = AFLambdaS371S0000000_16.get$arr$(221);
        }
        if ((i & 32) != 0) {
            aFLambdaS371S0000000_16 = AFLambdaS371S0000000_16.get$arr$(222);
        } else {
            aFLambdaS371S0000000_16 = null;
        }
        recordRatioComponentV2.V0().show();
        int i2 = c695360R9f.LIZIZ;
        int i3 = c695360R9f2.LIZIZ;
        if (i2 > i3) {
            animType = AnimType.SHRINK;
        } else if (i2 < i3) {
            animType = AnimType.EXPAND;
        } else {
            animType = AnimType.RADIUS_CHANGE;
        }
        recordRatioComponentV2.z = animType;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordRatioComponentV2 showRatioChangeAnim [showBlur, from, to] | [");
        sb.append(z4);
        sb.append(", ");
        sb.append(c695360R9f);
        sb.append(", ");
        sb.append(c695360R9f2);
        sb.append(']');
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        C695510R9u.LIZ = System.currentTimeMillis();
        C0RSH c0rshP0 = recordRatioComponentV2.P0();
        if (c0rshP0 != null && c0rshP0.LIZLLL()) {
            C0RSH c0rshP02 = recordRatioComponentV2.P0();
            if (c0rshP02 != null && c0rshP02.LIZ() == 2) {
                Disposable disposable = recordRatioComponentV2.M;
                if (disposable != null) {
                    disposable.dispose();
                }
                Object value = recordRatioComponentV2.K.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                PublishSubject<C695500R9t> publishSubjectO0 = recordRatioComponentV2.O0();
                final ALambdaS953S0100000_16 aLambdaS953S0100000_16 = new ALambdaS953S0100000_16(recordRatioComponentV2, 33);
                recordRatioComponentV2.M = Observable.zip((Observable) value, publishSubjectO0, new BiFunction(aLambdaS953S0100000_16) { // from class: X.0K4A
                    public final /* synthetic */ Function2 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS953S0100000_16, "function");
                        this.LIZ = aLambdaS953S0100000_16;
                    }

                    @Override // io.reactivex.functions.BiFunction
                    public final /* synthetic */ Object apply(Object obj, Object obj2) {
                        return this.LIZ.invoke(obj, obj2);
                    }
                }).filter(new C695530R9w(AFLambdaS371S0000000_16.get$arr$(219))).timeout(1000L, TimeUnit.MILLISECONDS).take(1L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new Action() { // from class: X.0R9x
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        CukaieManifest.LJFF().i("VEBlur, shrink zip onComplete ");
                    }
                }).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(recordRatioComponentV2, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), 26), new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(recordRatioComponentV2, 512), 26));
            }
            recordRatioComponentV2.V0().LJIIL(z4, new RecordRatioComponentV2$showRatioChangeAnim$3(recordRatioComponentV2), c695360R9f, c695360R9f2, new ALambdaS44S0210000_16(recordRatioComponentV2, (RecordRatioComponentV2) aFLambdaS371S0000000_162, (Function1<? super Animator, Unit>) z3, true), new ALambdaS44S0210000_16((Function1) aFLambdaS371S0000000_16, (Function1<? super Animator, Unit>) recordRatioComponentV2, (RecordRatioComponentV2) z4, true));
            return;
        }
        if (recordRatioComponentV2.P0) {
            aFLambdaS371S0000000_162.invoke(null);
            recordRatioComponentV2.B0();
            aFLambdaS371S0000000_16.invoke(null);
            recordRatioComponentV2.A0(false);
            return;
        }
        recordRatioComponentV2.V0().LJIILLIIL(z4, new RecordRatioComponentV2$showRatioChangeAnim$6(recordRatioComponentV2), c695360R9f, c695360R9f2, new ALambdaS44S0210000_16(recordRatioComponentV2, (RecordRatioComponentV2) aFLambdaS371S0000000_162, (Function1<? super Animator, Unit>) z3, true), new ALambdaS44S0210000_16(recordRatioComponentV2, (RecordRatioComponentV2) aFLambdaS371S0000000_16, (Function1<? super Animator, Unit>) z4, true));
    }
}
