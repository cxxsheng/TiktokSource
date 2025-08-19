package com.ss.android.ugc.aweme.generalpost.loading;

import X.AbstractC2274651Dts;
import X.C0LCI;
import X.C0LLQ;
import X.C2274291DtI;
import X.C2276561Dwx;
import X.C680150QfK;
import X.C680170QfM;
import X.C717680Ryl;
import X.C728990Sbu;
import X.C729000Sbv;
import X.C729010Sbw;
import X.C736560So7;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC717670Ryk;
import Y.AObjectS283S0100000_12;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class GeneralPostLoadingComponent extends UIStateComponent<InterfaceC717670Ryk, C729010Sbw, C729000Sbv> implements InterfaceC680210QfQ, InterfaceC717670Ryk {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public long e;
    public long f;
    public final C680150QfK g;
    public final Lazy h;
    public C736560So7 i;
    public final Lazy j;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C729000Sbv> getSceneActions() {
        return new ALambdaS848S0100000_17(this, 109);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C729010Sbw> getDefaultStates() {
        return AFLambdaS315S0000000_17.get$arr$(55);
    }

    public final C0LLQ t0() {
        return (C0LLQ) this.d.getValue(this, k[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        C736560So7 c736560So7 = this.i;
        if (c736560So7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenHelper");
            c736560So7 = null;
        }
        c736560So7.LIZJ();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        C736560So7 c736560So7 = this.i;
        if (c736560So7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenHelper");
            c736560So7 = null;
        }
        c736560So7.LIZLLL();
    }

    public final void s0() {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).generalPostService().cancelToEdit();
        u0("cancel", "");
        C2274291DtI.LJ(this).finish();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GeneralPostLoadingComponent.class, "buzData", "getBuzData()Lcom/ss/android/ugc/aweme/generalpost/loading/GeneralPostBuzData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GeneralPostLoadingComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C736560So7 c736560So7 = this.i;
        if (c736560So7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenHelper");
            c736560So7 = null;
        }
        c736560So7.LIZIZ();
        ((InterfaceC429780GmT) this.g.getValue(this, k[1])).zo0().LIZJ((C728990Sbu) this.h.getValue());
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).generalPostService().getLoadUIState().observe(this, new AObjectS283S0100000_12(this, 2));
        ((InterfaceC429780GmT) this.g.getValue(this, k[1])).zo0().LIZIZ((C728990Sbu) this.h.getValue());
        this.i = new C736560So7(C2274291DtI.LJ(this), null, InfiniScenario.GENERAL_POST_LOADING, false, new ALambdaS901S0100000_17(this, 75));
        Pair pairLIZJ = C2276561Dwx.LIZJ(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initRenderInfo: surfaceSize=");
        sb.append(pairLIZJ);
        C0LCI.LIZIZ(StringBuilderCache.release(sb));
        setState(new ALambdaS485S0200000_12(pairLIZJ, (Pair<Integer, Integer>) this, (GeneralPostLoadingComponent) 119));
        if (!this.a.isAdded((Scene) this.j.getValue())) {
            this.a.add(this.b, (Scene) this.j.getValue(), "lt_loading");
        } else {
            this.a.show((Scene) this.j.getValue());
        }
    }

    public final void u0(final String str, final String str2) {
        final long jLongValue;
        IExternalService.Companion companion = IExternalService.Companion;
        Long readyResourceSize = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).generalPostService().getReadyResourceSize(t0().LIZJ);
        if (readyResourceSize != null) {
            jLongValue = readyResourceSize.longValue();
        } else {
            jLongValue = 0;
        }
        final Map<String, String> loadingMobParams = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).generalPostService().getLoadingMobParams(t0().LIZJ);
        CreativeMonitorExperiment.LJII("low_barrier_loading_status", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingComponent$mobLoadingStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str3;
                String str4;
                String str5;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                Map<String, String> map = loadingMobParams;
                String str6 = null;
                if (map != null) {
                    str3 = map.get("creation_id");
                } else {
                    str3 = null;
                }
                creativeMobEvent.appendParam("creation_id", str3);
                Map<String, String> map2 = loadingMobParams;
                if (map2 != null) {
                    str4 = map2.get("shoot_way");
                } else {
                    str4 = null;
                }
                creativeMobEvent.appendParam("shoot_way", str4);
                Map<String, String> map3 = loadingMobParams;
                if (map3 != null) {
                    str5 = map3.get("story_category");
                } else {
                    str5 = null;
                }
                creativeMobEvent.appendParam("story_category", str5);
                Map<String, String> map4 = loadingMobParams;
                if (map4 != null) {
                    str6 = map4.get(MiPushMessage.KEY_TITLE);
                }
                creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, str6);
                creativeMobEvent.appendParam("theme_id", this.t0().LIZJ);
                creativeMobEvent.appendParam("loading_status", str);
                creativeMobEvent.appendParam("fail_reason", str2);
                creativeMobEvent.appendParam("duration", System.currentTimeMillis() - this.e);
                creativeMobEvent.appendParam("file_size", jLongValue);
                creativeMobEvent.appendParam("loading_file_size", jLongValue - this.f);
                return Unit.INSTANCE;
            }
        });
    }

    public GeneralPostLoadingComponent(ObjectContainer diContainer, C717680Ryl parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.wvs;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, C0LLQ.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 107));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 108));
    }
}
