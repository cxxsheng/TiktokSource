package com.ss.android.ugc.aweme.tools.infini.music.beat;

import X.C0SGF;
import X.C0SH7;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C768910TzC;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS1022S0100000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class InfiniPublishMusicBeatLogicComponent extends LogicComponent<C0SGF> implements C0SGF, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public final InfiniPublishMusicBeatLogicComponent b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final Lazy h;
    public final Lazy i;
    public final MutableLiveData<C768910TzC> j;
    public final MutableLiveData<Boolean> k;
    public final C694510R5y<Pair<Integer, Float>> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13424m;
    public final Function3<AVMusic, InfiniMusicPlayInfo, Boolean, Unit> n;
    public final String o;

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
        return this.o;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        this.f13424m = false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        this.f13424m = true;
    }

    public final InfiniPublishPhotosMusicBeatStrategy s0() {
        return (InfiniPublishPhotosMusicBeatStrategy) this.h.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        s0().LJIILIIL();
        s0().getClass();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPublishMusicBeatLogicComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPublishMusicBeatLogicComponent.class, "progressApi", "getProgressApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniPublishMusicBeatLogicComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniPublishMusicBeatLogicComponent.class, "musicPanelComponentApi", "getMusicPanelComponentApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniPublishMusicBeatLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        InfiniPublishPhotosMusicBeatStrategy infiniPublishPhotosMusicBeatStrategyS0 = s0();
        ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(this, 556);
        ALambdaS921S0100000_37 aLambdaS921S0100000_372 = new ALambdaS921S0100000_37(this, 557);
        infiniPublishPhotosMusicBeatStrategyS0.LJJII = aLambdaS921S0100000_37;
        infiniPublishPhotosMusicBeatStrategyS0.LJJIII = aLambdaS921S0100000_372;
        if (this.a.LIZLLL(C0SH7.class)) {
            whenReadyOrThrowInternal(this.a, C0SH7.class, new ALambdaS921S0100000_37(this, 558));
        }
        if (this.a.LIZLLL(InfiniMusicPreloadApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniMusicPreloadApi.class, new ALambdaS921S0100000_37(this, 559));
        }
        this.j.setValue(new C768910TzC(s0().LJI(), false, false));
    }

    public InfiniPublishMusicBeatLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniProgressBarApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 508));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(698));
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new C694510R5y<>();
        new C694510R5y();
        this.n = new ALambdaS1022S0100000_37(this, 5);
        this.o = "InfiniPublishMusicBeatLogicComponent";
    }
}
