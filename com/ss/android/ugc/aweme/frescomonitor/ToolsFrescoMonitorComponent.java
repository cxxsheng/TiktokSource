package com.ss.android.ugc.aweme.frescomonitor;

import X.C0GW1;
import X.C1886780z5d;
import X.C2269431DlS;
import X.InterfaceC1882870yzK;
import X.InterfaceC1883910z10;
import X.InterfaceC383470Ety;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.als.AttachOption;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ToolsFrescoMonitorComponent extends LogicComponent<InterfaceC383470Ety> implements InterfaceC383470Ety, InterfaceC1882870yzK {
    public static final Companion Companion = new Companion();
    public final Function0<C1886780z5d> commonParamsGetter;
    public final String forceComponentName;
    public final ALSComponentFirstFrameMonitor$MonitorScene forceMonitorScene;

    @Override // com.bytedance.als.LogicComponent
    public InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public String getForceComponentName() {
        return this.forceComponentName;
    }

    @Override // X.InterfaceC1882870yzK
    public ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return this.forceMonitorScene;
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        if (AVFrescoHelper.backImageCallerContextBuilder == null) {
            AVFrescoHelper.backImageCallerContextBuilder = new InterfaceC1883910z10() { // from class: X.0z11
                /* JADX WARN: Type inference failed for: r0v0, types: [X.0lvX] */
                @Override // X.InterfaceC1883910z10
                public final C1380800lvX build() {
                    return new AbstractC1380720lvP() { // from class: X.0lvX
                    };
                }
            };
        }
        final ToolsFrescoMonitorHook toolsFrescoMonitorHook = new ToolsFrescoMonitorHook(getForceMonitorScene(), this.commonParamsGetter);
        getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: com.ss.android.ugc.aweme.frescomonitor.ToolsFrescoMonitorComponent.onCreate.2
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                ThreadExtensionKt.LIZIZ(new ALambdaS868S0100000_37(toolsFrescoMonitorHook, 338));
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                ThreadExtensionKt.LIZIZ(new ALambdaS868S0100000_37(toolsFrescoMonitorHook, 339));
            }
        });
    }

    public ToolsFrescoMonitorComponent(ALSComponentFirstFrameMonitor$MonitorScene scene, Function0<C1886780z5d> commonParamsGetter) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(commonParamsGetter, "commonParamsGetter");
        this.commonParamsGetter = commonParamsGetter;
        this.forceMonitorScene = scene;
        this.forceComponentName = "ToolsFrescoMonitorComponent";
    }

    /* loaded from: classes2.dex */
    public static final class Companion {
        public static void LIZ(AlsComponentBuilder builder, ALSComponentFirstFrameMonitor$MonitorScene scene, Function0 commonParamsGetter) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(commonParamsGetter, "commonParamsGetter");
            if (AmeCameraEnableAccWebImageSwitch.LIZ()) {
                AttachOption attachOption = AttachOption.IMMEDIATE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register component ");
                sb.append(ToolsFrescoMonitorComponent.class.getName());
                sb.append(" api ");
                sb.append(InterfaceC383470Ety.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb));
                builder.LIZ.LIZ(null, attachOption, null, InterfaceC383470Ety.class, ToolsFrescoMonitorComponent.class, new ALambdaS89S0400000_9(new C0GW1(), builder, scene, commonParamsGetter, 4));
            }
        }
    }
}
