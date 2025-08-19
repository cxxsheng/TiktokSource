package com.bytedance.android.livesdk.locallife;

import X.C2359291HGy;
import X.C274780Aj3;
import X.C927210a7w;
import X.C927220a7x;
import X.C929520aBf;
import X.C929540aBh;
import X.InterfaceC277050Ami;
import X.InterfaceC921080Zy3;
import X.InterfaceC927230a7y;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livehostapi.business.depend.locallife.ShortTermState;
import com.bytedance.android.livehostapi.business.depend.locallife.ShortTermStateListener;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLifeGrouponInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveLocalLifeDataViewModel extends ViewModel {
    public static final /* synthetic */ int n = 0;
    public InterfaceC921080Zy3 c;
    public Room d;
    public Map<String, RoomSession> e;
    public Long g;
    public String h;
    public String i;
    public String l;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(11));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(91));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(92));
    public ShortTermState j = new ShortTermState(0, new Rect());
    public final List<ShortTermStateListener> k = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6875m = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(508));

    public final MutableLiveData<Bundle> Zk1() {
        return (MutableLiveData) this.a.getValue();
    }

    public final IHostLiveLocalLife al1() {
        return (IHostLiveLocalLife) this.f6875m.getValue();
    }

    public final Room bl1(String str) {
        if (str != null && str.length() != 0) {
            Room room = (Room) ((Map) this.f.getValue()).get(str);
            if (room == null) {
                return this.d;
            }
            return room;
        }
        return this.d;
    }

    public final void Yk1(String str) {
        Map<String, RoomSession> map = this.e;
        if (map != null) {
            TypeIntrinsics.asMutableMap(map).remove(str);
        }
        IHostLiveLocalLife iHostLiveLocalLifeAl1 = al1();
        if (iHostLiveLocalLifeAl1 != null && iHostLiveLocalLifeAl1.isLiveLifeMemoryLeakExperimentHit()) {
            TypeIntrinsics.asMutableMap(this.f.getValue()).remove(str);
        }
    }

    public final void fl1(RoomSession session, boolean z) {
        String strLIZ;
        Bundle bundle;
        String string;
        String lifeLivePackComponentConfig;
        String ownerUserIdString;
        boolean z2;
        String str;
        boolean zAreEqual;
        boolean zBooleanValue;
        String str2;
        JSONObject jSONObject;
        boolean z3;
        C929540aBh c929540aBh;
        String str3;
        boolean zIsLife;
        String str4;
        String strIsLifeCart;
        boolean zBooleanValue2;
        String json;
        IHostLiveLocalLife iHostLiveLocalLifeAl1;
        String strLIZ2;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        Boolean bool;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        boolean zIsLife2;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo2;
        Map<String, Object> mapLIZJ;
        Boolean bool2;
        String string7;
        RoomLifeGrouponInfo roomLifeGrouponInfo;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(session, "session");
        Room room = session.LJLLLLLL;
        boolean z4 = false;
        if (room == null) {
            strLIZ = "";
            room = null;
        } else {
            DataCenter dataCenter = session.LJI;
            if (dataCenter == null || (strLIZ = DataCenterExtensionsKt.LIZ(Long.valueOf(room.getId()), dataCenter)) == null) {
                strLIZ = "";
            }
            ((Map) this.f.getValue()).put(strLIZ, room);
            IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class);
            if (iHostLiveLocalLife != null && iHostLiveLocalLife.getLiveLifeIconButtonOptEnable()) {
                if (this.e == null) {
                    this.e = new LinkedHashMap();
                }
                Map<String, RoomSession> map = this.e;
                if (map != null) {
                    map.put(strLIZ, session);
                }
            }
        }
        this.d = room;
        DataCenter dataCenter2 = session.LJI;
        if (dataCenter2 != null) {
            bundle = (Bundle) dataCenter2.get("data_enter_live_life_params", (String) new Bundle());
        } else {
            bundle = null;
        }
        C929540aBh c929540aBhLIZ = C929520aBf.LIZ(bundle, "", strLIZ);
        if (this.g == null) {
            Room room2 = this.d;
            if (room2 != null) {
                lValueOf = Long.valueOf(room2.getRoomId());
            } else {
                lValueOf = null;
            }
            this.g = lValueOf;
        }
        Bundle bundle2 = new Bundle();
        RoomEnterInfo roomEnterInfo = session.LJFF;
        bundle2.putString("enter_method", roomEnterInfo.getEnterMethod());
        bundle2.putString("action_type", roomEnterInfo.getEnterType());
        bundle2.putString("request_id", roomEnterInfo.getRequestId());
        bundle2.putString("click_method", roomEnterInfo.LJI);
        Bundle enterExtra = session.LJFF.getEnterExtra();
        if (enterExtra != null) {
            string = enterExtra.getString("live_recommend_info", "");
        } else {
            string = null;
        }
        bundle2.putString("live_recommend_info", string);
        Room room3 = this.d;
        if (room3 == null || (roomLifeGrouponInfo = room3.lifeGrouponInfo) == null || (lifeLivePackComponentConfig = roomLifeGrouponInfo.getLifeLivePackComponentConfig()) == null) {
            lifeLivePackComponentConfig = "";
        }
        bundle2.putString("life_live_pack_component_config", lifeLivePackComponentConfig);
        bundle2.putString("room_id", String.valueOf(session.LJIIL));
        Room room4 = session.LJLLLLLL;
        if (room4 != null) {
            ownerUserIdString = room4.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        bundle2.putString("anchor_id", String.valueOf(ownerUserIdString));
        String string8 = session.LIZIZ.getString("live.intent.extra.ENTER_AWEME_ID");
        if (string8 != null && string8.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            Bundle enterExtra2 = session.LJFF.getEnterExtra();
            if (enterExtra2 != null && (string7 = enterExtra2.getString("live.intent.extra.EXTRA_PARAMS", "")) != null && string7.length() != 0) {
                string8 = new JSONObject(string7).optString("group_id", "");
            } else {
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                if (filter != null) {
                    string8 = filter.getMap().get("video_id");
                }
            }
        }
        bundle2.putString("video_id", string8);
        if (session.LJII() == 1) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        bundle2.putString("screen_type", str);
        DataCenter dataCenter3 = session.LJI;
        if (dataCenter3 != null) {
            Boolean bool3 = Boolean.TRUE;
            zAreEqual = Intrinsics.areEqual(dataCenter3.get("data_is_portrait", (String) bool3), bool3);
        } else {
            zAreEqual = false;
        }
        bundle2.putBoolean("is_portrait", zAreEqual);
        DataCenter dataCenter4 = session.LJI;
        if (dataCenter4 != null && (bool2 = (Boolean) dataCenter4.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        bundle2.putBoolean("is_anchor", zBooleanValue);
        DataCenter dataCenter5 = session.LJI;
        if (dataCenter5 == null || (str2 = (String) dataCenter5.get("data_enter_locallife_live_params", "")) == null) {
            str2 = "";
        }
        IHostLiveLocalLife iHostLiveLocalLifeAl12 = al1();
        if (iHostLiveLocalLifeAl12 != null) {
            iHostLiveLocalLifeAl12.addDebugData(strLIZ, "老进房", "get_params", null, str2);
        }
        if (Intrinsics.areEqual(session.LJFF.getEnterType(), "click") && LoaderUtil.INSTANCE.isNotNullOrEmpty(str2)) {
            try {
                this.h = new JSONObject(str2).optString("sale_channel");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.lo.liv82", "sed", "org/json/JSONException", ProfileManager.VERSION);
            }
        } else if (Intrinsics.areEqual(session.LJFF.getEnterType(), "draw")) {
            try {
                if (str2.length() == 0) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(str2);
                }
                jSONObject.put("sale_channel", this.h);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                str2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.lo.liv82", "sed", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        IHostLiveLocalLife iHostLiveLocalLifeAl13 = al1();
        if (iHostLiveLocalLifeAl13 != null) {
            iHostLiveLocalLifeAl13.addDebugData(strLIZ, "老进房", "set_params", null, str2);
        }
        bundle2.putString("data_enter_locallife_live_params", str2);
        bundle2.putString("locallife_live_enter_action_params", str2);
        if (c929540aBhLIZ != null && (mapLIZJ = c929540aBhLIZ.LIZJ()) != null && !mapLIZJ.isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        boolean z5 = z;
        if (!z3) {
            Bundle enterExtra3 = session.LJFF.getEnterExtra();
            Room room5 = this.d;
            if (room5 != null && (roomSpecificSceneTypeInfo2 = room5.sceneTypeInfo) != null) {
                zIsLife2 = roomSpecificSceneTypeInfo2.isLife();
            } else {
                zIsLife2 = false;
            }
            String enterType = session.LJFF.getEnterType();
            Intrinsics.checkNotNullExpressionValue(enterType, "<get-enterType>(...)");
            c929540aBh = c929540aBhLIZ;
            z5 = z5;
            el1(c929540aBhLIZ, enterExtra3, z5, zIsLife2, enterType);
        } else {
            c929540aBh = c929540aBhLIZ;
        }
        DataCenter dataCenter6 = session.LJI;
        if (dataCenter6 == null || (str3 = (String) dataCenter6.get("data_enter_locallife_live_env_params", "")) == null) {
            str3 = "";
        }
        this.i = str3;
        IHostLiveLocalLife iHostLiveLocalLifeAl14 = al1();
        if (iHostLiveLocalLifeAl14 != null) {
            iHostLiveLocalLifeAl14.addDebugData(strLIZ, "老进房", "get_env_params", null, this.i);
        }
        Bundle enterExtra4 = session.LJFF.getEnterExtra();
        Room room6 = this.d;
        if (room6 != null && (roomSpecificSceneTypeInfo = room6.sceneTypeInfo) != null) {
            zIsLife = roomSpecificSceneTypeInfo.isLife();
        } else {
            zIsLife = false;
        }
        String enterType2 = session.LJFF.getEnterType();
        Intrinsics.checkNotNullExpressionValue(enterType2, "<get-enterType>(...)");
        dl1(enterType2, z5, enterExtra4, zIsLife);
        IHostLiveLocalLife iHostLiveLocalLifeAl15 = al1();
        if (iHostLiveLocalLifeAl15 != null) {
            iHostLiveLocalLifeAl15.addDebugData(strLIZ, "老进房", "set_env_params", null, this.i);
        }
        bundle2.putString("data_enter_locallife_live_env_params", this.i);
        this.l = session.LJFF.getEnterMerge();
        session.LJFF.getEnterMethod();
        bundle2.putString("im_tracker_extra", session.LIZIZ.getString("im_tracker_extra"));
        DataCenter dataCenter7 = session.LJI;
        if (dataCenter7 == null || (str4 = (String) dataCenter7.get("log_enter_params", "")) == null) {
            str4 = "";
        }
        bundle2.putString("log_enter_params", str4);
        bundle2.putString("log_pb", session.LJFF.getLogPb());
        if (session.LIZIZ.containsKey("is_life")) {
            bundle2.putString("is_life", String.valueOf(session.LIZIZ.getInt("is_life")));
        } else {
            Room room7 = this.d;
            if (room7 != null) {
                strIsLifeCart = room7.isLifeCart();
            } else {
                strIsLifeCart = null;
            }
            bundle2.putString("is_life", strIsLifeCart);
        }
        if (session.LIZIZ.containsKey("feed_resp_from")) {
            bundle2.putString("feed_resp_from", session.LIZIZ.getString("feed_resp_from"));
        }
        DataCenter dataCenter8 = session.LJI;
        if (dataCenter8 != null && (bool = (Boolean) dataCenter8.get("data_current_is_preview", (String) Boolean.FALSE)) != null) {
            zBooleanValue2 = bool.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        bundle2.putBoolean("data_current_is_preview", zBooleanValue2);
        if (c929540aBh != null) {
            try {
                json = GsonHelper.get().toJson(c929540aBh);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.li.lo.liv82", "sed", "java/lang/Exception", ProfileManager.VERSION);
                json = "";
            }
            bundle2.putString("life_enter_params", json);
            if (!c929540aBh.LJ() && (iHostLiveLocalLifeAl1 = al1()) != null) {
                iHostLiveLocalLifeAl1.addDebugData(strLIZ, "新进房", "set_merge_param", null, c929540aBh);
            }
        }
        try {
            Bundle enterExtra5 = session.LJFF.getEnterExtra();
            if (enterExtra5 != null && (string5 = enterExtra5.getString("live.intent.extra.EXTRA_PARAMS", "")) != null) {
                Bundle enterExtra6 = session.LJFF.getEnterExtra();
                if (enterExtra6 != null && (string6 = enterExtra6.getString("life_extra_info")) != null) {
                    if (string5.length() == 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("life_extra_info", string6);
                        string5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                    } else {
                        JSONObject jSONObject3 = new JSONObject(string5);
                        String strOptString = jSONObject3.optString("life_extra_info", "");
                        if (strOptString != null && strOptString.length() != 0) {
                            JSONObject jSONObject4 = new JSONObject(string6);
                            JSONObject jSONObject5 = new JSONObject(strOptString);
                            Iterator<String> itKeys = jSONObject4.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (!jSONObject5.has(next)) {
                                    jSONObject5.put(next, jSONObject4.get(next));
                                }
                            }
                            jSONObject3.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
                        } else {
                            jSONObject3.put("life_extra_info", string6);
                        }
                        string5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                        Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                    }
                }
                bundle2.putString("extra_params", string5);
            }
            String string9 = session.LJFF.getEnterArgs().getString("life_reflux_info");
            if (string9 != null) {
                bundle2.putString("life_reflux_info", string9);
            }
            String string10 = session.LIZIZ.getString("search_params", "");
            if (string10 == null || string10.length() == 0) {
                z4 = true;
            }
            if (!z4) {
                JSONObject jSONObject6 = new JSONObject(string10);
                string3 = jSONObject6.optString("search_id", "");
                Intrinsics.checkNotNullExpressionValue(string3, "optString(...)");
                string2 = jSONObject6.optString("search_result_id", "");
                Intrinsics.checkNotNullExpressionValue(string2, "optString(...)");
                bundle2.putString("search_params", string10);
            } else {
                Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(session.LIZIZ);
                if (enterLiveExtra == null) {
                    string2 = "";
                    string3 = "";
                } else {
                    string3 = enterLiveExtra.getString("search_id", "");
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    string2 = enterLiveExtra.getString("extra_search_result_id", "");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
            }
            LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
            if (loaderUtil.isNotNullOrEmpty(string3)) {
                bundle2.putString("search_id", string3);
            }
            if (loaderUtil.isNotNullOrEmpty(string2)) {
                bundle2.putString("search_result_id", string2);
            }
            Bundle bundle3 = session.LIZIZ.getBundle("live.intent.extra.EXTRA_COMMON_LOG");
            if (bundle3 != null && (string4 = bundle3.getString("delivery_status_start", "")) != null && loaderUtil.isNotNullOrEmpty(string4)) {
                bundle2.putString("delivery_status_start", string4);
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.lo.liv82", "sed", "java/lang/Exception", ProfileManager.VERSION);
        }
        MutableLiveData<Bundle> mutableLiveDataZk1 = Zk1();
        Map map2 = (Map) this.b.getValue();
        DataCenter dataCenter9 = session.LJI;
        if (dataCenter9 == null || (strLIZ2 = DataCenterExtensionsKt.LIZ(Long.valueOf(session.LJIIL), dataCenter9)) == null) {
            strLIZ2 = "";
        }
        map2.put(strLIZ2, bundle2);
        mutableLiveDataZk1.setValue(bundle2);
    }

    public final void cl1(String enterType, boolean z, Bundle enterExtra, boolean z2) throws JSONException {
        Map<String, Object> mapLIZJ;
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        C929540aBh c929540aBhLIZ = C929520aBf.LIZ(enterExtra.getBundle("live.intent.extra.live_life_param"), "show_", "temp");
        if (c929540aBhLIZ != null) {
            mapLIZJ = c929540aBhLIZ.LIZJ();
        } else {
            mapLIZJ = null;
        }
        if (mapLIZJ != null && !mapLIZJ.isEmpty()) {
            el1(c929540aBhLIZ, enterExtra, z, z2, enterType);
        }
        String str = this.i;
        if (str != null && str.length() != 0) {
            dl1(enterType, z, enterExtra, z2);
            Bundle value = Zk1().getValue();
            if (value != null) {
                value.putString("data_enter_locallife_live_env_params", this.i);
            }
        }
    }

    public final void dl1(final String str, final boolean z, Bundle bundle, final boolean z2) throws JSONException {
        final String string;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str2;
        C927220a7x c927220a7x = new C927220a7x(this.i, str);
        InterfaceC927230a7y[] interfaceC927230a7yArr = new InterfaceC927230a7y[3];
        Long lValueOf = null;
        if (bundle != null) {
            string = bundle.getString("live_recommend_info");
        } else {
            string = null;
        }
        Long l = this.g;
        Room room = this.d;
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        }
        final boolean zAreEqual = Intrinsics.areEqual(l, lValueOf);
        interfaceC927230a7yArr[0] = new InterfaceC927230a7y(string, zAreEqual) { // from class: X.0a7v
            public String LIZ;
            public final boolean LIZIZ;

            @Override // X.InterfaceC927230a7y
            public final void LIZ(JSONObject lifeExtraInfoJson) throws JSONException {
                String str3;
                Intrinsics.checkNotNullParameter(lifeExtraInfoJson, "lifeExtraInfoJson");
                if (this.LIZIZ) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                lifeExtraInfoJson.put("first_inner_item", str3);
                String str4 = this.LIZ;
                if (str4 == null || str4.length() == 0) {
                    this.LIZ = lifeExtraInfoJson.optString("initial_recommend_info", "");
                }
                lifeExtraInfoJson.put("recommend_info", this.LIZ);
            }

            {
                this.LIZ = string;
                this.LIZIZ = zAreEqual;
            }
        };
        interfaceC927230a7yArr[1] = new InterfaceC927230a7y(z, z2) { // from class: X.0Amh
            public final boolean LIZ;
            public final boolean LIZIZ;

            @Override // X.InterfaceC927230a7y
            public final void LIZ(JSONObject lifeExtraInfoJson) throws JSONException {
                String str3;
                Intrinsics.checkNotNullParameter(lifeExtraInfoJson, "lifeExtraInfoJson");
                if (this.LIZ && this.LIZIZ) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                lifeExtraInfoJson.put("life_is_ad", str3);
            }

            {
                this.LIZ = z;
                this.LIZIZ = z2;
            }
        };
        final String str3 = this.l;
        interfaceC927230a7yArr[2] = new InterfaceC927230a7y(str3, str) { // from class: X.0Amf
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC927230a7y
            public final void LIZ(JSONObject lifeExtraInfoJson) throws JSONException {
                Intrinsics.checkNotNullParameter(lifeExtraInfoJson, "lifeExtraInfoJson");
                if (!TextUtils.isEmpty(this.LIZ)) {
                    if (Intrinsics.areEqual(this.LIZ, "homepage_life") || Intrinsics.areEqual(this.LIZ, "life_dual_idpt")) {
                        String str4 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("pos");
                        int i = 1;
                        if (str4 != null) {
                            i = 1 + Integer.parseInt(str4);
                        }
                        lifeExtraInfoJson.put("inner_card_order", String.valueOf(i));
                        lifeExtraInfoJson.put("action_type", this.LIZIZ);
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(str, "actionType");
                this.LIZ = str3;
                this.LIZIZ = str;
            }
        };
        List interceptors = CollectionsKt__CollectionsKt.listOf((Object[]) interfaceC927230a7yArr);
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        try {
            JSONObject jSONObject = new JSONObject(c927220a7x.LIZ);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("log_info");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("life_extra_info");
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
            }
            Iterator it = interceptors.iterator();
            while (it.hasNext()) {
                ((InterfaceC927230a7y) it.next()).LIZ(jSONObjectOptJSONObject2);
            }
            String strOptString = jSONObjectOptJSONObject.optString("is_from_nearby_outer_feed");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                if (Intrinsics.areEqual(c927220a7x.LIZIZ, "click")) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                jSONObjectOptJSONObject2.put("is_from_nearby_outer_feed", str2);
            }
            jSONObject.put("log_info", jSONObjectOptJSONObject.put("life_extra_info", jSONObjectOptJSONObject2));
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.lo.lif51", "h", "java/lang/Exception", ProfileManager.VERSION);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = c927220a7x.LIZ;
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
        }
        this.i = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() != 0) {
            C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).put("locallife_live_env_params", this.i);
        }
    }

    public final void el1(C929540aBh c929540aBh, Bundle bundle, final boolean z, final boolean z2, final String str) {
        final String string;
        Long lValueOf;
        String json;
        Object obj;
        String str2;
        Map<String, Object> map;
        if (c929540aBh == null) {
            return;
        }
        C927210a7w c927210a7w = new C927210a7w(c929540aBh, str);
        InterfaceC277050Ami[] interfaceC277050AmiArr = new InterfaceC277050Ami[3];
        Object obj2 = null;
        if (bundle != null) {
            string = bundle.getString("live_recommend_info");
        } else {
            string = null;
        }
        Long l = this.g;
        Room room = this.d;
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        final boolean zAreEqual = Intrinsics.areEqual(l, lValueOf);
        interfaceC277050AmiArr[0] = new InterfaceC277050Ami(string, zAreEqual) { // from class: X.0a7u
            public String LIZ;
            public final boolean LIZIZ;

            @Override // X.InterfaceC277050Ami
            public final void LIZ(Map<String, Object> lifeExtraInfoMap) {
                String str3;
                String str4;
                Intrinsics.checkNotNullParameter(lifeExtraInfoMap, "lifeExtraInfoMap");
                if (this.LIZIZ) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                lifeExtraInfoMap.put("first_inner_item", str3);
                String str5 = this.LIZ;
                if (str5 == null || str5.length() == 0) {
                    Object obj3 = lifeExtraInfoMap.get("initial_recommend_info");
                    if (!(obj3 instanceof String) || (str4 = (String) obj3) == null) {
                        str4 = "";
                    }
                    this.LIZ = str4;
                }
                lifeExtraInfoMap.put("recommend_info", this.LIZ);
            }

            {
                this.LIZ = string;
                this.LIZIZ = zAreEqual;
            }
        };
        interfaceC277050AmiArr[1] = new InterfaceC277050Ami(z, z2) { // from class: X.0Amg
            public final boolean LIZ;
            public final boolean LIZIZ;

            @Override // X.InterfaceC277050Ami
            public final void LIZ(Map<String, Object> lifeExtraInfoMap) {
                String str3;
                Intrinsics.checkNotNullParameter(lifeExtraInfoMap, "lifeExtraInfoMap");
                if (this.LIZ && this.LIZIZ) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                lifeExtraInfoMap.put("life_is_ad", str3);
            }

            {
                this.LIZ = z;
                this.LIZIZ = z2;
            }
        };
        final String str3 = this.l;
        interfaceC277050AmiArr[2] = new InterfaceC277050Ami(str3, str) { // from class: X.0Ame
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC277050Ami
            public final void LIZ(Map<String, Object> lifeExtraInfoMap) {
                Intrinsics.checkNotNullParameter(lifeExtraInfoMap, "lifeExtraInfoMap");
                if (!TextUtils.isEmpty(this.LIZ)) {
                    if (Intrinsics.areEqual("homepage_life", this.LIZ) || Intrinsics.areEqual("life_dual_idpt", this.LIZ)) {
                        String str4 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("pos");
                        int i = 1;
                        if (str4 != null) {
                            i = 1 + Integer.parseInt(str4);
                        }
                        lifeExtraInfoMap.put("inner_card_order", String.valueOf(i));
                        lifeExtraInfoMap.put("action_type", this.LIZIZ);
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(str, "actionType");
                this.LIZ = str3;
                this.LIZIZ = str;
            }
        };
        List interceptors = CollectionsKt__CollectionsKt.listOf((Object[]) interfaceC277050AmiArr);
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Map<String, Object> mapLIZJ = c927210a7w.LIZ.LIZJ();
        if (mapLIZJ != null) {
            obj2 = mapLIZJ.get("life_extra_info");
        }
        if (TypeIntrinsics.isMutableMap(obj2) && (map = (Map) obj2) != null) {
            Iterator it = interceptors.iterator();
            while (it.hasNext()) {
                ((InterfaceC277050Ami) it.next()).LIZ(map);
            }
        }
        if (mapLIZJ != null && (obj = mapLIZJ.get("is_from_nearby_outer_feed")) != null && (obj instanceof String)) {
            if (Intrinsics.areEqual(c927210a7w.LIZIZ, "click")) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            mapLIZJ.put("is_from_nearby_outer_feed", str2);
        }
        Map<String, Object> mapLIZJ2 = c929540aBh.LIZJ();
        if (mapLIZJ2 != null && !mapLIZJ2.isEmpty()) {
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            for (Map.Entry<String, Object> entry : mapLIZJ2.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    filter.put(key, (String) value);
                } else {
                    try {
                        json = GsonHelper.get().toJson(value);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.lo.liv82", "refliv2", "java/lang/Exception", ProfileManager.VERSION);
                        json = "";
                    }
                    filter.put(key, json);
                }
            }
        }
    }
}
