package com.ss.android.ugc.aweme.tools.infini.effect.message;

import X.C0SHA;
import X.C533230Kow;
import X.C533400KpD;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C699560RPj;
import X.C714710Rty;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC714720Rtz;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.abtest.ToolsAigcCreativeSupportMultiMusicConfig;
import com.ss.android.ugc.aweme.sticker.message.handler.GenericEffectNetworkHandler;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniGenericEffectMessageComponent extends LogicComponent<C0SHA> implements C0SHA, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final InfiniGenericEffectMessageComponent b;
    public final String c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final Lazy f;
    public final Lazy g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final Lazy j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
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
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((CompositeDisposable) this.g.getValue()).dispose();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniGenericEffectMessageComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniGenericEffectMessageComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniGenericEffectMessageComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniGenericEffectMessageComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = k;
        if (CreationReviewerExtKt.LLIZLLLIL((CreationData) c680150QfK.getValue(this, kPropertyArr[1]))) {
            C714710Rty c714710RtyA5 = ((InfiniWindowsPreviewApi) this.d.getValue(this, kPropertyArr[0])).r5().getEditor().LJI().a5();
            c714710RtyA5.LIZ(new C533230Kow((C699560RPj) this.f.getValue()));
            c714710RtyA5.LIZ(new GenericEffectNetworkHandler((C699560RPj) this.f.getValue(), new ALambdaS848S0100000_17(this, 563)));
            c714710RtyA5.LIZ(new C533400KpD((C699560RPj) this.f.getValue()));
            if (((Boolean) ToolsAigcCreativeSupportMultiMusicConfig.LIZ.getValue()).booleanValue()) {
                c714710RtyA5.LIZ((InterfaceC714720Rtz) this.j.getValue());
            }
        }
    }

    public InfiniGenericEffectMessageComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = "InfiniGenericEffectMessageComponent";
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 561));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(291));
        this.h = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 562));
    }
}
