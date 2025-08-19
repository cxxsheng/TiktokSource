package com.ss.android.ugc.aweme.profile.cardentry;

import X.AbstractC19412610qP;
import X.C1036110cxa;
import X.C1036120cxb;
import X.C10QP;
import X.C10RI;
import X.C10W6;
import X.C1561810qdU;
import X.C19408410pj;
import X.C19409110pq;
import X.C19409210pr;
import X.C19409410pt;
import X.C19409910py;
import X.C19410110q0;
import X.C511240JuZ;
import X.InterfaceC19408910po;
import X.InterfaceC19410810q7;
import X.InterfaceC19411810qH;
import X.InterfaceC19416410r1;
import android.util.SparseBooleanArray;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManagerV2;
import com.ss.android.ugc.aweme.profile.cardentry.Event;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.Scene;
import com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryAdMobAbility;
import com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryInsertParamsAbility;
import com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryManageAbility;
import com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryNoticeAbility;
import com.ss.android.ugc.aweme.profile.flavor.DefaultAccountFlavorService;
import com.ss.android.ugc.aweme.profile.model.CardEntriesInfoV3;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.ExpandCardInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CardEntryManagerV2 {
    public final Page LIZ;
    public final List<C1036120cxb> LIZIZ;
    public C19409410pt LIZJ;
    public FragmentActivity LIZLLL;
    public Map<String, ? extends Object> LJ;
    public final HashMap<Scene, List<CardEntry>> LJFF;
    public final HashMap<Scene, List<CardEntry>> LJI;
    public final HashMap<Scene, InterfaceC19410810q7> LJII;
    public final SparseBooleanArray LJIIIIZZ;
    public C19409110pq LJIIIZ;
    public C19409210pr LJIIJ;
    public final HashMap<Integer, Pair<InterfaceC19408910po, IProfileCardEntryView>> LJIIJJI;
    public final HashMap<Integer, C19408410pj> LJIIL;
    public final NextLiveData<Pair<Event, Map<String, Object>>> LJIILIIL;
    public final HashMap<Integer, Boolean> LJIILJJIL;

    public final List<CardEntry> LJII() {
        return this.LJFF.get(Scene.FIXED_LAYOUT);
    }

    public final void LIZIZ() {
        Iterator<C1036120cxb> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        LIZJ(SetsKt__SetsKt.emptySet());
        this.LJII.clear();
        this.LJIIJJI.clear();
        this.LJIIL.clear();
    }

    public static IProfileCardEntryView LJI(IProfileCardEntryView iProfileCardEntryView) {
        AbstractC19412610qP abstractC19412610qP;
        IProfileCardEntryView cardEntryViewImplA;
        if ((iProfileCardEntryView instanceof AbstractC19412610qP) && (abstractC19412610qP = (AbstractC19412610qP) iProfileCardEntryView) != null && (cardEntryViewImplA = abstractC19412610qP.getCardEntryViewImplA()) != null) {
            return cardEntryViewImplA;
        }
        return iProfileCardEntryView;
    }

    public final IProfileCardEntryView LJ(int i) {
        Pair<InterfaceC19408910po, IProfileCardEntryView> pair = this.LJIIJJI.get(Integer.valueOf(i));
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    public CardEntryManagerV2(Page page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.LIZ = page;
        this.LIZIZ = new ArrayList();
        this.LJFF = new HashMap<>();
        this.LJI = new HashMap<>();
        this.LJII = new HashMap<>();
        this.LJIIIIZZ = new SparseBooleanArray();
        this.LJIIJJI = new HashMap<>();
        this.LJIIL = new HashMap<>();
        this.LJIILIIL = new NextLiveData<>();
        this.LJIILJJIL = new HashMap<>();
    }

    public final void LJIIJJI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LJIIIIZZ(user);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<Scene, List<CardEntry>> entry : this.LJFF.entrySet()) {
            InterfaceC19410810q7 interfaceC19410810q7 = this.LJII.get(entry.getKey());
            if (interfaceC19410810q7 != null) {
                LJFF(interfaceC19410810q7, entry.getValue(), entry.getKey(), false, linkedHashSet);
            }
        }
        Iterator<C1036120cxb> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
        LIZJ(linkedHashSet);
    }

    public final void LIZJ(Set<Integer> set) {
        InterfaceC19408910po first;
        AbstractC19412610qP abstractC19412610qP;
        IProfileCardEntryView cardEntryViewImplA;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Set<Integer> setKeySet = this.LJIIJJI.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (Object obj : setKeySet) {
            if (!set.contains(obj)) {
                Intrinsics.checkNotNull(obj);
                linkedHashSet.add(obj);
            }
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Pair<InterfaceC19408910po, IProfileCardEntryView> pair = this.LJIIJJI.get(Integer.valueOf(iIntValue));
            IProfileCardEntryView second = null;
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            Pair<InterfaceC19408910po, IProfileCardEntryView> pair2 = this.LJIIJJI.get(Integer.valueOf(iIntValue));
            if (pair2 != null) {
                second = pair2.getSecond();
            }
            if (first != null) {
                this.LJIIL.get(Integer.valueOf(iIntValue));
                if ((second instanceof AbstractC19412610qP) && (abstractC19412610qP = (AbstractC19412610qP) second) != null && (cardEntryViewImplA = abstractC19412610qP.getCardEntryViewImplA()) != null) {
                    second = cardEntryViewImplA;
                }
                first.LJIIJ(second);
            }
            this.LJIIL.remove(Integer.valueOf(iIntValue));
            this.LJIIJJI.remove(Integer.valueOf(iIntValue));
        }
    }

    public final void LJIIIIZZ(User user) {
        CardEntry showMoreCard;
        List<CardEntry> defaultOrderCards;
        List<Integer> displayCardIdList;
        List<CardEntry> defaultOrderCards2;
        List<CardEntry> listEmptyList;
        CardEntriesInfoV3 functionInfo;
        CardEntriesInfoV3 functionInfo2;
        CardEntriesInfoV3 functionInfo3;
        CardEntriesInfoV3 functionInfo4;
        CardEntriesInfoV3 functionInfo5;
        List<CardEntry> defaultOrderCards3;
        List<Integer> displayCardIdList2;
        List<CardEntry> defaultOrderCards4;
        List<CardEntry> listEmptyList2;
        CardEntriesInfoV3 serviceInfo;
        CardEntriesInfoV3 serviceInfo2;
        CardEntriesInfoV3 serviceInfo3;
        CardEntriesInfoV3 serviceInfo4;
        CardEntriesInfoV3 serviceInfo5;
        int i = C19409910py.LIZ[this.LIZ.ordinal()];
        Map<String, ? extends Object> map = null;
        displayCardIdList = null;
        List<Integer> displayCardIdList3 = null;
        displayCardIdList = null;
        List<Integer> displayCardIdList4 = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    HashMap<Scene, List<CardEntry>> map2 = this.LJFF;
                    Scene scene = Scene.ALL_SERVICE_LAYOUT_DISPLAY;
                    ExpandCardInfo expandCardInfo = user.cardEntriesInfoV3;
                    if (expandCardInfo != null && (serviceInfo5 = expandCardInfo.getServiceInfo()) != null) {
                        defaultOrderCards3 = serviceInfo5.getDefaultOrderCards();
                    } else {
                        defaultOrderCards3 = null;
                    }
                    ExpandCardInfo expandCardInfo2 = user.cardEntriesInfoV3;
                    if (expandCardInfo2 != null && (serviceInfo4 = expandCardInfo2.getServiceInfo()) != null) {
                        displayCardIdList2 = serviceInfo4.getDisplayCardIdList();
                    } else {
                        displayCardIdList2 = null;
                    }
                    map2.put(scene, C10RI.LIZJ(defaultOrderCards3, displayCardIdList2));
                    HashMap<Scene, List<CardEntry>> map3 = this.LJFF;
                    Scene scene2 = Scene.ALL_SERVICE_LAYOUT_NOT_DISPLAY;
                    ExpandCardInfo expandCardInfo3 = user.cardEntriesInfoV3;
                    if (expandCardInfo3 != null && (serviceInfo3 = expandCardInfo3.getServiceInfo()) != null) {
                        defaultOrderCards4 = serviceInfo3.getDefaultOrderCards();
                    } else {
                        defaultOrderCards4 = null;
                    }
                    ExpandCardInfo expandCardInfo4 = user.cardEntriesInfoV3;
                    if (expandCardInfo4 != null && (serviceInfo2 = expandCardInfo4.getServiceInfo()) != null) {
                        displayCardIdList3 = serviceInfo2.getDisplayCardIdList();
                    }
                    List<CardEntry> listLIZLLL = C10RI.LIZLLL(defaultOrderCards4, displayCardIdList3);
                    if (listLIZLLL == null) {
                        listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
                    }
                    map3.put(scene2, listLIZLLL);
                    HashMap<Scene, List<CardEntry>> map4 = this.LJI;
                    ExpandCardInfo expandCardInfo5 = user.cardEntriesInfoV3;
                    if (expandCardInfo5 == null || (serviceInfo = expandCardInfo5.getServiceInfo()) == null || (listEmptyList2 = serviceInfo.getDefaultOrderCards()) == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    map4.put(scene2, listEmptyList2);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            HashMap<Scene, List<CardEntry>> map5 = this.LJFF;
            Scene scene3 = Scene.ALL_FUNCTION_LAYOUT_DISPLAY;
            ExpandCardInfo expandCardInfo6 = user.cardEntriesInfoV3;
            if (expandCardInfo6 != null && (functionInfo5 = expandCardInfo6.getFunctionInfo()) != null) {
                defaultOrderCards = functionInfo5.getDefaultOrderCards();
            } else {
                defaultOrderCards = null;
            }
            ExpandCardInfo expandCardInfo7 = user.cardEntriesInfoV3;
            if (expandCardInfo7 != null && (functionInfo4 = expandCardInfo7.getFunctionInfo()) != null) {
                displayCardIdList = functionInfo4.getDisplayCardIdList();
            } else {
                displayCardIdList = null;
            }
            map5.put(scene3, C10RI.LIZJ(defaultOrderCards, displayCardIdList));
            HashMap<Scene, List<CardEntry>> map6 = this.LJFF;
            Scene scene4 = Scene.ALL_FUNCTION_LAYOUT_NOT_DISPLAY;
            ExpandCardInfo expandCardInfo8 = user.cardEntriesInfoV3;
            if (expandCardInfo8 != null && (functionInfo3 = expandCardInfo8.getFunctionInfo()) != null) {
                defaultOrderCards2 = functionInfo3.getDefaultOrderCards();
            } else {
                defaultOrderCards2 = null;
            }
            ExpandCardInfo expandCardInfo9 = user.cardEntriesInfoV3;
            if (expandCardInfo9 != null && (functionInfo2 = expandCardInfo9.getFunctionInfo()) != null) {
                displayCardIdList4 = functionInfo2.getDisplayCardIdList();
            }
            List<CardEntry> listLIZLLL2 = C10RI.LIZLLL(defaultOrderCards2, displayCardIdList4);
            if (listLIZLLL2 == null) {
                listLIZLLL2 = CollectionsKt__CollectionsKt.emptyList();
            }
            map6.put(scene4, listLIZLLL2);
            HashMap<Scene, List<CardEntry>> map7 = this.LJI;
            ExpandCardInfo expandCardInfo10 = user.cardEntriesInfoV3;
            if (expandCardInfo10 == null || (functionInfo = expandCardInfo10.getFunctionInfo()) == null || (listEmptyList = functionInfo.getDefaultOrderCards()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            map7.put(scene4, listEmptyList);
            return;
        }
        ProfileCardEntryServiceManger.LJFF().getClass();
        List<CardEntry> listLIZJ = ProfileCardEntryServiceManger.LIZJ(user);
        if (listLIZJ == null) {
            listLIZJ = new ArrayList<>();
        }
        Map<String, ? extends Object> map8 = this.LJ;
        if (map8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonParams");
        } else {
            map = map8;
        }
        Iterator<CardEntry> it = listLIZJ.iterator();
        while (it.hasNext()) {
            CardEntry next = it.next();
            if (ProfileCardEntryServiceManger.LJFF().LJI(next.type, new C19408410pj(next, 0, 0, user, map, null))) {
                it.remove();
            }
        }
        ExpandCardInfo expandCardInfo11 = user.cardEntriesInfoV3;
        if (expandCardInfo11 != null && (showMoreCard = expandCardInfo11.getShowMoreCard()) != null) {
            listLIZJ.add(showMoreCard);
        }
        this.LJFF.put(Scene.FIXED_LAYOUT, listLIZJ);
    }

    public final void LIZLLL(Event event, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJIILIIL.setValue(new Pair<>(event, map));
    }

    public static void LJIIJ(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        InterfaceC19411810qH interfaceC19411810qH = c19408410pj.LJFF;
        if (interfaceC19411810qH != null) {
            interfaceC19411810qH.LIZ(iProfileCardEntryView, c19408410pj);
        }
        IHunterPreActiveService.LIZ.getClass();
        C1561810qdU.LIZIZ.LIZ("homepage_function_show", String.valueOf(c19408410pj.LIZLLL.type), new ArrayList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.10ps] */
    public final void LIZ(InterfaceC19410810q7 viewGroup, final Scene scene) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LJII.put(scene, viewGroup);
        List<CardEntry> list = this.LJFF.get(scene);
        if (list != null) {
            LJFF(viewGroup, list, scene, true, null);
        }
        viewGroup.Sx(new InterfaceC19416410r1() { // from class: X.10ps
            @Override // X.InterfaceC19416410r1
            public final void LIZ(int i, int i2) {
                Set mutableSet;
                Boolean boolValueOf;
                IProfileCardEntryView second;
                Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView> pair;
                InterfaceC19408910po first;
                IProfileCardEntryView iProfileCardEntryViewLIZJ;
                AbstractC19412610qP abstractC19412610qP;
                CardEntryManagerV2 cardEntryManagerV2 = this.LIZ;
                Scene scene2 = scene;
                cardEntryManagerV2.getClass();
                if (i <= i2 && i != -1 && i2 != -1) {
                    List<CardEntry> list2 = cardEntryManagerV2.LJFF.get(scene2);
                    if (list2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list2) {
                            CardEntry cardEntry = (CardEntry) obj;
                            C19409410pt c19409410pt = cardEntryManagerV2.LIZJ;
                            if (c19409410pt == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                                c19409410pt = null;
                            }
                            int i3 = cardEntry.type;
                            Map<Integer, ? extends Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView>> map = c19409410pt.LJIIIIZZ;
                            if (map != null && map.get(Integer.valueOf(i3)) != null) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        int i4 = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if (i <= i4 && i4 <= i2) {
                                arrayList2.add(next);
                            }
                            i4 = i5;
                        }
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(Integer.valueOf(((CardEntry) it2.next()).type));
                        }
                        mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList3);
                    } else {
                        mutableSet = null;
                    }
                    List<CardEntry> list3 = cardEntryManagerV2.LJFF.get(scene2);
                    if (list3 != null) {
                        for (CardEntry cardEntry2 : list3) {
                            int i6 = cardEntry2.type;
                            boolean z = cardEntryManagerV2.LJIIIIZZ.get(i6);
                            if (mutableSet != null) {
                                boolValueOf = Boolean.valueOf(mutableSet.contains(Integer.valueOf(i6)));
                            } else {
                                boolValueOf = null;
                            }
                            boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
                            if (z != zLIZIZ) {
                                cardEntryManagerV2.LJIIIIZZ.put(i6, zLIZIZ);
                                C19409410pt c19409410pt2 = cardEntryManagerV2.LIZJ;
                                if (c19409410pt2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    c19409410pt2 = null;
                                }
                                Map<Integer, ? extends Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView>> map2 = c19409410pt2.LJIIIIZZ;
                                if (map2 != null && (pair = map2.get(Integer.valueOf(i6))) != null && (first = pair.getFirst()) != null) {
                                    C19409410pt c19409410pt3 = cardEntryManagerV2.LIZJ;
                                    if (c19409410pt3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("context");
                                        c19409410pt3 = null;
                                    }
                                    C19408410pj c19408410pjLIZ = c19409410pt3.LIZ(i6);
                                    C19409410pt c19409410pt4 = cardEntryManagerV2.LIZJ;
                                    if (c19409410pt4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("context");
                                        c19409410pt4 = null;
                                    }
                                    IProfileCardEntryView iProfileCardEntryViewLIZJ2 = c19409410pt4.LIZJ(i6);
                                    if (!(iProfileCardEntryViewLIZJ2 instanceof AbstractC19412610qP) || (abstractC19412610qP = (AbstractC19412610qP) iProfileCardEntryViewLIZJ2) == null || (iProfileCardEntryViewLIZJ = abstractC19412610qP.getCardEntryViewImplA()) == null) {
                                        C19409410pt c19409410pt5 = cardEntryManagerV2.LIZJ;
                                        if (c19409410pt5 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("context");
                                            c19409410pt5 = null;
                                        }
                                        iProfileCardEntryViewLIZJ = c19409410pt5.LIZJ(i6);
                                    }
                                    first.LJII(c19408410pjLIZ, iProfileCardEntryViewLIZJ, zLIZIZ);
                                }
                                if (zLIZIZ) {
                                    C19408410pj c19408410pj = cardEntryManagerV2.LJIIL.get(Integer.valueOf(cardEntry2.type));
                                    Pair<InterfaceC19408910po, IProfileCardEntryView> pair2 = cardEntryManagerV2.LJIIJJI.get(Integer.valueOf(cardEntry2.type));
                                    if (pair2 != null) {
                                        second = pair2.getSecond();
                                    } else {
                                        second = null;
                                    }
                                    if (c19408410pj != null && second != null) {
                                        Boolean bool = cardEntryManagerV2.LJIILJJIL.get(Integer.valueOf(cardEntry2.type));
                                        Boolean bool2 = Boolean.TRUE;
                                        if (!Intrinsics.areEqual(bool, bool2)) {
                                            CardEntryManagerV2.LJIIJ(second, c19408410pj);
                                            cardEntryManagerV2.LJIILJJIL.put(Integer.valueOf(cardEntry2.type), bool2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }, scene);
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((C1036120cxb) it.next()).LIZJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, X.10pq] */
    public final void LJIIIZ(User user, FragmentActivity activity, Map<String, ? extends Object> params) {
        String str;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        List<C1036120cxb> list = this.LIZIZ;
        Page page = this.LIZ;
        Intrinsics.checkNotNullParameter(page, "page");
        ArrayList arrayList = new ArrayList();
        int i = C19410110q0.LIZ[page.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    arrayList.add(new CardEntryManageAbility());
                    arrayList.add(new CardEntryNoticeAbility());
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                arrayList.add(new CardEntryManageAbility());
            }
        } else {
            ExpandCardInfo expandCardInfo = AccountProxyService.userService().getCurUser().cardEntriesInfoV3;
            if (expandCardInfo != null) {
                Integer forbidEdit = expandCardInfo.getForbidEdit();
                if (forbidEdit == null || forbidEdit.intValue() != 1) {
                    arrayList.add(new C1036110cxa());
                }
            } else {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                CallResult callResult = callScope.getCallResult();
                arrayList.add(new C1036110cxa());
                ?? r1 = Unit.INSTANCE;
                callResult.value = r1;
                callScope.setHasMatched(true);
                DefaultAccountFlavorService.LIZ().isCurrentAppCallOnAdapted();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = r1;
                }
                callScope.getCallResult();
            }
            arrayList.add(new CardEntryNoticeAbility());
            arrayList.add(new CardEntryInsertParamsAbility());
        }
        arrayList.add(new CardEntryAdMobAbility());
        ((ArrayList) list).addAll(arrayList);
        this.LJ = params;
        ALambdaS261S0300000_38 aLambdaS261S0300000_38 = new ALambdaS261S0300000_38(this, activity, user, 23);
        C19409410pt c19409410pt = new C19409410pt();
        aLambdaS261S0300000_38.invoke(c19409410pt);
        this.LIZJ = c19409410pt;
        this.LIZLLL = activity;
        if (C10W6.LJIL(user)) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        this.LJIIJ = new C19409210pr(str);
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult2 = callScope2.getCallResult();
            C19409210pr c19409210pr = this.LJIIJ;
            if (c19409210pr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageDurationUtils");
                c19409210pr = null;
            }
            callResult2.value = new C19409110pq(user, c19409210pr);
        }
        this.LJIIIZ = (C19409110pq) callScope2.getCallResult().value;
        LJIIIIZZ(user);
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            C1036120cxb c1036120cxb = (C1036120cxb) it.next();
            C19409410pt c19409410pt2 = this.LIZJ;
            if (c19409410pt2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                c19409410pt2 = null;
            }
            c1036120cxb.LIZIZ(c19409410pt2);
        }
        this.LJIILIIL.observe(activity, new C511240JuZ(new ALambdaS922S0100000_38(this, 642)));
    }

    public final void LJFF(InterfaceC19410810q7 interfaceC19410810q7, List<? extends CardEntry> list, Scene scene, boolean z, Set<Integer> set) {
        final InterfaceC19408910po interfaceC19408910poLJ;
        InterfaceC19408910po interfaceC19408910po;
        boolean z2;
        Object obj;
        boolean zBooleanValue;
        Boolean bool;
        Map<String, Object> second;
        final AbstractC19412610qP abstractC19412610qP;
        IProfileCardEntryView second2;
        boolean z3;
        Object obj2;
        boolean zBooleanValue2;
        Boolean bool2;
        Map<String, Object> second3;
        boolean z4;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj3 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            CardEntry cardEntry = (CardEntry) obj3;
            long jNanoTime = System.nanoTime();
            if (set != null) {
                set.add(Integer.valueOf(cardEntry.type));
            }
            int size = list.size();
            C19409410pt c19409410pt = this.LIZJ;
            if (c19409410pt == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                c19409410pt = null;
            }
            User user = c19409410pt.LIZLLL;
            Map<String, ? extends Object> map = this.LJ;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonParams");
                map = null;
            }
            Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
            if (!z) {
                if (this.LJIIL.get(Integer.valueOf(cardEntry.type)) == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                mutableMap.put("PARAM_IS_FIRST_CARD", Boolean.valueOf(z4));
            }
            C19409110pq c19409110pq = this.LJIIIZ;
            if (c19409110pq == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardMobParams");
                c19409110pq = null;
            }
            final C19408410pj c19408410pj = new C19408410pj(cardEntry, i, size, user, mutableMap, c19409110pq);
            this.LJIIL.put(Integer.valueOf(cardEntry.type), c19408410pj);
            Pair<InterfaceC19408910po, IProfileCardEntryView> pair = this.LJIIJJI.get(Integer.valueOf(cardEntry.type));
            if (pair != null) {
                pair.getFirst().LIZIZ(LJI(pair.getSecond()), c19408410pj);
                InterfaceC19408910po first = pair.getFirst();
                IProfileCardEntryView iProfileCardEntryViewLJI = LJI(pair.getSecond());
                C19409410pt c19409410pt2 = this.LIZJ;
                if (c19409410pt2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    c19409410pt2 = null;
                }
                int i3 = cardEntry.type;
                SparseBooleanArray sparseBooleanArray = c19409410pt2.LJII;
                if (sparseBooleanArray != null) {
                    z3 = sparseBooleanArray.get(i3);
                } else {
                    z3 = false;
                }
                Pair<Event, Map<String, Object>> value = this.LJIILIIL.getValue();
                if (value != null && (second3 = value.getSecond()) != null) {
                    obj2 = second3.get("page_visible");
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof Boolean) && (bool2 = (Boolean) obj2) != null) {
                    zBooleanValue2 = bool2.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
                first.LIZ(iProfileCardEntryViewLJI, z3, zBooleanValue2);
                C19409110pq c19409110pq2 = this.LJIIIZ;
                if (c19409110pq2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cardMobParams");
                    c19409110pq2 = null;
                }
                c19409110pq2.LIZLLL(cardEntry.type, jNanoTime, false);
            } else {
                String str = cardEntry.cardId;
                if (str == null) {
                    str = "";
                }
                final IProfileCardEntryView iProfileCardEntryViewHt = interfaceC19410810q7.Ht(str, scene, cardEntry.type);
                if (this.LIZ == Page.ALL_SERVICE) {
                    ProfileCardEntryServiceManger profileCardEntryServiceMangerLJFF = ProfileCardEntryServiceManger.LJFF();
                    int i4 = cardEntry.type;
                    FragmentActivity fragmentActivity = this.LIZLLL;
                    if (fragmentActivity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                        fragmentActivity = null;
                    }
                    profileCardEntryServiceMangerLJFF.getClass();
                    IProfileCardEntryView cardEntryViewImplA = ((AbstractC19412610qP) iProfileCardEntryViewHt).getCardEntryViewImplA();
                    if (profileCardEntryServiceMangerLJFF.LIZIZ.get(i4) == null) {
                        interfaceC19408910poLJ = C10QP.a.LIZJ(c19408410pj, cardEntryViewImplA, fragmentActivity);
                    } else {
                        interfaceC19408910poLJ = profileCardEntryServiceMangerLJFF.LIZIZ.get(i4).LIZJ(c19408410pj, cardEntryViewImplA, fragmentActivity);
                    }
                } else {
                    ProfileCardEntryServiceManger profileCardEntryServiceMangerLJFF2 = ProfileCardEntryServiceManger.LJFF();
                    int i5 = cardEntry.type;
                    FragmentActivity fragmentActivity2 = this.LIZLLL;
                    if (fragmentActivity2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                        fragmentActivity2 = null;
                    }
                    interfaceC19408910poLJ = profileCardEntryServiceMangerLJFF2.LJ(i5, c19408410pj, iProfileCardEntryViewHt, fragmentActivity2);
                }
                if (interfaceC19408910poLJ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("type ");
                    sb.append(cardEntry.type);
                    sb.append(" listener is null");
                    PandaLog.LIZIZ("CardEntryManager2", StringBuilderCache.release(sb));
                    i = i2;
                } else {
                    final int i6 = cardEntry.type;
                    if ((iProfileCardEntryViewHt instanceof AbstractC19412610qP) && (abstractC19412610qP = (AbstractC19412610qP) iProfileCardEntryViewHt) != null) {
                        interfaceC19408910po = interfaceC19408910poLJ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abstractC19412610qP, new View.OnClickListener() { // from class: X.10pp
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, ViewOnClickListenerC19409010pp.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC19409010pp viewOnClickListenerC19409010pp, View view) {
                                String simpleName = null;
                                if (!NoDoubleClickUtils.isDoubleClick(abstractC19412610qP)) {
                                    C19408410pj c19408410pj2 = this.LJIIL.get(Integer.valueOf(i6));
                                    if (c19408410pj2 == null) {
                                        c19408410pj2 = c19408410pj;
                                    }
                                    InterfaceC19408910po interfaceC19408910po2 = interfaceC19408910poLJ;
                                    IProfileCardEntryView cardEntryViewImplA2 = ((AbstractC19412610qP) iProfileCardEntryViewHt).getCardEntryViewImplA();
                                    FragmentActivity fragmentActivity3 = this.LIZLLL;
                                    if (fragmentActivity3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                                        fragmentActivity3 = null;
                                    }
                                    if (!interfaceC19408910po2.LJFF(c19408410pj2, cardEntryViewImplA2, fragmentActivity3)) {
                                        FragmentActivity fragmentActivity4 = this.LIZLLL;
                                        if (fragmentActivity4 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("activity");
                                            fragmentActivity4 = null;
                                        }
                                        SmartRouter.buildRoute(fragmentActivity4, c19408410pj2.LIZLLL.gotoUrl).open();
                                    }
                                    InterfaceC19411810qH interfaceC19411810qH = c19408410pj2.LJFF;
                                    if (interfaceC19411810qH != null) {
                                        interfaceC19411810qH.LIZIZ(iProfileCardEntryViewHt, c19408410pj2);
                                    }
                                    CardEntryManagerV2 cardEntryManagerV2 = this;
                                    Event event = Event.CARD_CLICK;
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("params", c19408410pj2);
                                    cardEntryManagerV2.LIZLLL(event, linkedHashMap);
                                    AnonymousClass1156.LIZ(i6);
                                }
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(System.currentTimeMillis());
                                        sb2.append(",2,");
                                        sb2.append(viewOnClickListenerC19409010pp.toString());
                                        sb2.append(',');
                                        if (view != null) {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb2.append(simpleName);
                                        sb2.append(',');
                                        sb2.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb2.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.CardEntryManagerV2$bindClickListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_profile_cardentry_CardEntryManagerV2$bindClickListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    } else {
                        interfaceC19408910po = interfaceC19408910poLJ;
                    }
                    this.LJIIJJI.put(Integer.valueOf(cardEntry.type), new Pair<>(interfaceC19408910po, iProfileCardEntryViewHt));
                    if (!z) {
                        IProfileCardEntryView iProfileCardEntryViewLJI2 = LJI(iProfileCardEntryViewHt);
                        Pair<Event, Map<String, Object>> value2 = this.LJIILIIL.getValue();
                        if (value2 != null && (second = value2.getSecond()) != null) {
                            obj = second.get("page_visible");
                        } else {
                            obj = null;
                        }
                        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        z2 = true;
                        interfaceC19408910po.LIZ(iProfileCardEntryViewLJI2, true, zBooleanValue);
                    } else {
                        z2 = true;
                    }
                    C19409110pq c19409110pq3 = this.LJIIIZ;
                    if (c19409110pq3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cardMobParams");
                        c19409110pq3 = null;
                    }
                    c19409110pq3.LIZLLL(cardEntry.type, jNanoTime, z2);
                }
            }
            Pair<InterfaceC19408910po, IProfileCardEntryView> pair2 = this.LJIIJJI.get(Integer.valueOf(cardEntry.type));
            if (pair2 != null && (second2 = pair2.getSecond()) != null) {
                arrayList.add(new Pair(Integer.valueOf(cardEntry.type), second2));
            }
            i = i2;
        }
        interfaceC19410810q7.UI(scene, arrayList);
    }
}
