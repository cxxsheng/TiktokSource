package com.bytedance.creativex.recorder.beauty;

import X.C08VT;
import X.C0GDR;
import X.C0R23;
import X.C0RJM;
import X.C0RPA;
import X.C0RPE;
import X.C1392610mEa;
import X.C1392980mFB;
import X.C1393020mFF;
import X.C1393300mFh;
import X.C1393370mFo;
import X.C1393390mFq;
import X.C1393550mG6;
import X.C1393700mGL;
import X.C1394050mGu;
import X.C1773190w8Q;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.InterfaceC1392940mF7;
import X.InterfaceC1393240mFb;
import X.InterfaceC1393910mGg;
import X.InterfaceC1394160mH5;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC681150Qgw;
import X.InterfaceC687550QrG;
import X.InterfaceC690940Qwj;
import X.InterfaceC692890Qzs;
import X.InterfaceC699930RQu;
import Y.AObjectS166S0100000_29;
import Y.AObjectS289S0100000_29;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.recorder.beauty.RecordBeautyLogicComponent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.aweme.tools.beauty.manager.LikeSetArrayList;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class RecordBeautyLogicComponent extends LogicComponent<InterfaceC690940Qwj> implements InterfaceC680210QfQ, InterfaceC690940Qwj, InterfaceC681150Qgw {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final ObjectContainer a;
    public final boolean b;
    public final Function0<C0GDR> c;
    public final Function1<Boolean, String> d;
    public final InterfaceC1394160mH5 e;
    public final InterfaceC699930RQu f;
    public final Function0<Unit> g;
    public final RecordBeautyLogicComponent h;
    public final C680150QfK i;
    public final C680160QfL j;
    public C1393300mFh k;
    public C1393390mFq l;

    /* renamed from: m, reason: collision with root package name */
    public C0RJM f7482m;
    public final LikeSetArrayList<BeautyComposerInfo> n;
    public final MutableLiveData<Boolean> o;
    public final ComponentConfigure p;
    public int q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final List<Function1<Function0<Unit>, Boolean>> f7483t;
    public final Function1<? super Function0<Unit>, Boolean> u;
    public BeautyMetadata v;
    public final C694510R5y<C0RPE> w;
    public boolean x;
    public int y;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC690940Qwj
    public final C694510R5y ic1() {
        return this.w;
    }

    @Override // X.InterfaceC690940Qwj
    public final boolean xN0() {
        return this.s;
    }

    @Override // X.InterfaceC690940Qwj
    public final String MZ() {
        return this.p.LJJ;
    }

    @Override // X.InterfaceC690940Qwj
    public final boolean Ye1() {
        return this.p.LJIIZILJ;
    }

    @Override // X.InterfaceC690940Qwj
    public final Function2<Context, String, Unit> an() {
        return this.p.LJIILJJIL;
    }

    @Override // X.InterfaceC690940Qwj
    public final boolean fa0() {
        return this.p.LJIIL;
    }

    @Override // X.InterfaceC690940Qwj
    public final void zL0() {
        this.o.setValue(Boolean.TRUE);
    }

    @Override // X.C0RJM
    public final int LLJJL() {
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        return c0rjm.LLJJL();
    }

    @Override // X.C0RJM
    public final int LLLJIL() {
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        return c0rjm.LLLJIL();
    }

    @Override // X.C0RJM
    public final int LLLLJ() {
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        return c0rjm.LLLLJ();
    }

    @Override // X.InterfaceC690940Qwj
    public final void P() {
        z5().LJJIJIIJIL();
        z5().LJI();
    }

    @Override // X.InterfaceC690940Qwj
    public final String fM0() {
        C1393390mFq c1393390mFq = this.l;
        if (c1393390mFq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyManager");
            c1393390mFq = null;
        }
        return c1393390mFq.LIZLLL;
    }

    @Override // X.C0RJM
    public final int g() {
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        return c0rjm.g();
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.i.getValue(this, z[0]);
    }

    @Override // X.InterfaceC690940Qwj
    public final void r6() {
        z5().LJJIJIIJIL();
        z5().r6();
    }

    @Override // X.InterfaceC690940Qwj
    public final void td() {
        C1393390mFq c1393390mFq = this.l;
        if (c1393390mFq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyManager");
            c1393390mFq = null;
        }
        c1393390mFq.td();
    }

    @Override // X.InterfaceC690940Qwj
    public final InterfaceC1393240mFb z5() {
        C1393390mFq c1393390mFq = this.l;
        if (c1393390mFq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyManager");
            c1393390mFq = null;
        }
        return c1393390mFq.LIZ;
    }

    @Override // X.InterfaceC690940Qwj
    public final void CJ0() {
        C1393390mFq c1393390mFq = this.l;
        if (c1393390mFq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyManager");
            c1393390mFq = null;
        }
        c1393390mFq.LIZ.LJJJJZI(new RecordBeautyLogicComponent$updatePanelComposerData$1(this));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordBeautyLogicComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordBeautyLogicComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordBeautyLogicComponent.class, "filterApiComponent", "getFilterApiComponent()Lcom/bytedance/creativex/recorder/filter/api/FilterApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC690940Qwj
    public final void C61() {
        this.s = true;
        C1393390mFq c1393390mFq = this.l;
        if (c1393390mFq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyManager");
            c1393390mFq = null;
        }
        c1393390mFq.LIZ(this.d.invoke(this.p.LJI.invoke()), new InterfaceC1392940mF7() { // from class: X.0mGJ
            @Override // X.InterfaceC1392940mF7
            public final void onFail(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                RecordBeautyLogicComponent recordBeautyLogicComponent = this.LIZ;
                recordBeautyLogicComponent.s = false;
                recordBeautyLogicComponent.e.LIZIZ();
            }

            @Override // X.InterfaceC1392940mF7
            public final void onSuccess(List<BeautyCategory> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                RecordBeautyLogicComponent recordBeautyLogicComponent = this.LIZ;
                recordBeautyLogicComponent.s = false;
                recordBeautyLogicComponent.e.LIZIZ();
            }
        });
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        Keva keva = C1392610mEa.LIZ;
        BeautyLog.LIZ.getClass();
        BeautyLog.LIZIZ("detachBeautyManager");
        C1393390mFq c1393390mFq = null;
        BeautyLog.LIZIZ = null;
        C1393390mFq c1393390mFq2 = this.l;
        if (c1393390mFq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyManager");
        } else {
            c1393390mFq = c1393390mFq2;
        }
        c1393390mFq.LIZ.release();
        super.onDestroy();
    }

    @Override // X.InterfaceC690940Qwj
    public final BeautyMetadata Sd() {
        int i;
        ComponentConfigure componentConfigure = this.p;
        if (componentConfigure.LJIILIIL) {
            return new BeautyMetadata();
        }
        C1393300mFh c1393300mFh = null;
        if (componentConfigure.LIZJ.invoke().booleanValue() && ((i = this.y) == 0 || (!this.p.LJIIL && i == -1))) {
            C1393300mFh c1393300mFh2 = this.k;
            if (c1393300mFh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("beautyPresenter");
            } else {
                c1393300mFh = c1393300mFh2;
            }
            BeautyMetadata beautyMetadataLIZLLL = c1393300mFh.LIZLLL();
            beautyMetadataLIZLLL.setBeautyId("");
            beautyMetadataLIZLLL.setBeautyName("");
            beautyMetadataLIZLLL.setBeautyRes("");
            beautyMetadataLIZLLL.setBeautyStrength("");
            beautyMetadataLIZLLL.setBeautyValid("");
            this.v = beautyMetadataLIZLLL;
            return beautyMetadataLIZLLL;
        }
        C1393300mFh c1393300mFh3 = this.k;
        if (c1393300mFh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyPresenter");
        } else {
            c1393300mFh = c1393300mFh3;
        }
        BeautyMetadata beautyMetadataLIZLLL2 = c1393300mFh.LIZLLL();
        this.v = beautyMetadataLIZLLL2;
        Intrinsics.checkNotNullExpressionValue(beautyMetadataLIZLLL2, "also(...)");
        return beautyMetadataLIZLLL2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0() {
        Boolean bool = (Boolean) getCameraApiComponent().oS0().getValue();
        Boolean value = this.o.getValue();
        if (bool != null && bool.booleanValue() && value != null && value.booleanValue()) {
            C1393300mFh c1393300mFh = this.k;
            if (c1393300mFh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("beautyPresenter");
                c1393300mFh = null;
            }
            if (!this.b) {
                c1393300mFh.getClass();
                return;
            }
            if (!c1393300mFh.LIZIZ.LJ()) {
                return;
            }
            if (!c1393300mFh.LIZLLL) {
                c1393300mFh.LIZIZ.LJFF(false, BeautyCategoryGender.CUR);
                c1393300mFh.LJIIIIZZ = this;
                if (c1393300mFh.LIZIZ.LJ()) {
                    c1393300mFh.LIZIZ.getInitComposerNodes().safeObserve(this, new AObjectS166S0100000_29(c1393300mFh, 29));
                    c1393300mFh.LIZIZ.getDownloadedNodes().safeObserve(this, new AObjectS166S0100000_29(c1393300mFh, 28));
                }
                c1393300mFh.LIZLLL = true;
                return;
            }
            c1393300mFh.LIZIZ.td();
        }
    }

    public static class ComponentConfigure {
        public Function0<String> LIZ;
        public Function0<String> LIZIZ;
        public final Function0<Boolean> LIZJ;
        public final Function0<Boolean> LIZLLL;
        public Function0<Integer> LJ;
        public Function0<Integer> LJFF;
        public Function0<Boolean> LJI;
        public Function0<Boolean> LJII;
        public Function0<Float> LJIIIIZZ;
        public Function0<Float> LJIIIZ;
        public Function1<? super BeautyMetadata, ? extends Serializable> LJIIJ;
        public Function0<Float> LJIIJJI;
        public boolean LJIIL;
        public boolean LJIILIIL;
        public Function2<? super Context, ? super String, Unit> LJIILJJIL;
        public final boolean LJIILL;
        public final C1393020mFF LJIILLIIL;
        public boolean LJIIZILJ;
        public boolean LJIJ;
        public boolean LJIJI;
        public int LJIJJ;
        public boolean LJIJJLI;
        public boolean LJIL;
        public String LJJ;
        public final String LJJI;
        public C1394050mGu LJJIFFI;

        public ComponentConfigure() {
            AFLambdaS323S0000000_25.get$arr$(79);
            this.LIZ = AFLambdaS327S0000000_29.get$arr$(131);
            this.LIZIZ = AFLambdaS327S0000000_29.get$arr$(130);
            this.LIZJ = AFLambdaS327S0000000_29.get$arr$(129);
            this.LIZLLL = AFLambdaS327S0000000_29.get$arr$(NitaOptAB.OPEN_ALL);
            this.LJ = AFLambdaS323S0000000_25.get$arr$(78);
            this.LJFF = AFLambdaS323S0000000_25.get$arr$(80);
            this.LJI = AFLambdaS327S0000000_29.get$arr$(128);
            AFLambdaS327S0000000_29.get$arr$(133);
            AFLambdaS327S0000000_29.get$arr$(126);
            this.LJII = AFLambdaS327S0000000_29.get$arr$(132);
            this.LJIIIIZZ = AFLambdaS317S0000000_19.get$arr$(118);
            this.LJIIIZ = AFLambdaS317S0000000_19.get$arr$(119);
            this.LJIIJJI = AFLambdaS317S0000000_19.get$arr$(117);
            this.LJIILL = true;
            this.LJIILLIIL = new C1393020mFF("");
            this.LJJ = "";
            this.LJJI = "record";
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [X.0RfI] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300QyvLu;
        C694510R5y c694510R5yIM0;
        super.onCreate();
        BeautyLog beautyLog = BeautyLog.LIZ;
        InterfaceC1393910mGg interfaceC1393910mGg = new InterfaceC1393910mGg() { // from class: X.0mGD
            @Override // X.InterfaceC1393910mGg
            public final void LIZ(Throwable th) {
                InterfaceC699930RQu interfaceC699930RQu = this.LIZ.f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BeautyLog");
                sb.append(':');
                sb.append(th);
                interfaceC699930RQu.e(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1393910mGg
            public final void d(String str) {
                InterfaceC699930RQu interfaceC699930RQu = this.LIZ.f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BeautyLog");
                sb.append(':');
                sb.append(str);
                interfaceC699930RQu.d(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1393910mGg
            public final void e(String str) {
                InterfaceC699930RQu interfaceC699930RQu = this.LIZ.f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BeautyLog");
                sb.append(':');
                sb.append(str);
                interfaceC699930RQu.e(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1393910mGg
            public final void i(String str) {
                InterfaceC699930RQu interfaceC699930RQu = this.LIZ.f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BeautyLog");
                sb.append(':');
                sb.append(str);
                interfaceC699930RQu.i(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1393910mGg
            public final void w(String str) {
                InterfaceC699930RQu interfaceC699930RQu = this.LIZ.f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BeautyLog");
                sb.append(':');
                sb.append(str);
                interfaceC699930RQu.w(StringBuilderCache.release(sb));
            }
        };
        beautyLog.getClass();
        BeautyLog.LIZIZ = interfaceC1393910mGg;
        Function0<Unit> function0 = this.g;
        if (function0 != null) {
            function0.invoke();
        }
        BeautyFilterConfig beautyFilterConfig = new BeautyFilterConfig(this.p.LJ.invoke().intValue(), "", this.p.LJI.invoke().booleanValue());
        beautyFilterConfig.setPrimaryBeautyPanelEnable(this.p.LJIIZILJ);
        beautyFilterConfig.setBeautyMobAddConfig(this.p.LJIJ);
        beautyFilterConfig.setBeautyMainSwitchConfig(this.p.LJIJI);
        beautyFilterConfig.setBeautyOptimizeEffectChange(this.p.LJIJJ);
        beautyFilterConfig.setBeautyDownloadToThread(this.p.LJIL);
        beautyFilterConfig.setBeautyEffectOptimize(this.p.LJIJJLI);
        beautyFilterConfig.setULike2ComposerTagValueConvert(true);
        beautyFilterConfig.setConvertKey(true);
        beautyFilterConfig.setItemShape(this.p.LJFF.invoke().intValue());
        this.p.getClass();
        beautyFilterConfig.setGetChildrenInitBeautyValueVBlock(null);
        boolean zBooleanValue = this.p.LIZJ.invoke().booleanValue();
        C1392980mFB c1392980mFB = new C1392980mFB();
        c1392980mFB.LIZ = new C1393700mGL(C2274291DtI.LJFF(this), this.p.LIZ.invoke(), this.p.LIZIZ.invoke(), this.p.LJ.invoke().intValue(), zBooleanValue).LJFF;
        beautyFilterConfig.setDataConfig(c1392980mFB);
        beautyFilterConfig.setUpdateComposerNodesInterceptor(this.u);
        this.p.getClass();
        ComponentConfigure componentConfigure = this.p;
        String str = componentConfigure.LJJI;
        C1393020mFF c1393020mFF = componentConfigure.LJIILLIIL;
        if (!componentConfigure.LIZLLL.invoke().booleanValue()) {
            c1393020mFF.LJFF(true);
        }
        this.l = C1393370mFo.LIZ(str, beautyFilterConfig, c1393020mFF, this.c);
        this.e.LIZ();
        C61();
        final IEffectController effectController = getCameraApiComponent().l0().getEffectController();
        Intrinsics.checkNotNullParameter(effectController, "effectController");
        ?? r5 = new C0RJM(effectController) { // from class: X.0RfI
            public final IEffectController a;

            @Override // X.C0RJM
            public final void LJJLJ(boolean z2) {
            }

            @Override // X.C0RJM
            public final void LJJZZI(boolean z2) {
            }

            @Override // X.C0RJM
            public final void LJLZ(boolean z2) {
            }

            @Override // X.C0RJM
            public final int LLJJL() {
                return 0;
            }

            @Override // X.C0RJM
            public final int LLLJIL() {
                return 0;
            }

            @Override // X.C0RJM
            public final int LLLLJ() {
                return 0;
            }

            @Override // X.C0RJM
            public final void M(boolean z2) {
            }

            @Override // X.C0RJM
            public final int g() {
                return 0;
            }

            @Override // X.C0RJM
            public final void p(boolean z2) {
            }

            {
                Intrinsics.checkNotNullParameter(effectController, "effectController");
                this.a = effectController;
            }

            @Override // X.C0RJM
            public final void LJFF(List nodes) {
                Intrinsics.checkNotNullParameter(nodes, "nodes");
                this.a.batchAddNodes(C705630RfK.LIZ(nodes), 10000);
            }

            @Override // X.C0RJM
            public final void LJJJI(List nodes) {
                Intrinsics.checkNotNullParameter(nodes, "nodes");
                this.a.setNodesByType(C705630RfK.LIZ(nodes), 10000);
            }

            @Override // X.C0RJM
            public final void LLLLLLLLL(List newNodes) {
                Intrinsics.checkNotNullParameter(newNodes, "newNodes");
                this.a.replaceNodesByType(C705630RfK.LIZ(newNodes), 10000);
            }

            @Override // X.C0RJM
            public final void LLLLLZL(List nodes) {
                Intrinsics.checkNotNullParameter(nodes, "nodes");
                this.a.forceResetNodes(C705630RfK.LIZ(nodes), 10000);
            }

            @Override // X.C0RJM
            public final void LJ(List oldNodes, List newNodes) {
                Intrinsics.checkNotNullParameter(oldNodes, "oldNodes");
                Intrinsics.checkNotNullParameter(newNodes, "newNodes");
                this.a.replaceNodes(C705630RfK.LIZ(oldNodes), C705630RfK.LIZ(newNodes), 10000);
            }

            @Override // X.C0RJM
            public final int[] checkComposerNodeExclusion(String nodePath, String nodeKey) {
                Intrinsics.checkNotNullParameter(nodePath, "nodePath");
                Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
                return this.a.checkComposerNodeExclusion(nodePath, nodeKey);
            }

            @Override // X.C0RJM
            public final void updateComposerNode(String path, String nodeTag, float f) {
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
                InterfaceC1773750w9K interfaceC1773750w9KBeginComposerTransition = this.a.beginComposerTransition();
                interfaceC1773750w9KBeginComposerTransition.LIZIZ(f, 10000, path, nodeTag);
                interfaceC1773750w9KBeginComposerTransition.commit();
            }
        };
        C0R23 c0r23 = (C0R23) this.j.getValue(this, z[2]);
        C1393390mFq beautyManager = this.l;
        if (beautyManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyManager");
            beautyManager = null;
        }
        InterfaceC699930RQu interfaceC699930RQu = this.f;
        this.p.getClass();
        boolean beautySwitchStatus = beautyFilterConfig.getBeautySwitchStatus();
        Intrinsics.checkNotNullParameter(beautyManager, "beautyManager");
        this.k = new C1393300mFh(r5, c0r23, beautyManager, this, interfaceC699930RQu, beautySwitchStatus);
        z5().LJJIJLIJ(this.p.LJJIFFI);
        C1393300mFh c1393300mFh = this.k;
        if (c1393300mFh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyPresenter");
            c1393300mFh = null;
        }
        C0RJM c0rjm = c1393300mFh.LIZ;
        Intrinsics.checkNotNullExpressionValue(c0rjm, "getBeautyModule(...)");
        this.f7482m = c0rjm;
        Keva keva = C1392610mEa.LIZ;
        C1393390mFq manager = this.l;
        if (manager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyManager");
            manager = null;
        }
        Intrinsics.checkNotNullParameter(manager, "manager");
        BeautyLog.LIZIZ("attachBeautyManager");
        Keva keva2 = C1392610mEa.LIZ;
        getCameraApiComponent().oS0().observe(this, new AObjectS289S0100000_29(this, 0));
        this.o.observe(this, new AObjectS166S0100000_29(this, 27));
        getCameraApiComponent().rK0().observe(this, new AObjectS289S0100000_29(this, 1));
        if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 19));
        }
        getCameraApiComponent().vJ().observe(this, new AObjectS289S0100000_29(this, 2));
        C0R23 c0r232 = (C0R23) this.a.LJIILIIL(null, C0R23.class);
        if (c0r232 != null && (c694510R5yIM0 = c0r232.iM0()) != null) {
            c694510R5yIM0.observe(this, new C08VT() { // from class: X.0R20
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C0R29 c0r29 = (C0R29) obj;
                    C0R72 c0r72 = c0r29.LIZIZ;
                    Intrinsics.checkNotNullParameter(c0r72, "<this>");
                    if (Intrinsics.areEqual(c0r72.LIZ, "build_in")) {
                        C0SYF.LJII(c0r29.LIZ, c0r29.LIZIZ.LIZIZ.LJIIL());
                    }
                }
            });
        }
        C0R23 c0r233 = (C0R23) this.a.LJIILIIL(null, C0R23.class);
        if (c0r233 != null && (c692300QyvLu = c0r233.Lu()) != null) {
            c692300QyvLu.observe(this, new AObjectS289S0100000_29(this, 3));
        }
    }

    @Override // X.C0RJM
    public final void LJJLJ(boolean z2) {
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        c0rjm.LJJLJ(z2);
    }

    @Override // X.C0RJM
    public final void LJJZZI(boolean z2) {
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        c0rjm.LJJZZI(z2);
    }

    @Override // X.C0RJM
    public final void LJLZ(boolean z2) {
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        c0rjm.LJLZ(z2);
    }

    @Override // X.InterfaceC690940Qwj
    public final BeautyMetadata g01(boolean z2) {
        BeautyMetadata beautyMetadata = this.v;
        if (beautyMetadata != null && z2) {
            return beautyMetadata;
        }
        return Sd();
    }

    @Override // X.C0RJM
    public final void p(boolean z2) {
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        c0rjm.p(z2);
    }

    @Override // X.C0RJM
    public final void LJFF(List nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        c0rjm.LJFF(nodes);
    }

    @Override // X.C0RJM
    public final void LJJJI(List nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        c0rjm.LJJJI(nodes);
    }

    @Override // X.C0RJM
    public final void LLLLLLLLL(List newNodes) {
        Intrinsics.checkNotNullParameter(newNodes, "newNodes");
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        c0rjm.LLLLLLLLL(newNodes);
    }

    @Override // X.C0RJM
    public final void LLLLLZL(List nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        c0rjm.LLLLLZL(nodes);
    }

    @Override // X.C0RJM
    public final void M(boolean z2) {
        if (z2) {
            LJJJI(C1393550mG6.LIZ(z5().LJIIIZ()));
        } else {
            LJJJI(this.n);
        }
    }

    @Override // X.InterfaceC690940Qwj
    public final void VZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C1393390mFq c1393390mFq = this.l;
        if (c1393390mFq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyManager");
            c1393390mFq = null;
        }
        c1393390mFq.getClass();
        c1393390mFq.LIZLLL = value;
    }

    @Override // X.InterfaceC690940Qwj
    public final void mX0(boolean z2) {
        getCameraApiComponent().vD0().G = z2;
        z5().LJJJIL(z2);
        this.y = z2 ? 1 : 0;
        C1393300mFh c1393300mFh = this.k;
        if (c1393300mFh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyPresenter");
            c1393300mFh = null;
        }
        c1393300mFh.LIZIZ(false);
    }

    @Override // X.C0RJM
    public final void LJ(List oldNodes, List newNodes) {
        Intrinsics.checkNotNullParameter(oldNodes, "oldNodes");
        Intrinsics.checkNotNullParameter(newNodes, "newNodes");
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        c0rjm.LJ(oldNodes, newNodes);
    }

    @Override // X.C0RJM
    public final int[] checkComposerNodeExclusion(String nodePath, String nodeKey) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        return c0rjm.checkComposerNodeExclusion(nodePath, nodeKey);
    }

    @Override // X.InterfaceC690940Qwj
    public final void xg0(boolean z2, boolean z3) {
        int i;
        int i2;
        Object objLJII = this.a.LJII(null, FragmentActivity.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        Context context = (Context) objLJII;
        if (this.p.LJIILL) {
            if (z3) {
                C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                if (z2) {
                    i2 = R.string.__res_0x7f1115f9;
                } else {
                    i2 = R.string.__res_0x7f1115f8;
                }
                c1773190w8Q.getClass();
                new CukaieToast(context, context.getString(i2), 0, 3).LIZ();
            } else {
                C1773190w8Q c1773190w8Q2 = CukaieToast.LJ;
                if (z2) {
                    i = R.string.__res_0x7f110cff;
                } else {
                    i = R.string.__res_0x7f110cf6;
                }
                c1773190w8Q2.getClass();
                new CukaieToast(context, context.getString(i), 0, 3).LIZ();
            }
        }
        if (z2) {
            mX0(true);
        } else {
            mX0(false);
        }
        this.w.LJI(new C0RPA(z2));
    }

    @Override // X.C0RJM
    public final void updateComposerNode(String path, String nodeTag, float f) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        C0RJM c0rjm = this.f7482m;
        if (c0rjm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beautyModule");
            c0rjm = null;
        }
        c0rjm.updateComposerNode(path, nodeTag, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecordBeautyLogicComponent(ObjectContainer diContainer, boolean z2, Function0<? extends C0GDR> epProvider, Function1<? super Boolean, String> defaultPanel, InterfaceC1394160mH5 logicStore, InterfaceC699930RQu logger, Function0<Unit> function0, Function1<? super ComponentConfigure, Unit> function1) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(epProvider, "epProvider");
        Intrinsics.checkNotNullParameter(defaultPanel, "defaultPanel");
        Intrinsics.checkNotNullParameter(logicStore, "logicStore");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = diContainer;
        this.b = z2;
        this.c = epProvider;
        this.d = defaultPanel;
        this.e = logicStore;
        this.f = logger;
        this.g = function0;
        this.h = this;
        this.i = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.j = C680170QfM.LIZIZ(diContainer, C0R23.class);
        this.n = new LikeSetArrayList<>();
        this.o = new MutableLiveData<>();
        ComponentConfigure componentConfigure = new ComponentConfigure();
        this.p = componentConfigure;
        if (function1 != null) {
            function1.invoke(componentConfigure);
        }
        this.f7483t = new ArrayList();
        this.u = new ALambdaS907S0100000_23(this, 11);
        this.w = new C694510R5y<>();
        this.y = -1;
    }
}
