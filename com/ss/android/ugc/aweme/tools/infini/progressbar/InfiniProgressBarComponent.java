package com.ss.android.ugc.aweme.tools.infini.progressbar;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.AbstractC2401761ItP;
import X.AbstractC769270Tzm;
import X.AbstractC769320Tzr;
import X.C0SM6;
import X.C0U93;
import X.C0UC9;
import X.C0UCH;
import X.C0UD0;
import X.C1373490ljk;
import X.C1374350ll8;
import X.C1374370llA;
import X.C423810Gcq;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C741210Svc;
import X.C741260Svh;
import X.C760300TlJ;
import X.C761940Tnx;
import X.C768780Tyz;
import X.C769330Tzs;
import X.InterfaceC1374360ll9;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import X.InterfaceC731710SgI;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS0S0001001_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class InfiniProgressBarComponent extends UIStateComponent<InfiniProgressBarApi, C1374370llA, C1374350ll8> implements InterfaceC680210QfQ, InfiniProgressBarApi, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] B;
    public final Lazy A;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final boolean d;
    public final InfiniProjectData e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public AbstractC769320Tzr j;
    public final C680160QfL k;
    public InterfaceC1374360ll9 l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13449m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final MutableLiveData<AbstractC769320Tzr> p;
    public final MutableLiveData<AbstractC769270Tzm> q;
    public final DistinctMutableLiveState<Boolean> r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<C1374370llA> f13450t;
    public final Function0<C1374350ll8> u;
    public final List<InfiniProgressBarApi.InterceptReason> v;
    public final Lazy w;
    public boolean x;
    public float y;
    public final C679470QeE z;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.z;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1374370llA> getDefaultStates() {
        return this.f13450t;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.s;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1374350ll8> getSceneActions() {
        return this.u;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi
    public final MutableLiveData j91() {
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi
    public final MutableLiveData me1() {
        return this.p;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi
    public final void hide() {
        this.x = false;
        s0();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi
    public final void show() {
        this.x = true;
        t0();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi
    public final void aA0() {
        setState(new ALambdaS913S0100000_29(this, 979));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi
    public final void dP0() {
        setState(AFLambdaS387S0000000_29.get$arr$(338));
    }

    public final CreationData getCreationData() {
        return (CreationData) this.g.getValue(this, B[1]);
    }

    public final InfiniWindowsPreviewApi u0() {
        return (InfiniWindowsPreviewApi) this.h.getValue(this, B[2]);
    }

    public final InfiniProgressBarScene x0() {
        return (InfiniProgressBarScene) this.w.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.d) {
            z0();
            InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.f13449m.getValue(this, B[5]);
            if (interfaceC767530Twy != null) {
                interfaceC767530Twy.SE0(new C1373490ljk(this, this, this.x));
            }
        }
        if (this.b.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.b, InfiniWindowsPreviewApi.class, new ALambdaS913S0100000_29(this, 976));
        }
    }

    public final void s0() {
        if (!((ArrayList) this.v).isEmpty()) {
            C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hide progressBar is intercepted by ");
            sb.append(this.v);
            ToolsLogUtil.d(c761940Tnx, StringBuilderCache.release(sb));
            return;
        }
        if (this.a.isAdded(x0()) && this.a.isShowing(x0())) {
            this.a.hide(x0());
        }
        InfiniGesturesApi infiniGesturesApi = (InfiniGesturesApi) this.k.getValue(this, B[4]);
        if (infiniGesturesApi != null) {
            infiniGesturesApi.wd1((C741260Svh) this.A.getValue());
        }
        this.r.LJFF(Boolean.FALSE);
    }

    public final void t0() throws Resources.NotFoundException {
        if (!this.a.isAdded(x0())) {
            this.a.add(this.c, x0(), "InfiniProgressBarScene");
        } else if (!this.a.isShowing(x0())) {
            this.a.show(x0());
        }
        InfiniGesturesApi infiniGesturesApi = (InfiniGesturesApi) this.k.getValue(this, B[4]);
        if (infiniGesturesApi != null) {
            infiniGesturesApi.NG((C741260Svh) this.A.getValue());
        }
        this.r.LJFF(Boolean.TRUE);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniProgressBarComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniProgressBarComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniProgressBarComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniProgressBarComponent.class, "musicBeatLogicApi", "getMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniProgressBarComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniProgressBarComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniProgressBarComponent.class, "infiniImageTemplateApi", "getInfiniImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniProgressBarComponent.class, "infiniOpenConfigApi", "getInfiniOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public final boolean D0() {
        C0U93 c0u93LIZIZ;
        List<C1373490ljk> listLIZIZ;
        if (this.e.getPackData().size() != 1) {
            InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.f13449m.getValue(this, B[5]);
            if (interfaceC767530Twy != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530Twy)) != null && (listLIZIZ = c0u93LIZIZ.LIZIZ()) != null && (!(listLIZIZ instanceof Collection) || !listLIZIZ.isEmpty())) {
                for (C1373490ljk c1373490ljk : listLIZIZ) {
                    if (c1373490ljk.LIZJ && (c1373490ljk.LIZ instanceof C0UCH)) {
                        return true;
                    }
                }
            }
            C0UC9 c0uc9 = (C0UC9) findReadyComponent(this, C0UD0.class);
            if (c0uc9 == null || !c0uc9.LJJII()) {
                List<InfiniPackData> packData = getCreationData().getEditorData().getPackData();
                if ((packData instanceof Collection) && packData.isEmpty()) {
                    return false;
                }
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    if (C760300TlJ.LIZIZ((InfiniPackData) it.next())) {
                        return true;
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z0() {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarComponent.z0():void");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi
    public final void Lb(AbstractC769320Tzr progressScene) {
        Intrinsics.checkNotNullParameter(progressScene, "progressScene");
        this.p.setValue(progressScene);
        this.j = progressScene;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi
    public final void SI(AbstractC769270Tzm mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.q.setValue(mode);
        setState(new ALambdaS913S0100000_29(mode, 982));
    }

    public final class ProgressBarMoveGesture extends C741260Svh {
        public float LIZJ;
        public float LIZLLL;
        public boolean LJ;
        public final Lazy LJFF;
        public final int LJI;
        public final int LJII;
        public float LJIIIIZZ;
        public int LJIIIZ;
        public Float LJIIJ;

        public ProgressBarMoveGesture() {
            this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(InfiniProgressBarComponent.this, 1017));
            int iLIZ = C423810Gcq.LIZ(12.0d);
            this.LJI = iLIZ;
            this.LJII = C423810Gcq.LIZ(43.0d);
            this.LJIIIIZZ = 1.0f;
            this.LJIIIZ = iLIZ;
        }

        @Override // X.C741260Svh
        public final boolean LIZIZ(C741210Svc event) {
            float fFloatValue;
            Intrinsics.checkNotNullParameter(event, "event");
            Float fValueOf = this.LJIIJ;
            if (fValueOf == null) {
                if (this.LIZ != null) {
                    fValueOf = Float.valueOf(r0.getWidth() * this.LJIIIIZZ);
                    this.LJIIJ = Float.valueOf(fValueOf.floatValue());
                    fFloatValue = fValueOf.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
            } else {
                fFloatValue = fValueOf.floatValue();
            }
            int i = event.LIZIZ;
            boolean z = false;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 && this.LJ) {
                        float fAbs = Math.abs(event.LIZJ - this.LIZJ);
                        if (Math.abs(event.LIZLLL - this.LIZLLL) > ((Number) this.LJFF.getValue()).intValue() || fAbs > ((Number) this.LJFF.getValue()).intValue()) {
                            this.LJ = false;
                        }
                        this.LIZJ = event.LIZJ;
                        this.LIZLLL = event.LIZLLL;
                    }
                } else if (this.LJ) {
                    List<InterfaceC741680SwN> listLJJIJLIJ = InfiniProgressBarComponent.this.u0().Ae().LJJIJLIJ();
                    InfiniProgressBarComponent.this.A0(listLJJIJLIJ.indexOf(InfiniProgressBarComponent.this.u0().r5()), (int) ((event.LIZJ - this.LJIIIZ) / ((fFloatValue - (r1 * 2)) / listLJJIJLIJ.size())));
                }
            } else {
                float f = event.LIZLLL;
                if (f > 0.0f && f < this.LJII) {
                    float f2 = event.LIZJ;
                    float f3 = this.LJIIIZ;
                    if (f2 > f3 && f2 < fFloatValue - f3) {
                        z = true;
                    }
                }
                this.LJ = z;
                this.LIZJ = event.LIZJ;
                this.LIZLLL = f;
            }
            return this.LJ;
        }
    }

    public final void B0(Pair<Integer, Float> pair) {
        if ((CreationReviewerExtKt.LLLLZLLIL(getCreationData()) || !u0().isPlaying()) && !CreationReviewerExtKt.LLLZ(getCreationData())) {
            InterfaceC1374360ll9 interfaceC1374360ll9 = this.l;
            if (interfaceC1374360ll9 != null) {
                interfaceC1374360ll9.onProgress(pair.getFirst().intValue(), 1.0f);
                return;
            }
            return;
        }
        InterfaceC1374360ll9 interfaceC1374360ll92 = this.l;
        if (interfaceC1374360ll92 == null) {
            return;
        }
        interfaceC1374360ll92.onProgress(pair.getFirst().intValue(), pair.getSecond().floatValue());
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        s0();
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == UIAreaManagerReason.FirstActive) {
            if (!this.d) {
                z0();
                return true;
            }
            return true;
        }
        if (!this.x) {
            return true;
        }
        t0();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi
    public final void qc1(boolean z, InfiniProgressBarApi.InterceptReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (z) {
            ((ArrayList) this.v).add(reason);
        } else {
            ((ArrayList) this.v).remove(reason);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi
    public final void xg1(float f, int i) {
        Float fValueOf;
        ProgressBarMoveGesture progressBarMoveGesture = (ProgressBarMoveGesture) this.A.getValue();
        progressBarMoveGesture.LJIIIIZZ = f;
        progressBarMoveGesture.LJIIIZ = (int) (progressBarMoveGesture.LJI * f);
        if (progressBarMoveGesture.LIZ != null) {
            fValueOf = Float.valueOf(r0.getWidth() * f);
        } else {
            fValueOf = null;
        }
        progressBarMoveGesture.LJIIJ = fValueOf;
        setState(new ALambdaS0S0001001_29(f, i, 1));
    }

    public final void A0(int i, int i2) {
        int i3;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        if (CreationReviewerExtKt.LLLZ(getCreationData())) {
            return;
        }
        if (i2 < i) {
            int i4 = i - 1;
            if (i4 >= 0) {
                InfiniWindowsPreviewApi infiniWindowsPreviewApiU0 = u0();
                InterfaceC741680SwN interfaceC741680SwN = u0().Ae().LJJIJLIJ().get(i4);
                InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.PROGRESS_BAR_CLICK;
                Pair<AbstractC2401761ItP, Boolean> value = infiniWindowsPreviewApiU0.R9().getValue();
                if (value != null) {
                    zBooleanValue2 = value.getSecond().booleanValue();
                } else {
                    zBooleanValue2 = true;
                }
                infiniWindowsPreviewApiU0.j70(interfaceC741680SwN, true, true, zBooleanValue2, false, false, null, packFrom);
                return;
            }
            return;
        }
        if (i2 <= i || (i3 = i + 1) >= u0().Ae().LJJIJLIJ().size()) {
            return;
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiU02 = u0();
        InterfaceC741680SwN interfaceC741680SwN2 = u0().Ae().LJJIJLIJ().get(i3);
        InfiniWindowsPreviewApi.PackFrom packFrom2 = InfiniWindowsPreviewApi.PackFrom.PROGRESS_BAR_CLICK;
        Pair<AbstractC2401761ItP, Boolean> value2 = infiniWindowsPreviewApiU02.R9().getValue();
        if (value2 != null) {
            zBooleanValue = value2.getSecond().booleanValue();
        } else {
            zBooleanValue = true;
        }
        infiniWindowsPreviewApiU02.j70(interfaceC741680SwN2, true, true, zBooleanValue, false, false, null, packFrom2);
    }

    public InfiniProgressBarComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.e1s;
        this.d = z;
        this.e = ((InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class)).getData();
        this.f = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.j = C769330Tzs.LIZ;
        this.k = C680170QfM.LIZIZ(diContainer, InfiniGesturesApi.class);
        this.f13449m = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC729650Scy.class);
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new DistinctMutableLiveState<>(Boolean.FALSE);
        this.s = "InfiniProgressBarComponent";
        this.f13450t = new ALambdaS860S0100000_29(this, 1018);
        this.u = new ALambdaS860S0100000_29(this, 1021);
        this.v = new ArrayList();
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1020));
        this.x = true;
        this.z = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.ENABLE, AreaPriority.DEFAULT);
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1019));
    }
}
