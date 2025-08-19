package com.ss.android.ugc.aweme.search.legacy.api.ability;

import X.AbstractC892640YtH;
import X.C1BFL;
import X.C1BGL;
import X.C893960YvP;
import X.InterfaceC2206261BGj;
import X.InterfaceC2206281BGl;
import X.InterfaceC893600Yup;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ComponentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.mob.Constants$C2CardShowType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.legacy.api.ability.DynamicCardSightAbility;
import dmt.viewpager.DmtViewPager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class DynamicCardSightAbility extends AbstractC892640YtH {
    public int c = -1;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 985));
    public final Map<Integer, Pair<String, Long>> e = new LinkedHashMap();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 943));

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "DynamicCardSightAbility";
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJII() {
        int adapterPosition;
        InterfaceC893600Yup interfaceC893600Yup;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (interfaceC893600Yup = c893960YvP.LJI) != null) {
            adapterPosition = interfaceC893600Yup.getAdapterPosition();
        } else {
            adapterPosition = -1;
        }
        this.c = adapterPosition;
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJIIIZ(AnnieXLynxView annieXLynxView) {
        if (annieXLynxView != null) {
            ComponentActivity componentActivity = (ComponentActivity) this.f.getValue();
            if (componentActivity != null) {
                SightBuilder sightBuilder = new SightBuilder();
                sightBuilder.sightActivityState(componentActivity, true, 0L);
                sightBuilder.repeatId(new InterfaceC2206281BGl() { // from class: X.1BD2
                    @Override // X.InterfaceC2206281BGl
                    public final Object provide() {
                        DynamicCardSightAbility dynamicCardSightAbility = this.LIZ;
                        String str = (String) dynamicCardSightAbility.d.getValue();
                        if (str == null || str.length() == 0) {
                            int iIdentityHashCode = System.identityHashCode(dynamicCardSightAbility);
                            if (iIdentityHashCode != 0) {
                                return String.valueOf(iIdentityHashCode);
                            }
                            return null;
                        }
                        return str;
                    }
                });
                sightBuilder.canDetect(new C1BFL() { // from class: X.1BDU
                    @Override // X.C1BFL
                    public final C1BE4 LIZ(View ancestor) {
                        Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                        if (ancestor instanceof RecyclerView) {
                            return new C1BE4(true, false, 6);
                        }
                        if (ancestor instanceof CoordinatorLayout) {
                            return new C1BE4(true, false, 6);
                        }
                        if (ancestor instanceof FragmentTabHost) {
                            return new C1BE4(true, true, 4);
                        }
                        return new C1BE4(false, false, 6);
                    }
                });
                sightBuilder.delay(50L);
                C1BGL c1bglBuild = sightBuilder.build(annieXLynxView);
                if (c1bglBuild != null) {
                    c1bglBuild.LIZIZ(new InterfaceC2206261BGj() { // from class: X.0YvH
                        @Override // X.InterfaceC2206261BGj
                        public final void LIZ(boolean z) {
                            JSONObject jSONObject;
                            DynamicCardData dynamicCardDataLIZ;
                            DynamicCardData dynamicCardDataLIZ2;
                            C893900YvJ c893900YvJ;
                            DynamicCardData dynamicCardDataLIZ3;
                            if (z) {
                                DynamicCardSightAbility dynamicCardSightAbility = this.LIZ;
                                dynamicCardSightAbility.getClass();
                                try {
                                    C893960YvP c893960YvP = dynamicCardSightAbility.b;
                                    String strLIZ = null;
                                    if (c893960YvP != null) {
                                        jSONObject = (JSONObject) C889670YoU.LIZIZ(c893960YvP, "logData");
                                    } else {
                                        jSONObject = null;
                                    }
                                    C893960YvP c893960YvP2 = dynamicCardSightAbility.b;
                                    if (c893960YvP2 != null && (dynamicCardDataLIZ3 = C889660YoT.LIZ(c893960YvP2)) != null && !dynamicCardDataLIZ3.isFromFeed()) {
                                        return;
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    C893960YvP c893960YvP3 = dynamicCardSightAbility.b;
                                    if (c893960YvP3 != null && (dynamicCardDataLIZ2 = C889660YoT.LIZ(c893960YvP3)) != null && (c893900YvJ = dynamicCardDataLIZ2.eventTrack) != null) {
                                        strLIZ = c893900YvJ.LIZ();
                                    }
                                    JSONObject jSONObject2 = new JSONObject(strLIZ);
                                    Iterator<String> itKeys = jSONObject2.keys();
                                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        linkedHashMap.put(next, JSONObjectProtectorUtils.getString(jSONObject2, next));
                                    }
                                    C893960YvP c893960YvP4 = dynamicCardSightAbility.b;
                                    if (c893960YvP4 != null && (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP4)) != null) {
                                        DynamicCardSightAbility.LJIILLIIL(linkedHashMap, dynamicCardDataLIZ, jSONObject);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.leg.api.abi.DynamicCardSightAbility", "onRealShow", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    });
                }
            }
            ComponentActivity componentActivity2 = (ComponentActivity) this.f.getValue();
            if (componentActivity2 != null) {
                SightBuilder sightBuilder2 = new SightBuilder();
                sightBuilder2.minInvisiblePercent(0.2f);
                sightBuilder2.minVisiblePercent(0.8f);
                sightBuilder2.sightActivityState(componentActivity2, true, 0L);
                sightBuilder2.canDetect(new C1BFL() { // from class: X.1BDO
                    @Override // X.C1BFL
                    public final C1BE4 LIZ(View ancestor) {
                        Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                        if (ancestor instanceof RecyclerView) {
                            return new C1BE4(true, false, 6);
                        }
                        if (ancestor instanceof DmtViewPager) {
                            return new C1BE4(true, false, 6);
                        }
                        if (ancestor instanceof CoordinatorLayout) {
                            return new C1BE4(true, false, 6);
                        }
                        if (ancestor instanceof FragmentTabHost) {
                            return new C1BE4(true, true, 4);
                        }
                        return new C1BE4(false, false, 6);
                    }
                });
                sightBuilder2.delay(50L);
                sightBuilder2.sightAppState(0L, true, true);
                C1BGL c1bglBuild2 = sightBuilder2.build(annieXLynxView);
                if (c1bglBuild2 != null) {
                    c1bglBuild2.LIZIZ(new InterfaceC2206261BGj() { // from class: X.0YvI
                        @Override // X.InterfaceC2206261BGj
                        public final void LIZ(boolean z) {
                            DynamicCardData dynamicCardDataLIZ;
                            long jLongValue;
                            JSONObject jSONObject;
                            DynamicCardData dynamicCardDataLIZ2;
                            DynamicCardData dynamicCardDataLIZ3;
                            C893900YvJ c893900YvJ;
                            DynamicCardData dynamicCardDataLIZ4;
                            C893960YvP c893960YvP = this.LIZ.b;
                            String strLIZ = null;
                            if (c893960YvP != null && (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP)) != null && dynamicCardDataLIZ.awemeId != null) {
                                DynamicCardSightAbility dynamicCardSightAbility = this.LIZ;
                                Object value = dynamicCardSightAbility.d.getValue();
                                if (value != null) {
                                    try {
                                        if (z) {
                                            dynamicCardSightAbility.e.put(Integer.valueOf(dynamicCardSightAbility.c), new Pair<>(value, Long.valueOf(System.currentTimeMillis())));
                                            return;
                                        }
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        Pair pair = (Pair) ((LinkedHashMap) dynamicCardSightAbility.e).get(Integer.valueOf(dynamicCardSightAbility.c));
                                        if (pair != null) {
                                            jLongValue = ((Number) pair.getSecond()).longValue();
                                        } else {
                                            jLongValue = 0;
                                        }
                                        long j = jCurrentTimeMillis - jLongValue;
                                        if (j > 500) {
                                            C893960YvP c893960YvP2 = dynamicCardSightAbility.b;
                                            if (c893960YvP2 != null && (dynamicCardDataLIZ4 = C889660YoT.LIZ(c893960YvP2)) != null && !dynamicCardDataLIZ4.isFromFeed()) {
                                                return;
                                            }
                                            C893960YvP c893960YvP3 = dynamicCardSightAbility.b;
                                            if (c893960YvP3 != null) {
                                                jSONObject = (JSONObject) C889670YoU.LIZIZ(c893960YvP3, "logData");
                                            } else {
                                                jSONObject = null;
                                            }
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            C893960YvP c893960YvP4 = dynamicCardSightAbility.b;
                                            if (c893960YvP4 != null && (dynamicCardDataLIZ3 = C889660YoT.LIZ(c893960YvP4)) != null && (c893900YvJ = dynamicCardDataLIZ3.eventTrack) != null) {
                                                strLIZ = c893900YvJ.LIZ();
                                            }
                                            JSONObject jSONObject2 = new JSONObject(strLIZ);
                                            Iterator<String> itKeys = jSONObject2.keys();
                                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                            while (itKeys.hasNext()) {
                                                String next = itKeys.next();
                                                linkedHashMap.put(next, JSONObjectProtectorUtils.getString(jSONObject2, next));
                                            }
                                            C893960YvP c893960YvP5 = dynamicCardSightAbility.b;
                                            if (c893960YvP5 != null && (dynamicCardDataLIZ2 = C889660YoT.LIZ(c893960YvP5)) != null) {
                                                DynamicCardSightAbility.LJIJ(linkedHashMap, dynamicCardDataLIZ2, jSONObject, j);
                                            }
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.leg.api.abi.DynamicCardSightAbility", "onVisibilityChange", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    public static void LJIILL(EventMapBuilder eventMapBuilder, DynamicCardData card) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(card, "card");
        if (Intrinsics.areEqual(card.getShowType(), "outof_time_refresh")) {
            eventMapBuilder.appendParam("show_type", Constants$C2CardShowType.OUT_OF_TIME_REFRESH.getType());
        } else if (Intrinsics.areEqual(card.getShowType(), "outer_cache")) {
            eventMapBuilder.appendParam("show_type", Constants$C2CardShowType.CACHE_BEFORE_REFRESH.getType());
        } else {
            eventMapBuilder.appendParam("show_type", Constants$C2CardShowType.NEW_LOAD.getType());
        }
    }

    public static void LJIILLIIL(Map map, DynamicCardData card, JSONObject jSONObject) {
        String str;
        Integer numValueOf;
        String string;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Intrinsics.checkNotNullParameter(card, "card");
        if (Intrinsics.areEqual(card.getShowType(), "outer_cache")) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        Integer numValueOf5 = null;
        if (jSONObject != null) {
            numValueOf = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "request_rank"));
        } else {
            numValueOf = null;
        }
        if (jSONObject != null) {
            string = JSONObjectProtectorUtils.getString(jSONObject, "request_type");
        } else {
            string = null;
        }
        if (jSONObject != null) {
            numValueOf2 = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "recommended_rank"));
        } else {
            numValueOf2 = null;
        }
        if (jSONObject != null) {
            numValueOf3 = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_first_refresh"));
        } else {
            numValueOf3 = null;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            numValueOf3 = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b95456.c175047");
        eventMapBuilderNewBuilder.appendParam("client_rank", card.getRank() + 1);
        eventMapBuilderNewBuilder.appendParam("author_id", card.awemeId);
        eventMapBuilderNewBuilder.appendParam("group_id", card.awemeId);
        eventMapBuilderNewBuilder.appendParam("process_id", C2VariableStore.INSTANCE.getProcessId(C2Scene.HOMEPAGE_HUBBLE.getValue()));
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_search_home");
        eventMapBuilderNewBuilder.appendParam("enter_method", "default_landing");
        eventMapBuilderNewBuilder.appendParam("aweme_type", 145);
        eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
        int iIntValue = -1;
        if (!Intrinsics.areEqual(card.getShowType(), "outer_cache")) {
            if (numValueOf != null) {
                iIntValue = (-1) + numValueOf.intValue();
                numValueOf4 = Integer.valueOf(iIntValue);
            } else {
                numValueOf4 = null;
            }
        } else {
            numValueOf4 = Integer.valueOf(iIntValue);
        }
        eventMapBuilderNewBuilder.appendParam("request_rank", numValueOf4);
        if (numValueOf2 != null) {
            numValueOf5 = Integer.valueOf(numValueOf2.intValue() + 1);
        }
        eventMapBuilderNewBuilder.appendParam("recommended_rank", numValueOf5);
        eventMapBuilderNewBuilder.appendParam("request_type", string);
        eventMapBuilderNewBuilder.appendParam("is_first_refresh", numValueOf3);
        eventMapBuilderNewBuilder.appendParam("log_pb", card.getLogPbBean());
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        LJIILL(eventMapBuilderNewBuilder, card);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.legacy.api.ability.DynamicCardSightAbility", "com.ss.android.ugc.aweme.search.legacy.api.ability.DynamicCardSightAbility", "sendShowMobEvent", "(Ljava/util/Map;Lcom/ss/android/ugc/aweme/search/dynamic/base/model/DynamicCardData;Lorg/json/JSONObject;)V", "0");
    }

    public static void LJIJ(Map map, DynamicCardData card, JSONObject jSONObject, long j) {
        String str;
        Integer numValueOf;
        String string;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Intrinsics.checkNotNullParameter(card, "card");
        if (Intrinsics.areEqual(card.getShowType(), "outer_cache")) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        Integer numValueOf5 = null;
        if (jSONObject != null) {
            numValueOf = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "request_rank"));
        } else {
            numValueOf = null;
        }
        if (jSONObject != null) {
            string = JSONObjectProtectorUtils.getString(jSONObject, "request_type");
        } else {
            string = null;
        }
        if (jSONObject != null) {
            numValueOf2 = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "recommended_rank"));
        } else {
            numValueOf2 = null;
        }
        if (jSONObject != null) {
            numValueOf3 = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_first_refresh"));
        } else {
            numValueOf3 = null;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            numValueOf3 = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b95456.c175047");
        eventMapBuilderNewBuilder.appendParam("client_rank", card.getRank() + 1);
        eventMapBuilderNewBuilder.appendParam("author_id", card.awemeId);
        eventMapBuilderNewBuilder.appendParam("group_id", card.awemeId);
        eventMapBuilderNewBuilder.appendParam("process_id", C2VariableStore.INSTANCE.getProcessId(C2Scene.HOMEPAGE_HUBBLE.getValue()));
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_search_home");
        eventMapBuilderNewBuilder.appendParam("enter_method", "default_landing");
        eventMapBuilderNewBuilder.appendParam("aweme_type", 145);
        eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
        int iIntValue = -1;
        if (!Intrinsics.areEqual(card.getShowType(), "outer_cache")) {
            if (numValueOf != null) {
                iIntValue = (-1) + numValueOf.intValue();
                numValueOf4 = Integer.valueOf(iIntValue);
            } else {
                numValueOf4 = null;
            }
        } else {
            numValueOf4 = Integer.valueOf(iIntValue);
        }
        eventMapBuilderNewBuilder.appendParam("request_rank", numValueOf4);
        if (numValueOf2 != null) {
            numValueOf5 = Integer.valueOf(numValueOf2.intValue() + 1);
        }
        eventMapBuilderNewBuilder.appendParam("recommended_rank", numValueOf5);
        eventMapBuilderNewBuilder.appendParam("request_type", string);
        eventMapBuilderNewBuilder.appendParam("is_first_refresh", numValueOf3);
        eventMapBuilderNewBuilder.appendParam("log_pb", card.getLogPbBean());
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        LJIILL(eventMapBuilderNewBuilder, card);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.legacy.api.ability.DynamicCardSightAbility", "com.ss.android.ugc.aweme.search.legacy.api.ability.DynamicCardSightAbility", "sendStayTimeEvent", "(Ljava/util/Map;Lcom/ss/android/ugc/aweme/search/dynamic/base/model/DynamicCardData;Lorg/json/JSONObject;J)V", "0");
    }
}
