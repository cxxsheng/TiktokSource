package com.bytedance.xbridge.cn.gen;

import X.C1002310c54;
import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.pitaya.PoiPTYManager;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.PitayaBatchViewModel;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.PitayaViewModel;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.i0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class xbridge3_Creator_localLife_batchPreloadPoiDetail {
    public static IDLXBridgeMethod create() {
        return new i0() { // from class: X.13IJ
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) throws JSONException {
                List<InterfaceC516250K6i> list;
                String str;
                String schema;
                Object obj;
                final InterfaceC516240K6h params = (InterfaceC516240K6h) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C1002310c54.LIZJ("batch_preload_poi_call", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, params.getScene()), TuplesKt.to("method", params.getMethod()), TuplesKt.to("stage", "jsb_handle")));
                final String scene = params.getScene();
                final String method = params.getMethod();
                final String business = params.getBusiness();
                if (business != null && (list = params.getList()) != null) {
                    if (list.size() <= 0) {
                        C1002310c54.LIZJ("poi_search_preload_exception", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, ProfileManager.VERSION)));
                    }
                    final Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if (ownerActivity != 0 && (ownerActivity instanceof FragmentActivity)) {
                        final PitayaBatchViewModel pitayaBatchViewModel = (PitayaBatchViewModel) new ViewModelProvider((ViewModelStoreOwner) ownerActivity).get(PitayaBatchViewModel.class);
                        JSONArray jSONArray = new JSONArray();
                        for (InterfaceC516250K6i interfaceC516250K6i : list) {
                            String schema2 = interfaceC516250K6i.getSchema();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Uri uri = Uri.parse(schema2);
                            Set<String> queryParameterNames = uri.getQueryParameterNames();
                            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                            for (String str2 : queryParameterNames) {
                                String queryParameter = uri.getQueryParameter(str2);
                                if (queryParameter == null) {
                                    queryParameter = "";
                                }
                                linkedHashMap.put(str2, queryParameter);
                            }
                            String str3 = (String) linkedHashMap.get("biz_code");
                            if (str3 != null && (str = (String) linkedHashMap.get("id")) != null && (schema = interfaceC516250K6i.getSchema()) != null) {
                                String algorithmParams = interfaceC516250K6i.getAlgorithmParams();
                                if (C1499300p0f.LIZIZ(str3, method)) {
                                    try {
                                        Result.m1866constructorimpl(jSONArray.put(new JSONObject(algorithmParams)));
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.xb.bat6", "h", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                                Set<C13IL> set = pitayaBatchViewModel.b;
                                Intrinsics.checkNotNullExpressionValue(set, "<get-storePreloadInfos>(...)");
                                Iterator<T> it = set.iterator();
                                while (true) {
                                    obj = null;
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    C13IL c13il = (C13IL) next;
                                    if (c13il != null) {
                                        obj = c13il.LIZ;
                                    }
                                    if (Intrinsics.areEqual(obj, str)) {
                                        obj = next;
                                        break;
                                    }
                                }
                                C13IL c13il2 = (C13IL) obj;
                                if (c13il2 != null) {
                                    int i = C1903680zWt.LIZ;
                                    if (!Intrinsics.areEqual(schema, c13il2.LIZIZ)) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("原来的schemas=");
                                        sb.append(interfaceC516250K6i.getSchema());
                                        C1903680zWt.LIZLLL(StringBuilderCache.release(sb));
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("新的schemas=");
                                        sb2.append(interfaceC516250K6i.getSchema());
                                        C1903680zWt.LIZLLL(StringBuilderCache.release(sb2));
                                        c13il2.LIZIZ(interfaceC516250K6i.getSchema());
                                    }
                                } else {
                                    int i2 = C1903680zWt.LIZ;
                                    pitayaBatchViewModel.b.add(new C13IL(str, interfaceC516250K6i.getSchema(), params.getScene(), params.getMethod()));
                                }
                            } else {
                                return;
                            }
                        }
                        if (jSONArray.length() > 0) {
                            C1002310c54.LIZJ("batch_preload_poi_call", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, params.getScene()), TuplesKt.to("method", params.getMethod()), TuplesKt.to("stage", "hit_exp")));
                            try {
                                JSONObject jSONObject = new JSONObject();
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("is_multiple", true);
                                jSONObject2.put("algorithm_params_list", jSONArray);
                                jSONObject.put("params", jSONObject2);
                                C1002310c54.LIZJ("batch_preload_poi_call", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, params.getScene()), TuplesKt.to("method", params.getMethod()), TuplesKt.to("stage", "trigger_task")));
                                PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).runTask(business, new PTYTaskData(jSONObject), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.BatchPreloadPoiDetailMethod$handle$1$2
                                    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                                    public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                        String string;
                                        String string2;
                                        String string3;
                                        String string4;
                                        String summary;
                                        JSONObject params2;
                                        JSONObject params3;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("pitaya返回结果:");
                                        String str4 = null;
                                        if (pTYTaskData != null && (params3 = pTYTaskData.getParams()) != null) {
                                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params3);
                                        } else {
                                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                                        }
                                        sb3.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                        StringBuilderCache.release(sb3);
                                        Pair[] pairArr = new Pair[6];
                                        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, params.getScene());
                                        pairArr[1] = TuplesKt.to("method", params.getMethod());
                                        pairArr[2] = TuplesKt.to("stage", "runtask_callback");
                                        pairArr[3] = TuplesKt.to("is_success", String.valueOf(z));
                                        if (pTYError != null) {
                                            string = Integer.valueOf(pTYError.getCode()).toString();
                                        } else {
                                            string = null;
                                        }
                                        pairArr[4] = TuplesKt.to("error_code", string);
                                        if (pTYTaskData != null && (params2 = pTYTaskData.getParams()) != null) {
                                            string2 = Boolean.valueOf(params2.optBoolean("need_preload")).toString();
                                        } else {
                                            string2 = null;
                                        }
                                        pairArr[5] = TuplesKt.to("need_preload", string2);
                                        C1002310c54.LIZJ("batch_preload_poi_call", MapsKt__MapsKt.mutableMapOf(pairArr));
                                        if (!z) {
                                            Pair[] pairArr2 = new Pair[4];
                                            pairArr2[0] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, "6");
                                            if (pTYError != null) {
                                                string3 = Integer.valueOf(pTYError.getCode()).toString();
                                            } else {
                                                string3 = null;
                                            }
                                            pairArr2[1] = TuplesKt.to("err_code", string3);
                                            if (pTYError != null) {
                                                string4 = Integer.valueOf(pTYError.getSubCode()).toString();
                                            } else {
                                                string4 = null;
                                            }
                                            pairArr2[2] = TuplesKt.to("error_subcode", string4);
                                            if (pTYError != null && (summary = pTYError.getSummary()) != null) {
                                                str4 = summary;
                                            }
                                            pairArr2[3] = TuplesKt.to("error_summary", str4);
                                            C1002310c54.LIZJ("batch_preload_poi_exception", MapsKt__MapsKt.mutableMapOf(pairArr2));
                                        }
                                        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) pitayaBatchViewModel.d.getValue(), null, null, new BatchPreloadPoiDetailMethod$handle$1$2$onResult$1(pTYTaskData, pitayaBatchViewModel, ownerActivity, scene, method, business, null), 3, null);
                                    }
                                });
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.bat6", "h", "java/lang/Exception", ProfileManager.VERSION);
                                C1002310c54.LIZJ("batch_preload_poi_exception", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, "3")));
                            }
                            synchronized (Boolean.valueOf(pitayaBatchViewModel.a)) {
                                if (!pitayaBatchViewModel.a) {
                                    int i3 = C1903680zWt.LIZ;
                                    ((FragmentActivity) ownerActivity).getLifecycle().addObserver(new ByteXGenericLifecycleObserver((FragmentActivity) ownerActivity, business) { // from class: X.13IH
                                        public final String a;
                                        public final PitayaViewModel b;

                                        @Override // androidx.lifecycle.LifecycleEventObserver
                                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                            if (event == Lifecycle.Event.ON_STOP) {
                                                onStop();
                                            } else if (event == Lifecycle.Event.ON_DESTROY) {
                                                onDestroy();
                                            }
                                        }

                                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                                        public final void onDestroy() {
                                            PoiPTYManager.LIZIZ(this.a);
                                        }

                                        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                                        public final void onStop() {
                                            List<String> list2 = this.b.c;
                                            Intrinsics.checkNotNullExpressionValue(list2, "<get-storePreloadTaskUUIDs>(...)");
                                            for (String str4 : list2) {
                                                int i4 = C1903680zWt.LIZ;
                                                Intrinsics.checkNotNull(str4);
                                                C1903680zWt.LIZ(str4);
                                            }
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(activity, "activity");
                                            Intrinsics.checkNotNullParameter(business, "businessName");
                                            this.a = business;
                                            this.b = (PitayaViewModel) new ViewModelProvider(activity).get(PitayaViewModel.class);
                                        }
                                    });
                                    pitayaBatchViewModel.a = true;
                                }
                            }
                        }
                    }
                }
            }
        };
    }
}
