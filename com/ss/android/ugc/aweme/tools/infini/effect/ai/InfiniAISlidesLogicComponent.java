package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GM1;
import X.C417920GKd;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC756060TeT;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.RecordPropModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class InfiniAISlidesLogicComponent extends LogicComponent<C0GM1> implements C0GM1, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final InfiniAISlidesLogicComponent b;
    public final String c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final Function0<RecordPropModel> f;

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

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAISlidesLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAISlidesLogicComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS893S0100000_9(this, 853));
        }
        if (this.a.LIZLLL(InterfaceC756060TeT.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC756060TeT.class, new ALambdaS893S0100000_9(this, 854));
        }
    }

    @Override // X.C0GM1
    public final void y00() {
        if (getCreationData().getEditorData().getPackData().size() > 1) {
            getCreationData().getEditContextModel().setDisableAddThumbnail(Boolean.TRUE);
        }
    }

    @Override // X.C0GM1
    public final void Xj1() {
        if (AigcRefactorMultiModeEnable.LIZ() && getCreationData().getEditorData().getPackData().size() > 1) {
            C417920GKd.LIZIZ("slides reset cover null");
            getCreationData().getPublishModel().setCoverImagePath(null);
            for (InfiniPackData infiniPackData : getCreationData().getEditorData().getPackData()) {
                if (InfiniPackDataReviewerExtKt.LJJJJJL(infiniPackData)) {
                    infiniPackData.setCoverUrl(null);
                }
            }
        }
    }

    public InfiniAISlidesLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = "InfiniAILoraUgcAsyncLogicComponent";
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.f = new ALambdaS840S0100000_9(this, 376);
    }
}
