package com.ss.android.ugc.aweme.collect;

import X.C1002310c54;
import X.C163T;
import X.C1906430zbK;
import X.C1914680zod;
import X.C20744015zf;
import X.C2401111IsM;
import X.C508330Jps;
import Y.AOSubscribeS778S0100000_37;
import android.os.BaseBundle;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.collect.opt.PreReqSubTabHelper;
import com.ss.android.ugc.aweme.collect.setting.PoiCollectPageLocationSetting;
import com.ss.android.ugc.aweme.dito.plugin.PoiCollectFmpPlugin;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.newdetail.plugin.GsonOptimizePlugin;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiCollectScenePlugin extends AbsDitoLifeCyclePlugin {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 290));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 291));
    public boolean f;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final List<AbsDitoPlugin> LIZLLL() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbsDitoLifeCyclePlugin[]{new GsonOptimizePlugin(CollectionsKt__CollectionsKt.emptyList()), new PoiCollectFmpPlugin()});
    }

    public static void LJIILL() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, "poi");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("enter_personal_favourite", mapBuilder);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        EventBusWrapper.register(this);
        LIZ().LJJI().observeForever(new C508330Jps(new ALambdaS921S0100000_37(this, 323)));
        LIZ().LJJJJZ(1, "DitoOnPageSelected").observeForever(new C508330Jps(new ALambdaS921S0100000_37(this, 324)));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        EventBusWrapper.unregister(this);
    }

    @Subscribe
    public final void onCollectEvent(C20744015zf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f = true;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(boolean z) {
        if (!z && ((Boolean) this.e.getValue()).booleanValue()) {
            LJIILL();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJJI(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Object obj = LJ().z.get("page_key");
        if (obj == null) {
            obj = "";
        }
        if (this.f) {
            if (Intrinsics.areEqual(obj, "single_poi_collection_tab") || Intrinsics.areEqual(obj, "poi_collection_tab")) {
                LIZ().LJJZZI().setValue(Boolean.TRUE);
                this.f = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILIIL(C1906430zbK lifeData) {
        String string;
        String str;
        int iLJL;
        Map map;
        String str2;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        String string2 = ((BaseBundle) this.d.getValue()).getString("dito_cache_request_object");
        if (string2 != null) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(new TypeToken<Map<String, ? extends Object>>() { // from class: X.01TF
            }.getType(), new DataTypeAdapter());
            Map linkedHashMap = (Map) GsonProtectorUtils.fromJson(gsonBuilder.create(), string2, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01TE
            }.getType());
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            Object obj = linkedHashMap.get("dito_cache_path");
            if (obj != null && (string = obj.toString()) != null) {
                Object obj2 = linkedHashMap.get("dito_cache_key");
                if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                    str = "";
                }
                PreReqSubTabHelper preReqSubTabHelper = new PreReqSubTabHelper(LJ(), str);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (((Boolean) this.e.getValue()).booleanValue()) {
                    iLJL = SimpleLocationHelper.Companion.isLocationEnabled();
                } else {
                    iLJL = C2401111IsM.LIZIZ.LJL((String) PoiCollectPageLocationSetting.LIZLLL.getValue());
                }
                Object obj3 = linkedHashMap.get("dito_cache_params");
                if ((obj3 instanceof Map) && (map = (Map) obj3) != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (Intrinsics.areEqual("params", entry.getKey())) {
                            String strValueOf = String.valueOf(entry.getKey());
                            Object value = entry.getValue();
                            if ((value instanceof String) && (str2 = (String) value) != null) {
                                try {
                                    JSONObject jSONObject = new JSONObject(str2);
                                    jSONObject.put("count", C163T.LIZ(LJ()));
                                    jSONObject.put("req_ts", System.currentTimeMillis());
                                    value = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.col.poi83", "buditpar", "java/lang/Throwable", ProfileManager.VERSION);
                                    Object objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                    Result.m1865boximpl(objCreateFailure);
                                }
                            }
                            linkedHashMap2.put(strValueOf, value);
                        } else {
                            linkedHashMap2.put(String.valueOf(entry.getKey()), entry.getValue());
                        }
                    }
                    linkedHashMap2.put("location_permission", Integer.valueOf(iLJL));
                }
                linkedHashMap2.put("is_pre_req", Boolean.TRUE);
                preReqSubTabHelper.LIZ(string, linkedHashMap2);
                Observable<C1914680zod> observableCreate = Observable.create(new AOSubscribeS778S0100000_37(preReqSubTabHelper, 3));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                LJ().l.LIZ.put(str, observableCreate);
                ((Bundle) this.d.getValue()).remove("dito_cache_request_object");
            }
        }
        if (((Boolean) this.e.getValue()).booleanValue()) {
            LJIILL();
        }
    }
}
