package com.ss.android.ugc.aweme.memories.component.thumbnail;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C1373490ljk;
import X.C1374960lm7;
import X.C1386920m5P;
import X.C1387700m6f;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1373240ljL;
import X.InterfaceC1374890lm0;
import X.InterfaceC1374940lm5;
import X.InterfaceC1386740m57;
import X.InterfaceC680210QfQ;
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import Y.AObserverS259S0100000_29;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.memories.data.IThumbnailFling;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class MemoriesThumbnailComponent extends UISlotComponent<InterfaceC1373240ljL, MemoriesThumbnailScene, C1374960lm7, C1386920m5P> implements InterfaceC1373240ljL, InterfaceC680210QfQ, InterfaceC762870TpS, InterfaceC1386740m57 {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final Lazy f;
    public final Function0<MemoriesThumbnailScene> g;
    public final Function0<C1374960lm7> h;
    public final Function0<C1386920m5P> i;
    public final C679470QeE j;

    @Override // X.InterfaceC1386730m56
    public final void LJJJJJL(Memento memento) {
    }

    @Override // com.ss.android.ugc.aweme.memories.data.IThumbnailFling
    public final void LJLJJL(Pair<Integer, Integer> curAwemePos, int i, IThumbnailFling.FlingStatus status) {
        Intrinsics.checkNotNullParameter(curAwemePos, "curAwemePos");
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // X.InterfaceC1386730m56
    public final void LLLLIIIILLL(String str) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLZIL(int i, int i2) {
    }

    @Override // X.InterfaceC1386750m58
    public final void b() {
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.j;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1374960lm7> getDefaultStates() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1386920m5P> getSceneActions() {
        return this.i;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<MemoriesThumbnailScene> getSceneInstance() {
        return this.g;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        MemoriesDataCenter.LJIIIIZZ(this);
    }

    public final InterfaceC1374940lm5 s0() {
        return (InterfaceC1374940lm5) this.b.getValue(this, k[0]);
    }

    public final InterfaceC1374890lm0 t0() {
        return (InterfaceC1374890lm0) this.e.getValue(this, k[3]);
    }

    @Override // X.InterfaceC1386730m56
    public final void LLFII() {
        C1387700m6f.LIZ("memories MemoriesThumbnailComponent:onMementoDataRemovedFromDeleteCheck");
        setState(AFLambdaS387S0000000_29.get$arr$(125));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MemoriesThumbnailComponent.class, "memoriesDataApi", "getMemoriesDataApi()Lcom/ss/android/ugc/aweme/memories/component/data/MemoriesDataApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MemoriesThumbnailComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MemoriesThumbnailComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MemoriesThumbnailComponent.class, "memoriesTarotFlowLogicApi", "getMemoriesTarotFlowLogicApi()Lcom/ss/android/ugc/aweme/memories/component/tarotflow/MemoriesTarotFlowLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        MemoriesDataCenter.LJ(this);
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.c.getValue(this, k[1]);
        if (interfaceC767530Twy != null) {
            interfaceC767530Twy.SE0(new C1373490ljk(this, this, true));
        }
        s0().yP().observe(this, new AObserverS259S0100000_29(this, 106));
        s0().ri0().observe(this, new AObserverS259S0100000_29(this, 107));
        s0().getMemoriesShowLoadingEvent().observe(this, new AObserverS259S0100000_29(this, 108));
    }

    @Override // X.InterfaceC1386750m58
    public final void LLLLZ(List<Memento> appendList) {
        Intrinsics.checkNotNullParameter(appendList, "appendList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("memories MemoriesThumbnailComponent:onMementoDataRangeAdded size=");
        sb.append(appendList.size());
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        setState(new ALambdaS913S0100000_29(appendList, (List<? extends Pair<? extends EffectCategoryResponse, ? extends List<? extends FilterBean>>>) 426));
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        show();
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        hide();
        return true;
    }

    @Override // X.InterfaceC1386730m56
    public final void LLJJJJ(List awemes, boolean z) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        setState(AFLambdaS387S0000000_29.get$arr$(123));
    }

    @Override // X.InterfaceC1386750m58
    public final void LJJLIIIJJIZ(final int i, final int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("memories MemoriesThumbnailComponent:onMementoDataRemoved startPos=");
        sb.append(i);
        sb.append("; size=");
        sb.append(i2);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        setState(new Function1<C1374960lm7, C1374960lm7>() { // from class: com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailComponent$onMementoDataRemoved$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C1374960lm7 invoke(C1374960lm7 c1374960lm7) {
                C1374960lm7 setState = c1374960lm7;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return C1374960lm7.LIZ(setState, null, null, null, TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)), null, null, null, 119);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThumbnailComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC1374940lm5.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC1374890lm0.class);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(390));
        this.g = new ALambdaS860S0100000_29(this, 531);
        this.h = AFLambdaS327S0000000_29.get$arr$(389);
        this.i = new ALambdaS860S0100000_29(this, 530);
        this.j = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }

    @Override // X.InterfaceC1386740m57
    public final void m(int i, int i2, Pair curAwemePos) {
        Intrinsics.checkNotNullParameter(curAwemePos, "curAwemePos");
    }
}
