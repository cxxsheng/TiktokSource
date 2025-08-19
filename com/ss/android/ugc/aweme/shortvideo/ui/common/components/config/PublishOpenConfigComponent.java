package com.ss.android.ugc.aweme.shortvideo.ui.common.components.config;

import X.C1881850yxg;
import X.C1G59;
import X.C1IBU;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PublishOpenConfigComponent extends LogicComponent<C1IBU> implements C1IBU, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final PublishPageParams b;
    public final String c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12596m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12597t;
    public final Lazy u;
    public final Lazy v;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // X.C1IBU
    public final boolean Bm0() {
        return ((Boolean) this.r.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean Gk0() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean IJ() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean Jz() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean Km0() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean Q40() {
        return ((Boolean) this.f12597t.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean b40() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean be1() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean ed() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean eg1() {
        return ((Boolean) this.o.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean getCover() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean getEdit() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean getMusic() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean getSettings() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean np0() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean o80() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean y21() {
        return ((Boolean) this.q.getValue()).booleanValue();
    }

    @Override // X.C1IBU
    public final boolean zz() {
        return ((Boolean) this.f12596m.getValue()).booleanValue();
    }

    public final PagePublish s0() {
        FeatureConfig featureConfig = this.b.a.getFeatureConfig();
        if (featureConfig != null) {
            return featureConfig.getPagePublish();
        }
        return null;
    }

    public final void t0(String str) {
        C1G59.LJIILIIL(C1881850yxg.LIZIZ, str);
    }

    public PublishOpenConfigComponent(ObjectContainer diContainer, PublishPageParams pageParams) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        this.a = diContainer;
        this.b = pageParams;
        this.c = "PublishOpenConfigComponent";
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 729));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 724));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 726));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 728));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 734));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 721));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 730));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 735));
        this.f12596m = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 727));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 733));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 737));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 723));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 722));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 725));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 738));
        this.f12597t = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 731));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 732));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 736));
    }
}
