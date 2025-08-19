package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import X.AbstractC2274651Dts;
import X.C0GU1;
import X.C0S03;
import X.C0SFF;
import X.C0SJ6;
import X.C0SJB;
import X.C0SJF;
import X.C0SJL;
import X.C0SK6;
import X.C0SK7;
import X.C0U93;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C696830REw;
import X.C723440SJf;
import X.C768780Tyz;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC767530Twy;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVEApiComponentProxy;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.InfiniAudioEffectScene;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.transition.DefaultViewTransition;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniAudioEffectViewComponent extends UIStateComponent<C0SJB, C0SJL, C0SJ6> implements C0SJB, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final int a;
    public final AbstractC2274651Dts b;
    public final ObjectContainer c;
    public final String d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final Lazy k;
    public final Function0<C0SJL> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<C0SJ6> f13184m;
    public final Lazy n;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SJL> getDefaultStates() {
        return this.l;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SJ6> getSceneActions() {
        return this.f13184m;
    }

    public final C0S03 t0() {
        return (C0S03) this.j.getValue(this, o[5]);
    }

    public final InfiniVEApiComponentProxy u0() {
        return (InfiniVEApiComponentProxy) this.e.getValue(this, o[0]);
    }

    public final InfiniAudioEffectScene x0() {
        return (InfiniAudioEffectScene) this.k.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAudioEffectViewComponent.class, "infiniEffectApiProxy", "getInfiniEffectApiProxy()Lcom/ss/android/ugc/aweme/tools/infini/audioeffect/effect/InfiniVEApiComponentProxy;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAudioEffectViewComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAudioEffectViewComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAudioEffectViewComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAudioEffectViewComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniAudioEffectViewComponent.class, "infiniAudioEffectDataApi", "getInfiniAudioEffectDataApi()Lcom/ss/android/ugc/aweme/tools/infini/audioeffect/ui/InfiniAudioEffectDataComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final void z0() {
        C0U93 c0u93LIZLLL;
        if (this.b.isAdded(x0())) {
            this.b.hide(x0());
        }
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = o;
        ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[1])).rV("audioEffectPanel", false);
        ((InterfaceC429780GmT) this.i.getValue(this, kPropertyArr[4])).zo0().LIZJ((InterfaceC429660GmH) this.n.getValue());
        u0().Jb();
        InfiniAudioEffectScene infiniAudioEffectSceneX0 = x0();
        DefaultViewTransition defaultViewTransition = infiniAudioEffectSceneX0.q;
        if (defaultViewTransition != null) {
            defaultViewTransition.endTransition(new C0SJF(infiniAudioEffectSceneX0));
        }
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.g.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.AudioEffectPanel);
        }
    }

    @Override // X.C0SJB
    public final void yH0() throws Resources.NotFoundException {
        C0U93 c0u93LIZLLL;
        if (!this.b.isAdded(x0())) {
            this.b.add(this.a, x0(), this.d);
        } else if (!this.b.isShowing(x0())) {
            this.b.show(x0());
        }
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = o;
        ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[1])).rV("audioEffectPanel", true);
        t0().LIZJ();
        ((InterfaceC429780GmT) this.i.getValue(this, kPropertyArr[4])).zo0().LIZIZ((InterfaceC429660GmH) this.n.getValue());
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.g.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.AudioEffectPanel);
        }
        u0().LIZIZ();
        setState(AFLambdaS373S0000000_17.get$arr$(138));
        final InfiniAudioEffectScene infiniAudioEffectSceneX0 = x0();
        infiniAudioEffectSceneX0.getClass();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        infiniAudioEffectSceneX0.getUiStates().getState().LJII = false;
        View view = infiniAudioEffectSceneX0.b;
        if (view != null) {
            view.setVisibility(4);
        }
        DefaultViewTransition defaultViewTransition = infiniAudioEffectSceneX0.q;
        if (defaultViewTransition != null) {
            defaultViewTransition.startTransition(new C696830REw() { // from class: X.0SJI
                @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                public final void onShowEnd() {
                    final InfiniAudioEffectScene infiniAudioEffectScene = infiniAudioEffectSceneX0;
                    final long j = jElapsedRealtime;
                    infiniAudioEffectScene.getClass();
                    final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    CreativeMonitorExperiment.LJII("tool_performance_change_voice_panel_enter", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.InfiniAudioEffectScene$mobShowPerf$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            creativeMobEvent.appendParam("duration", jElapsedRealtime2 - j);
                            creativeMobEvent.appendParam("ts_click_entrance", j);
                            creativeMobEvent.appendParam("is_first_enter", ObjectExtKt.toInt(infiniAudioEffectScene.f13183t));
                            return Unit.INSTANCE;
                        }
                    });
                    infiniAudioEffectScene.f13183t = false;
                }

                @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZIZ() {
                    View view2 = infiniAudioEffectSceneX0.b;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    if (infiniAudioEffectSceneX0.p == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                    }
                    GridLayoutManager gridLayoutManager = infiniAudioEffectSceneX0.p;
                    if (gridLayoutManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        gridLayoutManager = null;
                    }
                    int i = infiniAudioEffectSceneX0.LLJJIJIL().f;
                    infiniAudioEffectSceneX0.getClass();
                    gridLayoutManager.scrollToPositionWithOffset(i, 0);
                }
            });
        }
        Effect effectLLLLJI = infiniAudioEffectSceneX0.LLJJIJIL().LLLLJI(infiniAudioEffectSceneX0.LLJJIJIL().f);
        if (effectLLLLJI == null) {
            C723440SJf c723440SJfLLJJIJIL = infiniAudioEffectSceneX0.LLJJIJIL();
            c723440SJfLLJJIJIL.LLLLLIL(0);
            c723440SJfLLJJIJIL.g = -1;
        } else if (C0SFF.LIZ(effectLLLLJI) && !infiniAudioEffectSceneX0.getUiActions().LJIJ.invoke().booleanValue()) {
            C723440SJf c723440SJfLLJJIJIL2 = infiniAudioEffectSceneX0.LLJJIJIL();
            c723440SJfLLJJIJIL2.LLLLLIL(0);
            c723440SJfLLJJIJIL2.g = -1;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        AudioEffectManager audioEffectManagerLIZ = C0SK6.LIZ();
        InfiniAudioEffectViewComponent$buildFavoriteEffectList$1 infiniAudioEffectViewComponent$buildFavoriteEffectList$1 = new InfiniAudioEffectViewComponent$buildFavoriteEffectList$1(null, this, jElapsedRealtime2);
        audioEffectManagerLIZ.getClass();
        AudioEffectManager.LIZIZ(infiniAudioEffectViewComponent$buildFavoriteEffectList$1);
        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        setState(AFLambdaS373S0000000_17.get$arr$(134));
        AudioEffectManager audioEffectManagerLIZ2 = C0SK6.LIZ();
        InfiniAudioEffectViewComponent$buildCategoryEffectList$2 infiniAudioEffectViewComponent$buildCategoryEffectList$2 = new InfiniAudioEffectViewComponent$buildCategoryEffectList$2(this, jElapsedRealtime3);
        audioEffectManagerLIZ2.getClass();
        C0GU1 c0gu1LIZIZ = C0SK6.LIZIZ();
        if (c0gu1LIZIZ != null) {
            c0gu1LIZIZ.LJJJIL(new C0SK7(infiniAudioEffectViewComponent$buildCategoryEffectList$2), "voicechanger", false, false);
        }
    }

    public InfiniAudioEffectViewComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = R.id.a9q;
        this.b = parentScene;
        this.c = diContainer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIStateComponent#");
        sb.append(InfiniAudioEffectViewComponent.class.getName());
        sb.append('#');
        sb.append(UUID.randomUUID());
        this.d = StringBuilderCache.release(sb);
        this.e = C680170QfM.LIZ(diContainer, InfiniVEApiComponentProxy.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.j = C680170QfM.LIZ(diContainer, C0S03.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 450));
        this.l = AFLambdaS315S0000000_17.get$arr$(265);
        this.f13184m = new ALambdaS848S0100000_17(this, 451);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 449));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.util.ArrayList] */
    public final void s0(List<? extends Effect> list, List<? extends Effect> list2) {
        if (list2 != 0 && !list2.isEmpty()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = list2;
            ArrayList arrayList = new ArrayList();
            if (list2 != 0) {
                for (Effect effect : list2) {
                    String effectId = effect.getEffectId();
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.areEqual(((Effect) it.next()).getEffectId(), effectId)) {
                                break;
                            }
                        } else {
                            arrayList.add(effect.getEffectId());
                            break;
                        }
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                ?? arrayList2 = new ArrayList();
                int i = 0;
                for (Object obj : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (!Intrinsics.areEqual(((Effect) obj).getEffectId(), next)) {
                        arrayList2.add(obj);
                    }
                    i = i2;
                }
                objectRef.element = arrayList2;
            }
            setState(new ALambdaS901S0100000_17(objectRef, (Ref.ObjectRef<String[]>) 411));
        }
    }
}
