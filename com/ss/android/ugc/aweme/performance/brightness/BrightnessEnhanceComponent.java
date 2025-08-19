package com.ss.android.ugc.aweme.performance.brightness;

import X.C0R1H;
import X.C424650GeC;
import X.C500380Jd3;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC673970QOy;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import android.os.Build;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.utility.android.BrightnessUtil;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class BrightnessEnhanceComponent extends LogicComponent<InterfaceC673970QOy> implements InterfaceC673970QOy, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty activity$delegate;
    public final ReadOnlyProperty cameraApi$delegate;
    public final ReadOnlyProperty creationData$delegate;
    public final ObjectContainer diContainer;
    public final String forceComponentName;
    public final ALSComponentFirstFrameMonitor$MonitorScene forceMonitorScene;
    public final ALSComponentFirstFrameMonitor$MonitorScene scene;
    public final ReadOnlyProperty shortVideoContext$delegate;

    @Override // com.bytedance.als.LogicComponent
    public InterfaceC673970QOy getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public ObjectContainer getDiContainer() {
        return this.diContainer;
    }

    @Override // X.InterfaceC1882870yzK
    public String getForceComponentName() {
        return this.forceComponentName;
    }

    @Override // X.InterfaceC1882870yzK
    public ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return this.forceMonitorScene;
    }

    public final ALSComponentFirstFrameMonitor$MonitorScene getScene() {
        return this.scene;
    }

    @Override // com.bytedance.als.LogicComponent
    public /* bridge */ /* synthetic */ InterfaceC383470Ety getApiComponent() {
        getApiComponent();
        return this;
    }

    private final Activity getActivity() {
        return (Activity) this.activity$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final C0R1H getCameraApi() {
        return (C0R1H) this.cameraApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final CreationData getCreationData() {
        return (CreationData) this.creationData$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.shortVideoContext$delegate.getValue(this, $$delegatedProperties[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BrightnessEnhanceComponent.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BrightnessEnhanceComponent.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CommonCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(BrightnessEnhanceComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(BrightnessEnhanceComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.bytedance.als.LogicComponent
    public void onStop() {
        if (getActivity() instanceof FragmentActivity) {
            Activity activity = getActivity();
            String scene = this.scene.getSceneName();
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (activity != null && !activity.isFinishing() && Intrinsics.areEqual(BrightnessEnhance.LIZ, scene)) {
                BrightnessEnhance.LIZ = null;
                Window window = activity.getWindow();
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                BrightnessEnhance.LIZIZ = -1.0f;
                attributes.screenBrightness = -1.0f;
                window.setAttributes(attributes);
            }
        }
        super.onStop();
    }

    @Override // com.bytedance.als.LogicComponent
    public void onStart() {
        Integer numValueOf;
        final String strLIZ;
        final String creationId;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        String shootWay;
        super.onStart();
        if (getActivity() instanceof FragmentActivity) {
            final String shootWay2 = null;
            if (getCameraApi() == null) {
                strLIZ = null;
            } else {
                C0R1H cameraApi = getCameraApi();
                if (cameraApi != null) {
                    numValueOf = Integer.valueOf(cameraApi.getCameraFacing());
                } else {
                    numValueOf = null;
                }
                strLIZ = C424650GeC.LIZ(numValueOf);
            }
            ShortVideoContext shortVideoContext = getShortVideoContext();
            if (shortVideoContext == null || (creationId = shortVideoContext.F) == null) {
                CreationData creationData = getCreationData();
                if (creationData != null) {
                    creationId = creationData.getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = C500380Jd3.LIZ();
                    }
                } else {
                    creationId = null;
                }
            }
            ShortVideoContext shortVideoContext2 = getShortVideoContext();
            if (shortVideoContext2 != null && (editReportModel2 = shortVideoContext2.getEditReportModel()) != null && (shootWay = editReportModel2.getShootWay()) != null) {
                shootWay2 = shootWay;
            } else {
                CreationData creationData2 = getCreationData();
                if (creationData2 != null && (editReportModel = creationData2.getEditReportModel()) != null) {
                    shootWay2 = editReportModel.getShootWay();
                }
            }
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            final FragmentActivity activity2 = (FragmentActivity) activity;
            final String scene = this.scene.getSceneName();
            Intrinsics.checkNotNullParameter(activity2, "activity");
            Intrinsics.checkNotNullParameter(scene, "scene");
            StrategyConfig strategyConfig = (StrategyConfig) BrightnessEnhanceConfig.LIZIZ.getValue();
            final List<StrategyRule> rules = strategyConfig.getRules();
            if (rules != null && rules.isEmpty()) {
                return;
            }
            if (Build.VERSION.SDK_INT <= 25 && ToolUtils.isMiui() && BrightnessUtil.isAutoBrightness(activity2)) {
                return;
            }
            if (strategyConfig.getEnhanceSame()) {
                float f = BrightnessEnhance.LIZIZ;
                if (f > 0.0f) {
                    BrightnessEnhance.LIZ = scene;
                    if (activity2.isFinishing()) {
                        return;
                    }
                    Window window = activity2.getWindow();
                    WindowManager.LayoutParams attributes = activity2.getWindow().getAttributes();
                    attributes.screenBrightness = f;
                    window.setAttributes(attributes);
                    return;
                }
            }
            BrightnessEnhance.LIZJ(activity2, 1000L, new Function1<Float, Unit>() { // from class: com.ss.android.ugc.aweme.performance.brightness.BrightnessEnhance$enhance$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:33:0x0132  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x0142  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x0152  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x0170  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x0172  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Float r18) throws android.provider.Settings.SettingNotFoundException {
                    /*
                        Method dump skipped, instructions count: 372
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.performance.brightness.BrightnessEnhance$enhance$1.invoke(java.lang.Object):java.lang.Object");
                }
            });
        }
    }

    public BrightnessEnhanceComponent(ObjectContainer diContainer, ALSComponentFirstFrameMonitor$MonitorScene scene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.diContainer = diContainer;
        this.scene = scene;
        this.activity$delegate = C680170QfM.LIZ(getDiContainer(), Activity.class);
        this.cameraApi$delegate = C680170QfM.LIZIZ(getDiContainer(), C0R1H.class);
        this.shortVideoContext$delegate = C680170QfM.LIZIZ(getDiContainer(), ShortVideoContext.class);
        this.creationData$delegate = C680170QfM.LIZIZ(getDiContainer(), CreationData.class);
        this.forceMonitorScene = scene;
        this.forceComponentName = "BrightnessEnhanceComponent";
    }
}
