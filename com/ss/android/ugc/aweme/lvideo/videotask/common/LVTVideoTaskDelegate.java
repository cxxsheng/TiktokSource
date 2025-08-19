package com.ss.android.ugc.aweme.lvideo.videotask.common;

import X.C0UKP;
import X.C1039703vE;
import X.C832370WeG;
import X.C832380WeH;
import X.C832390WeI;
import X.C832450WeO;
import X.InterfaceC1103330ei0;
import Y.AConsumerS112S0100000_25;
import Y.AObjectS163S0100000_25;
import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.lvideo.ab.VideoTaskActivitiesSetting;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.VideoTaskReason;
import com.ss.android.ugc.aweme.lvideo.videotask.down.LVTVideoTaskActivityVM;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes19.dex */
public final class LVTVideoTaskDelegate implements LifecycleOwner {
    public final /* synthetic */ C832380WeH a = C832370WeG.LIZ("delegate");
    public final LifecycleRegistry b = new LifecycleRegistry(this);
    public CoroutineScope c = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(C832450WeO.LIZ));
    public Map<String, String> d = MapsKt__MapsKt.emptyMap();
    public CoroutineScope e;
    public Disposable f;
    public final MutableSharedFlow<Pair<Activity, Boolean>> g;
    public final MutableSharedFlow h;
    public final MutableStateFlow<Pair<Boolean, VideoTaskReason>> i;
    public final AObjectS163S0100000_25 j;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    public LVTVideoTaskDelegate() {
        MutableSharedFlow<Pair<Activity, Boolean>> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.g = mutableSharedFlowMutableSharedFlow$default;
        this.h = mutableSharedFlowMutableSharedFlow$default;
        this.i = StateFlowKt.MutableStateFlow(TuplesKt.to(Boolean.FALSE, VideoTaskReason.INIT));
        this.b.setCurrentState(Lifecycle.State.INITIALIZED);
        this.j = new AObjectS163S0100000_25(this, 12);
    }

    public final void LIZIZ() {
        ComponentActivity componentActivity;
        if (this.b.getCurrentState() != Lifecycle.State.INITIALIZED) {
            return;
        }
        this.b.setCurrentState(Lifecycle.State.RESUMED);
        C832390WeI c832390WeI = this.a.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate ");
        sb.append(this);
        c832390WeI.log(StringBuilderCache.release(sb), null);
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = AppMonitor.INSTANCE.getActivityResumedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 139), 89), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 140), 89));
        Activity resumedActivity = ActivityStack.getResumedActivity();
        if (resumedActivity != null) {
            if ((resumedActivity instanceof ComponentActivity) && (componentActivity = (ComponentActivity) resumedActivity) != null) {
                LIZ(componentActivity);
                return;
            }
            return;
        }
        this.a.LIZ.log("no resumed activity", null);
    }

    public final void LIZ(ComponentActivity componentActivity) {
        C832390WeI c832390WeI = this.a.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activityChange ");
        sb.append(componentActivity.getClass().getCanonicalName());
        c832390WeI.log(StringBuilderCache.release(sb), null);
        if (ArraysKt___ArraysKt.contains((String[]) VideoTaskActivitiesSetting.LIZIZ.getValue(), componentActivity.getClass().getCanonicalName())) {
            C832390WeI c832390WeI2 = this.a.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("activity config match ");
            sb2.append(componentActivity.getLocalClassName());
            c832390WeI2.log(StringBuilderCache.release(sb2), null);
            LVTVideoTaskActivityVM lVTVideoTaskActivityVM = (LVTVideoTaskActivityVM) LVTVideoTaskActivityVM.Companion.LIZ(componentActivity).getValue();
            FlowKt.launchIn(FlowKt.onEach(lVTVideoTaskActivityVM.b, new LVTVideoTaskDelegate$activityChange$1(this, componentActivity, lVTVideoTaskActivityVM, null)), this.c);
            FlowKt.launchIn(FlowKt.onEach(lVTVideoTaskActivityVM.c, new LVTVideoTaskDelegate$activityChange$2(this, lVTVideoTaskActivityVM, null)), this.c);
            return;
        }
        C832390WeI c832390WeI3 = this.a.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("not lvt native scene ");
        sb3.append(componentActivity.getLocalClassName());
        c832390WeI3.log(StringBuilderCache.release(sb3), null);
        this.e = this.c;
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKP.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("inject not found: ");
            sb4.append(Reflection.getOrCreateKotlinClass(C0UKP.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb4));
        }
        if (!(obj instanceof C0UKP)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null) {
            interfaceC1103330ei0.LIZLLL(this.j);
        }
        if (componentActivity instanceof AbsBulletContainerActivity) {
            this.a.LIZ.log("check lynx page", null);
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKP.class));
            if (obj2 == null) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("inject not found: ");
                sb5.append(Reflection.getOrCreateKotlinClass(C0UKP.class).getQualifiedName());
                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb5));
            }
            if (!(obj2 instanceof C0UKP)) {
                obj2 = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj2;
            if (interfaceC1103330ei02 != null) {
                interfaceC1103330ei02.LJIIL(componentActivity, this.j);
                return;
            } else {
                EnsureManager.ensureNotReachHere("获取lynx taskrefer失败");
                BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new LVTVideoTaskDelegate$activityChange$3$1(this, componentActivity, null), 3, null);
                return;
            }
        }
        this.a.LIZ.log("not lynx activity", null);
        BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new LVTVideoTaskDelegate$activityChange$4(this, componentActivity, null), 3, null);
    }
}
