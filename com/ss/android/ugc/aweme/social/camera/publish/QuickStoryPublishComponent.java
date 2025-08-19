package com.ss.android.ugc.aweme.social.camera.publish;

import X.C0TC6;
import X.C0TD1;
import X.C0TD2;
import X.C747290TCy;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC747300TCz;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishStrategyFactory;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class QuickStoryPublishComponent extends LogicComponent<C0TD2> implements C0TD2, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final QuickStoryPublishComponent b;
    public final String c;
    public final MutableLiveData<C0TD1> d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0TD2
    public final LiveData<C0TD1> getEvent() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C0TC6.LIZ("QuickStoryPublishComponent#onCreate");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C0TC6.LIZ("QuickStoryPublishComponent#onDestroy");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        C0TC6.LIZ("QuickStoryPublishComponent#onResume");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        C0TC6.LIZ("QuickStoryPublishComponent#onStop");
    }

    public QuickStoryPublishComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = "QuickStoryPublishComponent";
        this.d = new MutableLiveData<>();
    }

    @Override // X.C0TD2
    public final boolean bU0(QuickStoryPublishScene scene) {
        Object next;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuickStoryPublishComponent#publish scene=");
        sb.append(scene.name());
        C0TC6.LIZ(StringBuilderCache.release(sb));
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_social_camera_component_QuickStoryPublishStrategyFactory = MonsterSingleTon.com_ss_android_ugc_aweme_social_camera_component_QuickStoryPublishStrategyFactory(false);
        if (setCom_ss_android_ugc_aweme_social_camera_component_QuickStoryPublishStrategyFactory != null) {
            Iterator it = setCom_ss_android_ugc_aweme_social_camera_component_QuickStoryPublishStrategyFactory.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((QuickStoryPublishStrategyFactory) next).scene() == scene) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            QuickStoryPublishStrategyFactory quickStoryPublishStrategyFactory = (QuickStoryPublishStrategyFactory) next;
            if (quickStoryPublishStrategyFactory != null) {
                InterfaceC747300TCz interfaceC747300TCzLIZ = quickStoryPublishStrategyFactory.LIZ(new C747290TCy(scene, this.a, this, new ALambdaS902S0100000_18(this, 416)));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("target factory is ");
                sb2.append(quickStoryPublishStrategyFactory.getClass().getSimpleName());
                sb2.append(",strategy is ");
                sb2.append(interfaceC747300TCzLIZ.getClass().getSimpleName());
                C0TC6.LIZ(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(interfaceC747300TCzLIZ.getClass().getSimpleName());
                sb3.append(" begin to publish");
                C0TC6.LIZ(StringBuilderCache.release(sb3));
                return interfaceC747300TCzLIZ.jg();
            }
        }
        SocialLog.LIZ.LIZIZ("SOCIAL_PUBLISH", "NO STRATEGY MATCH THE SCENE");
        EnsureManager.ensureNotReachHere("NO STRATEGY MATCH THE SCENE");
        return false;
    }
}
