package com.ss.android.ugc.aweme.shortvideo.shootmode;

import X.C01B5;
import X.C08VT;
import X.C0R1H;
import X.C1339120kqJ;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C687530QrE;
import X.C692320Qyx;
import X.C699860RQn;
import X.C701330RWe;
import X.C739390Ssg;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC682880Qjj;
import X.InterfaceC685800QoR;
import X.InterfaceC687040QqR;
import X.InterfaceC687120QqZ;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC687580QrJ;
import X.InterfaceC687590QrK;
import X.InterfaceC687600QrL;
import X.InterfaceC687610QrM;
import X.InterfaceC688630Qt0;
import X.InterfaceC688720Qt9;
import X.InterfaceC692890Qzs;
import Y.AConsumerS103S0100000_16;
import Y.AObjectS286S0100000_16;
import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabMode;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.UIAdjust;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shootmode.CameraShootModeKt;
import com.ss.android.ugc.aweme.shortvideo.DuetSwitchMainContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class NewBottomTabRootComponent extends LogicComponent<InterfaceC685800QoR> implements InterfaceC685800QoR, InterfaceC680210QfQ, C08VT<C687530QrE> {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public boolean j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f12536m;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC685800QoR
    public final int C8() {
        return t0().C8();
    }

    @Override // X.InterfaceC685800QoR
    public final void LLILZLL() {
        InterfaceC687600QrL interfaceC687600QrLU0 = u0();
        if (interfaceC687600QrLU0 != null) {
            interfaceC687600QrLU0.LLILZLL();
        }
    }

    @Override // X.InterfaceC685800QoR
    public final CameraShootMode M51() {
        return t0().d2();
    }

    @Override // X.InterfaceC685800QoR
    public final int S() {
        return C2274291DtI.LJ(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f070999);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.b.getValue(this, n[0]);
    }

    public final InterfaceC687580QrJ s0() {
        return (InterfaceC687580QrJ) this.g.getValue(this, n[6]);
    }

    public final InterfaceC687590QrK t0() {
        return (InterfaceC687590QrK) this.h.getValue(this, n[7]);
    }

    public final InterfaceC687600QrL u0() {
        return (InterfaceC687600QrL) this.i.getValue(this, n[8]);
    }

    public final InterfaceC687510QrC x0() {
        return (InterfaceC687510QrC) this.c.getValue(this, n[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.f12536m.clear();
        if (((Boolean) RecordTabShootModeSwitchStateObserverForever.LIZ.getValue()).booleanValue()) {
            x0().D11().LIZ(this);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NewBottomTabRootComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NewBottomTabRootComponent.class, "shootModeApi", "getShootModeApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(NewBottomTabRootComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(NewBottomTabRootComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(NewBottomTabRootComponent.class, "switchRootApi", "getSwitchRootApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(NewBottomTabRootComponent.class, "momentFeedEntranceApiComponent", "getMomentFeedEntranceApiComponent()Lcom/ss/android/ugc/aweme/closefriends/entrance/MomentFeedEntranceApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(NewBottomTabRootComponent.class, "newBottomTabApi", "getNewBottomTabApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabUIApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(NewBottomTabRootComponent.class, "newQuickShootTopTabApi", "getNewQuickShootTopTabApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewQuickShootTopTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(NewBottomTabRootComponent.class, "newSplitTopTabApi", "getNewSplitTopTabApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewSplitTopTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        DuetSwitchMainContext duetSwitchMainContext;
        String landingModeId;
        CameraShootMode cameraShootModeFindCameraShootModeByLabel;
        FeatureConfig featureConfig;
        super.onCreate();
        CameraShootMode cameraShootModeD2 = x0().d2();
        if (C701330RWe.LJIIZILJ(getShortVideoContext())) {
            Creation creation = getShortVideoContext().U6;
            if (creation == null || (featureConfig = creation.getFeatureConfig()) == null || !Intrinsics.areEqual(featureConfig.getInMainShoot(), Boolean.TRUE)) {
                FeatureCameraTab featureCameraTabLJIIJ = C701330RWe.LJIIJ(getShortVideoContext());
                if (featureCameraTabLJIIJ != null && (landingModeId = featureCameraTabLJIIJ.getLandingModeId()) != null && (cameraShootModeFindCameraShootModeByLabel = CameraShootModeKt.findCameraShootModeByLabel(landingModeId)) != null) {
                    s0().LLZZLLIL(0, cameraShootModeFindCameraShootModeByLabel, true);
                }
                t0().LLZZLLIL(0, cameraShootModeD2, true);
            }
        } else if (s0().k(cameraShootModeD2)) {
            s0().LLZZLLIL(0, cameraShootModeD2, true);
            t0().LLZZLLIL(0, (CameraShootMode) this.l.getValue(), true);
            InterfaceC687600QrL interfaceC687600QrLU0 = u0();
            if (interfaceC687600QrLU0 != null) {
                interfaceC687600QrLU0.LLZZLLIL(0, interfaceC687600QrLU0.getDefaultSelected(), true);
            }
        } else if (t0().k(cameraShootModeD2)) {
            s0().LLZZLLIL(0, CameraShootMode.SHOOT_MODE_SNAP, true);
            t0().LLZZLLIL(0, cameraShootModeD2, true);
            InterfaceC687600QrL interfaceC687600QrLU02 = u0();
            if (interfaceC687600QrLU02 != null) {
                interfaceC687600QrLU02.LLZZLLIL(0, interfaceC687600QrLU02.getDefaultSelected(), true);
            }
        } else {
            InterfaceC687600QrL interfaceC687600QrLU03 = u0();
            if (interfaceC687600QrLU03 != null && interfaceC687600QrLU03.k(cameraShootModeD2)) {
                s0().LLZZLLIL(0, CameraShootMode.SHOOT_MODE_SPLIT, true);
                t0().LLZZLLIL(0, (CameraShootMode) this.l.getValue(), true);
                InterfaceC687600QrL interfaceC687600QrLU04 = u0();
                if (interfaceC687600QrLU04 != null) {
                    interfaceC687600QrLU04.LLZZLLIL(0, cameraShootModeD2, true);
                }
            } else if (cameraShootModeD2 == CameraShootMode.SHOOT_MODE_COMBINE && (duetSwitchMainContext = getShortVideoContext().p4) != null && duetSwitchMainContext.a) {
                InterfaceC687600QrL interfaceC687600QrLU05 = u0();
                if (interfaceC687600QrLU05 != null) {
                    interfaceC687600QrLU05.LLZZLLIL(0, interfaceC687600QrLU05.getDefaultSelected(), true);
                }
            } else {
                this.j = true;
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("shootMode#");
                sb.append(cameraShootModeD2.getLabel());
                sb.append(" no handle");
                C1G59.LJII(c1339120kqJ, "shoot_mode", StringBuilderCache.release(sb));
            }
        }
        if (((Boolean) RecordTabShootModeSwitchStateObserverForever.LIZ.getValue()).booleanValue()) {
            x0().D11().LIZIZ(this);
        } else {
            x0().D11().observe(this, this);
        }
        Disposable disposableSubscribe = x0().jY().subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 606), 41));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.f12536m.add(disposableSubscribe);
        x0().SF().observe(this, new AObjectS286S0100000_16(this, 258));
        if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 605));
        }
        ((C0R1H) this.d.getValue(this, n[2])).Eb1().observe(this, new AObjectS286S0100000_16(this, 263));
        whenReady(this, InterfaceC682880Qjj.class, new ALambdaS900S0100000_16(this, 607));
    }

    @Override // X.InterfaceC685800QoR
    public final Triple<Integer, Integer, Integer> C6(String str) {
        return s0().C6(str);
    }

    @Override // X.InterfaceC685800QoR
    public final void LJJIIJ(boolean z) {
        s0().LJJIIJ(z);
        t0().LJJIIJ(z);
    }

    @Override // X.InterfaceC685800QoR
    public final void Ng0(boolean z) {
        InterfaceC687600QrL interfaceC687600QrLU0 = u0();
        if (interfaceC687600QrLU0 != null) {
            interfaceC687600QrLU0.LIZ(z);
        }
    }

    @Override // X.InterfaceC685800QoR
    public final void SR0(CameraShootMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        t0().zy0(mode);
    }

    @Override // X.InterfaceC685800QoR
    public final void am0(CameraShootMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        s0().LLZZLLIL(0, mode, true);
    }

    @Override // X.InterfaceC685800QoR
    public final View nj0(String str) {
        return t0().Ja(str);
    }

    @Override // X.InterfaceC685800QoR
    public final void oX(CameraShootMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        t0().LLZZLLIL(0, mode, true);
    }

    @Override // X.InterfaceC685800QoR
    public final void GT0(InterfaceC687040QqR interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        s0().j1(interceptor);
        t0().j1(interceptor);
        InterfaceC687600QrL interfaceC687600QrLU0 = u0();
        if (interfaceC687600QrLU0 != null) {
            interfaceC687600QrLU0.j1(interceptor);
        }
    }

    public NewBottomTabRootComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC687510QrC.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        C680170QfM.LIZ(diContainer, InterfaceC688720Qt9.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC687610QrM.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC687580QrJ.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC687590QrK.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC687600QrL.class);
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(915));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 646));
        s0().jD0();
        this.f12536m = new CompositeDisposable();
    }

    @Override // X.InterfaceC685800QoR
    public final void LLLLILI(int i) {
        if (i == -1) {
            s0().XX0("", null, false);
            return;
        }
        if (x0().Ul()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                return;
            }
            String uiTag = CameraShootMode.SHOOT_MODE_LIVE.getUiTag();
            String strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f117692);
            Intrinsics.checkNotNullParameter(uiTag, "uiTag");
            s0().XX0(uiTag, strLIZJ, true);
            return;
        }
        String uiTag2 = CameraShootMode.SHOOT_MODE_LIVE.getUiTag();
        String strLIZJ2 = C739390Ssg.LIZJ(R.string.__res_0x7f110e12);
        Intrinsics.checkNotNullParameter(uiTag2, "uiTag");
        s0().XX0(uiTag2, strLIZJ2, true);
    }

    @Override // X.InterfaceC685800QoR
    public final void eo(boolean z) {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        UIAdjust uiAdjust;
        FaceStickerBean currentSticker = null;
        if (x0().Oc0(null) && !C701330RWe.LJJJ(getShortVideoContext()) && getShortVideoContext().LJI().isEmpty() && !C692320Qyx.LIZ() && C2268221DjV.LIZ().LJLIIIL().LJIJJLI(getShortVideoContext()) && (((creation = getShortVideoContext().U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (uiAdjust = feature.getUiAdjust()) == null || !Intrinsics.areEqual(uiAdjust.getNeedShowQuickShootTopTab(), Boolean.FALSE)) && z)) {
            Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688630Qt0.class);
            if (interfaceC688630Qt0 != null) {
                currentSticker = interfaceC688630Qt0.getCurrentSticker();
            }
            if (!C699860RQn.LJIIJ(currentSticker)) {
                InterfaceC682880Qjj interfaceC682880Qjj = (InterfaceC682880Qjj) findReadyComponent(this, InterfaceC682880Qjj.class);
                if (interfaceC682880Qjj != null) {
                    interfaceC682880Qjj.jM0();
                }
                if (!C701330RWe.LJIIZILJ(getShortVideoContext()) || (!z0(x0().d2()))) {
                    t0().O2(true, false);
                    return;
                }
            }
        }
        t0().O2(false, false);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        CameraShootMode cameraShootMode;
        C687530QrE state = (C687530QrE) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        CameraShootMode cameraShootMode2 = state.LIZIZ;
        boolean z = true;
        if (z0(cameraShootMode2)) {
            t0().O2(false, false);
            InterfaceC687600QrL interfaceC687600QrLU0 = u0();
            if (interfaceC687600QrLU0 != null) {
                interfaceC687600QrLU0.LIZ(false);
            }
            if (state.LIZJ) {
                int i = state.LIZLLL;
                if (i != 7 && i != 8) {
                    z = false;
                }
                if (C701330RWe.LJIIZILJ(getShortVideoContext())) {
                    cameraShootMode2 = CameraShootMode.SHOOT_MODE_STORY;
                }
                s0().LLZZLLIL(state.LIZLLL, cameraShootMode2, z);
                return;
            }
            return;
        }
        if (t0().k(cameraShootMode2)) {
            t0().O2(true, false);
            if (state.LIZJ) {
                int i2 = state.LIZLLL;
                if (i2 != 7 && i2 != 8) {
                    z = false;
                }
                if (C701330RWe.LJIIZILJ(getShortVideoContext())) {
                    cameraShootMode = CameraShootMode.SHOOT_MODE_STORY;
                } else {
                    cameraShootMode = CameraShootMode.SHOOT_MODE_SNAP;
                }
                s0().LLZZLLIL(state.LIZLLL, cameraShootMode, z);
                t0().LLZZLLIL(state.LIZLLL, cameraShootMode2, z);
            }
            InterfaceC687600QrL interfaceC687600QrLU02 = u0();
            if (interfaceC687600QrLU02 == null) {
                return;
            }
            interfaceC687600QrLU02.LIZ(false);
            return;
        }
        InterfaceC687600QrL interfaceC687600QrLU03 = u0();
        if (interfaceC687600QrLU03 == null || !interfaceC687600QrLU03.k(cameraShootMode2)) {
            return;
        }
        t0().O2(false, false);
        InterfaceC687600QrL interfaceC687600QrLU04 = u0();
        if (interfaceC687600QrLU04 != null) {
            interfaceC687600QrLU04.LIZ(true);
        }
        if (!state.LIZJ) {
            return;
        }
        InterfaceC687600QrL interfaceC687600QrLU05 = u0();
        if (interfaceC687600QrLU05 != null) {
            interfaceC687600QrLU05.LLZZLLIL(state.LIZLLL, cameraShootMode2, false);
        }
        s0().LLZZLLIL(state.LIZLLL, CameraShootMode.SHOOT_MODE_SPLIT, false);
    }

    public final boolean z0(CameraShootMode cameraShootMode) {
        Object obj;
        Object next;
        CameraShootMode cameraShootModeLIZLLL;
        InterfaceC687120QqZ interfaceC687120QqZIU0;
        FeatureCameraTab featureCameraTabLJIIJ;
        List<FeatureCameraTabMode> modeList;
        List<FeatureCameraTabMode> subModeList;
        Iterator<T> it = x0().BH0().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC687120QqZ) next).LIZIZ() == cameraShootMode) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC687120QqZ interfaceC687120QqZ = (InterfaceC687120QqZ) next;
        if (interfaceC687120QqZ != null) {
            cameraShootModeLIZLLL = interfaceC687120QqZ.LIZLLL();
        } else {
            cameraShootModeLIZLLL = null;
        }
        if (cameraShootMode == CameraShootMode.SHOOT_MODE_LIVE && cameraShootModeLIZLLL == CameraShootMode.SHOOT_MODE_STORY && (C01B5.LIZ() == 1 || C01B5.LIZ() == 2)) {
            return true;
        }
        if (C701330RWe.LJIIZILJ(getShortVideoContext())) {
            if (cameraShootModeLIZLLL == null || (featureCameraTabLJIIJ = C701330RWe.LJIIJ(getShortVideoContext())) == null || (modeList = featureCameraTabLJIIJ.getModeList()) == null) {
                return false;
            }
            Iterator<T> it2 = modeList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((FeatureCameraTabMode) next2).getModeId(), cameraShootModeLIZLLL.getLabel())) {
                    obj = next2;
                    break;
                }
            }
            FeatureCameraTabMode featureCameraTabMode = (FeatureCameraTabMode) obj;
            if (featureCameraTabMode == null || (subModeList = featureCameraTabMode.getSubModeList()) == null || subModeList.size() > 1) {
                return false;
            }
            return true;
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) findReadyComponent(this, InterfaceC687510QrC.class);
        if (interfaceC687510QrC != null && (interfaceC687120QqZIU0 = interfaceC687510QrC.IU0(cameraShootMode)) != null && interfaceC687120QqZIU0.LIZJ()) {
            return false;
        }
        if (cameraShootModeLIZLLL == CameraShootMode.SHOOT_MODE_SNAP || cameraShootModeLIZLLL == CameraShootMode.SHOOT_MODE_SPLIT || cameraShootModeLIZLLL == CameraShootMode.SHOOT_MODE_STORY || cameraShootMode == CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND || cameraShootMode == CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND || cameraShootMode == CameraShootMode.SHOOT_MODE_COMBINE_180_SECOND) {
            Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688630Qt0.class);
            if ((interfaceC688630Qt0 == null || !interfaceC688630Qt0.Ph1()) && !getShortVideoContext().b.k) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc  */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC685800QoR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLIIL(boolean r8) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabRootComponent.LJJJLIIL(boolean):void");
    }

    @Override // X.InterfaceC685800QoR
    public final void Pc(int i, int i2, boolean z) {
        s0().Pc(i, i2, z);
    }

    @Override // X.InterfaceC685800QoR
    public final void Mr(View view, String str, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        s0().nq0(view, str, z);
    }

    @Override // X.InterfaceC685800QoR
    public final void lj(View view, String str, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        s0().mf1(view, str, z);
    }
}
