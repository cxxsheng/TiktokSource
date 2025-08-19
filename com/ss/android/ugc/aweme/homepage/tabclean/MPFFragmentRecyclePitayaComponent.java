package com.ss.android.ugc.aweme.homepage.tabclean;

import X.C039G;
import X.C0O4K;
import X.C0XRW;
import X.C1AI4;
import X.C1BN0;
import X.C1BTA;
import X.C20018613Ef;
import X.C21288718Cs;
import X.C2183791ARy;
import X.C2208281BOd;
import X.C2208391BOo;
import X.C2208401BOp;
import X.C2208841BQh;
import X.C2208851BQi;
import X.C2208861BQj;
import X.C788130Up6;
import X.C806920VeJ;
import X.InterfaceC1234520i7b;
import X.InterfaceC2208891BQm;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.HomepageFragmentRecyclePitayaExp;
import com.ss.android.ugc.aweme.homepage.tabclean.MPFFragmentRecyclePitayaComponent;
import com.ss.android.ugc.aweme.homepage.tabclean.exp.HpTabFragmentLowMemoryExp;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class MPFFragmentRecyclePitayaComponent extends BaseComponent<ViewModel> implements C0XRW {
    public static final /* synthetic */ Collection f;
    public InterfaceC2208891BQm a;
    public boolean b;
    public final MPFFragmentRecyclePitayaComponent$pitayaMessageHandler$1 c = new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.homepage.tabclean.MPFFragmentRecyclePitayaComponent$pitayaMessageHandler$1
        @Override // com.bytedance.pitaya.api.PTYMessageHandler
        public JSONObject onMessage(JSONObject message) {
            ITopTabAbility topTabAbility;
            IHomeBottomTabAbility bottomTabAbility;
            Boolean bool;
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            Intrinsics.checkNotNullParameter(message, "message");
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pitayaMessageHandler onMessage message: ");
            sb.append(message);
            c806920VeJ.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb));
            String strOptString = message.optString("action_name");
            if (Intrinsics.areEqual(strOptString, "hp_get_tab_status")) {
                MPFFragmentRecyclePitayaComponent mPFFragmentRecyclePitayaComponent = this.this$0;
                mPFFragmentRecyclePitayaComponent.getClass();
                List listLIZ = C2208281BOd.LIZ();
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) listLIZ).iterator();
                while (it.hasNext()) {
                    C2208401BOp c2208401BOp = (C2208401BOp) it.next();
                    C2208841BQh c2208841BQh = new C2208841BQh(c2208401BOp.LIZ, null, null, new ArrayList());
                    C1AI4 c1ai4 = (C1AI4) ((LinkedHashMap) mPFFragmentRecyclePitayaComponent.d).get(c2208401BOp.LIZ);
                    if (c1ai4 != null && c1ai4.LIZ != MPFFragmentRecyclePitayaComponent.CurrentTabStatus.Recycled) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    List<String> listLIZ2 = HomepageFragmentRecyclePitayaExp.LIZ().LIZ();
                    if (listLIZ2 != null && listLIZ2.contains(c2208401BOp.LIZ)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c2208841BQh.LIZIZ(Boolean.valueOf(z2));
                    c2208841BQh.LIZJ(Boolean.valueOf(z3));
                    List<C2208391BOo> list = c2208401BOp.LIZLLL;
                    if (list != null) {
                        for (C2208391BOo c2208391BOo : list) {
                            C2208841BQh c2208841BQh2 = new C2208841BQh(c2208391BOo.LIZ, null, null, new ArrayList());
                            C1AI4 c1ai42 = (C1AI4) ((LinkedHashMap) mPFFragmentRecyclePitayaComponent.d).get(c2208391BOo.LIZ);
                            if (c1ai42 != null && c1ai42.LIZ != MPFFragmentRecyclePitayaComponent.CurrentTabStatus.Recycled) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            List<String> listLIZ3 = HomepageFragmentRecyclePitayaExp.LIZ().LIZ();
                            if (listLIZ3 != null && listLIZ3.contains(c2208391BOo.LIZ)) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            c2208841BQh2.LIZIZ(Boolean.valueOf(z4));
                            c2208841BQh2.LIZJ(Boolean.valueOf(z5));
                            List<C2208391BOo> list2 = c2208391BOo.LJFF;
                            if (list2 != null) {
                                for (C2208391BOo c2208391BOo2 : list2) {
                                    C2208841BQh c2208841BQh3 = new C2208841BQh(c2208391BOo2.LIZ, null, null, new ArrayList());
                                    C1AI4 c1ai43 = (C1AI4) ((LinkedHashMap) mPFFragmentRecyclePitayaComponent.d).get(c2208391BOo2.LIZ);
                                    if (c1ai43 != null && c1ai43.LIZ != MPFFragmentRecyclePitayaComponent.CurrentTabStatus.Recycled) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    List<String> listLIZ4 = HomepageFragmentRecyclePitayaExp.LIZ().LIZ();
                                    if (listLIZ4 != null && listLIZ4.contains(c2208391BOo2.LIZ)) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    c2208841BQh3.LIZIZ(Boolean.valueOf(z6));
                                    c2208841BQh3.LIZJ(Boolean.valueOf(z7));
                                    c2208841BQh2.LIZ().add(c2208841BQh3);
                                }
                            }
                            c2208841BQh.LIZ().add(c2208841BQh2);
                        }
                    }
                    arrayList.add(c2208841BQh);
                }
                C2208851BQi c2208851BQi = new C2208851BQi(null, null);
                InterfaceC2208891BQm interfaceC2208891BQm = mPFFragmentRecyclePitayaComponent.a;
                if (interfaceC2208891BQm != null) {
                    interfaceC2208891BQm.LIZ();
                    bool = Boolean.TRUE;
                } else {
                    bool = Boolean.FALSE;
                }
                c2208851BQi.LIZ(bool);
                List<String> listLIZ5 = HomepageFragmentRecyclePitayaExp.LIZ().LIZ();
                if (listLIZ5 != null && listLIZ5.contains("side_bar")) {
                    z = true;
                } else {
                    z = false;
                }
                c2208851BQi.LIZIZ(Boolean.valueOf(z));
                JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(new C2208861BQj(arrayList, c2208851BQi));
                C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getHomePageTabAndSideBarStatus result: ");
                sb2.append(jSONObject);
                c806920VeJ2.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb2));
                return jSONObject;
            }
            if (Intrinsics.areEqual(strOptString, "hp_tab_recycle_event")) {
                final MPFFragmentRecyclePitayaComponent mPFFragmentRecyclePitayaComponent2 = this.this$0;
                mPFFragmentRecyclePitayaComponent2.getClass();
                JSONArray jSONArrayOptJSONArray = message.optJSONArray("clean_tab_list");
                if (jSONArrayOptJSONArray == null) {
                    c806920VeJ.LIZLLL("MPFFragmentRecyclePitayaComponent", "handleTabRecycleEvent cleanTabListJsonArray is null");
                    return null;
                }
                int length = jSONArrayOptJSONArray.length();
                ArrayList arrayList2 = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    arrayList2.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                }
                if (arrayList2.isEmpty()) {
                    C806920VeJ.LIZIZ.LIZLLL("MPFFragmentRecyclePitayaComponent", "handleTabRecycleEvent cleanTabList is empty");
                    return null;
                }
                final ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    String str = (String) next;
                    C1BTA c1bta = C1BTA.LIZIZ;
                    Intrinsics.checkNotNull(str);
                    if (Intrinsics.areEqual(c1bta.LJIJJLI(str), "homepage_bottom")) {
                        arrayList3.add(next);
                    }
                }
                final ArrayList arrayList4 = new ArrayList();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    String str2 = (String) next2;
                    C1BTA c1bta2 = C1BTA.LIZIZ;
                    Intrinsics.checkNotNull(str2);
                    if (Intrinsics.areEqual(c1bta2.LJIJJLI(str2), "homepage_home")) {
                        arrayList4.add(next2);
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    Object next3 = it4.next();
                    String str3 = (String) next3;
                    C1BTA c1bta3 = C1BTA.LIZIZ;
                    Intrinsics.checkNotNull(str3);
                    if (Intrinsics.areEqual(c1bta3.LJIJJLI(str3), "homepage_hot_container")) {
                        arrayList5.add(next3);
                    }
                }
                boolean zContains = arrayList2.contains("side_bar");
                C806920VeJ c806920VeJ3 = C806920VeJ.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handleTabRecycleEvent bottomTabList: ");
                sb3.append(arrayList3);
                sb3.append(", topTabList: ");
                sb3.append(arrayList4);
                sb3.append(", xTabList: ");
                sb3.append(arrayList5);
                sb3.append(", hasSideBar: ");
                sb3.append(zContains);
                c806920VeJ3.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb3));
                if (zContains) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("cleanSideBarFragment pitayaTraceId ");
                    sb4.append((String) null);
                    c806920VeJ3.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb4));
                    List<String> listLIZ6 = HomepageFragmentRecyclePitayaExp.LIZ().LIZ();
                    if (listLIZ6 != null && listLIZ6.contains("side_bar")) {
                        c806920VeJ3.LIZ("MPFFragmentRecyclePitayaComponent", "cleanSideBarFragment, but sidebar in blacklist");
                        C20018613Ef.LIZIZ("homepage_left_sidebar", 1, "side_bar", "", "tab_in_black_list", 3);
                    }
                    InterfaceC2208891BQm interfaceC2208891BQm2 = mPFFragmentRecyclePitayaComponent2.a;
                    if (interfaceC2208891BQm2 != null) {
                        interfaceC2208891BQm2.LIZIZ(AFLambdaS405S0000000_46.get$arr$(163));
                    }
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("cleanBottomTabFragment tabList ");
                sb5.append(arrayList3);
                sb5.append(", pitayaTraceId ");
                sb5.append((String) null);
                c806920VeJ3.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb5));
                if (!arrayList3.isEmpty() && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
                    final String strCurrentShowTab = bottomTabAbility.currentShowTab();
                    if (strCurrentShowTab.length() != 0) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("cleanBottomTabFragment currentShowBottomTabId ");
                        sb6.append(strCurrentShowTab);
                        sb6.append(", pitayaTraceId ");
                        sb6.append((String) null);
                        c806920VeJ3.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb6));
                        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1BQl
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                List<String> list3 = arrayList3;
                                MPFFragmentRecyclePitayaComponent mPFFragmentRecyclePitayaComponent3 = mPFFragmentRecyclePitayaComponent2;
                                String str4 = strCurrentShowTab;
                                for (String str5 : list3) {
                                    if (!mPFFragmentRecyclePitayaComponent3.d.containsKey(str5)) {
                                        C806920VeJ c806920VeJ4 = C806920VeJ.LIZIZ;
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("cleanBottomTabFragment tabId ");
                                        sb7.append(str5);
                                        sb7.append(", tabVisitedRecord not contains it, continue");
                                        c806920VeJ4.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb7));
                                        C20018613Ef.LIZIZ(str5, 1, "homepage_bottom", str4, "tab_not_visited", 1);
                                    } else if (Intrinsics.areEqual(str5, str4)) {
                                        C806920VeJ c806920VeJ5 = C806920VeJ.LIZIZ;
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("cleanBottomTabFragment tabId ");
                                        sb8.append(str5);
                                        sb8.append(", currentShowBottomTabId: ");
                                        sb8.append(str4);
                                        sb8.append(", continue");
                                        c806920VeJ5.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb8));
                                        C20018613Ef.LIZIZ(str5, 1, "homepage_bottom", str4, "in_target_tab", 2);
                                    } else {
                                        List<String> listLIZ7 = HomepageFragmentRecyclePitayaExp.LIZ().LIZ();
                                        if (listLIZ7 != null && listLIZ7.contains(str5)) {
                                            C806920VeJ c806920VeJ6 = C806920VeJ.LIZIZ;
                                            StringBuilder sb9 = StringBuilderCache.get();
                                            sb9.append("cleanBottomTabFragment tabId ");
                                            sb9.append(str5);
                                            sb9.append(" in black list");
                                            c806920VeJ6.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb9));
                                            C20018613Ef.LIZIZ(str5, 1, "homepage_bottom", str4, "tab_in_black_list", 3);
                                        } else {
                                            C806920VeJ c806920VeJ7 = C806920VeJ.LIZIZ;
                                            StringBuilder sb10 = StringBuilderCache.get();
                                            sb10.append("cleanBottomTabFragment destroyBottomTabFragmentByTabId ");
                                            sb10.append(str5);
                                            c806920VeJ7.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb10));
                                            StringBuilder sb11 = StringBuilderCache.get();
                                            sb11.append("destroyBottomTabFragmentByTabId tabId ");
                                            sb11.append(str5);
                                            sb11.append(", reason ");
                                            sb11.append("");
                                            c806920VeJ7.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb11));
                                            IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                                            if (bottomTabAbility2 != null) {
                                                bottomTabAbility2.hg0(str5);
                                            }
                                            C20018613Ef.LIZIZ(str5, 0, "homepage_bottom", str4, null, null);
                                            C1AI4 c1ai44 = (C1AI4) ((LinkedHashMap) mPFFragmentRecyclePitayaComponent3.d).get(str5);
                                            if (c1ai44 != null) {
                                                MPFFragmentRecyclePitayaComponent.CurrentTabStatus currentTabStatus = MPFFragmentRecyclePitayaComponent.CurrentTabStatus.Recycled;
                                                Intrinsics.checkNotNullParameter(currentTabStatus, "<set-?>");
                                                c1ai44.LIZ = currentTabStatus;
                                            }
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("cleanTopTabFragment tabList ");
                sb7.append(arrayList4);
                sb7.append(", pitayaTraceId ");
                sb7.append((String) null);
                c806920VeJ3.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb7));
                if (!arrayList4.isEmpty() && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
                    final String strCurrentShowTab2 = topTabAbility.currentShowTab();
                    if (strCurrentShowTab2.length() != 0) {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("cleanTopTabFragment currentShowTopTabId ");
                        sb8.append(strCurrentShowTab2);
                        sb8.append(", pitayaTraceId ");
                        sb8.append((String) null);
                        c806920VeJ3.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb8));
                        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.1BQk
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Pair<Boolean, Boolean> pairJE;
                                Boolean first;
                                List<String> list3 = arrayList4;
                                MPFFragmentRecyclePitayaComponent mPFFragmentRecyclePitayaComponent3 = mPFFragmentRecyclePitayaComponent2;
                                String str4 = strCurrentShowTab2;
                                for (String str5 : list3) {
                                    if (!mPFFragmentRecyclePitayaComponent3.d.containsKey(str5)) {
                                        C806920VeJ c806920VeJ4 = C806920VeJ.LIZIZ;
                                        StringBuilder sb9 = StringBuilderCache.get();
                                        sb9.append("cleanTopTabFragment tabId ");
                                        sb9.append(str5);
                                        sb9.append(", tabVisitedRecord not contains it, continue");
                                        c806920VeJ4.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb9));
                                        C20018613Ef.LIZIZ(str5, 1, "homepage_home", str4, "tab_not_visited", 1);
                                    } else if (Intrinsics.areEqual(str5, str4)) {
                                        C806920VeJ c806920VeJ5 = C806920VeJ.LIZIZ;
                                        StringBuilder sb10 = StringBuilderCache.get();
                                        sb10.append("cleanTopTabFragment tabId ");
                                        sb10.append(str5);
                                        sb10.append(", currentShowTopTabId: ");
                                        sb10.append(str4);
                                        sb10.append(", continue");
                                        c806920VeJ5.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb10));
                                        C20018613Ef.LIZIZ(str5, 1, "homepage_home", str4, "in_target_tab", 2);
                                    } else {
                                        List<String> listLIZ7 = HomepageFragmentRecyclePitayaExp.LIZ().LIZ();
                                        if (listLIZ7 != null && listLIZ7.contains(str5)) {
                                            C806920VeJ c806920VeJ6 = C806920VeJ.LIZIZ;
                                            StringBuilder sb11 = StringBuilderCache.get();
                                            sb11.append("cleanTopTabFragment tabId ");
                                            sb11.append(str5);
                                            sb11.append(" in black list");
                                            c806920VeJ6.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb11));
                                            C20018613Ef.LIZIZ(str5, 1, "homepage_home", str4, "tab_in_black_list", 3);
                                        } else {
                                            C806920VeJ c806920VeJ7 = C806920VeJ.LIZIZ;
                                            StringBuilder sb12 = StringBuilderCache.get();
                                            sb12.append("destroyTopTabFragmentByTabId tabId ");
                                            sb12.append(str5);
                                            sb12.append(", reason ");
                                            sb12.append("");
                                            c806920VeJ7.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb12));
                                            C788130Up6 c788130Up6 = C788130Up6.LIZ;
                                            FragmentActivity activity = mPFFragmentRecyclePitayaComponent3.getActivity();
                                            c788130Up6.getClass();
                                            InterfaceC2208901BQn interfaceC2208901BQn = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, activity);
                                            Boolean second = null;
                                            if (interfaceC2208901BQn != null) {
                                                pairJE = interfaceC2208901BQn.jE(str5);
                                            } else {
                                                pairJE = null;
                                            }
                                            StringBuilder sb13 = StringBuilderCache.get();
                                            sb13.append("destroyTopTabFragmentByTabId tabId ");
                                            sb13.append(str5);
                                            sb13.append(", reason ");
                                            sb13.append("");
                                            sb13.append(", isTabLegal ");
                                            if (pairJE != null) {
                                                first = pairJE.getFirst();
                                            } else {
                                                first = null;
                                            }
                                            sb13.append(first);
                                            sb13.append(" res ");
                                            if (pairJE != null) {
                                                second = pairJE.getSecond();
                                            }
                                            sb13.append(second);
                                            c806920VeJ7.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb13));
                                            if (pairJE != null) {
                                                C1AI4 c1ai44 = (C1AI4) ((LinkedHashMap) mPFFragmentRecyclePitayaComponent3.d).get(str5);
                                                if (c1ai44 != null) {
                                                    MPFFragmentRecyclePitayaComponent.CurrentTabStatus currentTabStatus = MPFFragmentRecyclePitayaComponent.CurrentTabStatus.Recycled;
                                                    Intrinsics.checkNotNullParameter(currentTabStatus, "<set-?>");
                                                    c1ai44.LIZ = currentTabStatus;
                                                }
                                                StringBuilder sb14 = StringBuilderCache.get();
                                                sb14.append("cleanTopTabFragment destroyTopTabFragmentByTabId ");
                                                sb14.append(str5);
                                                c806920VeJ7.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb14));
                                                if (!pairJE.getFirst().booleanValue()) {
                                                    C20018613Ef.LIZIZ(str5, 1, "homepage_home", str4, "tab_not_exist", 0);
                                                } else if (!pairJE.getSecond().booleanValue()) {
                                                    C20018613Ef.LIZIZ(str5, 1, "homepage_home", str4, "tab_clean_failed", 4);
                                                } else {
                                                    C20018613Ef.LIZIZ(str5, 0, "homepage_home", str4, null, null);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("cleanSideBarFragment tabList ");
                sb9.append(arrayList5);
                sb9.append(", pitayaTraceId ");
                sb9.append((String) null);
                c806920VeJ3.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb9));
                return null;
            }
            return null;
        }
    };
    public final Map<String, C1AI4> d = new LinkedHashMap();
    public final C2183791ARy e = new InterfaceC1234520i7b() { // from class: X.1ARy
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onChange tabId ");
            sb.append(tabId);
            sb.append(", otherTabChangeInfo ");
            sb.append(otherTabChangeInfo);
            c806920VeJ.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb));
            C1AI4 c1ai4 = (C1AI4) ((LinkedHashMap) this.a.d).get(tabId);
            if (c1ai4 != null) {
                if (c1ai4.LIZ == MPFFragmentRecyclePitayaComponent.CurrentTabStatus.Recycled) {
                    MPFFragmentRecyclePitayaComponent.CurrentTabStatus currentTabStatus = MPFFragmentRecyclePitayaComponent.CurrentTabStatus.RecreateFragment;
                    Intrinsics.checkNotNullParameter(currentTabStatus, "<set-?>");
                    c1ai4.LIZ = currentTabStatus;
                    return;
                } else {
                    MPFFragmentRecyclePitayaComponent.CurrentTabStatus currentTabStatus2 = MPFFragmentRecyclePitayaComponent.CurrentTabStatus.ReuseFragment;
                    Intrinsics.checkNotNullParameter(currentTabStatus2, "<set-?>");
                    c1ai4.LIZ = currentTabStatus2;
                    return;
                }
            }
            this.a.d.put(tabId, new C1AI4(MPFFragmentRecyclePitayaComponent.CurrentTabStatus.FirstEnter));
        }
    };

    static {
        ArrayList arrayList = new ArrayList(3);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFFragmentRecyclePitayaComponent";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CurrentTabStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CurrentTabStatus[] $VALUES;
        public static final CurrentTabStatus FirstEnter;
        public static final CurrentTabStatus RecreateFragment;
        public static final CurrentTabStatus Recycled;
        public static final CurrentTabStatus ReuseFragment;
        public final String status;

        public static EnumEntries<CurrentTabStatus> getEntries() {
            return $ENTRIES;
        }

        public final String getStatus() {
            return this.status;
        }

        public static CurrentTabStatus[] values() {
            return (CurrentTabStatus[]) $VALUES.clone();
        }

        static {
            CurrentTabStatus currentTabStatus = new CurrentTabStatus("FirstEnter", 0, "first_enter");
            FirstEnter = currentTabStatus;
            CurrentTabStatus currentTabStatus2 = new CurrentTabStatus("ReuseFragment", 1, "reuse_fragment");
            ReuseFragment = currentTabStatus2;
            CurrentTabStatus currentTabStatus3 = new CurrentTabStatus("RecreateFragment", 2, "recreate_fragment");
            RecreateFragment = currentTabStatus3;
            CurrentTabStatus currentTabStatus4 = new CurrentTabStatus("Recycled", 3, "recycled");
            Recycled = currentTabStatus4;
            CurrentTabStatus[] currentTabStatusArr = {currentTabStatus, currentTabStatus2, currentTabStatus3, currentTabStatus4};
            $VALUES = currentTabStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(currentTabStatusArr);
        }

        public static CurrentTabStatus valueOf(String str) {
            return (CurrentTabStatus) Enum.valueOf(CurrentTabStatus.class, str);
        }

        public CurrentTabStatus(String str, int i, String str2) {
            this.status = str2;
        }
    }

    @Override // X.C0XRW
    public final String Ug1(String str) {
        CurrentTabStatus currentTabStatus;
        C1AI4 c1ai4 = (C1AI4) ((LinkedHashMap) this.d).get(str);
        if (c1ai4 != null && (currentTabStatus = c1ai4.LIZ) != null) {
            return currentTabStatus.getStatus();
        }
        return null;
    }

    @Override // X.C0XRW
    public final void dn0(InterfaceC2208891BQm interfaceC2208891BQm) {
        if (this.b && interfaceC2208891BQm != null) {
            return;
        }
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSideBarRecycleApi sideBarRecycleApi ");
        sb.append(interfaceC2208891BQm);
        c806920VeJ.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb));
        this.a = interfaceC2208891BQm;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, ");
        sb.append(this);
        c806920VeJ.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb));
        getActivity();
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(C0XRW.class, this, activity);
    }

    @Override // X.C0XRW
    public final void LJLJLLL(long j, long j2) {
        Long lLIZ;
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGcCallback freeMemory: ");
        sb.append(j);
        sb.append(", gcNum: ");
        sb.append(j2);
        c806920VeJ.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb));
        Lazy lazy = HpTabFragmentLowMemoryExp.LIZIZ;
        C21288718Cs c21288718Cs = (C21288718Cs) lazy.getValue();
        if (c21288718Cs != null && Intrinsics.areEqual(c21288718Cs.LIZJ(), Boolean.TRUE)) {
            C21288718Cs c21288718Cs2 = (C21288718Cs) lazy.getValue();
            Long lLIZIZ = null;
            if (c21288718Cs2 != null) {
                lLIZ = c21288718Cs2.LIZ();
            } else {
                lLIZ = null;
            }
            C21288718Cs c21288718Cs3 = (C21288718Cs) lazy.getValue();
            if (c21288718Cs3 != null) {
                lLIZIZ = c21288718Cs3.LIZIZ();
            }
            if (lLIZ != null && lLIZIZ != null) {
                if (j <= lLIZ.longValue() && j2 >= lLIZIZ.longValue()) {
                    C20018613Ef.LIZ(j, j2);
                    return;
                }
                return;
            }
            C20018613Ef.LIZ(j, j2);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewCreated strategy ");
            sb.append(HomepageFragmentRecyclePitayaExp.LIZ());
            c806920VeJ.LIZLLL("MPFFragmentRecyclePitayaComponent", StringBuilderCache.release(sb));
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(this.e);
            }
            PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).registerMessageHandler("homepage_tab_recycle", this.c);
            return;
        }
        if (i == 102) {
            this.b = true;
            C806920VeJ.LIZIZ.LIZLLL("MPFFragmentRecyclePitayaComponent", "onDestroyView");
            PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).removeMessageHandler("homepage_tab_recycle");
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.bH0(this.e);
            }
            this.a = null;
            return;
        }
        if (i == 103) {
            C806920VeJ.LIZIZ.LIZLLL("MPFFragmentRecyclePitayaComponent", "onDestroy");
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(C0XRW.class, this);
        }
    }
}
