package kotlin.jvm.internal;

import X.C08D0;
import X.C08E3;
import X.C114I;
import X.C20201113uI;
import X.C381570Equ;
import X.C969240bDj;
import X.InterfaceC1659530tB6;
import X.InterfaceC20032613Jp;
import X.InterfaceC969250bDk;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.collection.RenamedLruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import com.ss.android.ugc.aweme.feed.helper.SafetyVideoExpireCacheController;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategyType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.ability.TabLandGuideTriggerEventConsumer;
import com.ss.android.ugc.aweme.homepage.land.IHomePageTabsChangeService;
import com.ss.android.ugc.aweme.homepage.landing.listen.HomePageTabsOnSelectDelegte;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes36.dex */
public class ALambdaS67S1300000_40 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS67S1300000_40 aLambdaS67S1300000_40, Object obj) {
        InterfaceC969250bDk interfaceC969250bDk;
        String str = (String) obj;
        if (((Ref.BooleanRef) aLambdaS67S1300000_40.l2).element) {
            ((TabLandGuideTriggerEventConsumer) aLambdaS67S1300000_40.l3).LIZJ("has land callback ,don't do it again", false);
        } else {
            if (str != null) {
                TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer = (TabLandGuideTriggerEventConsumer) aLambdaS67S1300000_40.l3;
                String tabId = aLambdaS67S1300000_40.s0;
                Function1 function1 = (Function1) aLambdaS67S1300000_40.l1;
                String str2 = tabLandGuideTriggerEventConsumer.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onsuccess for tab land for tabid = ");
                sb.append(tabId);
                sb.append(", targetId in landcallback is ");
                sb.append(str);
                ALog.i(str2, StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(tabId, "homepage_hot")) {
                    Lazy lazy = TabLandGuideStrategy.LIZ;
                    TabLandGuideStrategy.LIZIZ = tabId;
                    TabLandGuideStrategy.LJIIIZ().storeString("tab_land_guide_land_from_hot_to_other_key", tabId);
                    if (tabId != null) {
                        ((HashMap) TabLandGuideStrategy.LJ.getValue()).put(tabId, Boolean.FALSE);
                    }
                    IHomePageTabsChangeService iHomePageTabsChangeServiceLIZ = HomePageTabsOnSelectDelegte.LIZ();
                    tabLandGuideTriggerEventConsumer.LJ = iHomePageTabsChangeServiceLIZ;
                    iHomePageTabsChangeServiceLIZ.registerHomePageTabsChangeListener(new ALambdaS165S1100000_40(tabLandGuideTriggerEventConsumer, tabId, 16));
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Reference reference = (Reference) ((LinkedHashMap) C969240bDj.LIZ).get(tabId);
                    if (reference != null && (interfaceC969250bDk = (InterfaceC969250bDk) reference.get()) != null) {
                        interfaceC969250bDk.LIZ(tabId, TabLandGuideStrategyType.None);
                    }
                } else {
                    Lazy lazy2 = TabLandGuideStrategy.LIZ;
                    TabLandGuideStrategy.LIZIZ = null;
                    TabLandGuideStrategy.LJIIIZ().storeString("tab_land_guide_land_from_hot_to_other_key", null);
                    IHomePageTabsChangeService iHomePageTabsChangeService = tabLandGuideTriggerEventConsumer.LJ;
                    if (iHomePageTabsChangeService != null) {
                        iHomePageTabsChangeService.removeAllHomePageTabsChangeListener();
                    }
                    tabLandGuideTriggerEventConsumer.LJ = null;
                }
                function1.invoke(Boolean.TRUE);
            } else {
                TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer2 = (TabLandGuideTriggerEventConsumer) aLambdaS67S1300000_40.l3;
                String str3 = aLambdaS67S1300000_40.s0;
                Function1 function12 = (Function1) aLambdaS67S1300000_40.l1;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onfail for tab land to ");
                sb2.append(str3);
                tabLandGuideTriggerEventConsumer2.LIZJ(StringBuilderCache.release(sb2), false);
                function12.invoke(Boolean.FALSE);
            }
            ((Ref.BooleanRef) aLambdaS67S1300000_40.l2).element = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS67S1300000_40 aLambdaS67S1300000_40, Object obj) {
        ArrayList<C08D0> arrayListLIZIZ;
        String imprId;
        C08E3 c08e3 = (C08E3) obj;
        if (c08e3 != null && (arrayListLIZIZ = c08e3.LIZIZ()) != null) {
            List<C20201113uI> list = (List) aLambdaS67S1300000_40.l3;
            InterfaceC20032613Jp interfaceC20032613Jp = (InterfaceC20032613Jp) aLambdaS67S1300000_40.l1;
            InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS67S1300000_40.l2;
            String str = aLambdaS67S1300000_40.s0;
            SafetyControlManager safetyControlManager = SafetyControlManager.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("response statusCode = ");
            sb.append(c08e3.LIZJ());
            sb.append(", statusMsg = ");
            sb.append(c08e3.LIZLLL());
            sb.append("，logPB =");
            LogPbBean logPbBeanLIZ = c08e3.LIZ();
            if (logPbBeanLIZ != null) {
                imprId = logPbBeanLIZ.getImprId();
            } else {
                imprId = null;
            }
            sb.append(imprId);
            String strRelease = StringBuilderCache.release(sb);
            safetyControlManager.getClass();
            SafetyControlManager.LJII(strRelease, null);
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<C08D0> it = arrayListLIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C08D0 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C08D0 c08d0 = next;
                if (c08d0.LIZLLL() == 1 && !TextUtils.isEmpty(c08d0.LIZ())) {
                    SafetyControlManager safetyControlManager2 = SafetyControlManager.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("出现失效视频 ");
                    sb2.append(c08d0.LIZ());
                    sb2.append(' ');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    safetyControlManager2.getClass();
                    SafetyControlManager.LJII(strRelease2, null);
                    String strLIZ = c08d0.LIZ();
                    Intrinsics.checkNotNull(strLIZ);
                    arrayList.add(strLIZ);
                }
            }
            SafetyControlManager.LIZ.getClass();
            if (SafetyControlManager.LIZLLL.LIZ.getEnableCache()) {
                for (C20201113uI c20201113uI : list) {
                    String str2 = "";
                    if (!CollectionsKt___CollectionsKt.contains(arrayList, c20201113uI.LIZ())) {
                        SafetyVideoExpireCacheController safetyVideoExpireCacheController = SafetyControlManager.LIZLLL;
                        String strLIZ2 = c20201113uI.LIZ();
                        if (strLIZ2 != null) {
                            str2 = strLIZ2;
                        }
                        safetyVideoExpireCacheController.getClass();
                        ((RenamedLruCache) safetyVideoExpireCacheController.LIZIZ.getValue()).put(str2, Long.valueOf(SystemClock.elapsedRealtime() + (safetyVideoExpireCacheController.LIZ.getCacheExpireDuration() * 1000)));
                    } else {
                        SafetyVideoExpireCacheController safetyVideoExpireCacheController2 = SafetyControlManager.LIZLLL;
                        String strLIZ3 = c20201113uI.LIZ();
                        if (strLIZ3 != null) {
                            str2 = strLIZ3;
                        }
                        safetyVideoExpireCacheController2.getClass();
                        ((RenamedLruCache) safetyVideoExpireCacheController2.LIZIZ.getValue()).remove(str2);
                    }
                }
            }
            if (C381570Equ.LIZIZ.LIZLLL()) {
                SafetyControlManager safetyControlManager3 = SafetyControlManager.LIZ;
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    String strLIZ4 = ((C20201113uI) it2.next()).LIZ();
                    if (strLIZ4 != null) {
                        SafetyControlManager.LIZ.getClass();
                        String strLJIIJ = SafetyControlManager.LJIIJ(interfaceC1659530tB6, strLIZ4);
                        if (strLJIIJ != null) {
                            arrayList2.add(strLJIIJ);
                        }
                    }
                }
                safetyControlManager3.getClass();
                Map mapLIZLLL = SafetyControlManager.LIZLLL(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    String strLIZ5 = ((C20201113uI) it3.next()).LIZ();
                    if (strLIZ5 != null) {
                        arrayList3.add(strLIZ5);
                    }
                }
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    String str3 = (String) it4.next();
                    SafetyControlManager safetyControlManager4 = SafetyControlManager.LIZ;
                    boolean zContains = arrayList.contains(str3);
                    safetyControlManager4.getClass();
                    boolean zLIZJ = SafetyControlManager.LIZJ(str, str3, mapLIZLLL, SafetyControlManager.LJIIJ(interfaceC1659530tB6, str3), zContains);
                    if (C114I.LIZIZ.LIZLLL(str) && zLIZJ) {
                        arrayList.add(str3);
                    }
                }
            }
            if (arrayList.size() > 0 && interfaceC20032613Jp != null) {
                interfaceC20032613Jp.LIZ(arrayList, c08e3);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS67S1300000_40 aLambdaS67S1300000_40, Object obj) {
        ArrayList<C08D0> arrayListLIZIZ;
        C08E3 c08e3 = (C08E3) obj;
        if (c08e3 != null && (arrayListLIZIZ = c08e3.LIZIZ()) != null) {
            ArrayList arrayList = (ArrayList) aLambdaS67S1300000_40.l3;
            InterfaceC20032613Jp interfaceC20032613Jp = (InterfaceC20032613Jp) aLambdaS67S1300000_40.l1;
            InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS67S1300000_40.l2;
            String str = aLambdaS67S1300000_40.s0;
            SafetyControlManager safetyControlManager = SafetyControlManager.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("response statusCode = ");
            sb.append(c08e3.LIZJ());
            sb.append(", statusMsg = ");
            sb.append(c08e3.LIZLLL());
            String strRelease = StringBuilderCache.release(sb);
            safetyControlManager.getClass();
            SafetyControlManager.LJII(strRelease, null);
            ArrayList<String> arrayList2 = new ArrayList<>();
            Iterator<C08D0> it = arrayListLIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C08D0 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C08D0 c08d0 = next;
                if (c08d0.LIZLLL() == 1 && !TextUtils.isEmpty(c08d0.LIZ())) {
                    String strLIZ = c08d0.LIZ();
                    Intrinsics.checkNotNull(strLIZ);
                    arrayList2.add(strLIZ);
                }
            }
            if (C381570Equ.LIZIZ.LIZLLL()) {
                SafetyControlManager safetyControlManager2 = SafetyControlManager.LIZ;
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String strLIZ2 = ((C20201113uI) it2.next()).LIZ();
                    if (strLIZ2 != null) {
                        SafetyControlManager.LIZ.getClass();
                        String strLJIIJ = SafetyControlManager.LJIIJ(interfaceC1659530tB6, strLIZ2);
                        if (strLJIIJ != null) {
                            arrayList3.add(strLJIIJ);
                        }
                    }
                }
                safetyControlManager2.getClass();
                Map mapLIZLLL = SafetyControlManager.LIZLLL(arrayList3);
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    String strLIZ3 = ((C20201113uI) it3.next()).LIZ();
                    if (strLIZ3 != null) {
                        arrayList4.add(strLIZ3);
                    }
                }
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    String str2 = (String) it4.next();
                    SafetyControlManager safetyControlManager3 = SafetyControlManager.LIZ;
                    boolean zContains = arrayList2.contains(str2);
                    safetyControlManager3.getClass();
                    boolean zLIZJ = SafetyControlManager.LIZJ(str, str2, mapLIZLLL, SafetyControlManager.LJIIJ(interfaceC1659530tB6, str2), zContains);
                    if (C114I.LIZIZ.LIZLLL(str) && zLIZJ) {
                        arrayList2.add(str2);
                    }
                }
            }
            if (arrayList2.size() > 0 && interfaceC20032613Jp != null) {
                interfaceC20032613Jp.LIZ(arrayList2, c08e3);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS67S1300000_40(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer, String str, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = booleanRef;
        this.l3 = booleanRef2;
        this.s0 = tabLandGuideTriggerEventConsumer;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS67S1300000_40(ArrayList arrayList, ArrayList<C20201113uI> arrayList2, InterfaceC20032613Jp interfaceC20032613Jp, InterfaceC1659530tB6 interfaceC1659530tB6, String str) {
        super(1);
        this.$t = str;
        this.l3 = arrayList;
        this.l1 = arrayList2;
        this.l2 = interfaceC20032613Jp;
        this.s0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS67S1300000_40(List list, List<C20201113uI> list2, InterfaceC20032613Jp interfaceC20032613Jp, InterfaceC1659530tB6 interfaceC1659530tB6, String str) {
        super(1);
        this.$t = str;
        this.l3 = list;
        this.l1 = list2;
        this.l2 = interfaceC20032613Jp;
        this.s0 = interfaceC1659530tB6;
    }
}
