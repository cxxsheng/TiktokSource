package com.ss.android.ugc.aweme.tools.infini.core.container;

import X.AbstractC1373430lje;
import X.C0U93;
import X.C1373250ljM;
import X.C1373260ljN;
import X.C1373290ljQ;
import X.C1373390lja;
import X.C1373400ljb;
import X.C1373420ljd;
import X.C1373490ljk;
import X.C1373730lk8;
import X.C1374910lm2;
import X.C1374920lm3;
import X.C1374930lm4;
import X.C2248641Ct1;
import X.C430180Gn7;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC418920GNz;
import X.InterfaceC680210QfQ;
import X.InterfaceC767530Twy;
import Y.AComparatorS82S0000000_29;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class UIAreaManagerComponent extends LogicComponent<InterfaceC767530Twy> implements InterfaceC767530Twy, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final ArrayList<C1373490ljk> b;
    public final ArrayList<InterfaceC418920GNz> c;
    public final List<Triple<AbstractC1373430lje, UIAreaManagerReason, UIAreaGroupName>> d;
    public boolean e;
    public final String f;
    public final C1374920lm3 g;
    public final C1374920lm3 h;
    public final C1374920lm3 i;
    public final HashMap<UIAreaGroupName, C0U93> j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    public final class CommonUIAreaGroup implements C0U93 {
        public final UIAreaGroupName LIZ;
        public final C1374920lm3<Boolean> LIZIZ;
        public final C1374920lm3<List<C1373490ljk>> LIZJ;
        public final C1374920lm3<Pair<AbstractC1373430lje, UIAreaManagerReason>> LIZLLL;
        public final C1374920lm3<Pair<AbstractC1373430lje, UIAreaManagerReason>> LJ;
        public final /* synthetic */ UIAreaManagerComponent LJFF;

        @Override // X.C0U93
        public final C1374920lm3 LIZ() {
            return this.LIZIZ;
        }

        @Override // X.C0U93
        public final C1374920lm3 LIZJ() {
            return this.LIZJ;
        }

        @Override // X.C0U93
        public final C1374920lm3 LIZLLL() {
            return this.LJ;
        }

        @Override // X.C0U93
        public final C1374920lm3 LJ() {
            return this.LIZLLL;
        }

        @Override // X.C0U93
        public final List<C1373490ljk> LIZIZ() {
            this.LJFF.t0();
            UIAreaManagerComponent uIAreaManagerComponent = this.LJFF;
            return uIAreaManagerComponent.x0(uIAreaManagerComponent.b, this.LIZ);
        }

        public CommonUIAreaGroup(UIAreaManagerComponent uIAreaManagerComponent, UIAreaGroupName from) {
            Intrinsics.checkNotNullParameter(from, "from");
            this.LJFF = uIAreaManagerComponent;
            this.LIZ = from;
            this.LIZIZ = new C1374920lm3<>(Boolean.FALSE);
            this.LIZJ = new C1374920lm3<>(CollectionsKt__CollectionsKt.emptyList());
            C1373730lk8 c1373730lk8 = C1373730lk8.LIZ;
            UIAreaManagerReason uIAreaManagerReason = UIAreaManagerReason.Empty;
            this.LIZLLL = new C1374920lm3<>(TuplesKt.to(c1373730lk8, uIAreaManagerReason));
            this.LJ = new C1374920lm3<>(TuplesKt.to(c1373730lk8, uIAreaManagerReason));
            uIAreaManagerComponent.g.observe(uIAreaManagerComponent, new C430180Gn7(new ALambdaS502S0200000_29(uIAreaManagerComponent, this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)));
            uIAreaManagerComponent.i.observe(uIAreaManagerComponent, new C430180Gn7(new ALambdaS913S0100000_29(this, 709)));
            uIAreaManagerComponent.h.observe(uIAreaManagerComponent, new C430180Gn7(new ALambdaS913S0100000_29(this, 710)));
        }

        @Override // X.C0U93
        public final void LJFF(AbstractC1373430lje action, UIAreaManagerReason reason) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.LJFF.t0();
            UIAreaManagerComponent uIAreaManagerComponent = this.LJFF;
            UIAreaGroupName uIAreaGroupName = this.LIZ;
            uIAreaManagerComponent.t0();
            ((ArrayList) uIAreaManagerComponent.d).add(new Triple(action, reason, uIAreaGroupName));
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C1374930lm4 c1374930lm4 = C1374930lm4.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UIAreaManagerComponent.queueOperate(");
            sb.append(action.LIZ());
            sb.append(", ");
            sb.append(reason);
            sb.append(", ");
            sb.append(uIAreaGroupName);
            sb.append(')');
            toolsLogger.LIZJ(c1374930lm4, StringBuilderCache.release(sb));
            uIAreaManagerComponent.t0();
            if (!uIAreaManagerComponent.e) {
                uIAreaManagerComponent.e = true;
                while (!((ArrayList) uIAreaManagerComponent.d).isEmpty()) {
                    Triple triple = (Triple) ((ArrayList) uIAreaManagerComponent.d).remove(0);
                    AbstractC1373430lje abstractC1373430lje = (AbstractC1373430lje) triple.getFirst();
                    UIAreaManagerReason uIAreaManagerReason = (UIAreaManagerReason) triple.getSecond();
                    UIAreaGroupName uIAreaGroupName2 = (UIAreaGroupName) triple.getThird();
                    uIAreaManagerComponent.h.setValue(new Triple(abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2));
                    ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
                    C1374930lm4 c1374930lm42 = C1374930lm4.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("UIAreaManagerComponent.activeOperateLoop(");
                    sb2.append(abstractC1373430lje.LIZ());
                    sb2.append(", ");
                    sb2.append(uIAreaManagerReason);
                    sb2.append(", ");
                    sb2.append(uIAreaGroupName2);
                    sb2.append(')');
                    toolsLogger2.LIZJ(c1374930lm42, StringBuilderCache.release(sb2));
                    List<C1373490ljk> listX0 = uIAreaManagerComponent.x0(uIAreaManagerComponent.b, uIAreaGroupName2);
                    if (!Intrinsics.areEqual(abstractC1373430lje, C1373730lk8.LIZ)) {
                        if (Intrinsics.areEqual(abstractC1373430lje, C1373420ljd.LIZ)) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = ((ArrayList) listX0).iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                if (!((C1373490ljk) next).LIZJ) {
                                    arrayList.add(next);
                                }
                            }
                            List<C1373490ljk> listU0 = uIAreaManagerComponent.u0(arrayList, uIAreaManagerComponent.c, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2);
                            uIAreaManagerComponent.z0(listU0, new ALambdaS502S0200000_29(abstractC1373430lje, uIAreaManagerReason, 150));
                            uIAreaManagerComponent.s0(listU0, uIAreaManagerComponent.c, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2);
                        } else if (Intrinsics.areEqual(abstractC1373430lje, C1373290ljQ.LIZ)) {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = ((ArrayList) listX0).iterator();
                            while (it2.hasNext()) {
                                Object next2 = it2.next();
                                if (((C1373490ljk) next2).LIZJ) {
                                    arrayList2.add(next2);
                                }
                            }
                            List<C1373490ljk> listU02 = uIAreaManagerComponent.u0(arrayList2, uIAreaManagerComponent.c, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2);
                            uIAreaManagerComponent.z0(listU02, new ALambdaS502S0200000_29(abstractC1373430lje, uIAreaManagerReason, 151));
                            uIAreaManagerComponent.s0(listU02, uIAreaManagerComponent.c, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2);
                        } else if (abstractC1373430lje instanceof C1373390lja) {
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it3 = ((ArrayList) listX0).iterator();
                            while (it3.hasNext()) {
                                Object next3 = it3.next();
                                C1373490ljk c1373490ljk = (C1373490ljk) next3;
                                if (!c1373490ljk.LIZJ && ((C1373390lja) abstractC1373430lje).LIZ.isAssignableFrom(c1373490ljk.LIZ.getClass())) {
                                    arrayList3.add(next3);
                                }
                            }
                            List<C1373490ljk> listU03 = uIAreaManagerComponent.u0(arrayList3, uIAreaManagerComponent.c, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2);
                            uIAreaManagerComponent.z0(listU03, AFLambdaS387S0000000_29.get$arr$(261));
                            uIAreaManagerComponent.s0(listU03, uIAreaManagerComponent.c, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2);
                        } else if (abstractC1373430lje instanceof C1373250ljM) {
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it4 = ((ArrayList) listX0).iterator();
                            while (it4.hasNext()) {
                                Object next4 = it4.next();
                                C1373490ljk c1373490ljk2 = (C1373490ljk) next4;
                                if (c1373490ljk2.LIZJ && ((C1373250ljM) abstractC1373430lje).LIZ.isAssignableFrom(c1373490ljk2.LIZ.getClass())) {
                                    arrayList4.add(next4);
                                }
                            }
                            List<C1373490ljk> listU04 = uIAreaManagerComponent.u0(arrayList4, uIAreaManagerComponent.c, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2);
                            uIAreaManagerComponent.z0(listU04, AFLambdaS387S0000000_29.get$arr$(262));
                            uIAreaManagerComponent.s0(listU04, uIAreaManagerComponent.c, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2);
                        } else if (abstractC1373430lje instanceof C1373400ljb) {
                            ArrayList arrayList5 = new ArrayList();
                            Iterator it5 = ((ArrayList) listX0).iterator();
                            while (it5.hasNext()) {
                                Object next5 = it5.next();
                                C1373490ljk c1373490ljk3 = (C1373490ljk) next5;
                                if (!c1373490ljk3.LIZJ && ((C1373400ljb) abstractC1373430lje).LIZ.isAssignableFrom(c1373490ljk3.LIZ.getClass())) {
                                    arrayList5.add(next5);
                                }
                            }
                            List<C1373490ljk> listU05 = uIAreaManagerComponent.u0(arrayList5, uIAreaManagerComponent.c, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2);
                            uIAreaManagerComponent.z0(listU05, new ALambdaS502S0200000_29(abstractC1373430lje, uIAreaManagerReason, 148));
                            uIAreaManagerComponent.s0(listU05, uIAreaManagerComponent.c, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2);
                        } else if (abstractC1373430lje instanceof C1373260ljN) {
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it6 = ((ArrayList) listX0).iterator();
                            while (it6.hasNext()) {
                                Object next6 = it6.next();
                                C1373490ljk c1373490ljk4 = (C1373490ljk) next6;
                                if (c1373490ljk4.LIZJ && ((C1373260ljN) abstractC1373430lje).LIZ.isAssignableFrom(c1373490ljk4.LIZ.getClass())) {
                                    arrayList6.add(next6);
                                }
                            }
                            List<C1373490ljk> listU06 = uIAreaManagerComponent.u0(arrayList6, uIAreaManagerComponent.c, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2);
                            uIAreaManagerComponent.z0(listU06, new ALambdaS502S0200000_29(abstractC1373430lje, uIAreaManagerReason, 149));
                            uIAreaManagerComponent.s0(listU06, uIAreaManagerComponent.c, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        C1374920lm3 c1374920lm3 = uIAreaManagerComponent.g;
                        ArrayList<C1373490ljk> arrayList7 = uIAreaManagerComponent.b;
                        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList7, 10));
                        Iterator<C1373490ljk> it7 = arrayList7.iterator();
                        while (it7.hasNext()) {
                            arrayList8.add(C1373490ljk.LIZ(it7.next()));
                        }
                        c1374920lm3.setValue(arrayList8);
                        uIAreaManagerComponent.i.setValue(new Triple(abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName2));
                    } else {
                        throw new IllegalStateException("can't invoke");
                    }
                }
                uIAreaManagerComponent.e = false;
            }
        }
    }

    @Override // X.InterfaceC767530Twy
    public final C1374920lm3 bc0() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final void t0() {
        C2248641Ct1.LIZIZ(AFLambdaS306S0000000_10.get$arr$(272));
    }

    @Override // X.InterfaceC767530Twy
    public final C0U93 D81(UIAreaGroupName from) {
        Intrinsics.checkNotNullParameter(from, "from");
        t0();
        C0U93 c0u93 = this.j.get(from);
        if (c0u93 == null) {
            CommonUIAreaGroup commonUIAreaGroup = new CommonUIAreaGroup(this, from);
            this.j.put(from, commonUIAreaGroup);
            return commonUIAreaGroup;
        }
        return c0u93;
    }

    @Override // X.InterfaceC767530Twy
    public final void K01(InterfaceC418920GNz processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        t0();
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C1374930lm4 c1374930lm4 = C1374930lm4.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIAreaManagerComponent.addProcessor(");
        sb.append(processor.LIZIZ());
        sb.append(')');
        toolsLogger.LIZJ(c1374930lm4, StringBuilderCache.release(sb));
        this.c.add(processor);
    }

    public UIAreaManagerComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new ArrayList<>(50);
        this.c = new ArrayList<>(10);
        this.d = new ArrayList();
        this.f = "UIAreaManagerComponent";
        this.g = new C1374920lm3(CollectionsKt__CollectionsKt.emptyList());
        C1373730lk8 c1373730lk8 = C1373730lk8.LIZ;
        UIAreaManagerReason uIAreaManagerReason = UIAreaManagerReason.Empty;
        UIAreaGroupName uIAreaGroupName = UIAreaGroupName.EDITOR_TOP;
        this.h = new C1374920lm3(new Triple(c1373730lk8, uIAreaManagerReason, uIAreaGroupName));
        this.i = new C1374920lm3(new Triple(c1373730lk8, uIAreaManagerReason, uIAreaGroupName));
        this.j = new HashMap<>();
    }

    @Override // X.InterfaceC767530Twy
    public final void SE0(C1373490ljk... items) {
        Intrinsics.checkNotNullParameter(items, "items");
        t0();
        for (C1373490ljk c1373490ljk : items) {
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C1374930lm4 c1374930lm4 = C1374930lm4.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UIAreaManagerComponent.register(");
            c1373490ljk.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("UIAreaElement(");
            sb2.append(c1373490ljk.LIZ.getClass().getSimpleName());
            sb2.append(", ");
            sb2.append(c1373490ljk.LIZJ);
            sb2.append(')');
            sb.append(StringBuilderCache.release(sb2));
            sb.append(')');
            toolsLogger.LIZJ(c1374930lm4, StringBuilderCache.release(sb));
            this.b.add(c1373490ljk);
        }
        ArrayList<C1373490ljk> arrayList = this.b;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS82S0000000_29(1));
        }
        C1374920lm3 c1374920lm3 = this.g;
        ArrayList<C1373490ljk> arrayList2 = this.b;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator<C1373490ljk> it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(C1373490ljk.LIZ(it.next()));
        }
        c1374920lm3.setValue(arrayList3);
    }

    public final void z0(List list, Function1 function1) {
        t0();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    public final List<C1373490ljk> x0(List<C1373490ljk> list, UIAreaGroupName uIAreaGroupName) {
        t0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C1373490ljk c1373490ljk = (C1373490ljk) obj;
            switch (C1374910lm2.LIZ[uIAreaGroupName.ordinal()]) {
                case 1:
                    if (c1373490ljk.LIZIZ.LLIFFJFJJ().LIZIZ == PermanentType.ENABLE) {
                        arrayList.add(obj);
                    }
                case 2:
                    if (c1373490ljk.LIZIZ.LLIFFJFJJ().LIZ == AreaType.EDITOR_TOP) {
                        arrayList.add(obj);
                    }
                case 3:
                    if (c1373490ljk.LIZIZ.LLIFFJFJJ().LIZ == AreaType.EDITOR_RIGHT) {
                        arrayList.add(obj);
                    }
                case 4:
                    if (c1373490ljk.LIZIZ.LLIFFJFJJ().LIZ == AreaType.EDITOR_BOTTOM) {
                        arrayList.add(obj);
                    }
                case 5:
                    if (c1373490ljk.LIZIZ.LLIFFJFJJ().LIZ == AreaType.EDITOR_PUBLISH) {
                        arrayList.add(obj);
                    }
                case 6:
                    if (c1373490ljk.LIZIZ.LLIFFJFJJ().LIZ == AreaType.EDITOR_WINDOW) {
                        arrayList.add(obj);
                    }
                case 7:
                    arrayList.add(obj);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return arrayList;
    }

    public final void s0(List list, List list2, AbstractC1373430lje abstractC1373430lje, UIAreaManagerReason uIAreaManagerReason, UIAreaGroupName uIAreaGroupName) {
        t0();
        Iterator it = ((ArrayList) list2).iterator();
        while (it.hasNext()) {
            InterfaceC418920GNz interfaceC418920GNz = (InterfaceC418920GNz) it.next();
            interfaceC418920GNz.LIZ(list, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName);
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C1374930lm4 c1374930lm4 = C1374930lm4.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(interfaceC418920GNz.LIZIZ());
            sb.append(".onAfterElementProcess(");
            sb.append(abstractC1373430lje.LIZ());
            sb.append(", ");
            sb.append(uIAreaManagerReason);
            sb.append(", ");
            sb.append(uIAreaGroupName);
            sb.append(')');
            toolsLogger.LIZJ(c1374930lm4, StringBuilderCache.release(sb));
        }
    }

    public final List<C1373490ljk> u0(List<C1373490ljk> list, List<? extends InterfaceC418920GNz> list2, AbstractC1373430lje abstractC1373430lje, UIAreaManagerReason uIAreaManagerReason, UIAreaGroupName uIAreaGroupName) {
        t0();
        Iterator it = ((ArrayList) list2).iterator();
        while (it.hasNext()) {
            InterfaceC418920GNz interfaceC418920GNz = (InterfaceC418920GNz) it.next();
            List<C1373490ljk> listLIZJ = interfaceC418920GNz.LIZJ(list, abstractC1373430lje, uIAreaManagerReason, uIAreaGroupName);
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C1374930lm4 c1374930lm4 = C1374930lm4.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(interfaceC418920GNz.LIZIZ());
            sb.append(".onBeforeElementProcess(");
            sb.append(abstractC1373430lje.LIZ());
            sb.append(", ");
            sb.append(uIAreaManagerReason);
            sb.append(", ");
            sb.append(uIAreaGroupName);
            sb.append(") | size(");
            sb.append(list.size());
            sb.append(" -> ");
            sb.append(listLIZJ.size());
            sb.append(')');
            toolsLogger.LIZJ(c1374930lm4, StringBuilderCache.release(sb));
            list = listLIZJ;
        }
        return list;
    }
}
