package com.ss.android.ugc.aweme.tools.infini.music.edit;

import X.AbstractC2274651Dts;
import X.C0QTZ;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C691690Qxw;
import X.C693630R2o;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC722570SFw;
import Y.AObjectS286S0100000_16;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class InfiniPublishMusicEntranceComponent extends UISlotComponent<InterfaceC722570SFw, InfiniPublishMusicEntranceScene, C691690Qxw, C0QTZ> implements InterfaceC680210QfQ, InterfaceC722570SFw, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final CreationData d;
    public final String e;
    public final Function0<C691690Qxw> f;
    public final Function0<C0QTZ> g;
    public final MutableLiveData<Boolean> h;

    @Override // X.InterfaceC722570SFw
    public final MutableLiveData BR0() {
        return this.h;
    }

    @Override // X.InterfaceC722570SFw
    public final void Lb0() {
        hide();
    }

    @Override // X.InterfaceC722570SFw
    public final void Y21() {
        show();
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C691690Qxw> getDefaultStates() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.e;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0QTZ> getSceneActions() {
        return this.g;
    }

    @Override // X.InterfaceC722570SFw
    public final String H40() {
        return String.valueOf(getState().LJFF);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.h.observe(this, new AObjectS286S0100000_16(this, 567));
        if (this.a.LIZLLL(InfiniMusicPanelComponentApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniMusicPanelComponentApi.class, new ALambdaS900S0100000_16(this, 1099));
        }
        if (this.a.LIZLLL(InfiniMusicPreloadApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniMusicPreloadApi.class, new ALambdaS900S0100000_16(this, 1100));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPublishMusicEntranceComponent.class, "musicPanelComponent", "getMusicPanelComponent()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPublishMusicEntranceComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniPublishMusicEntranceComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniPublishMusicEntranceComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC722570SFw
    public final void showLoading(boolean z) {
        if (!Intrinsics.areEqual(this.h.getValue(), Boolean.FALSE) && !((Boolean) ((C693630R2o) getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniPublishMusicEntranceComponent.showLoading.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LIZJ;
            }
        }).getValue()).peekContent()).booleanValue()) {
            setState(new ALambdaS26S0010000_16(z, 69));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPublishMusicEntranceComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) throws UnsupportedBranchException {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        PublishData publishData = ((PublishPageParams) C680170QfM.LIZ(diContainer, PublishPageParams.class).getValue(this, i[2])).a;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                this.d = ((CreationDataPublishData) publishData).getCreationData();
                C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
                this.e = "InfiniPublishMusicEntranceComponent";
                this.f = AFLambdaS314S0000000_16.get$arr$(788);
                this.g = new ALambdaS847S0100000_16(this, 1056);
                this.h = new MutableLiveData<>();
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }
}
