package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C1002310c54;
import X.C1903680zWt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.pitaya.PoiPTYManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PitayaWithLifecycleObserver implements ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final Map<String, Object> b;
    public final String c;
    public final String d;
    public final String e;
    public final PitayaViewModel f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        PoiPTYManager.LIZIZ(this.e);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        List<String> list = this.f.c;
        Intrinsics.checkNotNullExpressionValue(list, "<get-storePreloadTaskUUIDs>(...)");
        for (String str : list) {
            int i = C1903680zWt.LIZ;
            Intrinsics.checkNotNull(str);
            C1903680zWt.LIZ(str);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        Map<String, Object> map;
        int i = C1903680zWt.LIZ;
        Map<String, Object> map2 = this.b;
        if (map2 != null && map2.containsKey("trigger_run_task") && (map = this.b) != null && Intrinsics.areEqual(map.get("trigger_run_task"), Boolean.TRUE)) {
            return;
        }
        C1002310c54.LIZJ("poi_search_preload_call", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, this.c), TuplesKt.to("method", this.d), TuplesKt.to("stage", "register_callback")));
        PoiPTYManager.LIZ(this.e, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.PitayaWithLifecycleObserver.onCreate.1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                String string;
                String string2;
                String string3;
                JSONObject params;
                JSONObject params2;
                PitayaWithLifecycleObserver pitayaWithLifecycleObserver = PitayaWithLifecycleObserver.this;
                pitayaWithLifecycleObserver.getClass();
                int i2 = C1903680zWt.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pitaya返回结果:");
                if (pTYTaskData != null && (params2 = pTYTaskData.getParams()) != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params2);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                C1903680zWt.LIZLLL(StringBuilderCache.release(sb));
                Pair[] pairArr = new Pair[6];
                pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, pitayaWithLifecycleObserver.c);
                pairArr[1] = TuplesKt.to("method", pitayaWithLifecycleObserver.d);
                pairArr[2] = TuplesKt.to("stage", "mob_callback");
                pairArr[3] = TuplesKt.to("is_success", String.valueOf(z));
                if (pTYError != null) {
                    string = Integer.valueOf(pTYError.getCode()).toString();
                } else {
                    string = null;
                }
                pairArr[4] = TuplesKt.to("error_code", string);
                if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                    string2 = Boolean.valueOf(params.optBoolean("need_preload")).toString();
                } else {
                    string2 = null;
                }
                pairArr[5] = TuplesKt.to("need_preload", string2);
                C1002310c54.LIZJ("poi_search_preload_call", MapsKt__MapsKt.mutableMapOf(pairArr));
                if (!z) {
                    Pair[] pairArr2 = new Pair[2];
                    pairArr2[0] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, "4");
                    if (pTYError != null) {
                        string3 = Integer.valueOf(pTYError.getCode()).toString();
                    } else {
                        string3 = null;
                    }
                    pairArr2[1] = TuplesKt.to("err_code", string3);
                    C1002310c54.LIZJ("poi_search_preload_exception", MapsKt__MapsKt.mutableMapOf(pairArr2));
                }
                BuildersKt__Builders_commonKt.launch$default((CoroutineScope) pitayaWithLifecycleObserver.f.d.getValue(), null, null, new PitayaWithLifecycleObserver$dealWithPitayaData$1(pTYTaskData, pitayaWithLifecycleObserver, null), 3, null);
            }
        });
    }

    public PitayaWithLifecycleObserver(FragmentActivity activity, Map<String, ? extends Object> map, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = map;
        this.c = str;
        this.d = str2;
        this.e = "poi_search_preload_galileo";
        this.f = (PitayaViewModel) new ViewModelProvider(activity).get(PitayaViewModel.class);
    }
}
