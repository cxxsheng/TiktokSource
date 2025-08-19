package com.ss.android.ugc.aweme.tools.infini.comment;

import X.AbstractC2274651Dts;
import X.C1373360ljX;
import X.C1373370ljY;
import X.C1373740lk9;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1373380ljZ;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import Y.AObjectS289S0100000_29;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class CommentLivePhotoLabelComponent extends UISlotComponent<InterfaceC1373380ljZ, CommentLivePhotoLabelScene, C1373370ljY, C1373360ljX> implements InterfaceC1373380ljZ, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final CommentLivePhotoLabelScene c;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "CommentLivePhotoLabelComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<CommentLivePhotoLabelScene> getSceneInstance() {
        return new ALambdaS860S0100000_29(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1373370ljY> getDefaultStates() {
        return AFLambdaS327S0000000_29.get$arr$(628);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1373360ljX> getSceneActions() {
        return AFLambdaS327S0000000_29.get$arr$(629);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CommentLivePhotoLabelComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = d;
        ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).Yh().observe(this, new C1373740lk9(new ALambdaS913S0100000_29(this, 702)));
        ((InfiniWindowsPreviewApi) this.b.getValue(this, kPropertyArr[0])).az0().observe(this, new AObjectS289S0100000_29(this, 38));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentLivePhotoLabelComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        CommentLivePhotoLabelScene commentLivePhotoLabelScene = new CommentLivePhotoLabelScene(parent, diContainer);
        attachStateAndAction(commentLivePhotoLabelScene);
        this.c = commentLivePhotoLabelScene;
    }
}
