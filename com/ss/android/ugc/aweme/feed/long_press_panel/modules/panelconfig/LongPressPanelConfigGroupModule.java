package com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig;

import X.C1090680eNb;
import X.C1090930eO0;
import X.C1091280eOZ;
import X.C299240BhP;
import X.C841630WtC;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelNavMiniTopFixExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppNavMiniMinNumConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPConfigModuleType;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class LongPressPanelConfigGroupModule extends LongPressPanelAbsModule {
    public final LPPModuleStruct g;
    public final View h;
    public final C841630WtC i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelConfigGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final List<QUIModule> LJJIJLIJ() {
        ArrayList arrayList;
        List<LPPModuleStruct> list;
        List<LPPModuleItemStruct> moduleItems;
        List<LPPModuleItemStruct> moduleItems2;
        String itemId;
        Object next;
        LPPModuleStruct lPPModuleStruct = this.g;
        ArrayList arrayList2 = new ArrayList();
        Object obj = null;
        int i = 0;
        if (lPPModuleStruct != null && (moduleItems2 = lPPModuleStruct.getModuleItems()) != null) {
            int i2 = 0;
            for (Object obj2 : moduleItems2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                LPPModuleItemStruct lPPModuleItemStruct = (LPPModuleItemStruct) obj2;
                if ((!Intrinsics.areEqual(lPPModuleStruct.getModuleType(), LPPConfigModuleType.NORMAL.getValue()) || (!LJIL().W.contains(lPPModuleItemStruct.getItemId()) && !LJIL().f9891X.contains(lPPModuleItemStruct.getItemId()))) && (itemId = lPPModuleItemStruct.getItemId()) != null && !StringsKt__StringsKt.isBlank(itemId)) {
                    LPPConfigModuleFactory lPPConfigModuleFactory = LPPConfigModuleFactory.LIZ;
                    LongPressPanelParams params = LJIL();
                    lPPConfigModuleFactory.getClass();
                    Intrinsics.checkNotNullParameter(params, "params");
                    LongPressPanelAbsModule longPressPanelAbsModuleModule = (LongPressPanelAbsModule) TypeIntrinsics.asMutableMap(LPPConfigModuleFactory.LIZJ.getValue()).remove(itemId);
                    if (longPressPanelAbsModuleModule != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("produceConfigModule ");
                        sb.append(itemId);
                        sb.append(" success by cache");
                        C1091280eOZ.LIZ(StringBuilderCache.release(sb));
                    } else {
                        Set set = (Set) LPPConfigModuleFactory.LIZIZ.getValue();
                        Intrinsics.checkNotNullExpressionValue(set, "<get-lppModuleFactories>(...)");
                        Iterator it = set.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((ILPPConfigModuleFactory) next).LIZ(params).getId(), itemId)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        ILPPConfigModuleFactory iLPPConfigModuleFactory = (ILPPConfigModuleFactory) next;
                        if (iLPPConfigModuleFactory == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("produceConfigModule but ");
                            sb2.append(itemId);
                            sb2.append(" not found");
                            C1091280eOZ.LIZ(StringBuilderCache.release(sb2));
                        } else if (!LPPConfigModuleFactory.LIZ(iLPPConfigModuleFactory, params)) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("produceConfigModule but ");
                            sb3.append(itemId);
                            sb3.append(" invisible");
                            C1091280eOZ.LIZ(StringBuilderCache.release(sb3));
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("produceConfigModule ");
                            sb4.append(itemId);
                            C1091280eOZ.LIZ(StringBuilderCache.release(sb4));
                            longPressPanelAbsModuleModule = iLPPConfigModuleFactory.module();
                            if (longPressPanelAbsModuleModule != null) {
                            }
                        }
                    }
                    longPressPanelAbsModuleModule.e = lPPModuleItemStruct;
                    Intrinsics.checkNotNullParameter(itemId, "<set-?>");
                    longPressPanelAbsModuleModule.f = itemId;
                    arrayList2.add(longPressPanelAbsModuleModule);
                }
                i2 = i3;
            }
        }
        if (LJIL().H0.LIZIZ()) {
            LPPModuleStruct lPPModuleStruct2 = this.g;
            String moduleType = lPPModuleStruct2.getModuleType();
            LPPConfigModuleType lPPConfigModuleType = LPPConfigModuleType.NAV_BAR;
            if (Intrinsics.areEqual(moduleType, lPPConfigModuleType.getValue()) || Intrinsics.areEqual(lPPModuleStruct2.getModuleType(), LPPConfigModuleType.NAV_BAR_MINI.getValue())) {
                LPPModuleStruct lPPModuleStruct3 = this.g;
                List<LPPModuleItemStruct> moduleItems3 = lPPModuleStruct3.getModuleItems();
                if (moduleItems3 != null && !moduleItems3.isEmpty() && !arrayList2.isEmpty()) {
                    List<LongPressPanelAbsModule> listLJJIZ = LJJIZ(arrayList2);
                    int size = ((ArrayList) listLJJIZ).size();
                    if (size <= 0) {
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<QUIModule> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    String moduleType2 = lPPModuleStruct3.getModuleType();
                    if (Intrinsics.areEqual(moduleType2, lPPConfigModuleType.getValue())) {
                        if (size == 1) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("downgradeNav2Normal, type NAV_BAR, size issue ");
                            sb5.append(size);
                            C1091280eOZ.LIZIZ(StringBuilderCache.release(sb5));
                            String str = ((LongPressPanelAbsModule) CollectionsKt___CollectionsKt.first((List) LJJIZ(listLJJIZ))).f;
                            if (!LJJIL(str)) {
                                return arrayList2;
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("downgradeNav2Normal opt, type NAV_BAR, downgrade item: ");
                            sb6.append(str);
                            C1091280eOZ.LIZIZ(StringBuilderCache.release(sb6));
                        } else {
                            Iterator<T> it2 = moduleItems3.iterator();
                            while (it2.hasNext()) {
                                LJIL().W.add(((LPPModuleItemStruct) it2.next()).getItemId());
                            }
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("no downgradeNav2Normal, type NAV_BAR, navItems, size issue ");
                            sb7.append(LJIL().W);
                            C1091280eOZ.LIZIZ(StringBuilderCache.release(sb7));
                            return arrayList2;
                        }
                    } else if (Intrinsics.areEqual(moduleType2, LPPConfigModuleType.NAV_BAR_MINI.getValue())) {
                        if (size < ((Number) LppNavMiniMinNumConfig.LIZ.getValue()).intValue()) {
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("downgradeNav2Normal, type NAV_BAR_MINI, size issue ");
                            sb8.append(size);
                            C1091280eOZ.LIZIZ(StringBuilderCache.release(sb8));
                            List<LPPModuleItemStruct> moduleItems4 = lPPModuleStruct3.getModuleItems();
                            if (moduleItems4 != null) {
                                arrayList = new ArrayList();
                                for (LPPModuleItemStruct lPPModuleItemStruct2 : moduleItems4) {
                                    if (!LJJIL(lPPModuleItemStruct2.getItemId())) {
                                        arrayList.add(lPPModuleItemStruct2);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                            LPPConfigModuleId lPPConfigModuleId = LPPConfigModuleId.SPEED;
                            if (arrayList != null && !arrayList.isEmpty() && (list = LJIL().V) != null) {
                                Iterator<T> it3 = list.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next2 = it3.next();
                                    if (Intrinsics.areEqual(((LPPModuleStruct) next2).getModuleType(), LPPConfigModuleType.NORMAL.getValue())) {
                                        obj = next2;
                                        break;
                                    }
                                }
                                LPPModuleStruct lPPModuleStruct4 = (LPPModuleStruct) obj;
                                if (lPPModuleStruct4 != null && (moduleItems = lPPModuleStruct4.getModuleItems()) != null) {
                                    ArrayList arrayList3 = new ArrayList();
                                    arrayList3.addAll(moduleItems);
                                    Iterator it4 = arrayList3.iterator();
                                    int i4 = 0;
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            break;
                                        }
                                        if (Intrinsics.areEqual(((LPPModuleItemStruct) it4.next()).getItemId(), lPPConfigModuleId.getId())) {
                                            if (i4 != -1) {
                                                i = i4 + 1;
                                            }
                                        } else {
                                            i4++;
                                        }
                                    }
                                    arrayList3.addAll(i, arrayList);
                                    lPPModuleStruct4.setModuleItems(arrayList3);
                                    StringBuilder sb9 = new StringBuilder("migrate2NormalList ");
                                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                    Iterator it5 = arrayList.iterator();
                                    while (it5.hasNext()) {
                                        arrayList4.add(((LPPModuleItemStruct) it5.next()).getItemId());
                                    }
                                    sb9.append(arrayList4);
                                    sb9.append(", idx: ");
                                    sb9.append(i);
                                    C1091280eOZ.LIZJ(sb9.toString());
                                    return listEmptyList;
                                }
                            }
                        } else {
                            Iterator<T> it6 = moduleItems3.iterator();
                            while (it6.hasNext()) {
                                LJIL().f9891X.add(((LPPModuleItemStruct) it6.next()).getItemId());
                            }
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("no downgradeNav2Normal, type NAV_BAR_MINI, navMiniItems, size issue ");
                            sb10.append(LJIL().f9891X);
                            C1091280eOZ.LIZIZ(StringBuilderCache.release(sb10));
                            return arrayList2;
                        }
                    }
                    return listEmptyList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        if (LJIL().H0.LIZIZ() && Intrinsics.areEqual(this.g.getModuleType(), LPPConfigModuleType.NORMAL.getValue())) {
            ArrayList arrayList5 = new ArrayList();
            Iterator it7 = arrayList2.iterator();
            while (it7.hasNext()) {
                Object next3 = it7.next();
                if (LJIL().f9892Y.add(((LongPressPanelAbsModule) next3).f)) {
                    arrayList5.add(next3);
                }
            }
            return arrayList5;
        }
        return arrayList2;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        List<QUIModule> subModules = getSubModules();
        if (subModules != null && !subModules.isEmpty()) {
            return 0;
        }
        return 8;
    }

    public final boolean LJJIL(String str) {
        List<LPPModuleStruct> list;
        List<LPPModuleItemStruct> moduleItems;
        if (str != null && (list = LJIL().V) != null) {
            for (LPPModuleStruct lPPModuleStruct : list) {
                if (Intrinsics.areEqual(lPPModuleStruct.getModuleType(), LPPConfigModuleType.NORMAL.getValue()) && (moduleItems = lPPModuleStruct.getModuleItems()) != null) {
                    Iterator<T> it = moduleItems.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((LPPModuleItemStruct) it.next()).getItemId(), str)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final List<LongPressPanelAbsModule> LJJIZ(List<? extends LongPressPanelAbsModule> list) {
        ArrayList arrayList = new ArrayList();
        for (LongPressPanelAbsModule longPressPanelAbsModule : list) {
            if ((longPressPanelAbsModule instanceof LongPressPanelAbsModule) && longPressPanelAbsModule != null) {
                LongPressPanelParams longPressPanelParamsLJIL = LJIL();
                Intrinsics.checkNotNullParameter(longPressPanelParamsLJIL, "<set-?>");
                longPressPanelAbsModule.d = longPressPanelParamsLJIL;
                LongPressPanelContext longPressPanelContextLJIJ = LJIJ();
                Intrinsics.checkNotNullParameter(longPressPanelContextLJIJ, "<set-?>");
                longPressPanelAbsModule.c = longPressPanelContextLJIJ;
                C1090680eNb c1090680eNbLJIJJLI = LJIJJLI();
                Intrinsics.checkNotNullParameter(c1090680eNbLJIJJLI, "<set-?>");
                longPressPanelAbsModule.b = c1090680eNbLJIJJLI;
            }
            if (longPressPanelAbsModule.visibility(LJIL()) == 0) {
                arrayList.add(longPressPanelAbsModule);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) throws Throwable {
        Object objFirstOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = this.h;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            if (((Boolean) LongPressPanelNavMiniTopFixExp.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(this.g.getModuleType(), LPPConfigModuleType.NAV_BAR_MINI.getValue()) && LJIL().W.isEmpty()) {
                C1090930eO0.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, AFLambdaS353S0000000_1.get$arr$(244));
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d092f, viewGroup, false);
            int iLJIIIIZZ = -1;
            if (LJIL().H0.LIZIZ()) {
                if (LJIL().H0.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
                    iLJIIIIZZ = C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d1, context);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(C299240BhP.LIZLLL(0, Integer.valueOf(iLJIIIIZZ), null, null, Float.valueOf(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, null));
            } else {
                if (LJIL().H0.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
                    iLJIIIIZZ = C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d1, context);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(C299240BhP.LIZLLL(0, Integer.valueOf(iLJIIIIZZ), null, null, Float.valueOf(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, null));
            }
            List<LPPModuleStruct> list = LJIL().V;
            if (list != null) {
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list);
            } else {
                objFirstOrNull = null;
            }
            if (Intrinsics.areEqual(objFirstOrNull, this.g)) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                C1090930eO0.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, AFLambdaS353S0000000_1.get$arr$(245));
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0WtC] */
    public LongPressPanelConfigGroupModule(View view, C1090680eNb pUIManager, LongPressPanelParams params, LPPModuleStruct moduleStruct) {
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(moduleStruct, "moduleStruct");
        this.g = moduleStruct;
        this.h = view;
        this.d = params;
        this.b = pUIManager;
        LongPressPanelContext longPressPanelContext = pUIManager.LIZIZ;
        Intrinsics.checkNotNullParameter(longPressPanelContext, "<set-?>");
        this.c = longPressPanelContext;
        final String moduleId = moduleStruct.getModuleId();
        moduleId = moduleId == null ? "unknown" : moduleId;
        this.i = new InterfaceC841560Wt5(moduleId) { // from class: X.0WtC
            public final String a;

            public final int hashCode() {
                return Objects.hash(this.a);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("LPPGroupModuleConfigPriority:%s", this.a);
            }

            {
                Intrinsics.checkNotNullParameter(moduleId, "token");
                this.a = moduleId;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C841630WtC)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C841630WtC) obj).a}, new Object[]{this.a});
            }
        };
    }
}
