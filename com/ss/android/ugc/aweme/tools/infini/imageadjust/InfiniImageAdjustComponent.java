package com.ss.android.ugc.aweme.tools.infini.imageadjust;

import X.AbstractC2274651Dts;
import X.C0U93;
import X.C0UD2;
import X.C1317304yu;
import X.C1373070lj4;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C2182831AOg;
import X.C2274291DtI;
import X.C2276561Dwx;
import X.C503050JhM;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C761130Tme;
import X.C761230Tmo;
import X.C761400Tn5;
import X.C762070ToA;
import X.C762170ToK;
import X.C762290ToW;
import X.C762300ToX;
import X.C762410Toi;
import X.C762420Toj;
import X.C766840Tvr;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC429780GmT;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC723110SHy;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC761140Tmf;
import X.InterfaceC762350Toc;
import X.InterfaceC767530Twy;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS105S0100000_18;
import Y.AObjectS288S0100000_18;
import android.content.Context;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.ImageAdjustComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdjustData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniImageAdjustComponent extends UIStateComponent<InterfaceC723110SHy, C762300ToX, C2182831AOg> implements InterfaceC680210QfQ, InterfaceC723110SHy, C0UD2, InterfaceC1882870yzK {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13389t;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final InterfaceC756950Tfu d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public Disposable i;
    public final String j;
    public final Function0<C762300ToX> k;
    public final Function0<C2182831AOg> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13390m;
    public final Lazy n;
    public final Lazy o;
    public InterfaceC679930Qey p;
    public InterfaceC741680SwN q;
    public final int r;
    public final C694510R5y<JediUnitEvent> s;

    public static final float x0(float f) {
        if (f > 1.0f) {
            return 1.0f;
        }
        if (f < 0.0f) {
            return 0.0f;
        }
        return f;
    }

    @Override // X.C0UD2
    public final void j0() {
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C762300ToX> getDefaultStates() {
        return this.k;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C2182831AOg> getSceneActions() {
        return this.l;
    }

    @Override // X.InterfaceC723110SHy
    public final C694510R5y z40() {
        return this.s;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.e.getValue(this, f13389t[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final InfiniWindowsPreviewApi t0() {
        return (InfiniWindowsPreviewApi) this.f.getValue(this, f13389t[1]);
    }

    public final InfiniImageAdjustScene u0() {
        return (InfiniImageAdjustScene) this.f13390m.getValue();
    }

    public final int s0() {
        return this.d.LJJIJLIJ().indexOf(t0().r5());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniImageAdjustComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniImageAdjustComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniImageAdjustComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniImageAdjustComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        f13389t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void closePanel() {
        C0U93 c0u93LIZLLL;
        if (this.a.isShowing(u0())) {
            this.a.hide(u0());
        }
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = f13389t;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[3]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.ImageAdjust);
        }
        t0().rV("adjustPanel", false);
        t0().f9().removeObserver(new C1317304yu((Function1) this.o.getValue()));
        ((InterfaceC429780GmT) this.g.getValue(this, kPropertyArr[2])).zo0().LIZJ((C762290ToW) this.n.getValue());
        setState(AFLambdaS375S0000000_18.get$arr$(253));
        t0().rW(C1373070lj4.LIZIZ);
        this.q = null;
    }

    @Override // X.InterfaceC723110SHy
    public final void LJJLIIIJ() throws Resources.NotFoundException {
        Disposable disposableSubscribe;
        C0U93 c0u93LIZLLL;
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        if (!this.a.isAdded(u0())) {
            this.a.add(this.c, u0(), "InfiniImageAdjustScene");
        }
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = f13389t;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[3]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.ImageAdjust);
        }
        t0().f9().observe(this, new AObjectS288S0100000_18((Function1) this.o.getValue(), 109));
        ((InterfaceC429780GmT) this.g.getValue(this, kPropertyArr[2])).zo0().LIZIZ((C762290ToW) this.n.getValue());
        t0().mj(C1373070lj4.LIZIZ);
        t0().rV("adjustPanel", true);
        this.q = t0().r5();
        if (this.p == null) {
            Context contextRequireSceneContext = this.a.requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS40S0100000_2(this, 4269);
            this.p = CreativeStyleProgressFactory.LIZ(contextRequireSceneContext, 1600, creativeStyleProgressBuilder);
        }
        InterfaceC679930Qey interfaceC679930Qey = this.p;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.show();
        }
        InterfaceC741680SwN interfaceC741680SwN = this.q;
        Intrinsics.checkNotNull(interfaceC741680SwN);
        Observable<C503050JhM> observableObserveOn = interfaceC741680SwN.getEditor().LJIIJ().LLIIII(C2274291DtI.LJ(this), C766840Tvr.LIZ(10000, 1.0f, 3, null, PreviewFrameConfig.TaskFrom.IMAGE_ADJUST_COMPONENT, false, 40)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 674), 62), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 675), 62), new Action() { // from class: X.0ToZ
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 676), 62));
        } else {
            disposableSubscribe = null;
        }
        this.i = disposableSubscribe;
    }

    @Override // X.C0UD2
    public final void LLLIZZ(InfiniComposer composer) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        for (PackComposer packComposer : composer.getPacks()) {
            ImageAdjustComposer adjust = packComposer.getAdjust();
            if (adjust != null) {
                InfiniWindowsPreviewApi infiniWindowsPreviewApiT0 = t0();
                String uuid = packComposer.getUuid();
                if (uuid == null) {
                    uuid = "";
                }
                InterfaceC741680SwN interfaceC741680SwNWp0 = infiniWindowsPreviewApiT0.wp0(uuid);
                if (interfaceC741680SwNWp0 != null) {
                    interfaceC741680SwNWp0.getData().setAdjustData(new InfiniAdjustData(adjust.getScale(), adjust.getTransX(), adjust.getTransY(), adjust.getSelectedRatioIndex()));
                    InterfaceC732090Sgu interfaceC732090SguLJJLIIIIJ = interfaceC741680SwNWp0.getEditor().LJIIJ().LJJLIIIIJ();
                    int resultWidth = (int) adjust.getResultWidth();
                    int resultHeight = (int) adjust.getResultHeight();
                    int originWidth = ((ClipComposer) CollectionsKt___CollectionsKt.first((List) packComposer.getClips())).getOriginWidth();
                    float f = 2;
                    float f2 = (r2 - resultHeight) / f;
                    float originHeight = ((ClipComposer) CollectionsKt___CollectionsKt.first((List) packComposer.getClips())).getOriginHeight();
                    float fX0 = x0((resultHeight + f2) / originHeight);
                    float f3 = (originWidth - resultWidth) / f;
                    float f4 = originWidth;
                    float fX02 = x0((resultWidth + f3) / f4);
                    Pair<Float, Float> pair = new Pair<>(Float.valueOf(x0(f3 / f4)), Float.valueOf(x0(f2 / originHeight)));
                    Pair<Float, Float> pair2 = new Pair<>(Float.valueOf(fX02), Float.valueOf(fX0));
                    interfaceC732090SguLJJLIIIIJ.LJIIIIZZ(pair, pair2);
                    Pair pairLIZIZ = C2276561Dwx.LIZIZ(getCreationData());
                    boolean zIs9to16 = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwNWp0.getData().getOriginDataList())).is9to16();
                    Pair pair3 = TuplesKt.to(Integer.valueOf((int) ((pair2.getFirst().floatValue() - pair.getFirst().floatValue()) * ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwNWp0.getData().getOriginDataList())).getRotatedWidth())), Integer.valueOf((int) ((pair2.getSecond().floatValue() - pair.getSecond().floatValue()) * ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwNWp0.getData().getOriginDataList())).getRotatedHeight())));
                    InterfaceC761140Tmf.LIZ.getClass();
                    float fLIZ = C761130Tme.LIZ(pair3, pairLIZIZ, zIs9to16);
                    InterfaceC732090Sgu interfaceC732090SguLJJLIIIIJ2 = interfaceC741680SwNWp0.getEditor().LJIIJ().LJJLIIIIJ();
                    ClipTransformDecoration clipTransformDecorationLJIL = interfaceC732090SguLJJLIIIIJ2.LJIL();
                    boolean z = false;
                    if (clipTransformDecorationLJIL.getFitScale() != fLIZ) {
                        interfaceC732090SguLJJLIIIIJ2.LIZ(clipTransformDecorationLJIL.getScale() * (fLIZ / clipTransformDecorationLJIL.getFitScale()), fLIZ);
                    }
                    C762070ToA c762070ToA = C761400Tn5.LIZ;
                    PreviewRenderInfo previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("InfiniImageAdjustComponent.restoreComposerAdjust", C761230Tmo.LIZ(RenderBuz.IMAGE_ADJUST, RenderOp.RESTORE), new C762170ToK(pair3, pairLIZIZ, 4), z, 24), new C762420Toj(zIs9to16));
                    InterfaceC762350Toc interfaceC762350TocLJJIII = interfaceC741680SwNWp0.getEditor().LJIIJ().LJJIII();
                    PreviewRenderInfo previewInfo = interfaceC762350TocLJJIII.getPreviewInfo();
                    if (previewInfo.getOriginWidthOnSurface() != previewRenderInfoLIZ.getOriginWidthOnSurface() || previewInfo.getOriginalHeightOnSurface() != previewRenderInfoLIZ.getOriginalHeightOnSurface()) {
                        interfaceC762350TocLJJIII.LIZIZ(previewRenderInfoLIZ, false, false);
                    }
                }
            }
        }
    }

    public InfiniImageAdjustComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.e0d;
        this.d = (InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.j = "InfiniImageAdjustComponent";
        this.k = AFLambdaS316S0000000_18.get$arr$(635);
        this.l = new ALambdaS877S0100000_46(this, 990);
        this.f13390m = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 700));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 699));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 698));
        this.r = 104857600;
        this.s = new C694510R5y<>();
    }
}
