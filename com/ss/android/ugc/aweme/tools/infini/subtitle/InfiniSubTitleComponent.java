package com.ss.android.ugc.aweme.tools.infini.subtitle;

import X.AbstractC2274651Dts;
import X.C0SG4;
import X.C0SZ4;
import X.C1029120cmJ;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.C689040Qtf;
import X.C692300Qyv;
import X.C694510R5y;
import X.C705340Rer;
import X.C719590S4k;
import X.C727670SZm;
import X.InterfaceC1882870yzK;
import X.InterfaceC719570S4i;
import X.InterfaceC719580S4j;
import X.InterfaceC719600S4l;
import X.InterfaceC719610S4m;
import X.InterfaceC730710Seg;
import Y.AObjectS287S0100000_17;
import androidx.lifecycle.LiveData;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniSubTitleComponent extends UIGroupLogicComponent<InfiniSubtitleApi> implements InfiniSubtitleApi, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] y;
    public final AbstractC2274651Dts j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13492m;
    public final C680150QfK n;
    public final int o;
    public AbstractC2274651Dts p;
    public boolean q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13493t;
    public final Lazy u;
    public InterfaceC719600S4l v;
    public final String w;
    public final C694510R5y<C727670SZm> x;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.o;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.w;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final void Aa() {
        InterfaceC719610S4m interfaceC719610S4m = (InterfaceC719610S4m) this.u.getValue();
        if (interfaceC719610S4m != null) {
            interfaceC719610S4m.Aa();
        }
    }

    public final InterfaceC719580S4j D0() {
        return (InterfaceC719580S4j) this.r.getValue();
    }

    public final InterfaceC719570S4i E0() {
        return (InterfaceC719570S4i) this.s.getValue();
    }

    public final InfiniWindowsPreviewApi F0() {
        return (InfiniWindowsPreviewApi) this.k.getValue(this, y[0]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final void Vb() {
        InterfaceC719580S4j interfaceC719580S4jD0 = D0();
        if (interfaceC719580S4jD0 != null) {
            interfaceC719580S4jD0.Vb();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final boolean F7() {
        InterfaceC719570S4i interfaceC719570S4iE0;
        if (C719590S4k.LIZ() || (interfaceC719570S4iE0 = E0()) == null) {
            return false;
        }
        return interfaceC719570S4iE0.F7();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final boolean LJIIIIZZ() {
        if (this.q) {
            Boolean value = w().getValue();
            Intrinsics.checkNotNull(value);
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final C705340Rer<Unit> V6() {
        C705340Rer<Unit> c705340RerV6;
        if (C719590S4k.LIZ()) {
            return new C705340Rer<>();
        }
        InterfaceC719570S4i interfaceC719570S4iE0 = E0();
        if (interfaceC719570S4iE0 != null && (c705340RerV6 = interfaceC719570S4iE0.V6()) != null) {
            return c705340RerV6;
        }
        return new C705340Rer<>();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final void bd() {
        if (C719590S4k.LIZ()) {
            InterfaceC719580S4j interfaceC719580S4jD0 = D0();
            if (interfaceC719580S4jD0 != null) {
                interfaceC719580S4jD0.KG("style", null);
                return;
            }
            return;
        }
        InterfaceC719570S4i interfaceC719570S4iE0 = E0();
        if (interfaceC719570S4iE0 == null) {
            return;
        }
        interfaceC719570S4iE0.bd();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final void dh() {
        if (C719590S4k.LIZ()) {
            InterfaceC719580S4j interfaceC719580S4jD0 = D0();
            if (interfaceC719580S4jD0 != null) {
                interfaceC719580S4jD0.KG("edit_all", null);
                return;
            }
            return;
        }
        InterfaceC719570S4i interfaceC719570S4iE0 = E0();
        if (interfaceC719570S4iE0 == null) {
            return;
        }
        interfaceC719570S4iE0.dh();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final LiveData<Boolean> y0() {
        if (C719590S4k.LIZ()) {
            InterfaceC719580S4j interfaceC719580S4jD0 = D0();
            if (interfaceC719580S4jD0 != null) {
                return interfaceC719580S4jD0.y0();
            }
            return null;
        }
        InterfaceC719570S4i interfaceC719570S4iE0 = E0();
        if (interfaceC719570S4iE0 != null) {
            return interfaceC719570S4iE0.y0();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final C705340Rer<Unit> L1() {
        C705340Rer<Unit> c705340RerL1;
        C705340Rer<Unit> c705340RerL12;
        if (C719590S4k.LIZ()) {
            InterfaceC719580S4j interfaceC719580S4jD0 = D0();
            if (interfaceC719580S4jD0 == null || (c705340RerL12 = interfaceC719580S4jD0.L1()) == null) {
                return new C705340Rer<>();
            }
            return c705340RerL12;
        }
        InterfaceC719570S4i interfaceC719570S4iE0 = E0();
        if (interfaceC719570S4iE0 != null && (c705340RerL1 = interfaceC719570S4iE0.L1()) != null) {
            return c705340RerL1;
        }
        return new C705340Rer<>();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final C689040Qtf<Boolean> w() {
        C692300Qyv c692300QyvOg;
        C692300Qyv c692300QyvOg2;
        if (C719590S4k.LIZ()) {
            InterfaceC719580S4j interfaceC719580S4jD0 = D0();
            if (interfaceC719580S4jD0 == null || (c692300QyvOg2 = interfaceC719580S4jD0.Og()) == null) {
                return new C692300Qyv(Boolean.FALSE);
            }
            return c692300QyvOg2;
        }
        InterfaceC719570S4i interfaceC719570S4iE0 = E0();
        if (interfaceC719570S4iE0 != null && (c692300QyvOg = interfaceC719570S4iE0.Og()) != null) {
            return c692300QyvOg;
        }
        return new C692300Qyv(Boolean.FALSE);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSubTitleComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSubTitleComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSubTitleComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSubTitleComponent.class, "infiniDataDiffService", "getInfiniDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl4);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        F0().Yh().observe(this, new C1029120cmJ(new ALambdaS901S0100000_17(this, 651)));
        ((InterfaceC730710Seg) this.f13492m.getValue(this, y[2])).hf0().waitWhenReady(C0SZ4.class, new ALambdaS901S0100000_17(this, 653));
        F0().f9().observe(this, new AObjectS287S0100000_17(this, 136));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final void jc(String slotId) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        InterfaceC719600S4l interfaceC719600S4l = this.v;
        if (interfaceC719600S4l != null) {
            interfaceC719600S4l.jc(slotId);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final void qL0(C727670SZm data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.x.LJI(data);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final void xa(StickerItemModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC719600S4l interfaceC719600S4l = this.v;
        if (interfaceC719600S4l != null) {
            interfaceC719600S4l.xa(model);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final void yR(String str) {
        if (C719590S4k.LIZ()) {
            InterfaceC719580S4j interfaceC719580S4jD0 = D0();
            if (interfaceC719580S4jD0 != null) {
                interfaceC719580S4jD0.KG("edit_single", str);
                return;
            }
            return;
        }
        InterfaceC719570S4i interfaceC719570S4iE0 = E0();
        if (interfaceC719570S4iE0 == null) {
            return;
        }
        interfaceC719570S4iE0.dh();
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        this.p = childComponentsContainer;
        C2274291DtI.LIZIZ(childComponentsContainer, true, new ALambdaS901S0100000_17(this, 650), 1);
        AlsDSLKt.LIZIZ(childComponentsContainer, new ALambdaS490S0200000_17(childComponentsContainer, this, 381));
        if (C719590S4k.LIZ()) {
            ObjectContainer objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(childComponentsContainer);
            InterfaceC719600S4l interfaceC719600S4l = null;
            if (objectContainerLJIIIIZZ != null) {
                interfaceC719600S4l = (InterfaceC719600S4l) objectContainerLJIIIIZZ.LJII(null, InterfaceC719600S4l.class);
            }
            this.v = interfaceC719600S4l;
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final void w81(boolean z, boolean z2) {
        show();
        if (C719590S4k.LIZ()) {
            if (z2) {
                InterfaceC719580S4j interfaceC719580S4jD0 = D0();
                if (interfaceC719580S4jD0 != null) {
                    interfaceC719580S4jD0.KG("default", null);
                    return;
                }
                return;
            }
            InterfaceC719580S4j interfaceC719580S4jD02 = D0();
            if (interfaceC719580S4jD02 == null) {
                return;
            }
            interfaceC719580S4jD02.LJJLIIIIJ(z);
            return;
        }
        if (z2) {
            InterfaceC719570S4i interfaceC719570S4iE0 = E0();
            if (interfaceC719570S4iE0 == null) {
                return;
            }
            interfaceC719570S4iE0.Cc0();
            return;
        }
        InterfaceC719580S4j interfaceC719580S4jD03 = D0();
        if (interfaceC719580S4jD03 == null) {
            return;
        }
        interfaceC719580S4jD03.LJJLIIIIJ(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSubTitleComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = parentScene;
        this.k = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.l = C680170QfM.LIZ(this.b, CreationData.class);
        this.f13492m = C680170QfM.LIZ(this.b, EditStickerAdaptApi.class);
        this.n = C680170QfM.LIZ(this.b, C0SG4.class);
        this.o = R.layout.__res_0x7f0d2e1b;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 737));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 738));
        this.f13493t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 736));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 739));
        this.w = "InfiniSubTitleComponent";
        this.x = new C694510R5y<>();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi
    public final void a9(int i, int i2, String str, String packUUID) {
        Intrinsics.checkNotNullParameter(packUUID, "packUUID");
        InterfaceC719600S4l interfaceC719600S4l = this.v;
        if (interfaceC719600S4l != null) {
            interfaceC719600S4l.Ai(i, i2, str, packUUID);
        }
    }
}
