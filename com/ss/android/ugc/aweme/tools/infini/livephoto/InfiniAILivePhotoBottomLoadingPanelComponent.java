package com.ss.android.ugc.aweme.tools.infini.livephoto;

import X.AbstractC2274651Dts;
import X.C0U93;
import X.C13352054h;
import X.C1373290ljQ;
import X.C425440GfT;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC425450GfU;
import X.InterfaceC425520Gfb;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC767530Twy;
import android.app.Activity;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class InfiniAILivePhotoBottomLoadingPanelComponent extends UISlotComponent<InterfaceC425520Gfb, InfiniLivePhotoBottomLoadingPanelScene, C425440GfT, C13352054h> implements InterfaceC425520Gfb, InterfaceC1882870yzK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final Lazy h;
    public final Lazy i;
    public final Function0<InfiniLivePhotoBottomLoadingPanelScene> j;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniAILivePhotoLoadingComp";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<InfiniLivePhotoBottomLoadingPanelScene> getSceneInstance() {
        return this.j;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C425440GfT> getDefaultStates() {
        return new ALambdaS840S0100000_9(this, 475);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C13352054h> getSceneActions() {
        return new ALambdaS840S0100000_9(this, 477);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, k[1]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        super.hide();
        ((InterfaceC429780GmT) this.g.getValue(this, k[6])).zo0().LIZJ((InterfaceC429660GmH) this.h.getValue());
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.b.LIZLLL(InterfaceC425450GfU.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC425450GfU.class, new ALambdaS893S0100000_9(this, 938));
        }
    }

    @Override // X.InterfaceC425520Gfb
    public final void xF0() {
        C0U93 c0u93LJFF;
        show();
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.d.getValue(this, k[2]);
        if (interfaceC767530Twy != null && (c0u93LJFF = C768780Tyz.LJFF(interfaceC767530Twy)) != null) {
            c0u93LJFF.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.AI_LIVE_PHOTO);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAILivePhotoBottomLoadingPanelComponent.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAILivePhotoBottomLoadingPanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAILivePhotoBottomLoadingPanelComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAILivePhotoBottomLoadingPanelComponent.class, "aiLivePhotoApi", "getAiLivePhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniAILivePhotoApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAILivePhotoBottomLoadingPanelComponent.class, "unifyTaskLogicApi", "getUnifyTaskLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditTaskLogicComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniAILivePhotoBottomLoadingPanelComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniAILivePhotoBottomLoadingPanelComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    @Override // com.bytedance.als.ui.UISlotComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void show() {
        /*
            r4 = this;
            super.show()
            X.0QfK r2 = r4.g
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoBottomLoadingPanelComponent.k
            r0 = 6
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r4, r0)
            X.0GmT r0 = (X.InterfaceC429780GmT) r0
            X.0GmD r1 = r0.zo0()
            kotlin.Lazy r0 = r4.h
            java.lang.Object r0 = r0.getValue()
            X.0GmH r0 = (X.InterfaceC429660GmH) r0
            r1.LIZIZ(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.getCreationData()
            java.lang.String r3 = X.C0TMK.LIZIZ(r0)
            com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum r0 = com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum.Image
            java.lang.String r2 = r0.getValue()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJIIJ(r0)
            if (r0 == 0) goto L43
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L43
            java.lang.String r0 = r0.getEffectId()
            if (r0 != 0) goto L8b
        L43:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r1 = r0.getEditPageEffectData()
            if (r1 == 0) goto L8f
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel r0 = r1.getAigcInfoModel()
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams r0 = r0.getAigcMobParams()
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams r0 = r0.getCoreMobParams()
            if (r0 == 0) goto L75
            java.lang.String r0 = r0.getStickerId()
            if (r0 != 0) goto L8b
        L75:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r1.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            if (r0 == 0) goto L8f
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getBackupEffect()
            if (r0 == 0) goto L8f
            java.lang.String r0 = r0.getEffectId()
        L8b:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt.LJIILIIL(r3, r2, r0)
            return
        L8f:
            r0 = 0
            goto L8b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoBottomLoadingPanelComponent.show():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAILivePhotoBottomLoadingPanelComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        C680170QfM.LIZ(diContainer, Activity.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC425450GfU.class);
        C680170QfM.LIZIZ(diContainer, UnifyAIGCEditTaskLogicComponent.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 476));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(798));
        this.j = new ALambdaS840S0100000_9(this, 478);
    }
}
