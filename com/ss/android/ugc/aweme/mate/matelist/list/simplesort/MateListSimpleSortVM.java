package com.ss.android.ugc.aweme.mate.matelist.list.simplesort;

import X.C1748690vUu;
import X.C194921117s;
import X.C370730EYq;
import X.C370800EYx;
import X.C370810EYy;
import X.C375100EgT;
import X.C556160Lkp;
import X.InterfaceC370710EYo;
import X.InterfaceC375090EgS;
import X.InterfaceC375120EgV;
import Y.AObjectS148S0100000_8;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.mate.matelist.experiment.EnableCFInMateSection;
import com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class MateListSimpleSortVM extends ViewModel implements InterfaceC375090EgS {
    public static final /* synthetic */ int g = 0;
    public final MutableStateFlow<List<InterfaceC375120EgV>> a;
    public final List<InterfaceC375120EgV> b;
    public final MutableStateFlow c;
    public InterfaceC370710EYo d;
    public Function0<? extends MutableStateFlow<C370730EYq>> e;
    public CoroutineScope f;

    public MateListSimpleSortVM() {
        MutableStateFlow<List<InterfaceC375120EgV>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this.a = MutableStateFlow;
        this.b = new ArrayList();
        this.c = MutableStateFlow;
    }

    @Override // X.InterfaceC375090EgS
    public final void wy0() {
        CoroutineScope coroutineScope = this.f;
        if (coroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new MateListSimpleSortVM$notifySimpleSortResult$1(this, null), 2, null);
    }

    public final void cl1(Function0<? extends MutableStateFlow<C370730EYq>> flowProvider) {
        Intrinsics.checkNotNullParameter(flowProvider, "flowProvider");
        this.e = flowProvider;
        CoroutineScope coroutineScope = this.f;
        if (coroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1(flowProvider, this, null), 3, null);
    }

    public static boolean al1(User user) {
        if (!C194921117s.LIZIZ.isExperimentOn() || CloseFriendsDataService.INSTANCE.LJIILJJIL(user.getUid()) != CloseFriendRelationStatus.Mutual) {
            if (CloseFriendsRelationService.LIZIZ.LIZLLL() && CloseFriendsDataService.INSTANCE.LJIILJJIL(user.getUid()).isForwardCf()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC375090EgS
    public final C375100EgT ID(List<? extends InterfaceC375120EgV> mateList) {
        Intrinsics.checkNotNullParameter(mateList, "mateList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ((ArrayList) this.b).clear();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (InterfaceC375120EgV interfaceC375120EgV : mateList) {
            User user = interfaceC375120EgV.user();
            if (user != null) {
                if (((Boolean) EnableCFInMateSection.LIZ.getValue()).booleanValue()) {
                    if (al1(user)) {
                        List arrayList = (List) linkedHashMap.get("cf_title");
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        linkedHashMap.put("cf_title", arrayList);
                        arrayList.add(interfaceC375120EgV);
                        i2++;
                    }
                    String strZk1 = Zk1(user, false);
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = strZk1.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    List arrayList2 = (List) linkedHashMap.get(lowerCase);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    linkedHashMap.put(lowerCase, arrayList2);
                    arrayList2.add(interfaceC375120EgV);
                } else if (al1(user)) {
                    List arrayList3 = (List) linkedHashMap.get("cf_title");
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    linkedHashMap.put("cf_title", arrayList3);
                    arrayList3.add(interfaceC375120EgV);
                    i2++;
                } else {
                    String strZk12 = Zk1(user, false);
                    Locale ROOT2 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                    String lowerCase2 = strZk12.toLowerCase(ROOT2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    List arrayList4 = (List) linkedHashMap.get(lowerCase2);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    linkedHashMap.put(lowerCase2, arrayList4);
                    arrayList4.add(interfaceC375120EgV);
                }
                i3++;
            }
        }
        Pair pair = TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(i3));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        ArrayList arrayList5 = new ArrayList();
        C370810EYy c370810EYy = new C370810EYy(1);
        if (bl1(arrayList5, "cf_title", linkedHashMap, c370810EYy)) {
            ((ArrayList) this.b).add(c370810EYy);
        }
        do {
            String strValueOf = String.valueOf((char) (i + 97));
            C370800EYx c370800EYx = new C370800EYx(i);
            if (bl1(arrayList5, strValueOf, linkedHashMap, c370800EYx)) {
                ((ArrayList) this.b).add(c370800EYx);
            }
            i++;
        } while (i < 26);
        C370800EYx c370800EYx2 = new C370800EYx(-1);
        if (bl1(arrayList5, "#", linkedHashMap, c370800EYx2)) {
            ((ArrayList) this.b).add(c370800EYx2);
        }
        return new C375100EgT(arrayList5, iIntValue2, iIntValue);
    }

    public static String Zk1(User user, boolean z) {
        String string = StringsKt__StringsKt.trim((CharSequence) UserNameUtils.LIZIZ(user, "")).toString();
        if (z) {
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createLetterTitle_removeSpaceName_");
            sb.append(string);
            socialLog.LIZLLL("mate_list_sort", StringBuilderCache.release(sb));
        }
        if (!StringExtKt.isNotNullOrEmpty(string)) {
            return "#";
        }
        return IMProxy.get().getContactService().LJJJLIIL(string, "#", true);
    }

    public static boolean bl1(List list, String str, Map map, InterfaceC375120EgV interfaceC375120EgV) {
        if (map.containsKey(str)) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            if (C1748690vUu.LIZIZ((Collection) linkedHashMap.get(str))) {
                ArrayList arrayList = (ArrayList) list;
                arrayList.add(interfaceC375120EgV);
                Object obj = linkedHashMap.get(str);
                Intrinsics.checkNotNull(obj);
                arrayList.addAll((Collection) obj);
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Yk1(Fragment lifecycleOwner, MateListDataVM dataManager, CoroutineScope mainScope, MutableStateFlow bizTopPosition) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(mainScope, "mainScope");
        Intrinsics.checkNotNullParameter(bizTopPosition, "bizTopPosition");
        this.f = mainScope;
        this.d = dataManager;
        final AObjectS148S0100000_8 aObjectS148S0100000_8 = new AObjectS148S0100000_8(this, 26);
        C556160Lkp.LIZ.LJIIIZ(aObjectS148S0100000_8);
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0FEM
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                C556160Lkp.LIZ.LJIILJJIL(aObjectS148S0100000_8);
            }
        });
        CoroutineScope coroutineScope = this.f;
        if (coroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MateListSimpleSortVM$observeBizTopPositionChange$1(bizTopPosition, this, null), 3, null);
    }
}
