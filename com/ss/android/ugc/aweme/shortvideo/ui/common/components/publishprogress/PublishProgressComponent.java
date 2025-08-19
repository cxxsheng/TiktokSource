package com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprogress;

import X.AbstractC2274651Dts;
import X.C0TCC;
import X.C0TCG;
import X.C0TCI;
import X.C0TCJ;
import X.C1396450mKm;
import X.C2308191FGk;
import X.C680170QfM;
import X.C960820b09;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import android.text.TextUtils;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes47.dex */
public final class PublishProgressComponent extends UISlotComponent<C0TCG, C1396450mKm, C960820b09, C2308191FGk> implements C0TCG, InterfaceC680210QfQ, InterfaceC1882870yzK, PublishCallback, C0TCI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public CountDownTimer countDownTimer;
    public final Function0<C960820b09> defaultStates;
    public final ObjectContainer diContainer;
    public boolean isTriggerMockUpload;
    public final ReadOnlyProperty pageParams$delegate;
    public final Lazy scene$delegate;
    public final Function0<C2308191FGk> sceneActions;
    public final Function0<C1396450mKm> sceneInstance;

    @Override // X.InterfaceC1882870yzK
    public String getForceComponentName() {
        return "PublishProgressComponent";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "PublishProgressComponent";
    }

    public final void onClick() {
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public Function0<C960820b09> getDefaultStates() {
        return this.defaultStates;
    }

    @Override // X.InterfaceC680210QfQ
    public ObjectContainer getDiContainer() {
        return this.diContainer;
    }

    @Override // X.InterfaceC1882870yzK
    public ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public Function0<C2308191FGk> getSceneActions() {
        return this.sceneActions;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public Function0<C1396450mKm> getSceneInstance() {
        return this.sceneInstance;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        hide();
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final C1396450mKm getScene() {
        return (C1396450mKm) this.scene$delegate.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PublishProgressComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public void onDestroy() {
        super.onDestroy();
        C0TCC.LIZJ(this);
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.countDownTimer = null;
    }

    @Override // X.C0TCG
    public void showScene(boolean z) {
        if (!getScene().isVisible() && z) {
            show();
            C0TCC.LIZIZ(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPublishProgressChanged(C0TCJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        if (!TextUtils.equals(null, ((PublishPageParams) this.pageParams$delegate.getValue(this, $$delegatedProperties[0])).a.getCreationId())) {
            return;
        }
        setState(new ALambdaS907S0100000_23(event, 460));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult endResult, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onFinish(this, endResult, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishProgressComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.diContainer = diContainer;
        this.pageParams$delegate = C680170QfM.LIZ(getDiContainer(), PublishPageParams.class);
        this.defaultStates = AFLambdaS321S0000000_23.get$arr$(850);
        this.sceneActions = new ALambdaS881S0100000_50(this, 269);
        this.scene$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 268));
        this.sceneInstance = new ALambdaS881S0100000_50(this, 270);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
