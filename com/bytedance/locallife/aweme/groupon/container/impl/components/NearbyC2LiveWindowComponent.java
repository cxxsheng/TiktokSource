package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1017960cUJ;
import X.C1017970cUK;
import X.C1690660tzJ;
import X.C507190Jo2;
import X.C788130Up6;
import X.C976230bP0;
import X.C977960bRn;
import X.C979750bUg;
import X.C980760bWJ;
import X.C983430bac;
import X.C986890bgC;
import X.C989890bl2;
import X.C989900bl3;
import X.C990460blx;
import X.C993790brK;
import X.C997000bwV;
import X.C997300bwz;
import X.InterfaceC1017990cUM;
import X.InterfaceC973680bKt;
import X.InterfaceC975880bOR;
import X.InterfaceC980940bWb;
import X.InterfaceC985000bd9;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2LiveWindowComponent;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.struct.NearbyLiveWindowStruct;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.NearbyVideoMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyC2LiveWindowComponent extends AbstractC981210bX2 implements InterfaceC985000bd9 {
    public static final /* synthetic */ int j = 0;
    public C980760bWJ i;

    public final void LJIIZILJ() {
        FrameLayout frameLayout;
        View view = this.h;
        if ((view instanceof FrameLayout) && (frameLayout = (FrameLayout) view) != null) {
            C1017960cUJ c1017960cUJ = C1017960cUJ.LIZ;
            C1017960cUJ.LIZLLL(this.c, frameLayout, this.e);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onStop() {
        super.onStop();
        if (!Intrinsics.areEqual(ActivityStack.getTopActivity(), ActivityStack.getMainActivity())) {
            LJIIZILJ();
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx c990460blx = this.d;
        c788130Up6.getClass();
        C788130Up6.LJIIIZ(InterfaceC985000bd9.class, this, c990460blx);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        super.handlePauseP(c1690660tzJ);
        if (AppStatusManager.getInstance().isAppForeground()) {
            LJIIZILJ();
        }
    }

    @Override // X.InterfaceC985000bd9
    public final void cU(final Aweme aweme) {
        final FrameLayout frameLayout;
        Room roomLIZ;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        View view = this.h;
        String str = null;
        if ((view instanceof FrameLayout) && (frameLayout = (FrameLayout) view) != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            long roomId = roomLIZ.getRoomId();
            GrouponTransStruct grouponTransStruct = aweme.getGrouponTransStruct();
            if (grouponTransStruct != null) {
                numValueOf = Integer.valueOf(grouponTransStruct.LIZIZ());
            } else {
                numValueOf = null;
            }
            NearbyPageType nearbyPageTypeLIZJ = C979750bUg.LIZJ(numValueOf);
            if (C989890bl2.LIZ) {
                return;
            }
            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(nearbyPageTypeLIZJ);
            if (c993790brKLJIIL != null && c993790brKLJIIL.LJJJJJ) {
                return;
            }
            C993790brK c993790brKLJIIL2 = C989900bl3.LJIIL(nearbyPageTypeLIZJ);
            if (c993790brKLJIIL2 != null) {
                str = c993790brKLJIIL2.LJJJJ;
            }
            if (!Intrinsics.areEqual(String.valueOf(roomId), str)) {
                return;
            }
            aweme.isNearbyLiveWindowShow = true;
            C1017960cUJ c1017960cUJ = C1017960cUJ.LIZ;
            C1017960cUJ.LJI(new C1017970cUK(roomId, this.c, frameLayout, nearbyPageTypeLIZJ, !C986890bgC.LIZLLL(aweme), null, new InterfaceC1017990cUM() { // from class: X.0biY
                @Override // X.InterfaceC1017990cUM
                public final void onClick() {
                    Map<String, String> mapJe;
                    NearbyC2LiveWindowComponent nearbyC2LiveWindowComponent = this.LIZ;
                    Aweme aweme2 = aweme;
                    FrameLayout frameLayout2 = frameLayout;
                    nearbyC2LiveWindowComponent.getClass();
                    final Map mapLJ = NearbyC2CardMobUtils.LJ(null, nearbyC2LiveWindowComponent.i, aweme2, nearbyC2LiveWindowComponent.e);
                    HashMap<String, String> nearbyTrackParam = aweme2.getNearbyTrackParam();
                    if (nearbyTrackParam != null) {
                        for (Map.Entry<String, String> entry : nearbyTrackParam.entrySet()) {
                            mapLJ.put(entry.getKey(), entry.getValue());
                        }
                    }
                    NearbyVideoMobHelper.LIZ.LIZIZ(aweme2, C979750bUg.LJIIJ(nearbyC2LiveWindowComponent.e), "", new Function2<String, String, Unit>() { // from class: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2LiveWindowComponent$mobLiveWindowClientClick$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                            String key = str2;
                            String str4 = str3;
                            Intrinsics.checkNotNullParameter(key, "key");
                            Map<String, String> map = mapLJ;
                            if (str4 == null) {
                                str4 = "";
                            }
                            map.put(key, str4);
                            return Unit.INSTANCE;
                        }
                    });
                    mapLJ.put("enter_from", C979750bUg.LJIIJ(nearbyC2LiveWindowComponent.e));
                    mapLJ.put("feed_type", "live");
                    String str2 = ProfileManager.VERSION;
                    mapLJ.put("life_feed_live_window", ProfileManager.VERSION);
                    if (!mapLJ.containsKey("life_is_ad")) {
                        if (!aweme2.isAd()) {
                            str2 = "0";
                        }
                        mapLJ.put("life_is_ad", str2);
                    }
                    C1015870cQw.LIZIZ(mapLJ, frameLayout2, "c50067.d286381", true, true, 10);
                    InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(nearbyC2LiveWindowComponent.a);
                    if (interfaceC980900bWXLIZ != null && (mapJe = interfaceC980900bWXLIZ.Je()) != null) {
                        mapLJ.putAll(mapJe);
                    }
                    C1002310c54.LIZJ("fresh_client_click", mapLJ);
                }

                @Override // X.InterfaceC1017990cUM
                public final void onShow() {
                    Map<String, String> mapJe;
                    C989890bl2.LIZ = true;
                    NearbyC2LiveWindowComponent nearbyC2LiveWindowComponent = this.LIZ;
                    Aweme aweme2 = aweme;
                    nearbyC2LiveWindowComponent.getClass();
                    final Map mapLJ = NearbyC2CardMobUtils.LJ(null, nearbyC2LiveWindowComponent.i, aweme2, nearbyC2LiveWindowComponent.e);
                    HashMap<String, String> nearbyTrackParam = aweme2.getNearbyTrackParam();
                    if (nearbyTrackParam != null) {
                        for (Map.Entry<String, String> entry : nearbyTrackParam.entrySet()) {
                            mapLJ.put(entry.getKey(), entry.getValue());
                        }
                    }
                    NearbyVideoMobHelper.LIZ.LIZIZ(aweme2, C979750bUg.LJIIJ(nearbyC2LiveWindowComponent.e), "", new Function2<String, String, Unit>() { // from class: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2LiveWindowComponent$mobLiveWindowClientShow$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                            String key = str2;
                            String str4 = str3;
                            Intrinsics.checkNotNullParameter(key, "key");
                            Map<String, String> map = mapLJ;
                            if (str4 == null) {
                                str4 = "";
                            }
                            map.put(key, str4);
                            return Unit.INSTANCE;
                        }
                    });
                    mapLJ.put("enter_from", C979750bUg.LJIIJ(nearbyC2LiveWindowComponent.e));
                    mapLJ.put("feed_type", "live");
                    InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(nearbyC2LiveWindowComponent.a);
                    if (interfaceC980900bWXLIZ != null && (mapJe = interfaceC980900bWXLIZ.Je()) != null) {
                        mapLJ.putAll(mapJe);
                    }
                    String str2 = ProfileManager.VERSION;
                    mapLJ.put("life_feed_live_window", ProfileManager.VERSION);
                    if (!mapLJ.containsKey("life_is_ad")) {
                        if (!aweme2.isAd()) {
                            str2 = "0";
                        }
                        mapLJ.put("life_is_ad", str2);
                    }
                    C1002310c54.LIZJ("fresh_client_show", mapLJ);
                }
            }, new ALambdaS548S0200000_23(aweme, this, 13), null, 96));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2LiveWindowComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<NearbyLiveWindowStruct> mutableLiveData;
        C983430bac viewModel;
        MutableLiveData<Pair<Integer, Boolean>> mutableLiveData2;
        MutableLiveData<Boolean> hideLiveWindow;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.i = (C980760bWJ) ViewModelProviders.of(this.c).get(C980760bWJ.class);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx c990460blx = this.d;
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC985000bd9.class, this, c990460blx);
        NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
        if (nearbyContainerViewModelLJII != null && (hideLiveWindow = nearbyContainerViewModelLJII.getHideLiveWindow()) != null) {
            hideLiveWindow.observe(this.c, new C507190Jo2(new ALambdaS896S0100000_12(this, 84)));
        }
        InterfaceC975880bOR interfaceC975880bORLIZ = C997000bwV.LIZIZ.LIZ(this.d);
        if (interfaceC975880bORLIZ != null && (viewModel = interfaceC975880bORLIZ.getViewModel()) != null && (mutableLiveData2 = viewModel.LJI) != null) {
            mutableLiveData2.observe(this.c, new C507190Jo2(new ALambdaS896S0100000_12(this, 85)));
        }
        C977960bRn c977960bRnLIZ = C976230bP0.LIZ(this.c);
        if (c977960bRnLIZ != null && (mutableLiveData = c977960bRnLIZ.j) != null) {
            mutableLiveData.observe(this.c, new C507190Jo2(new ALambdaS907S0100000_23(this, 129)));
        }
    }

    @Override // X.InterfaceC985000bd9
    public final void tJ0(final String str, final long j2, NearbyPageType pageType, final Map<String, String> mobMap) {
        final FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        View view = this.h;
        String str2 = null;
        if (!(view instanceof FrameLayout) || (frameLayout = (FrameLayout) view) == null || C989890bl2.LIZ) {
            return;
        }
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(pageType);
        if (c993790brKLJIIL != null && c993790brKLJIIL.LJJJJJ) {
            return;
        }
        C993790brK c993790brKLJIIL2 = C989900bl3.LJIIL(pageType);
        if (c993790brKLJIIL2 != null) {
            str2 = c993790brKLJIIL2.LJJJJ;
        }
        if (!Intrinsics.areEqual(String.valueOf(j2), str2)) {
            return;
        }
        C1017960cUJ c1017960cUJ = C1017960cUJ.LIZ;
        C1017960cUJ.LJI(new C1017970cUK(j2, this.c, frameLayout, pageType, true, null, new InterfaceC1017990cUM() { // from class: X.0biX
            @Override // X.InterfaceC1017990cUM
            public final void onClick() {
                Map<String, String> mapJe;
                NearbyC2LiveWindowComponent nearbyC2LiveWindowComponent = this.LIZ;
                Map<String, String> map = mobMap;
                FrameLayout frameLayout2 = frameLayout;
                nearbyC2LiveWindowComponent.getClass();
                Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
                mutableMap.put("enter_from", C979750bUg.LJIIJ(nearbyC2LiveWindowComponent.e));
                mutableMap.put("feed_type", "live");
                C1015870cQw.LIZIZ(mutableMap, frameLayout2, "c50067.d286381", true, true, 10);
                InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(nearbyC2LiveWindowComponent.a);
                if (interfaceC980900bWXLIZ != null && (mapJe = interfaceC980900bWXLIZ.Je()) != null) {
                    mutableMap.putAll(mapJe);
                }
                mutableMap.put("life_feed_live_window", ProfileManager.VERSION);
                if (!mutableMap.containsKey("life_is_ad")) {
                    mutableMap.put("life_is_ad", GeckoXAdapter.INVALID_BUCKET_ID);
                }
                C1002310c54.LIZJ("fresh_client_click", mutableMap);
            }

            @Override // X.InterfaceC1017990cUM
            public final void onShow() {
                Map<String, String> mapJe;
                C989890bl2.LIZ = true;
                NearbyC2LiveWindowComponent nearbyC2LiveWindowComponent = this.LIZ;
                Map<String, String> map = mobMap;
                nearbyC2LiveWindowComponent.getClass();
                Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
                mutableMap.put("enter_from", C979750bUg.LJIIJ(nearbyC2LiveWindowComponent.e));
                mutableMap.put("feed_type", "live");
                mutableMap.put("life_feed_live_window", ProfileManager.VERSION);
                if (!mutableMap.containsKey("life_is_ad")) {
                    mutableMap.put("life_is_ad", GeckoXAdapter.INVALID_BUCKET_ID);
                }
                InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(nearbyC2LiveWindowComponent.a);
                if (interfaceC980900bWXLIZ != null && (mapJe = interfaceC980900bWXLIZ.Je()) != null) {
                    mutableMap.putAll(mapJe);
                }
                C1002310c54.LIZJ("fresh_client_show", mutableMap);
            }
        }, new Function0<HashMap<String, String>>() { // from class: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2LiveWindowComponent$showLiveWindow$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashMap<String, String> invoke() throws JSONException {
                String str3;
                String str4;
                HashMap<String, String> map = new HashMap<>();
                Map<String, String> map2 = mobMap;
                NearbyC2LiveWindowComponent nearbyC2LiveWindowComponent = this;
                String str5 = str;
                long j3 = j2;
                Map<? extends String, ? extends String> mutableMap = MapsKt__MapsKt.toMutableMap(map2);
                HashMap map3 = new HashMap();
                map3.put("recommend_info", map2.get("recommend_info"));
                map3.put("brand_id", map2.get("brand_id"));
                JSONObject jSONObject = new JSONObject();
                NearbyPageType pageType2 = nearbyC2LiveWindowComponent.e;
                C980760bWJ c980760bWJ = nearbyC2LiveWindowComponent.i;
                Intrinsics.checkNotNullParameter(pageType2, "pageType");
                String str6 = null;
                JSONObject jSONObjectLIZ = C997300bwz.LIZ(null, pageType2);
                JSONObject jSONObjectLIZ2 = C997300bwz.LIZ(null, pageType2);
                jSONObjectLIZ2.put("is_right", map2.get("is_right"));
                jSONObjectLIZ2.put("outer_card_id", str5);
                jSONObjectLIZ2.put("outer_card_order", map2.get("show_order"));
                jSONObjectLIZ2.put("initial_group_id", str5);
                jSONObjectLIZ2.put("initial_item_id", str5);
                if (c980760bWJ != null) {
                    str3 = c980760bWJ.c;
                } else {
                    str3 = null;
                }
                jSONObjectLIZ2.put("groupon_session_id", str3);
                if (c980760bWJ != null) {
                    str4 = c980760bWJ.a;
                } else {
                    str4 = null;
                }
                jSONObjectLIZ2.put("feed_list_id", str4);
                if (c980760bWJ != null) {
                    str6 = c980760bWJ.b;
                }
                jSONObjectLIZ2.put("fresh_session_id", str6);
                jSONObjectLIZ2.put("outer_card_room_id", j3);
                jSONObjectLIZ2.put("life_fresh_action_type", "fresh_dual_outer");
                jSONObjectLIZ2.put("live_entrance", "dual_outer");
                for (Map.Entry entry : map3.entrySet()) {
                    jSONObjectLIZ2.put((String) entry.getKey(), entry.getValue());
                }
                jSONObjectLIZ.put("life_extra_info", jSONObjectLIZ2);
                jSONObject.put("log_info", jSONObjectLIZ);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                mutableMap.put("locallife_live_env_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                if (mutableMap instanceof Map) {
                    map.putAll(mutableMap);
                }
                map.put("is_life_mini_window", ProfileManager.VERSION);
                map.put("enter_from_merge", nearbyC2LiveWindowComponent.e.getEnterFrom());
                map.put("life_homepage_fresh_type", C997300bwz.LIZIZ(nearbyC2LiveWindowComponent.e));
                return map;
            }
        }, null, 96));
    }
}
