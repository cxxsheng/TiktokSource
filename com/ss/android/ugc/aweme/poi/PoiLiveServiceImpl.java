package com.ss.android.ugc.aweme.poi;

import X.AbstractC1510540pIn;
import X.C010I;
import X.C010J;
import X.C010V;
import X.C0JXZ;
import X.C0JYB;
import X.C1002310c54;
import X.C1008860cFd;
import X.C1300540jq5;
import X.C1501980p4z;
import X.C1501990p50;
import X.C1502040p55;
import X.C1510570pIq;
import X.C1618700s7F;
import X.C1618720s7H;
import X.C21285618Bn;
import X.C2236861Ca1;
import X.C2243901ClN;
import X.C2321471FnC;
import X.C2321491FnE;
import X.C2322041Fo7;
import X.C2322381Fof;
import X.C2336621GRt;
import X.C2336711GSc;
import X.C2339711GbW;
import X.C2339811Gbg;
import X.C2340391Gcc;
import X.C2340441Gch;
import X.C2340511Gco;
import X.C2340801GdH;
import X.C2340821GdJ;
import X.C2341311Ge6;
import X.C2341331Ge8;
import X.C2342311Gfi;
import X.C2342971Ggm;
import X.C2343061Ggv;
import X.C2343671Ghu;
import X.C2419309Tg;
import X.C776310UQo;
import X.C857530Xdk;
import X.C939190aRG;
import X.C967630bB8;
import X.InterfaceC1618650s7A;
import X.InterfaceC1618660s7B;
import X.InterfaceC2341101Gdl;
import X.RunnableC1510770pJA;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.live.anchor.LiveLocalLifeAnchorViewWebpDelegate;
import com.ss.android.ugc.aweme.live.controller.LiveLocalLifeControllerProvider;
import com.ss.android.ugc.aweme.live.dsl.GeckoBinarySource;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLifeDSLEngine;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.ss.android.ugc.aweme.live.lynx.syncjsb.TimerMethod;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.model.PackComponentBackendModel;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateEngine;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class PoiLiveServiceImpl implements IPoiLiveService {
    public static final PoiLiveServiceImpl LIZ = new PoiLiveServiceImpl();

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final Class<? extends IDLXBridgeMethod> LJIJI() {
        return C2336621GRt.class;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void callInjectMessage() {
        C2419309Tg.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean getLiveLifeIconButtonOptEnable() {
        return C010V.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean isLiveLifeMemoryLeakExperimentHit() {
        return C010I.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final C2343671Ghu LIZJ() {
        return (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final List<Object> LJIJ() {
        return CollectionsKt__CollectionsKt.mutableListOf(new C0JXZ() { // from class: X.1CdE
            @Override // X.C0JXZ
            public final boolean LIZ(String unitKey, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(unitKey, "unitKey");
                MsgCenter.a.LJFF(new C2236861Ca1(unitKey, map, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("except_transmit_to_event_center", Boolean.TRUE))));
                return false;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void initRoomController() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.injectRoomControllerProvider(LiveLocalLifeControllerProvider.LIZ);
        }
        C2419309Tg.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean isLifeCart() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(LiveLocalLifeViewModel.f11070O);
        if (liveLocalLifeViewModelLIZ != null) {
            return liveLocalLifeViewModelLIZ.j;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final List<Class<? extends IDLXBridgeMethod>> LJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1501980p4z.class, C1501990p50.class, C1502040p55.class});
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final Map<String, String> LJFF() {
        C967630bB8 c967630bB8 = (C967630bB8) SettingsManager.getInstance().getValueSafely("local_life_virgo_settings", C967630bB8.class, null);
        if (c967630bB8 == null) {
            return null;
        }
        return c967630bB8.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean LJIIIZ() {
        C776310UQo c776310UQo = (C776310UQo) SettingsManager.getInstance().getValueSafely("poi_live_setting", C776310UQo.class, null);
        if (c776310UQo != null && c776310UQo.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final List<String> LJIILJJIL() {
        List<String> listLIZ;
        C967630bB8 c967630bB8 = (C967630bB8) SettingsManager.getInstance().getValueSafely("local_life_virgo_settings", C967630bB8.class, null);
        if (c967630bB8 == null || (listLIZ = c967630bB8.LIZ()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final List<IBackendHandler> LJIILL() {
        if (C939190aRG.LIZ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new IBackendHandler() { // from class: X.1Gct
                public static final /* synthetic */ int a = 0;

                @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                public final String LIZIZ() {
                    return "Data";
                }

                @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                public final /* synthetic */ boolean LIZJ() {
                    return IBackendHandler.CC.$default$isList(this);
                }

                @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                public final boolean LJFF() {
                    return true;
                }

                @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                public final String getPath() {
                    return "data_life_live_pack_life_component";
                }

                @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                public final /* synthetic */ boolean isPBWithoutBody() {
                    return IBackendHandler.CC.$default$isPBWithoutBody(this);
                }

                @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                public final boolean returnOriginalResponse() {
                    return true;
                }

                @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                public final Class<?> LIZLLL() {
                    return PackComponentBackendModel.class;
                }

                @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                public final boolean enable() {
                    return C939190aRG.LIZ();
                }

                @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                public final JSONObject LIZ(Bundle bundle) throws JSONException {
                    String string;
                    String string2;
                    String string3;
                    String string4;
                    String string5;
                    String actionExtra;
                    String str;
                    String str2;
                    Map<Integer, Map<String, String>> map;
                    LiveLocalLifeRoomInfo liveLocalLifeRoomInfo = new LiveLocalLifeRoomInfo();
                    long j = 0;
                    if (bundle != null && bundle.getLong("live_backend_roomid") > 0 && bundle != null) {
                        j = bundle.getLong("live_backend_roomid");
                    }
                    UserIdCompat.Companion companion = UserIdCompat.Companion;
                    String uidStrFromBundle = companion.readUidStrFromBundle(bundle, "live.intent.extra.USER_ID", "0");
                    if (!C280530AsK.LIZIZ(uidStrFromBundle)) {
                        uidStrFromBundle = companion.readUidStrFromBundle(bundle, "anchor_id", "0");
                    }
                    uidStrFromBundle.toString();
                    liveLocalLifeRoomInfo.setAnchorId(uidStrFromBundle);
                    if (bundle == null || (string = bundle.getString("enter_from_merge")) == null) {
                        string = "";
                    }
                    liveLocalLifeRoomInfo.setEnterFromMerge(string);
                    if (bundle == null || (string2 = bundle.getString("enter_method")) == null) {
                        string2 = "";
                    }
                    liveLocalLifeRoomInfo.setEnterMethod(string2);
                    if (bundle == null || (string3 = bundle.getString("live.intent.extra.ENTER_TYPE")) == null) {
                        string3 = "click";
                    }
                    liveLocalLifeRoomInfo.setActionType(string3);
                    if (bundle == null || (string4 = bundle.getString("locallife_live_env_params")) == null) {
                        string4 = "";
                    }
                    liveLocalLifeRoomInfo.setEnterLocalLifeLiveEnvParams(string4);
                    if (bundle == null || (string5 = bundle.getString("locallife_live_params")) == null) {
                        string5 = "";
                    }
                    liveLocalLifeRoomInfo.setEnterLocalLifeLiveParams(string5);
                    LiveAdItem liveAdItemLJIIJ = LiveAdOuterService.LJIIL().LJIIJ(j);
                    Map<String, String> map2 = null;
                    if (liveAdItemLJIIJ != null) {
                        actionExtra = liveAdItemLJIIJ.getActionExtra();
                    } else {
                        actionExtra = null;
                    }
                    boolean zLIZJ = C2340461Gcj.LIZJ(actionExtra);
                    if (SimpleLocationHelper.Companion.isLocationEnabled()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("room_id", j);
                    if (zLIZJ) {
                        str2 = "ad_enter";
                    } else {
                        str2 = "enter";
                    }
                    jSONObject.put("from", str2);
                    jSONObject.put("action_extra", actionExtra);
                    jSONObject.put("location_permission", str);
                    jSONObject.put(Scene.SCENE_SERVICE, (Object) null);
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ("");
                    if (liveLocalLifeViewModelLIZ != null && (map = liveLocalLifeViewModelLIZ.z) != null && (map2 = map.get(1)) != null && !map2.isEmpty()) {
                        for (Map.Entry<String, String> entry : map2.entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                    } else {
                        String liveRoomAddressInfo = liveLocalLifeRoomInfo.getLiveRoomAddressInfo();
                        if (liveRoomAddressInfo != null && C2340461Gcj.LIZJ(liveRoomAddressInfo)) {
                            if (map2 != null) {
                                map2.put("address_info", liveRoomAddressInfo);
                            }
                            jSONObject.put("address_info", liveRoomAddressInfo);
                        }
                        Map<String, Object> requestParamsV2 = liveLocalLifeRoomInfo.getRequestParamsV2();
                        if (requestParamsV2 != null) {
                            for (Map.Entry<String, Object> entry2 : requestParamsV2.entrySet()) {
                                if (map2 != null) {
                                    map2.put(entry2.getKey(), entry2.getValue().toString());
                                }
                                jSONObject.put(entry2.getKey(), entry2.getValue().toString());
                            }
                        }
                    }
                    jSONObject.put("anchor_id", liveLocalLifeRoomInfo.getAnchorId());
                    jSONObject.put("enter_from_merge", liveLocalLifeRoomInfo.getEnterFromMerge());
                    jSONObject.put("enter_method", liveLocalLifeRoomInfo.getEnterMethod());
                    jSONObject.put("action_type", liveLocalLifeRoomInfo.getActionType());
                    jSONObject.put("sale_channel", liveLocalLifeRoomInfo.getSaleChannel());
                    jSONObject.put("open", true);
                    jSONObject.put("biz_data_type", 1);
                    return jSONObject;
                }
            });
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final Map<String, Object> LJIILLIIL() {
        C967630bB8 c967630bB8 = (C967630bB8) SettingsManager.getInstance().getValueSafely("local_life_virgo_settings", C967630bB8.class, null);
        if (c967630bB8 == null) {
            return null;
        }
        return c967630bB8.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final List<Object> LJIIJ() {
        C2339811Gbg c2339811Gbg;
        String json;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(LiveLocalLifeViewModel.f11070O);
        if (liveLocalLifeViewModelLIZ != null && (c2339811Gbg = liveLocalLifeViewModelLIZ.g) != null) {
            if (C2342311Gfi.LIZIZ()) {
                return c2339811Gbg.LIZIZ;
            }
            ArrayList<Object> arrayList = c2339811Gbg.LIZIZ;
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<Object> it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    try {
                        json = GsonUtil.getGson().toJson(next);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.car.liv227", "ginv4ili", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.i(c2339811Gbg.LIZLLL, "invalid coupon info json error, " + next);
                        json = "";
                    }
                    arrayList2.add(json);
                }
                return arrayList2;
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final List<Object> getFullCouponInfo() {
        C2339811Gbg c2339811Gbg;
        String json;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(LiveLocalLifeViewModel.f11070O);
        if (liveLocalLifeViewModelLIZ != null && (c2339811Gbg = liveLocalLifeViewModelLIZ.g) != null) {
            if (C2342311Gfi.LIZIZ()) {
                return c2339811Gbg.LIZ;
            }
            ArrayList<Object> arrayList = c2339811Gbg.LIZ;
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<Object> it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    try {
                        json = GsonUtil.getGson().toJson(next);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.car.liv227", "gfucou1ili", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.d(c2339811Gbg.LIZLLL, "full coupon info json error, " + next);
                        json = "";
                    }
                    arrayList2.add(json);
                }
                return arrayList2;
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJIJJ(int i) {
        C2340801GdH.LIZ(i, 2, LiveLocalLifeViewModel.f11070O, false);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final JSONObject fetchSessionInfo(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return C2340441Gch.LIZJ(sessionId);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void openLiveLifeGrouponPage(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C2339711GbW.LIZ(null, params);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void setLifeCartShown(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.j = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final JsonObject getPageBtmInfo(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return GsonUtil.toJsonElement(C1008860cFd.LJIIIZ(view, null)).getAsJsonObject();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJIIIIZZ(String uniqueKey) {
        C1510570pIq c1510570pIq;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (c1510570pIq = (C1510570pIq) liveLocalLifeViewModelLIZ.f11073t.getValue()) != null) {
            TimerMethod timerMethod = c1510570pIq.LIZIZ;
            Iterator<T> it = timerMethod.LJI().iterator();
            while (it.hasNext()) {
                QmiHandler.removeCallbacks2(timerMethod.LJFF, (RunnableC1510770pJA) it.next());
            }
            QmiHandler.removeCallbacksAndMessages2(timerMethod.LJFF, null);
            timerMethod.LJI().clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJIIJJI(final C2336711GSc iEventTrigger) {
        Intrinsics.checkNotNullParameter(iEventTrigger, "iEventTrigger");
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJI(new C2243901ClN("life_live_unit_section", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("global_listener", Boolean.TRUE)), new C0JYB() { // from class: X.1GSw
            @Override // X.C0JYB
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Object obj;
                String str;
                C20300514Oq c20300514Oq;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (map != null && (obj = map.get("section")) != null) {
                    Object obj2 = iEventTrigger;
                    if (obj2 instanceof InterfaceC2336921GSx) {
                        InterfaceC2336921GSx interfaceC2336921GSx = (InterfaceC2336921GSx) obj2;
                        if (obj instanceof C20300514Oq) {
                            c20300514Oq = (C20300514Oq) obj;
                        } else {
                            if (!(obj instanceof String) || (str = (String) obj) == null) {
                                str = "";
                            }
                            c20300514Oq = new C20300514Oq(str);
                        }
                        interfaceC2336921GSx.LIZ(c20300514Oq);
                    }
                }
            }
        }));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final DialogFragment getLiveGoodsShelvesDialogFragment(String uniqueKey, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        GoodsShelvesDialogFragment.Companion.getClass();
        return C2340511Gco.LIZ(bundle, uniqueKey);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void log(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C2322381Fof.LIZ(eventName, map);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void setBcmParams(View view, Map<String, ? extends Object> bcm) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bcm, "bcm");
        C1008860cFd.LJIIZILJ(view, bcm, null, false);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final Map<String, Object> LIZ(String str, HashMap<String, Object> map) {
        C1510570pIq c1510570pIq;
        Map<String, Object> mapLIZ;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(LiveLocalLifeViewModel.f11070O);
        if (liveLocalLifeViewModelLIZ == null || (c1510570pIq = (C1510570pIq) liveLocalLifeViewModelLIZ.f11073t.getValue()) == null || (mapLIZ = c1510570pIq.LIZ(str, map)) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return mapLIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean startIconAnimation(String uniqueKey, long j) {
        InterfaceC2341101Gdl interfaceC2341101Gdl;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (interfaceC2341101Gdl = liveLocalLifeViewModelLIZ.y) != null) {
            interfaceC2341101Gdl.start();
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean updateSessionInfo(String sessionId, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (map == null) {
            return false;
        }
        return PoiServiceImpl.LLJJJJLIIL().LJJIIZI(sessionId, map);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final String createBtmSourceToken(Activity activity, String sourceBtm, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        return C1008860cFd.LIZJ(activity, sourceBtm, map);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void sendLog(String uniqueKey, String event, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(event, "event");
        C2340821GdJ.LIZIZ(uniqueKey, event, map);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final String createBtmSourceToken(View view, String sourceBtm, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        return C1008860cFd.LIZLLL(view, sourceBtm, map, null, false, false, 60);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final JsonObject getBcmChain(View view, int i, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        JsonObject asJsonObject = GsonUtil.toJsonElement(C1008860cFd.LJI(i, view, z)).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return asJsonObject;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean handleEnterAction(String uniqueKey, Context context, String str) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(context, "context");
        C2340391Gcc c2340391Gcc = new C2340391Gcc(context, uniqueKey, str);
        return c2340391Gcc.LIZ(LiveLocalLifeUtil.LJFF(c2340391Gcc.LIZ));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void setEnterModuleName(String uniqueKey, String moduleName, String actionParams) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.pl1(moduleName, actionParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final int registerLiveLifeMsgCenter(String str, JsonObject jsonObject, final Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> jsEventDelegate) {
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        if (str == null || str.length() == 0) {
            return 0;
        }
        MsgCenter msgCenter = MsgCenter.a;
        return MsgCenter.LJI(new C2243901ClN(str, (Map) GsonUtil.fromJson(FormatExtensionKtKt.toJSONString(jsonObject), (Class) new HashMap().getClass()), new C0JYB() { // from class: X.0JYO
            @Override // X.C0JYB
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                jsEventDelegate.invoke(eventName, map, map2);
            }
        })) ? 1 : 0;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final int unRegisterLiveLifeMsgCenter(String str, JsonObject jsonObject, final Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> jsEventDelegate) {
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        if (str == null || str.length() == 0) {
            return 0;
        }
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(new C2243901ClN(str, (Map) GsonUtil.fromJson(FormatExtensionKtKt.toJSONString(jsonObject), (Class) new HashMap().getClass()), new C0JYB() { // from class: X.0JYP
            @Override // X.C0JYB
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                jsEventDelegate.invoke(eventName, map, map2);
            }
        }));
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LIZIZ(HashMap map, String str, Function1 callback) {
        C1510570pIq c1510570pIq;
        Object next;
        List<AbstractC1510540pIn> jsbMethodList;
        Intrinsics.checkNotNullParameter(callback, "callback");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(LiveLocalLifeViewModel.f11070O);
        if (liveLocalLifeViewModelLIZ != null && (c1510570pIq = (C1510570pIq) liveLocalLifeViewModelLIZ.f11073t.getValue()) != null) {
            C2321491FnE c2321491FnELIZIZ = C1510570pIq.LIZIZ(map);
            if (c2321491FnELIZIZ != null && (jsbMethodList = c2321491FnELIZIZ.getJsbMethodList()) != null) {
                for (AbstractC1510540pIn abstractC1510540pIn : jsbMethodList) {
                    if (Intrinsics.areEqual(abstractC1510540pIn.LIZIZ, str)) {
                        abstractC1510540pIn.LIZIZ(map, callback);
                        return;
                    }
                }
            }
            Iterator<T> it = c1510570pIq.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((AbstractC1510540pIn) next).LIZIZ, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AbstractC1510540pIn abstractC1510540pIn2 = (AbstractC1510540pIn) next;
            if (abstractC1510540pIn2 == null) {
                return;
            }
            abstractC1510540pIn2.LIZIZ(map, callback);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJIIL(String str, String str2, HashMap logMap) {
        String str3;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("room_id", str);
            if (str2 == null) {
                str3 = "";
            } else {
                str3 = str2;
            }
            jSONObject.put("enter_from_merge", str3);
            jSONObject.put("enter_method", "live_cell");
            jSONObject.put("action_type", "click");
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("enter_from", str2);
            logMap.put("life_share_ext", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.poi40", "pulifshi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJIIZILJ(Bundle bundle, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String curUserId = AccountService.LIZLLL().userService().getCurUserId();
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("room_id", str);
            if (str2 == null) {
                str3 = "";
            } else {
                str3 = str2;
            }
            jSONObject2.put("enter_from_merge", str3);
            jSONObject2.put("enter_method", "live_cell");
            jSONObject2.put("action_type", "click");
            if (str2 == null) {
                str2 = "";
            }
            jSONObject2.put("enter_from", str2);
            jSONObject2.put("from_user_id", curUserId);
            jSONObject.put("life_share_ext", jSONObject2);
            bundle.putString("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.poi40", "pulifshref7i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final InterfaceC1618660s7B getLiveGoodsDetailDialogFragment(String url, boolean z, String uniqueKey) throws NumberFormatException {
        int iLJIILIIL;
        boolean z2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu != null) {
            iLJIILIIL = c2343671Ghu.LJIILIIL();
        } else {
            iLJIILIIL = 0;
        }
        if (iLJIILIIL == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && !StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "poi/goodsdetail", false, 2, (Object) null)) {
            LiveLocalLifeUtil.LIZ.getClass();
            LiveLocalLifeUtil.LJIIIZ(null, url);
            return null;
        }
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNull(uri);
        Uri.Builder builderPath = uri.buildUpon().authority("poi").path("goodsdetail");
        try {
            if (ABManager.getInstance().getIntValue(true, "live_goods_detail_stream_auto", 31744, 0) == 2) {
                builderPath.appendQueryParameter("pdp_dialog_transparent_bg", ProfileManager.VERSION);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv350", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Uri uriBuild = builderPath.build();
        if (uriBuild != null && Intrinsics.areEqual(uriBuild.getHost(), "poi") && Intrinsics.areEqual(uriBuild.getPath(), "/goodsdetail")) {
            String queryParameter = uriBuild.getQueryParameter("popup");
            C2343671Ghu c2343671Ghu2 = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
            if (c2343671Ghu2 != null && c2343671Ghu2.LJIIIZ() == 1 && Intrinsics.areEqual(queryParameter, "0")) {
                LiveLocalLifeUtil.LIZ.getClass();
                LiveLocalLifeUtil.LJIIIZ(null, url);
                return null;
            }
            InterfaceC1618660s7B interfaceC1618660s7BLIZLLL = PoiServiceImpl.LLJJJJLIIL().LIZLLL(uriBuild, uniqueKey, z);
            if (interfaceC1618660s7BLIZLLL instanceof InterfaceC1618660s7B) {
                return interfaceC1618660s7BLIZLLL;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void setLiveActivity(final FragmentActivity activity, final String uniqueKey, boolean z) {
        Object obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set up viewModel and Activity ");
        sb.append(uniqueKey);
        sb.append(" isPreview: ");
        sb.append(z);
        ALog.i("LiveLocalLifeContext", StringBuilderCache.release(sb));
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            Map<String, WeakReference<FragmentActivity>> map = C21285618Bn.LIZJ;
            Reference reference = (Reference) ((LinkedHashMap) map).get(uniqueKey);
            if (reference != null) {
                obj = reference.get();
            } else {
                obj = null;
            }
            if (!Intrinsics.areEqual(activity, obj)) {
                activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1Fmb
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_PAUSE) {
                            onPause();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                    public final void onPause() {
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
                        Looper looper;
                        if (activity.isFinishing() && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey)) != null) {
                            MsgCenter.a.LJFF(new C2236861Ca1("event_room_container_closed", null, null, 6));
                            if (!Intrinsics.areEqual("locallife_live_env_params_data_source", "common_data_source")) {
                                MsgCenter.c.a.remove("locallife_live_env_params_data_source");
                            }
                            C2321471FnC c2321471FnCHl1 = liveLocalLifeViewModelLIZ.hl1();
                            if (c2321471FnCHl1 != null) {
                                c2321471FnCHl1.LJI();
                            }
                            GoodsShelfCardPreloadManager goodsShelfCardPreloadManagerJl1 = liveLocalLifeViewModelLIZ.jl1();
                            if (goodsShelfCardPreloadManagerJl1 != null) {
                                GoodsShelfCardPreloadManager.LIZLLL = null;
                                GoodsShelfCardPreloadManager.LynxCachedViewInfo lynxCachedViewInfo = goodsShelfCardPreloadManagerJl1.LIZIZ;
                                if (lynxCachedViewInfo != null) {
                                    Iterator<T> it = lynxCachedViewInfo.LIZIZ().iterator();
                                    while (it.hasNext()) {
                                        ((C2321261Fmr) it.next()).getLynxView().LIZLLL();
                                    }
                                    Iterator it2 = ((List) lynxCachedViewInfo.LIZIZ.getValue()).iterator();
                                    while (it2.hasNext()) {
                                        ((C2321261Fmr) it2.next()).getLynxView().LIZLLL();
                                    }
                                }
                                C2320981FmP c2320981FmP = goodsShelfCardPreloadManagerJl1.LIZ;
                                if (c2320981FmP != null) {
                                    c2320981FmP.LIZIZ = null;
                                    c2320981FmP.LJ = true;
                                    Iterator<C2320931FmK> it3 = c2320981FmP.LIZJ.iterator();
                                    while (it3.hasNext()) {
                                        C2320931FmK next = it3.next();
                                        IGXEngineTemplateEngine iGXEngineTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
                                        if (iGXEngineTemplateEngine != null) {
                                            iGXEngineTemplateEngine.destroyView(next.getTemplateView());
                                        }
                                    }
                                    c2320981FmP.LIZJ.clear();
                                    Lazy<GeckoBinarySource> lazy = GeckoBinarySource.LIZLLL;
                                    GeckoBinarySource geckoBinarySourceLIZ = C2320771Fm4.LIZ();
                                    geckoBinarySourceLIZ.getClass();
                                    ((ArrayList) geckoBinarySourceLIZ.LIZIZ).remove(c2320981FmP);
                                    TransmitHandler transmitHandler = c2320981FmP.LIZLLL;
                                    if (transmitHandler != null && (looper = transmitHandler.getLooper()) != null) {
                                        ThreadMethodProxy.quitSafely(looper);
                                    }
                                }
                            }
                            liveLocalLifeViewModelLIZ.cl1().LIZIZ();
                            C2321111Fmc c2321111Fmc = liveLocalLifeViewModelLIZ.w;
                            EventCenter.unregisterJsEventSubscriber("event_shopping_add_cart_animation", c2321111Fmc.LIZ);
                            EventCenter.unregisterJsEventSubscriber("event_shopping_add_cart_change_count", c2321111Fmc.LIZ);
                            EventCenter.unregisterJsEventSubscriber("event_shopping_sku_add_cart_finish", c2321111Fmc.LIZ);
                            liveLocalLifeViewModelLIZ.f.LIZJ();
                            C2340801GdH.LIZIZ = false;
                            if (!liveLocalLifeViewModelLIZ.l) {
                                MsgCenter msgCenter = MsgCenter.a;
                                MsgCenter.LJII(liveLocalLifeViewModelLIZ.f11071J);
                            }
                            liveLocalLifeViewModelLIZ.b = false;
                        }
                    }
                });
            }
            map.put(uniqueKey, new WeakReference<>(activity));
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
            if (liveLocalLifeViewModelLIZ != null && !liveLocalLifeViewModelLIZ.b) {
                liveLocalLifeViewModelLIZ.b = true;
                if (liveLocalLifeViewModelLIZ.z == null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    String liveRoomAddressInfoV2 = liveLocalLifeViewModelLIZ.il1().getLiveRoomAddressInfoV2();
                    if (liveRoomAddressInfoV2 != null && liveRoomAddressInfoV2.length() != 0) {
                        linkedHashMap2.put("address_info", liveRoomAddressInfoV2);
                    }
                    Map<String, Object> requestParamsV2 = liveLocalLifeViewModelLIZ.il1().getRequestParamsV2();
                    if (requestParamsV2 != null) {
                        for (Map.Entry<String, Object> entry : requestParamsV2.entrySet()) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue().toString());
                        }
                    }
                    linkedHashMap.put(1, linkedHashMap2);
                    liveLocalLifeViewModelLIZ.z = linkedHashMap;
                }
                liveLocalLifeViewModelLIZ.l = z;
                MsgCenter msgCenter = MsgCenter.a;
                C1300540jq5 dataSource = liveLocalLifeViewModelLIZ.I;
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                if (!Intrinsics.areEqual("locallife_live_env_params_data_source", "common_data_source")) {
                    MsgCenter.c.a.put("locallife_live_env_params_data_source", dataSource);
                }
                if (!z) {
                    MsgCenter.LJI(liveLocalLifeViewModelLIZ.f11071J);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJIJJLI(Fragment fragment, Map map, String str, boolean z) {
        if (fragment != null) {
            C1008860cFd.LJ(fragment, "c3253.d7772", map, str, z, 16);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean registerBtmPage(View view, String btm, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        return C1008860cFd.LJIILJJIL(btm, str, view, map);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final InterfaceC1618650s7A LJIILIIL(Context context, Bundle bundle, String uniqueKey, ILivePreviewBusinessBridge iLivePreviewBusinessBridge) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (context == null || bundle == null) {
            return null;
        }
        return new LiveLocalLifeAnchorViewWebpDelegate(context, bundle, uniqueKey, iLivePreviewBusinessBridge);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final JsonObject postMsg(String str, JsonObject jsonObject, JsonObject jsonObject2, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> jsEventDelegate) {
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        boolean z = true;
        if (str != null && str.length() != 0) {
            z = false;
        }
        if (z) {
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("status", (Number) 0);
            return jsonObject3;
        }
        C2236861Ca1 c2236861Ca1 = new C2236861Ca1(str, (Map) GsonUtil.fromJson(FormatExtensionKtKt.toJSONString(jsonObject2), (Class) new HashMap().getClass()), (Map) GsonUtil.fromJson(FormatExtensionKtKt.toJSONString(jsonObject), (Class) new HashMap().getClass()));
        MsgCenter.a.LJFF(c2236861Ca1);
        HashMap<String, Object> map = c2236861Ca1.LIZLLL;
        if (map != null) {
            JsonObject asJsonObject = GsonUtil.toJsonElement(map).getAsJsonObject();
            asJsonObject.addProperty("status", (Number) 1);
            Intrinsics.checkNotNull(asJsonObject);
            return asJsonObject;
        }
        JsonObject jsonObject4 = new JsonObject();
        jsonObject4.addProperty("status", (Number) 1);
        return jsonObject4;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void openMiniApp(String uniqueKey, Context context, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        C2343061Ggv.LIZ((Activity) context, uniqueKey, str, str3, str4);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void sendPoiLog(String eventName, Map<String, String> params, String str, Boolean bool, Boolean bool2, Integer num) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        C1002310c54.LIZJ(eventName, params);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(25:12|(1:14)(1:72)|15|(21:68|(0)(1:71)|23|(1:67)(2:26|(2:52|(2:62|(0)(1:34))(3:56|(2:(0)|67)|34))(3:30|(2:(0)|67)|34))|35|(5:(1:50)(1:40)|41|(1:49)(1:45)|46|(1:48)(3:(2:78|(4:80|(6:84|(2:87|85)|184|88|(2:91|89)|185)|92|(1:187)(2:96|97))(2:98|(4:100|(1:104)|105|(2:107|108)(1:188))))|109|(2:(1:116)|117)))|118|(1:120)|182|121|180|122|(2:124|(2:126|(4:128|(1:130)|132|(2:134|135)(1:189))))|140|(2:159|(2:163|(2:167|(2:171|(2:175|(1:179)(1:178))(1:174))(1:170))(1:166)))(1:143)|144|(1:148)|149|(1:158)(1:155)|156|157)(1:19)|20|(1:22)(0)|23|(1:67)(0)|35|(0)|118|(0)|182|121|180|122|(0)|140|(2:159|(2:163|(2:167|(2:171|(2:175|(1:179)(0))(0))(0))(0))(0))(0)|144|(2:146|148)(0)|149|(2:151|158)(0)|156|157) */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01e5, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6, "message") != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01fa, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01fc, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01fd, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r12, "c.s.a.u.aw.l.ex.lif35", "gva", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r14 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0210 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e8 A[PHI: r5
      0x00e8: PHI (r5v2 int) = (r5v1 int), (r5v9 int) binds: [B:69:0x00e5, B:21:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v6, types: [long] */
    /* JADX WARN: Type inference failed for: r14v8 */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r34, long r35, java.lang.String r37, X.InterfaceC2340831GdK r38, java.lang.String r39, java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.PoiLiveServiceImpl.LIZLLL(java.lang.String, long, java.lang.String, X.1GdK, java.lang.String, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void jumpByPreviewCardInfo(String uniqueKey, String str, String str2, String eventFrom, Map<String, String> map, String clickFrom, String str3) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Gson gson = GsonProvider.CC.get().getGson();
        Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
        C2341331Ge8 c2341331Ge8 = (C2341331Ge8) C2322041Fo7.LIZIZ(gson, str, C2341331Ge8.class, "jump_by_preview_card");
        Gson gson2 = GsonProvider.CC.get().getGson();
        Intrinsics.checkNotNullExpressionValue(gson2, "getGson(...)");
        C2341311Ge6 c2341311Ge6 = (C2341311Ge6) C2322041Fo7.LIZIZ(gson2, str2, C2341311Ge6.class, "jump_by_preview_card");
        if (Intrinsics.areEqual(clickFrom, "card_container")) {
            C2342971Ggm.LIZIZ(uniqueKey, c2341331Ge8, c2341311Ge6, eventFrom, map, true, str3);
        } else {
            if (!Intrinsics.areEqual(clickFrom, "card_button")) {
                return;
            }
            C2342971Ggm.LIZ(uniqueKey, c2341331Ge8, c2341311Ge6, eventFrom, map, true, str3);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void doExtremeShelfPreload(final String uniqueKey, FragmentActivity activity, long j, String anchorId, String enterFromMerge, String enterMethod, String actionType, String enterLocalLifeParams) {
        LiveLocalLifeViewModel liveLocalLifeViewModel;
        String strLIZ;
        String strLIZ2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(enterLocalLifeParams, "enterLocalLifeParams");
        if (!C010J.LIZ()) {
            return;
        }
        try {
            C1618700s7F c1618700s7F = (C1618700s7F) GsonProvider.CC.get().getGson().fromJson(enterLocalLifeParams, C1618700s7F.class);
            if (c1618700s7F != null && Intrinsics.areEqual(c1618700s7F.LJFF(), Boolean.TRUE)) {
                C1618720s7H c1618720s7HLIZIZ = c1618700s7F.LIZIZ();
                if (c1618720s7HLIZIZ == null || c1618720s7HLIZIZ.LIZJ() == null || (strLIZ2 = c1618700s7F.LIZIZ().LIZJ().LIZ()) == null || strLIZ2.length() == 0) {
                    C1618720s7H c1618720s7HLIZIZ2 = c1618700s7F.LIZIZ();
                    if ((c1618720s7HLIZIZ2 == null || c1618720s7HLIZIZ2.LIZLLL() == null || (strLIZ = c1618700s7F.LIZIZ().LIZLLL().LIZ()) == null || strLIZ.length() == 0) && (liveLocalLifeViewModel = (LiveLocalLifeViewModel) ViewModelProviders.of(activity, new ViewModelProvider.Factory() { // from class: X.0X0V
                        @Override // androidx.lifecycle.ViewModelProvider.Factory
                        public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                            return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                        }

                        @Override // androidx.lifecycle.ViewModelProvider.Factory
                        public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                            return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                        }

                        @Override // androidx.lifecycle.ViewModelProvider.Factory
                        public final <T extends ViewModel> T create(Class<T> modelClass) {
                            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                            return new LiveLocalLifeViewModel(uniqueKey);
                        }
                    }).get(uniqueKey, LiveLocalLifeViewModel.class)) != null) {
                        liveLocalLifeViewModel.s.LJFF(j, uniqueKey, anchorId, enterFromMerge, enterMethod, actionType, enterLocalLifeParams);
                        C2321471FnC c2321471FnCHl1 = liveLocalLifeViewModel.hl1();
                        if (c2321471FnCHl1 != null) {
                            c2321471FnCHl1.LJFF(activity);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.poi40", "doext17she2pre", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
