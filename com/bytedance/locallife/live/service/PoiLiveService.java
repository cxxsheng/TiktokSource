package com.bytedance.locallife.live.service;

import X.AbstractC1511050pJc;
import X.C02A7;
import X.C02MG;
import X.C0JY8;
import X.C1015280cPz;
import X.C1015650cQa;
import X.C1300530jq4;
import X.C1484240ocN;
import X.C1510980pJV;
import X.C1511300pK1;
import X.C1618690s7E;
import X.C1618710s7G;
import X.C1677500te5;
import X.C16MM;
import X.C1GSS;
import X.C2236851Ca0;
import X.C2243891ClM;
import X.C2260708mg;
import X.C2312871FYk;
import X.C2312911FYo;
import X.C2321321Fmx;
import X.C2321541FnJ;
import X.C2322031Fo6;
import X.C2339721GbX;
import X.C2339791Gbe;
import X.C2339871Gbm;
import X.C2340361GcZ;
import X.C2340481Gcl;
import X.C2340501Gcn;
import X.C2340571Gcu;
import X.C2340791GdG;
import X.C2340811GdI;
import X.C2341111Gdm;
import X.C2341301Ge5;
import X.C2341321Ge7;
import X.C2341531GeS;
import X.C2342301Gfh;
import X.C2342961Ggl;
import X.C2343051Ggu;
import X.C2343681Ghv;
import X.C2419809Tl;
import X.C404920FnT;
import X.C5824028t;
import X.C5826028v;
import X.C776300UQn;
import X.C939180aRF;
import X.C967620bB7;
import X.InterfaceC1511230pJu;
import X.InterfaceC1618660s7B;
import X.InterfaceC1677520te7;
import X.InterfaceC1912620zlJ;
import X.InterfaceC2336591GRq;
import X.InterfaceC2336631GRu;
import X.InterfaceC2341091Gdk;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.controller.LiveLocalLifeControllerProvider;
import com.bytedance.locallife.live.dsl.GXFastPreviewSource;
import com.bytedance.locallife.live.dsl.GeckoBinarySource;
import com.bytedance.locallife.live.dsl.LiveLocalLifeDSLEngine;
import com.bytedance.locallife.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.model.PackComponentBackendModel;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.view.LiveLifeSellAtmosphereView;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS218S1100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class PoiLiveService implements InterfaceC1511230pJu {
    @Override // X.InterfaceC1511230pJu
    public final C2343681Ghv LIZJ() {
        return C2342301Gfh.LJFF();
    }

    public final void LJJII() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.injectRoomControllerProvider(LiveLocalLifeControllerProvider.LIZ);
        }
        C2419809Tl.LIZ();
    }

    public final boolean LJJIII() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(LiveLocalLifeViewModel.f8018O);
        if (liveLocalLifeViewModelLIZ != null) {
            return liveLocalLifeViewModelLIZ.j;
        }
        return false;
    }

    public final List<IBackendHandler> LJIILL() {
        if (C939180aRF.LIZ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new IBackendHandler() { // from class: X.1Gcs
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
                    return C939180aRF.LIZ();
                }

                @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                public final JSONObject LIZ(Bundle bundle) throws JSONException {
                    String string;
                    String string2;
                    String string3;
                    String string4;
                    String string5;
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
                    Map<String, String> map2 = null;
                    if (bundle != null) {
                        string = bundle.getString("enter_from_merge");
                    } else {
                        string = null;
                    }
                    if (string == null) {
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
                    String strLJFF = LiveLifeSaaSUtil.LJI().LJFF(j);
                    boolean zLIZJ = C2340471Gck.LIZJ(strLJFF);
                    if (LiveLifeSaaSUtil.LJFF().isLocationEnabled()) {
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
                    jSONObject.put("action_extra", strLJFF);
                    jSONObject.put("location_permission", str);
                    jSONObject.put(Scene.SCENE_SERVICE, (Object) null);
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ("");
                    if (liveLocalLifeViewModelLIZ != null && (map = liveLocalLifeViewModelLIZ.z) != null && (map2 = map.get(1)) != null && !map2.isEmpty()) {
                        for (Map.Entry<String, String> entry : map2.entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                    } else {
                        String liveRoomAddressInfo = liveLocalLifeRoomInfo.getLiveRoomAddressInfo();
                        if (liveRoomAddressInfo != null && C2340471Gck.LIZJ(liveRoomAddressInfo)) {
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

    public final List<String> LJIJI() {
        List<String> listLIZ;
        C967620bB7 c967620bB7 = (C967620bB7) HostServiceUtilsKt.LJJJJLI().LIZ(C967620bB7.class, null, "local_life_virgo_settings");
        if (c967620bB7 == null || (listLIZ = c967620bB7.LIZ()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZ;
    }

    public final Map<String, Object> LJIJJLI() {
        C967620bB7 c967620bB7 = (C967620bB7) HostServiceUtilsKt.LJJJJLI().LIZ(C967620bB7.class, null, "local_life_virgo_settings");
        if (c967620bB7 == null) {
            return null;
        }
        return c967620bB7.LIZIZ();
    }

    public final Map<String, String> LJJ() {
        C967620bB7 c967620bB7 = (C967620bB7) HostServiceUtilsKt.LJJJJLI().LIZ(C967620bB7.class, null, "local_life_virgo_settings");
        if (c967620bB7 == null) {
            return null;
        }
        return c967620bB7.LIZJ();
    }

    public final boolean LJJIIJZLJL() {
        C776300UQn c776300UQn = (C776300UQn) HostServiceUtilsKt.LJJJJLI().LIZ(C776300UQn.class, null, "poi_live_setting");
        if (c776300UQn != null && c776300UQn.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1511230pJu
    public final void hideLiveFloatWindow() {
        boolean zIsFloatWindowShowing;
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        Activity currentActivity = LiveLifeSaaSUtil.LIZLLL().getCurrentActivity();
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService2 = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService2 != null) {
            zIsFloatWindowShowing = iLiveVideoFloatWindowService2.isFloatWindowShowing();
        } else {
            zIsFloatWindowShowing = false;
        }
        if (currentActivity != null && zIsFloatWindowShowing && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
            iLiveVideoFloatWindowService.stopShowFloat();
        }
        C2340571Gcu.LIZ();
    }

    public final List<Object> LJIIL() {
        C2339791Gbe c2339791Gbe;
        int iLIZJ;
        String json;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(LiveLocalLifeViewModel.f8018O);
        if (liveLocalLifeViewModelLIZ != null && (c2339791Gbe = liveLocalLifeViewModelLIZ.g) != null) {
            C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
            boolean z = false;
            if (c2343681GhvLJFF != null) {
                iLIZJ = c2343681GhvLJFF.LIZJ();
            } else {
                iLIZJ = 0;
            }
            if (iLIZJ == 1) {
                z = true;
            }
            if (z) {
                return c2339791Gbe.LIZIZ;
            }
            ArrayList<Object> arrayList = c2339791Gbe.LIZIZ;
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<Object> it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    try {
                        json = LiveLifeSaaSUtil.LIZJ().toJson(next);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.l.car.liv227", "ginv4ili", "java/lang/Exception", ProfileManager.VERSION);
                        LiveLifeSaaSUtil.LJ().i(c2339791Gbe.LIZLLL, "invalid coupon info json error, " + next);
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

    public final List<Object> LJIILIIL() {
        C2339791Gbe c2339791Gbe;
        int iLIZJ;
        String json;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(LiveLocalLifeViewModel.f8018O);
        if (liveLocalLifeViewModelLIZ != null && (c2339791Gbe = liveLocalLifeViewModelLIZ.g) != null) {
            C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
            boolean z = false;
            if (c2343681GhvLJFF != null) {
                iLIZJ = c2343681GhvLJFF.LIZJ();
            } else {
                iLIZJ = 0;
            }
            if (iLIZJ == 1) {
                z = true;
            }
            if (z) {
                return c2339791Gbe.LIZ;
            }
            ArrayList<Object> arrayList = c2339791Gbe.LIZ;
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<Object> it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    try {
                        json = LiveLifeSaaSUtil.LIZJ().toJson(next);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.l.car.liv227", "gfucou1ili", "java/lang/Exception", ProfileManager.VERSION);
                        LiveLifeSaaSUtil.LJ().d(c2339791Gbe.LIZLLL, "full coupon info json error, " + next);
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

    public final void LJJI(int i) {
        C2340791GdG.LIZ(i, 2, LiveLocalLifeViewModel.f8018O, false);
    }

    public final void LJJIIZ(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C2339721GbX.LIZ(null, params);
    }

    public final void LJJJ(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.j = true;
        }
    }

    public final void LJII(String uniqueKey) {
        C1510980pJV c1510980pJV;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (c1510980pJV = (C1510980pJV) liveLocalLifeViewModelLIZ.f8021t.getValue()) != null) {
            c1510980pJV.LIZIZ();
        }
    }

    public final JsonObject LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return GsonProtectorUtils.toJsonTree(LiveLifeSaaSUtil.LIZJ(), C1015650cQa.LJI(view, null)).getAsJsonObject();
    }

    public final void LJJJJ(View liveLifeSellAtmosphereView) {
        Intrinsics.checkNotNullParameter(liveLifeSellAtmosphereView, "liveLifeSellAtmosphereView");
        if (liveLifeSellAtmosphereView instanceof LiveLifeSellAtmosphereView) {
            ((LiveLifeSellAtmosphereView) liveLifeSellAtmosphereView).setPosition("shelf");
        }
    }

    public final void LJJJJI(String uniqueKey) {
        InterfaceC2341091Gdk interfaceC2341091Gdk;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (interfaceC2341091Gdk = liveLocalLifeViewModelLIZ.y) != null) {
            interfaceC2341091Gdk.start();
        }
    }

    public final void LJJIJIL(final Function1<Object, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJI(new C2243891ClM("life_live_unit_section", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("global_listener", Boolean.TRUE)), new C0JY8() { // from class: X.0Jd5
            @Override // X.C0JY8
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Object obj;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (map != null && (obj = map.get("section")) != null) {
                    callback.invoke(obj);
                }
            }
        }));
    }

    @Override // X.InterfaceC1511230pJu
    public final void LJFF(Object bridgeParams) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(bridgeParams, "bridgeParams");
        if (bridgeParams instanceof InterfaceC2336591GRq) {
            InterfaceC2336591GRq bridgeParams2 = (InterfaceC2336591GRq) bridgeParams;
            Intrinsics.checkNotNullParameter(bridgeParams2, "bridgeParams");
            C1GSS c1gss = new C1GSS();
            InterfaceC2336631GRu params = bridgeParams2.getParams();
            if (params != null) {
                String pageSource = bridgeParams2.getPageSource();
                String fromPosition = params.getFromPosition();
                String extraRequestParams = params.getExtraRequestParams();
                String couponIds = params.getCouponIds();
                if (couponIds != null && couponIds.length() != 0) {
                    Number pageType = bridgeParams2.getPageType();
                    if (pageType != null) {
                        numValueOf = Integer.valueOf(pageType.intValue());
                    } else {
                        numValueOf = null;
                    }
                    c1gss.LIZIZ = Integer.valueOf(numValueOf.intValue());
                    c1gss.LIZJ = couponIds;
                }
                c1gss.LIZ = pageSource;
                if (fromPosition == null || fromPosition.length() == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fromJSBMethod_");
                    sb.append(pageSource);
                    fromPosition = StringBuilderCache.release(sb);
                }
                c1gss.LIZLLL = fromPosition;
                c1gss.LJ = extraRequestParams;
            }
            C2339721GbX.LIZIZ(c1gss, null);
        }
    }

    @Override // X.InterfaceC1511230pJu
    public final void LJ(Object params) {
        Long longOrNull;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof C16MM) {
            InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
            C16MM c16mm = (C16MM) params;
            if (c16mm.getRoomId() != null) {
                HashMap<String, String> map = new HashMap<>();
                String enterMethod = c16mm.getEnterMethod();
                if (enterMethod != null) {
                    map.put("enter_method", enterMethod);
                }
                String enterFromMerge = c16mm.getEnterFromMerge();
                if (enterFromMerge != null) {
                    map.put("enter_from_merge", enterFromMerge);
                }
                if (c16mm.getExtraParams() instanceof Map) {
                    Object extraParams = c16mm.getExtraParams();
                    Intrinsics.checkNotNull(extraParams, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                    map.putAll((Map) extraParams);
                }
                String roomId = c16mm.getRoomId();
                if (roomId != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomId);
                } else {
                    longOrNull = null;
                }
                innerFloatExtra.setEnterRoomId(longOrNull);
                Boolean boolIsMute = c16mm.isMute();
                if (boolIsMute != null) {
                    zBooleanValue = boolIsMute.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                innerFloatExtra.setMute(zBooleanValue);
                innerFloatExtra.setMobParams(map);
                String schema = c16mm.getSchema();
                if (schema != null) {
                    InnerContextEntity.UserCustomJump userCustomJump = new InnerContextEntity.UserCustomJump();
                    userCustomJump.setEnable(true);
                    userCustomJump.setAction(new ALambdaS218S1100000_42(schema, params, 1));
                    innerFloatExtra.setUserCustomJump(userCustomJump);
                }
            }
            Activity currentActivity = LiveLifeSaaSUtil.LIZLLL().getCurrentActivity();
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
            if (iLiveVideoFloatWindowService == null || !iLiveVideoFloatWindowService.isFloatWindowShowing()) {
                HashMap<String, String> map2 = new HashMap<>();
                map2.put("is_life", ProfileManager.VERSION);
                innerFloatExtra.setMobParams(map2);
                innerFloatExtra.setBusinessLine(FloatWindowBusinessLine.Life);
                if (currentActivity != null) {
                    C2340571Gcu.LIZ();
                    C2340571Gcu.LIZ = new C2260708mg();
                    ILiveVideoFloatWindowService iLiveVideoFloatWindowService2 = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
                    if (iLiveVideoFloatWindowService2 != null) {
                        iLiveVideoFloatWindowService2.addVideoFloatManagerListener(C2340571Gcu.LIZ);
                    }
                    ILiveVideoFloatWindowService iLiveVideoFloatWindowService3 = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
                    if (iLiveVideoFloatWindowService3 != null) {
                        iLiveVideoFloatWindowService3.startShowFloat(currentActivity, innerFloatExtra);
                    }
                }
            }
        }
    }

    public final GoodsShelvesDialogFragment LJIILLIIL(String uniqueKey, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        GoodsShelvesDialogFragment.Companion.getClass();
        return C2340501Gcn.LIZ(bundle, uniqueKey);
    }

    public final void LJJIJLIJ(String eventName, Map params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        C1015280cPz.LIZJ(eventName, params);
    }

    public final void LJJIL(View view, Map<String, ? extends Object> bcm) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bcm, "bcm");
        C1015650cQa.LJIIIZ(view, bcm, null, false);
    }

    @Override // X.InterfaceC1511230pJu
    public final Map<String, Object> LIZ(String str, HashMap<String, Object> map) {
        C1510980pJV c1510980pJV;
        Map<String, Object> mapLIZ;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(LiveLocalLifeViewModel.f8018O);
        if (liveLocalLifeViewModelLIZ == null || (c1510980pJV = (C1510980pJV) liveLocalLifeViewModelLIZ.f8021t.getValue()) == null || (mapLIZ = c1510980pJV.LIZ(str, map)) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return mapLIZ;
    }

    public final boolean LJJJJIZL(String sessionId, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (map == null) {
            return false;
        }
        HostServiceUtilsKt.LJJJJL().LJI(sessionId, map, null);
        return true;
    }

    public final void LJJJIL(View liveLifeSellAtmosphereView, String str) {
        Gson gsonLIZJ;
        C2312871FYk c2312871FYk;
        C2312911FYo c2312911FYoLIZ;
        Intrinsics.checkNotNullParameter(liveLifeSellAtmosphereView, "liveLifeSellAtmosphereView");
        if ((liveLifeSellAtmosphereView instanceof LiveLifeSellAtmosphereView) && (gsonLIZJ = LiveLifeSaaSUtil.LIZJ()) != null && (c2312871FYk = (C2312871FYk) GsonProtectorUtils.fromJson(gsonLIZJ, str, C2312871FYk.class)) != null && (c2312911FYoLIZ = c2312871FYk.LIZ()) != null) {
            ((LiveLifeSellAtmosphereView) liveLifeSellAtmosphereView).setAtmosphereUiData(c2312911FYoLIZ);
        }
    }

    public final Map<String, String> LJIJ(String str, String str2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String strOptString;
        boolean z7;
        HashMap map = new HashMap();
        boolean z8 = false;
        if (str2 != null) {
            Uri uri = Uri.parse(str2);
            if (!uri.isOpaque()) {
                String queryParameter = uri.getQueryParameter("extra_params");
                if (queryParameter != null && queryParameter.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    try {
                        JSONObject jSONObject = new JSONObject(queryParameter);
                        String strOptString2 = jSONObject.optString("life_extra_info");
                        if (strOptString2 != null && strOptString2.length() != 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        String str3 = null;
                        if (!(!z2)) {
                            strOptString2 = null;
                        }
                        if (strOptString2 != null && (strOptString = new JSONObject(strOptString2).optString("life_share_ext")) != null) {
                            if (strOptString.length() > 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (!z7) {
                                strOptString = null;
                            }
                            if (strOptString != null) {
                                map.put("life_share_ext", strOptString);
                            }
                        }
                        String strOptString3 = jSONObject.optString("life_reflux_info");
                        if (strOptString3 != null && strOptString3.length() != 0) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (!(!z3)) {
                            strOptString3 = null;
                        }
                        if (strOptString3 != null) {
                            JSONObject jSONObject2 = new JSONObject(strOptString3);
                            String strOptString4 = jSONObject2.optString("play_id");
                            if (strOptString4 != null && strOptString4.length() != 0) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            if (!(!z4)) {
                                strOptString4 = null;
                            }
                            if (strOptString4 != null) {
                                map.put("play_id", strOptString4);
                            }
                            String strOptString5 = jSONObject2.optString("play_share_id");
                            if (strOptString5 != null && strOptString5.length() != 0) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            if (!(!z5)) {
                                strOptString5 = null;
                            }
                            if (strOptString5 != null) {
                                map.put("play_share_id", strOptString5);
                            }
                            String strOptString6 = jSONObject2.optString("anchor_id");
                            if (strOptString6 != null && strOptString6.length() != 0) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (!z6) {
                                str3 = strOptString6;
                            }
                            if (str3 != null) {
                                map.put("author_id", str3);
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.l.se.PoiLiveService", "glivloclifshp", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        }
        if (str != null) {
            try {
                Uri uri2 = Uri.parse(str);
                if (!uri2.isOpaque()) {
                    String queryParameter2 = uri2.getQueryParameter("room_id");
                    if (queryParameter2 == null || queryParameter2.length() == 0) {
                        z8 = true;
                    }
                    if (!z8) {
                        map.put("room_id", queryParameter2);
                        return map;
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.lo.l.se.PoiLiveService", "glivloclifshp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return map;
    }

    public final String LJIIIIZZ(Activity activity, String sourceBtm, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        return C1015650cQa.LIZIZ(activity, sourceBtm, map);
    }

    public final String LJIIIZ(View view, String sourceBtm, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        return C1015650cQa.LIZJ(view, sourceBtm, map);
    }

    public final LiveLifeSellAtmosphereView LJIIZILJ(Context context, int i, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LiveLifeSellAtmosphereView(context, attributeSet, i, 8);
    }

    public final void LJJIJL(String uniqueKey, String event, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(event, "event");
        C2340811GdI.LIZIZ(uniqueKey, event, map);
    }

    public final JsonObject LJIIJJI(View view, int i, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(LiveLifeSaaSUtil.LIZJ(), HostServiceUtilsKt.LJIIL().LJJ(i, view, z)).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getGson().toJsonTree(result).asJsonObject");
        return asJsonObject;
    }

    public final boolean LJJIFFI(String uniqueKey, Context context, String str) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(context, "context");
        C2340361GcZ c2340361GcZ = new C2340361GcZ(context, uniqueKey, str);
        return c2340361GcZ.LIZ(C2340481Gcl.LIZLLL(c2340361GcZ.LIZ));
    }

    public final void LJJIZ(String uniqueKey, String moduleName, String actionParams) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.pl1(moduleName, actionParams);
        }
    }

    @Override // X.InterfaceC1511230pJu
    public final int registerLiveLifeMsgCenter(String str, JsonObject jsonObject, final Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> jsEventDelegate) {
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        if (str == null || str.length() == 0) {
            return 0;
        }
        MsgCenter msgCenter = MsgCenter.a;
        return MsgCenter.LJI(new C2243891ClM(str, (Map) GsonProtectorUtils.fromJson(LiveLifeSaaSUtil.LIZJ(), C02A7.LIZIZ(jsonObject), (Class) new HashMap().getClass()), new C0JY8() { // from class: X.0JYM
            @Override // X.C0JY8
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                jsEventDelegate.invoke(eventName, map, map2);
            }
        })) ? 1 : 0;
    }

    @Override // X.InterfaceC1511230pJu
    public final int unRegisterLiveLifeMsgCenter(String str, JsonObject jsonObject, final Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> jsEventDelegate) {
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        if (str == null || str.length() == 0) {
            return 0;
        }
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(new C2243891ClM(str, (Map) GsonProtectorUtils.fromJson(LiveLifeSaaSUtil.LIZJ(), C02A7.LIZIZ(jsonObject), (Class) new HashMap().getClass()), new C0JY8() { // from class: X.0JYN
            @Override // X.C0JY8
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                jsEventDelegate.invoke(eventName, map, map2);
            }
        }));
        return 1;
    }

    @Override // X.InterfaceC1511230pJu
    public final void LIZIZ(HashMap map, String str, Function1 callback) {
        C1510980pJV c1510980pJV;
        Object next;
        List<AbstractC1511050pJc> jsbMethodList;
        Intrinsics.checkNotNullParameter(callback, "callback");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(LiveLocalLifeViewModel.f8018O);
        if (liveLocalLifeViewModelLIZ != null && (c1510980pJV = (C1510980pJV) liveLocalLifeViewModelLIZ.f8021t.getValue()) != null) {
            LiveLifeSaaSUtil.LJIIIIZZ();
            C2321541FnJ c2321541FnJLIZJ = C1510980pJV.LIZJ(map);
            if (c2321541FnJLIZJ != null && (jsbMethodList = c2321541FnJLIZJ.getJsbMethodList()) != null) {
                for (AbstractC1511050pJc abstractC1511050pJc : jsbMethodList) {
                    if (Intrinsics.areEqual(abstractC1511050pJc.LIZIZ, str)) {
                        abstractC1511050pJc.LIZIZ(map, callback);
                        return;
                    }
                }
            }
            Iterator<T> it = c1510980pJV.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((AbstractC1511050pJc) next).LIZIZ, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AbstractC1511050pJc abstractC1511050pJc2 = (AbstractC1511050pJc) next;
            if (abstractC1511050pJc2 == null) {
                return;
            }
            abstractC1511050pJc2.LIZIZ(map, callback);
        }
    }

    public final void LJJIJ(String str, String str2, HashMap logMap) {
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
            CatcherTrace.reportThrowable(e, "c.b.lo.l.se.PoiLiveService", "pulifshi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJJIJIIJI(Bundle bundle, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String uid = HostServiceUtilsKt.LJI().getUid();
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
            jSONObject2.put("from_user_id", uid);
            jSONObject.put("life_share_ext", jSONObject2);
            bundle.putString("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.se.PoiLiveService", "pulifshref7i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJJJI(final FragmentActivity activity, final String uniqueKey, boolean z) {
        Object obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set up viewModel and Activity ");
        sb.append(uniqueKey);
        sb.append(" isPreview: ");
        sb.append(z);
        interfaceC1912620zlJLJ.i("LiveLocalLifeContext", StringBuilderCache.release(sb));
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            Map<String, WeakReference<FragmentActivity>> map = C2339871Gbm.LIZJ;
            Reference reference = (Reference) ((LinkedHashMap) map).get(uniqueKey);
            if (reference != null) {
                obj = reference.get();
            } else {
                obj = null;
            }
            if (!Intrinsics.areEqual(activity, obj)) {
                activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1Fml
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
                        if (activity.isFinishing() && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey)) != null) {
                            MsgCenter.a.LJFF(new C2236851Ca0("event_room_container_closed", null, null, 6));
                            if (!Intrinsics.areEqual("locallife_live_env_params_data_source", "common_data_source")) {
                                MsgCenter.c.a.remove("locallife_live_env_params_data_source");
                            }
                            C2341531GeS c2341531GeSHl1 = liveLocalLifeViewModelLIZ.hl1();
                            if (c2341531GeSHl1 != null) {
                                c2341531GeSHl1.LJI();
                            }
                            GoodsShelfCardPreloadManager goodsShelfCardPreloadManagerJl1 = liveLocalLifeViewModelLIZ.jl1();
                            if (goodsShelfCardPreloadManagerJl1 != null) {
                                GoodsShelfCardPreloadManager.LIZLLL = null;
                                GoodsShelfCardPreloadManager.LynxCachedViewInfo lynxCachedViewInfo = goodsShelfCardPreloadManagerJl1.LIZIZ;
                                if (lynxCachedViewInfo != null) {
                                    Iterator<T> it = lynxCachedViewInfo.LIZIZ().iterator();
                                    while (it.hasNext()) {
                                        ((C2321301Fmv) it.next()).getLynxView().LIZLLL();
                                    }
                                    Iterator it2 = ((List) lynxCachedViewInfo.LIZIZ.getValue()).iterator();
                                    while (it2.hasNext()) {
                                        ((C2321301Fmv) it2.next()).getLynxView().LIZLLL();
                                    }
                                }
                                C2320961FmN c2320961FmN = goodsShelfCardPreloadManagerJl1.LIZ;
                                if (c2320961FmN != null) {
                                    c2320961FmN.LIZIZ = null;
                                    c2320961FmN.LJ = true;
                                    Iterator<C2320921FmJ> it3 = c2320961FmN.LIZJ.iterator();
                                    while (it3.hasNext()) {
                                        C2320921FmJ next = it3.next();
                                        IGXTemplateEngine iGXTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
                                        if (iGXTemplateEngine != null) {
                                            iGXTemplateEngine.destroyView(next.getTemplateView());
                                        }
                                    }
                                    c2320961FmN.LIZJ.clear();
                                    Lazy<GeckoBinarySource> lazy = GeckoBinarySource.LIZLLL;
                                    GeckoBinarySource geckoBinarySourceLIZ = C2320831FmA.LIZ();
                                    geckoBinarySourceLIZ.getClass();
                                    ((ArrayList) geckoBinarySourceLIZ.LIZIZ).remove(c2320961FmN);
                                    if (LiveLifeSaaSUtil.LJIIIIZZ()) {
                                        Lazy<GXFastPreviewSource> lazy2 = GXFastPreviewSource.LJ;
                                        GXFastPreviewSource gXFastPreviewSourceLIZ = C2320821Fm9.LIZ();
                                        gXFastPreviewSourceLIZ.getClass();
                                        ((ArrayList) gXFastPreviewSourceLIZ.LIZJ).remove(c2320961FmN);
                                    }
                                    TransmitHandler transmitHandler = c2320961FmN.LIZLLL;
                                    if (transmitHandler != null && (looper = transmitHandler.getLooper()) != null) {
                                        ThreadMethodProxy.quitSafely(looper);
                                    }
                                }
                            }
                            liveLocalLifeViewModelLIZ.cl1().LIZIZ();
                            C2321211Fmm c2321211Fmm = liveLocalLifeViewModelLIZ.w;
                            EventCenter.unregisterJsEventSubscriber("event_shopping_add_cart_animation", c2321211Fmm.LIZ);
                            EventCenter.unregisterJsEventSubscriber("event_shopping_add_cart_change_count", c2321211Fmm.LIZ);
                            EventCenter.unregisterJsEventSubscriber("event_shopping_sku_add_cart_finish", c2321211Fmm.LIZ);
                            liveLocalLifeViewModelLIZ.f.LIZJ();
                            C2340791GdG.LIZIZ = false;
                            if (!liveLocalLifeViewModelLIZ.l) {
                                MsgCenter msgCenter = MsgCenter.a;
                                MsgCenter.LJII(liveLocalLifeViewModelLIZ.f8019J);
                            }
                            liveLocalLifeViewModelLIZ.b = false;
                        }
                    }
                });
            }
            map.put(uniqueKey, new WeakReference<>(activity));
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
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
                C1300530jq4 dataSource = liveLocalLifeViewModelLIZ.I;
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                if (!Intrinsics.areEqual("locallife_live_env_params_data_source", "common_data_source")) {
                    MsgCenter.c.a.put("locallife_live_env_params_data_source", dataSource);
                }
                if (!z) {
                    MsgCenter.LJI(liveLocalLifeViewModelLIZ.f8019J);
                }
            }
        }
    }

    @Override // X.InterfaceC1511230pJu
    public final InterfaceC1618660s7B getLiveGoodsDetailDialogFragment(String url, boolean z, String uniqueKey) throws NumberFormatException {
        int iLJIILIIL;
        boolean z2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
        if (c2343681GhvLJFF != null) {
            iLJIILIIL = c2343681GhvLJFF.LJIILIIL();
        } else {
            iLJIILIIL = 0;
        }
        if (iLJIILIIL == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && !StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "poi/goodsdetail", false, 2, (Object) null)) {
            C2340481Gcl.LIZ.getClass();
            C2340481Gcl.LJII(null, url);
            return null;
        }
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "this");
        Uri.Builder builderPath = uri.buildUpon().authority("poi").path("goodsdetail");
        if (C5826028v.LIZ() == 2) {
            builderPath.appendQueryParameter("pdp_dialog_transparent_bg", ProfileManager.VERSION);
        }
        Uri uriBuild = builderPath.build();
        if (uriBuild == null || !Intrinsics.areEqual(uriBuild.getHost(), "poi") || !Intrinsics.areEqual(uriBuild.getPath(), "/goodsdetail")) {
            return null;
        }
        String queryParameter = uriBuild.getQueryParameter("popup");
        C2343681Ghv c2343681GhvLJFF2 = C2342301Gfh.LJFF();
        if (c2343681GhvLJFF2 != null && c2343681GhvLJFF2.LJIIIZ() == 1 && Intrinsics.areEqual(queryParameter, "0")) {
            C2340481Gcl.LIZ.getClass();
            C2340481Gcl.LJII(null, url);
            return null;
        }
        Object objLIZLLL = HostServiceUtilsKt.LJJIFFI().LIZLLL(uriBuild, uniqueKey, z);
        if (!(objLIZLLL instanceof InterfaceC1618660s7B)) {
            return null;
        }
        return (InterfaceC1618660s7B) objLIZLLL;
    }

    public final C1677500te5 LJIL(Context context, String str, final Dialog dialog) {
        C1484240ocN c1484240ocN;
        String strLIZ;
        String strLJJIII;
        Map<String, Object> mapLIZIZ;
        String strLJFF;
        Map<String, Object> mapLIZIZ2;
        String strLJFF2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C1677500te5 c1677500te5 = new C1677500te5(context);
        ViewGroup.LayoutParams layoutParams = c1677500te5.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            float f = 16;
            marginLayoutParams.leftMargin = (int) C2321321Fmx.LIZIZ(f);
            marginLayoutParams.rightMargin = (int) C2321321Fmx.LIZIZ(f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1677500te5, layoutParams);
        if (str != null && (c1484240ocN = (C1484240ocN) GsonProtectorUtils.fromJson(LiveLifeSaaSUtil.LIZJ(), str, C1484240ocN.class)) != null) {
            C404920FnT c404920FnTLIZ = c1484240ocN.LIZ();
            if (c404920FnTLIZ != null) {
                strLIZ = c404920FnTLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            Pair pair = new Pair(c1484240ocN, strLIZ);
            Pair pair2 = new Pair(pair.getFirst(), new JSONObject((String) pair.getSecond()));
            C1484240ocN c1484240ocN2 = (C1484240ocN) pair2.getFirst();
            Object second = pair2.getSecond();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C404920FnT c404920FnTLIZ2 = c1484240ocN2.LIZ();
            if (c404920FnTLIZ2 != null && (mapLIZIZ2 = c404920FnTLIZ2.LIZIZ()) != null && (strLJFF2 = C02MG.LJFF(mapLIZIZ2, "assign_record_id")) != null) {
                linkedHashMap.put("assign_record_id", strLJFF2);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(LiveLocalLifeViewModel.f8018O);
            linkedHashMap2.put("room_id", liveLocalLifeRoomInfoLIZLLL.getRoomId());
            linkedHashMap2.put("anchor_id", liveLocalLifeRoomInfoLIZLLL.getAnchorId());
            linkedHashMap2.put("enter_from", "live");
            linkedHashMap2.put("enter_from_merge", liveLocalLifeRoomInfoLIZLLL.getEnterFromMerge());
            linkedHashMap2.put("enter_method", liveLocalLifeRoomInfoLIZLLL.getEnterMethod());
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(liveLocalLifeRoomInfoLIZLLL.getClickMethod())) {
                linkedHashMap2.put("click_method", liveLocalLifeRoomInfoLIZLLL.getClickMethod());
            }
            linkedHashMap2.put("life_share_id", liveLocalLifeRoomInfoLIZLLL.getLifeShareId());
            C404920FnT c404920FnTLIZ3 = c1484240ocN2.LIZ();
            if (c404920FnTLIZ3 != null && (mapLIZIZ = c404920FnTLIZ3.LIZIZ()) != null && (strLJFF = C02MG.LJFF(mapLIZIZ, "head_enter_method")) != null) {
                linkedHashMap2.put("head_enter_method", strLJFF);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("extra_log", linkedHashMap2);
            linkedHashMap3.put("collect_coupon_params", linkedHashMap);
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put("share_play_card_data", second);
            linkedHashMap4.put("extra_params", linkedHashMap3);
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            linkedHashMap5.put("share_panel_play_info", linkedHashMap4);
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
            if (c2343681GhvLJFF == null || (strLJJIII = c2343681GhvLJFF.LJJIII()) == null) {
                strLJJIII = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Ffalcon%2Fdouyin%2Fmp_live_lynx_entry_coupon%2Fshare_panel_coupon%2Findex%2Ftemplate.js";
            }
            linkedHashMap6.put("url", strLJJIII);
            linkedHashMap6.put("data", linkedHashMap5);
            c1677500te5.setData(linkedHashMap6);
            c1677500te5.setActionListener(new InterfaceC1677520te7() { // from class: X.1Gcv
                @Override // X.InterfaceC1677520te7
                public final void close() {
                    if (dialog.isShowing()) {
                        dialog.dismiss();
                    }
                }
            });
        }
        return c1677500te5;
    }

    public final void LJI(Fragment fragment, Map map, String str, boolean z) {
        if (fragment != null) {
            C1015650cQa.LIZ(fragment, "c3253.d7772", map, str, false, z);
        }
    }

    public final boolean LJJIJIIJIL(View view, String btm, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        return C1015650cQa.LJIIIIZZ(btm, str, view, map);
    }

    public final C2341111Gdm LJIILJJIL(Context context, Bundle bundle, String uniqueKey, ILivePreviewBusinessBridge iLivePreviewBusinessBridge) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (context == null || bundle == null) {
            return null;
        }
        return new C2341111Gdm(context, bundle, uniqueKey, iLivePreviewBusinessBridge);
    }

    @Override // X.InterfaceC1511230pJu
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
        C2236851Ca0 c2236851Ca0 = new C2236851Ca0(str, (Map) GsonProtectorUtils.fromJson(LiveLifeSaaSUtil.LIZJ(), C02A7.LIZIZ(jsonObject2), (Class) new HashMap().getClass()), (Map) GsonProtectorUtils.fromJson(LiveLifeSaaSUtil.LIZJ(), C02A7.LIZIZ(jsonObject), (Class) new HashMap().getClass()));
        MsgCenter.a.LJFF(c2236851Ca0);
        if (c2236851Ca0.LIZLLL != null) {
            JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(LiveLifeSaaSUtil.LIZJ(), c2236851Ca0.LIZLLL).getAsJsonObject();
            asJsonObject.addProperty("status", (Number) 1);
            return asJsonObject;
        }
        JsonObject jsonObject4 = new JsonObject();
        jsonObject4.addProperty("status", (Number) 1);
        return jsonObject4;
    }

    public final void LJJIIZI(String uniqueKey, Context context, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        C2343051Ggu.LIZ((Activity) context, uniqueKey, str, str2, str3);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:12|(21:65|(0)(1:68)|20|(1:64)(2:23|(2:49|(2:59|(0)(1:31))(3:53|(2:(0)|64)|31))(3:27|(2:(0)|64)|31))|32|(5:(1:47)(1:37)|38|(1:46)(1:42)|43|(1:45)(3:(2:74|(4:76|(6:80|(2:83|81)|182|84|(2:87|85)|183)|88|(1:185)(2:92|93))(2:94|(4:96|(1:100)|101|(2:103|104)(1:186))))|105|(2:(1:112)|113)))|114|(1:116)|180|117|178|118|(2:120|(2:122|(2:124|(4:126|(1:128)|130|(2:132|133)(1:187)))))|138|(2:157|(2:161|(2:165|(2:169|(2:173|(1:177)(1:176))(1:172))(1:168))(1:164)))(1:141)|142|(1:146)|147|(1:156)(1:153)|154|155)(1:16)|17|(1:19)(0)|20|(1:64)(0)|32|(0)|114|(0)|180|117|178|118|(0)|138|(2:157|(2:161|(2:165|(2:169|(2:173|(1:177)(0))(0))(0))(0))(0))(0)|142|(2:144|146)(0)|147|(2:149|156)(0)|154|155) */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01e2, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6, "message") != false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01fb, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01fd, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01fe, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r12, "c.b.lo.l.ex.lif35", "gva", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r14 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c4 A[Catch: all -> 0x01fb, TryCatch #0 {all -> 0x01fb, blocks: (B:118:0x01b8, B:120:0x01c4), top: B:178:0x01b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0211 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e1 A[PHI: r5
      0x00e1: PHI (r5v2 int) = (r5v1 int), (r5v9 int) binds: [B:66:0x00de, B:18:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v6, types: [long] */
    /* JADX WARN: Type inference failed for: r14v8 */
    @Override // X.InterfaceC1511230pJu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r34, long r35, java.lang.String r37, X.InterfaceC2340831GdK r38, java.lang.String r39, java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.service.PoiLiveService.LIZLLL(java.lang.String, long, java.lang.String, X.1GdK, java.lang.String, java.lang.String):void");
    }

    public final void LJJIIJ(String uniqueKey, String str, String str2, String eventFrom, Map<String, String> map, String clickFrom, String str3) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        C2341321Ge7 c2341321Ge7 = (C2341321Ge7) C2322031Fo6.LIZIZ(LiveLifeSaaSUtil.LIZJ(), str, C2341321Ge7.class, "jump_by_preview_card");
        C2341301Ge5 c2341301Ge5 = (C2341301Ge5) C2322031Fo6.LIZIZ(LiveLifeSaaSUtil.LIZJ(), str2, C2341301Ge5.class, "jump_by_preview_card");
        if (Intrinsics.areEqual(clickFrom, "card_container")) {
            C2342961Ggl.LIZIZ(uniqueKey, c2341321Ge7, c2341301Ge5, eventFrom, map, true, str3);
        } else {
            if (!Intrinsics.areEqual(clickFrom, "card_button")) {
                return;
            }
            C2342961Ggl.LIZ(uniqueKey, c2341321Ge7, c2341301Ge5, eventFrom, map, true, str3);
        }
    }

    public final void LJIIJ(final String uniqueKey, FragmentActivity activity, long j, String anchorId, String enterFromMerge, String enterMethod, String actionType, String enterLocalLifeParams) {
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
        if (!C5824028t.LIZ()) {
            return;
        }
        try {
            C1618690s7E c1618690s7E = (C1618690s7E) LiveLifeSaaSUtil.LIZJ().fromJson(enterLocalLifeParams, C1618690s7E.class);
            if (c1618690s7E != null && Intrinsics.areEqual(c1618690s7E.LJFF(), Boolean.TRUE)) {
                C1618710s7G c1618710s7GLIZIZ = c1618690s7E.LIZIZ();
                if (c1618710s7GLIZIZ == null || c1618710s7GLIZIZ.LIZJ() == null || (strLIZ2 = c1618690s7E.LIZIZ().LIZJ().LIZ()) == null || strLIZ2.length() == 0) {
                    C1618710s7G c1618710s7GLIZIZ2 = c1618690s7E.LIZIZ();
                    if ((c1618710s7GLIZIZ2 == null || c1618710s7GLIZIZ2.LIZLLL() == null || (strLIZ = c1618690s7E.LIZIZ().LIZLLL().LIZ()) == null || strLIZ.length() == 0) && (liveLocalLifeViewModel = (LiveLocalLifeViewModel) ViewModelProviders.of(activity, new ViewModelProvider.Factory() { // from class: X.0X0T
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
                        C2341531GeS c2341531GeSHl1 = liveLocalLifeViewModel.hl1();
                        if (c2341531GeSHl1 != null) {
                            c2341531GeSHl1.LJ(activity);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.se.PoiLiveService", "doext17she2pre", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
