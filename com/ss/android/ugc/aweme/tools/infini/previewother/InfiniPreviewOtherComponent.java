package com.ss.android.ugc.aweme.tools.infini.previewother;

import X.C0SH7;
import X.C0SKJ;
import X.C512980JxN;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C728920Sbn;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC728910Sbm;
import X.InterfaceC741200Svb;
import X.InterfaceC756950Tfu;
import android.view.MotionEvent;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishPreviewCloseTouchSpaceExitExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniSurfaceCompanionView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.tools.infini.sticker.runtime.InfoStickerTouchLayer;
import com.ss.android.ugc.aweme.tools.infini.sticker.runtime.Type;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniPreviewOtherComponent extends LogicComponent<InterfaceC728910Sbm> implements InterfaceC728910Sbm, InterfaceC680210QfQ, C0SKJ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C728920Sbn e;
    public final C680150QfK f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC756950Tfu s0() {
        return (InterfaceC756950Tfu) this.f.getValue(this, g[3]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPreviewOtherComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPreviewOtherComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniPreviewOtherComponent.class, "progressBarApi", "getProgressBarApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniPreviewOtherComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl4);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        InfiniProgressBarApi infiniProgressBarApi;
        super.onCreate();
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = g;
        ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[1])).Yh().observe(this, new C512980JxN(new ALambdaS901S0100000_17(this, 635)));
        if (s0().getData().getPackData().size() <= 1 && (infiniProgressBarApi = (InfiniProgressBarApi) this.d.getValue(this, kPropertyArr[2])) != null) {
            infiniProgressBarApi.hide();
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Sbn] */
    public InfiniPreviewOtherComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniProgressBarApi.class);
        this.e = new InterfaceC741200Svb() { // from class: X.0Sbn
            @Override // X.InterfaceC741200Svb
            public final void LIZ(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC741200Svb
            public final boolean LIZLLL(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                return false;
            }

            @Override // X.InterfaceC741200Svb
            public final boolean LJI(C741210Svc event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }

            @Override // X.InterfaceC741200Svb
            public final void LJIIIZ(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC741200Svb
            public final boolean LJ(InfoStickerTouchLayer layer, C741210Svc event) {
                Intrinsics.checkNotNullParameter(layer, "layer");
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }

            @Override // X.InterfaceC741200Svb
            public final void LJIIJ(InterfaceC741680SwN pack, C741170SvY target, MotionEvent ev) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(ev, "ev");
            }

            @Override // X.InterfaceC741200Svb
            public final BaseSticker LIZIZ(InterfaceC741680SwN pack, int i, int i2, float f, float f2) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                return null;
            }

            @Override // X.InterfaceC741200Svb
            public final boolean LJIIJJI(InterfaceC741680SwN pack, int i, int i2, float f, float f2) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                return false;
            }

            @Override // X.InterfaceC741200Svb
            public final void LJII(InterfaceC741680SwN pack, C741170SvY target, float f, float f2, MotionEvent ev) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(ev, "ev");
            }

            @Override // X.InterfaceC741200Svb
            public final boolean LJFF(InterfaceC741680SwN pack, int i, int i2, float f, float f2, int i3) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                return false;
            }

            @Override // X.InterfaceC741200Svb
            public final void LJJIJIL(InterfaceC741680SwN pack, C741170SvY target, InfoStickerTouchLayer touchLayer, float f, float f2, float f3, float f4) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
                Lazy lazy = PublishPreviewCloseTouchSpaceExitExperiment.LIZ;
                this.LIZ.s0().getData().isImageMode();
                if (!PublishPreviewCloseTouchSpaceExitExperiment.LIZ() && target.LIZ == Type.Other) {
                    C2274291DtI.LJ(this.LIZ).finish();
                }
            }

            @Override // X.InterfaceC741200Svb
            public final void LIZJ(InterfaceC741680SwN pack, C741170SvY target, InfoStickerTouchLayer touchLayer, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
            }

            @Override // X.InterfaceC741200Svb
            public final void LJIIIIZZ(InterfaceC741680SwN pack, C741170SvY target, InfoStickerTouchLayer touchLayer, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, boolean z) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
            }
        };
        this.f = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
    }

    @Override // X.C0SKJ
    public final void LJLJLLL(InfiniWindowsDealerView dealerView, List<InfiniWindow> windows) {
        InfoStickerTouchLayer stickerTouchLayer;
        Intrinsics.checkNotNullParameter(dealerView, "dealerView");
        Intrinsics.checkNotNullParameter(windows, "windows");
        Iterator<InfiniWindow> it = windows.iterator();
        while (it.hasNext()) {
            InfiniSurfaceCompanionView infiniSurfaceCompanionView = it.next().f13228t;
            if (infiniSurfaceCompanionView != null && (stickerTouchLayer = infiniSurfaceCompanionView.getStickerTouchLayer()) != null) {
                stickerTouchLayer.setActionListener(this.e);
            }
        }
    }
}
