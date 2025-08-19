package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.AbstractC2274651Dts;
import X.C0GK7;
import X.C0GNH;
import X.C0GO3;
import X.C13351054g;
import X.C418540GMn;
import X.C419330GPo;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import Y.AUListenerS195S0100000_9;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.animation.LinearInterpolator;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.property.AICreationNewMonitor;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitorParamProvidersKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.vivo.push.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class InfiniAICreationLoadingUIComponent extends UIStateComponent<C0GK7, C0GO3, C13351054g> implements InterfaceC680210QfQ, C0GK7, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final Function0<Long> d;
    public C0GNH e;
    public final C694510R5y<Unit> f;
    public final Function0<C0GO3> g;
    public final Function0<C13351054g> h;
    public ValueAnimator i;
    public final Lazy j;
    public long k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13276m;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniAICreationLoadingUIComponent";
    }

    @Override // X.C0GK7
    public final C694510R5y RW0() {
        return this.f;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GO3> getDefaultStates() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C13351054g> getSceneActions() {
        return this.h;
    }

    public final InfiniEditEffectData s0() {
        return (InfiniEditEffectData) this.f13276m.getValue();
    }

    public final C419330GPo t0() {
        return (C419330GPo) this.j.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAICreationLoadingUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        n = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C0GK7
    public final boolean gg() {
        ValueAnimator valueAnimator;
        if (this.a.isShowing(t0()) || ((valueAnimator = this.i) != null && valueAnimator.isRunning())) {
            return true;
        }
        return false;
    }

    @Override // X.C0GK7
    public final void EZ0() {
        InfiniEditEffectData infiniEditEffectDataS0 = s0();
        if (infiniEditEffectDataS0 != null) {
            C418540GMn.LJJJJZI(infiniEditEffectDataS0, AFLambdaS362S0000000_9.get$arr$(502));
        }
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.endReportableProcedure("tools_aigc_core_ai_process_all", "loading", null, null);
        u0(0);
        x0(false);
        if (this.a.isAdded(t0())) {
            this.a.hide(t0());
        }
    }

    public final void show() throws Resources.NotFoundException {
        if (!this.a.isAdded(t0())) {
            this.a.add(this.b, t0(), "ai_portrait");
        } else {
            this.a.show(t0());
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ValueAnimator duration = ValueAnimator.ofInt(1, 99).setDuration(this.d.invoke().longValue());
        duration.setRepeatCount(0);
        duration.addUpdateListener(new AUListenerS195S0100000_9(this, 4));
        duration.setInterpolator(new LinearInterpolator());
        this.i = duration;
        InfiniEditEffectData infiniEditEffectDataS0 = s0();
        if (infiniEditEffectDataS0 != null) {
            C418540GMn.LJJJJZI(infiniEditEffectDataS0, new ALambdaS893S0100000_9(this, 823));
        }
    }

    @Override // X.C0GK7
    public final void cA0(C0GNH mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.e = mobParams;
        InfiniEditEffectData infiniEditEffectDataS0 = s0();
        if (infiniEditEffectDataS0 != null) {
            C418540GMn.LJJJJZI(infiniEditEffectDataS0, new ALambdaS893S0100000_9(mobParams, 824));
        }
    }

    public final void x0(boolean z) {
        if (z) {
            ValueAnimator valueAnimator = this.i;
            if (valueAnimator != null) {
                valueAnimator.start();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator2 = this.i;
        if (valueAnimator2 == null) {
            return;
        }
        valueAnimator2.end();
    }

    @Override // X.C0GK7
    public final void xm(long j) {
        InfiniEditEffectData infiniEditEffectDataS0 = s0();
        if (infiniEditEffectDataS0 != null) {
            C418540GMn.LJJJJZI(infiniEditEffectDataS0, AFLambdaS362S0000000_9.get$arr$(503));
        }
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.endReportableProcedure("tools_aigc_core_ai_process_all", "loading", null, null);
        u0(0);
        MapModeKtxKt.runOnUiThread(this, j, new ALambdaS840S0100000_9(this, 352));
    }

    @Override // X.C0GK7
    public final void NH(final String msg) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.k = System.currentTimeMillis();
        show();
        x0(true);
        if (msg.length() > 0) {
            SceneExtensionsKt.LIZLLL(t0(), new Runnable() { // from class: X.0GO2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.t0().LLJJIJIL(msg);
                }
            }, 300L);
        } else {
            t0().LLJJIJIL(msg);
        }
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.startReportableProcedure("tools_aigc_core_ai_process_all", "loading", null, AIGCPerfMonitorParamProvidersKt.LIZ(), new ALambdaS893S0100000_9(this, 826));
    }

    @Override // X.C0GK7
    public final void iB(final String msg) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InfiniEditEffectData infiniEditEffectDataS0 = s0();
        if (infiniEditEffectDataS0 != null) {
            C418540GMn.LJJJJZI(infiniEditEffectDataS0, AFLambdaS362S0000000_9.get$arr$(BuildConfig.VERSION_CODE));
        }
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.endReportableProcedure("tools_aigc_core_ai_process_all", "loading", null, null);
        u0(1);
        show();
        x0(false);
        if (t0().a != null) {
            t0().LLJJIJIIJIL(msg);
        } else {
            SceneExtensionsKt.LIZLLL(t0(), new Runnable() { // from class: X.0GO1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.t0().LLJJIJIIJIL(msg);
                }
            }, 500L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u0(int i) {
        String str;
        int iIntValue;
        String str2;
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum;
        String str3;
        int iAreEqual;
        Integer num;
        String str4;
        Integer num2;
        Integer num3;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0GNH c0gnh = this.e;
        String str5 = "";
        if (c0gnh == null || (str = c0gnh.LIZJ) == null) {
            str = "";
        }
        linkedHashMap.put("server_task_id", str);
        C0GNH c0gnh2 = this.e;
        int iIntValue2 = 0;
        if (c0gnh2 != null && (num3 = c0gnh2.LIZIZ) != null) {
            iIntValue = num3.intValue();
        } else {
            iIntValue = 0;
        }
        linkedHashMap.put("count", Integer.valueOf(iIntValue));
        C0GNH c0gnh3 = this.e;
        if (c0gnh3 == null || (str2 = c0gnh3.LIZ) == null) {
            str2 = "";
        }
        linkedHashMap.put("task_id", str2);
        linkedHashMap.put("status", Integer.valueOf(i));
        C0GNH c0gnh4 = this.e;
        if (c0gnh4 != null && (num2 = c0gnh4.LIZLLL) != null) {
            linkedHashMap.put("error_code", Integer.valueOf(num2.intValue()));
        }
        C0GNH c0gnh5 = this.e;
        if (c0gnh5 != null) {
            aiGenerationTaskMediaEnum = c0gnh5.LJ;
        } else {
            aiGenerationTaskMediaEnum = null;
        }
        if (aiGenerationTaskMediaEnum == AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage) {
            str3 = "image";
        } else {
            str3 = UGCMonitor.TYPE_VIDEO;
        }
        linkedHashMap.put("aigc_media_enum", str3);
        C0GNH c0gnh6 = this.e;
        if (c0gnh6 != null && (str4 = c0gnh6.LJFF) != null) {
            str5 = str4;
        }
        linkedHashMap.put("aigc_type", str5);
        linkedHashMap.put("duration", Long.valueOf(System.currentTimeMillis() - this.k));
        C0GNH c0gnh7 = this.e;
        if (c0gnh7 != null) {
            iAreEqual = Intrinsics.areEqual(c0gnh7.LJI, Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        linkedHashMap.put("is_async", Integer.valueOf(iAreEqual));
        C0GNH c0gnh8 = this.e;
        if (c0gnh8 != null && (num = c0gnh8.LJII) != null) {
            iIntValue2 = num.intValue();
        }
        linkedHashMap.put("ref_image_cnt", Integer.valueOf(iIntValue2));
        if (!((Boolean) AICreationNewMonitor.LIZ.getValue()).booleanValue()) {
            CreativeMonitorExperiment.LJII("tools_aigc_core_ai_process_all", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt$mobAIProcessBizTaskAllProcess$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    for (Map.Entry<String, Object> entry : linkedHashMap.entrySet()) {
                        creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public InfiniAICreationLoadingUIComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, Function0 timeConfig) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(timeConfig, "timeConfig");
        this.a = parentScene;
        this.b = R.id.adi;
        this.c = diContainer;
        this.d = timeConfig;
        this.f = new C694510R5y<>();
        this.g = AFLambdaS305S0000000_9.get$arr$(749);
        this.h = new ALambdaS840S0100000_9(this, 355);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 353));
        this.l = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f13276m = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 351));
    }
}
