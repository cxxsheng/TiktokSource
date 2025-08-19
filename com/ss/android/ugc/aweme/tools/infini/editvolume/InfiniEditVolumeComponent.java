package com.ss.android.ugc.aweme.tools.infini.editvolume;

import X.AbstractC2274651Dts;
import X.C01H1;
import X.C0SH7;
import X.C0U8H;
import X.C0U93;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C732150Sh0;
import X.C732200Sh5;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC716120RwF;
import X.InterfaceC725620SRp;
import X.InterfaceC730710Seg;
import X.InterfaceC744940T3x;
import X.InterfaceC756950Tfu;
import X.InterfaceC767530Twy;
import android.view.KeyEvent;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.editvolume.InfiniEditVolumeComponent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniEditVolumeComponent extends UISlotComponent<InterfaceC716120RwF, C732200Sh5, C01H1, C732150Sh0> implements InterfaceC680210QfQ, InterfaceC716120RwF, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final Lazy d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final Lazy k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13264m;
    public boolean n;
    public final String o;
    public final boolean p;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.o;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C01H1> getDefaultStates() {
        return (InfiniEditVolumeComponent$defaultStates$1) new Function0<C01H1>() { // from class: com.ss.android.ugc.aweme.tools.infini.editvolume.InfiniEditVolumeComponent$defaultStates$1
            /* JADX WARN: Type inference failed for: r0v0, types: [X.01H1] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C01H1 invoke() {
                return new Object() { // from class: X.01H1
                    public final int LIZ = 1;

                    public final Object[] LIZ() {
                        return new Object[]{Integer.valueOf(this.LIZ)};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C01H1) {
                            return CheckNpe.checkEqual(((C01H1) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("InfiniEditVolumeState:%s", LIZ());
                    }
                };
            }
        };
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C732150Sh0> getSceneActions() {
        return new ALambdaS848S0100000_17(this, 560);
    }

    public final InterfaceC744940T3x s0() {
        return (InterfaceC744940T3x) this.f13264m.getValue();
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InterfaceC429780GmT) this.e.getValue(this, q[2])).zo0().LIZIZ(new InterfaceC429700GmL() { // from class: X.0Sh2
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C693990R3y.LIZIZ;
            }

            @Override // X.InterfaceC429700GmL
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    InfiniEditVolumeComponent infiniEditVolumeComponent = this.a;
                    if (infiniEditVolumeComponent.n) {
                        infiniEditVolumeComponent.t0();
                        return true;
                    }
                    return false;
                }
                return false;
            }
        });
    }

    @Override // X.InterfaceC716120RwF
    public final void Jg1() {
        C0U93 c0u93LIZLLL;
        C680160QfL c680160QfL = this.b;
        KProperty<?>[] kPropertyArr = q;
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) c680160QfL.getValue(this, kPropertyArr[0]);
        if (editSlideSlipBottomStickerApi != null) {
            editSlideSlipBottomStickerApi.LLJJ(false);
        }
        C0U8H c0u8h = (C0U8H) this.c.getValue(this, kPropertyArr[1]);
        if (c0u8h != null) {
            c0u8h.LLJJ(false);
        }
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.d.getValue();
        if (interfaceC730710Seg != null) {
            interfaceC730710Seg.bp0(false);
        }
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.f.getValue(this, kPropertyArr[3]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.EditVolume);
        }
        show();
        this.n = true;
    }

    public final void t0() {
        C0U93 c0u93LIZLLL;
        C680160QfL c680160QfL = this.b;
        KProperty<?>[] kPropertyArr = q;
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) c680160QfL.getValue(this, kPropertyArr[0]);
        if (editSlideSlipBottomStickerApi != null) {
            editSlideSlipBottomStickerApi.LLJJ(true);
        }
        C0U8H c0u8h = (C0U8H) this.c.getValue(this, kPropertyArr[1]);
        if (c0u8h != null) {
            c0u8h.LLJJ(true);
        }
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.d.getValue();
        if (interfaceC730710Seg != null) {
            interfaceC730710Seg.bp0(true);
        }
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.f.getValue(this, kPropertyArr[3]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.EditVolume);
        }
        hide();
        this.n = false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniEditVolumeComponent.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniEditVolumeComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniEditVolumeComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniEditVolumeComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniEditVolumeComponent.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniEditVolumeComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniEditVolumeComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniEditVolumeComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniEditVolumeComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditVolumeComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.d = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.g = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.i = C680170QfM.LIZ(diContainer, CreationData.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 554));
        this.l = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f13264m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 555));
        this.o = "InfiniEditVolumeComponent";
        this.p = true;
    }
}
