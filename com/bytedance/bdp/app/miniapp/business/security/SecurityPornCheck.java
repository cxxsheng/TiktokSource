package com.bytedance.bdp.app.miniapp.business.security;

import X.C474650Ice;
import X.C474660Icf;
import X.InterfaceC475250Idc;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.MultiResult;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener;
import com.bytedance.bdp.appbase.strategy.StrategyEventHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS35S0600000_11;
import kotlin.jvm.internal.ALambdaS71S0500000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SecurityPornCheck implements InterfaceC475250Idc {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(67));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(68));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 53));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 52));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 54));
    public final boolean LJFF;
    public JSONObject LJI;
    public String LJII;

    @Override // X.InterfaceC475250Idc
    public final String LIZ() {
        return "device_pics_check";
    }

    public SecurityPornCheck() {
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_client_ai_config");
        this.LJFF = settings != null ? settings.optBoolean("image_detect_cache_enable", false) : false;
    }

    public final boolean LIZJ(MiniAppContext appContext) {
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String appId = appContext.getAppInfo().getAppId();
        if (!this.LJFF || (str = this.LJII) == null || StringsKt__StringsKt.isBlank(str) || !Intrinsics.areEqual(this.LJII, appId) || PreTTRequestManager.INSTANCE.isNullOrEmpty$miniapp_basic_release(this.LJI)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43, types: [T, org.json.JSONObject] */
    @Override // X.InterfaceC475250Idc
    public final void LIZIZ(final MiniAppContext appContext, final Map<String, ? extends Object> extraParams) throws JSONException {
        AppbrandSinglePage appbrandSinglePage;
        Policy policy;
        T tOptJSONObject;
        JSONObject jSONObject;
        String modelName;
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        if (!((Boolean) this.LIZJ.getValue()).booleanValue() && !((Boolean) this.LIZLLL.getValue()).booleanValue()) {
            return;
        }
        Object obj = extraParams.get("page");
        if ((obj instanceof AppbrandSinglePage) && (appbrandSinglePage = (AppbrandSinglePage) obj) != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj2 = extraParams.get("policy");
            if (obj2 instanceof Policy) {
                policy = (Policy) obj2;
            } else {
                policy = null;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (policy != null && (jSONObject2 = policy.LJI) != null) {
                tOptJSONObject = jSONObject2.optJSONObject("device_pics_check");
            } else {
                tOptJSONObject = 0;
            }
            objectRef.element = tOptJSONObject;
            String appId = appContext.getAppInfo().getAppId();
            if (objectRef.element == 0 && LIZJ(appContext)) {
                objectRef.element = this.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("「图片检测」使用缓存策略: ");
                sb.append(objectRef.element);
                BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb));
            }
            T t2 = objectRef.element;
            if (t2 == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("「图片检测」前置校验不通过，不执行。\npolicy = ");
                sb2.append(policy);
                BdpLogger.d("PICS_CHECK", StringBuilderCache.release(sb2));
                return;
            }
            JSONArray jSONArrayOptJSONArray = ((JSONObject) t2).optJSONArray("models");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                if (this.LJFF) {
                    this.LJI = (JSONObject) objectRef.element;
                    this.LJII = appId;
                }
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj3 = jSONArrayOptJSONArray.get(i);
                    if ((obj3 instanceof JSONObject) && (jSONObject = (JSONObject) obj3) != null && (modelName = jSONObject.optString("model_name")) != null && !StringsKt__StringsKt.isBlank(modelName)) {
                        Intrinsics.checkNotNullExpressionValue(modelName, "modelName");
                        C474660Icf c474660Icf = new C474660Icf(modelName, jSONObject.optDouble("threshold", -1.0d), jSONObject.optJSONArray("text_feature"));
                        concurrentHashMap.put(c474660Icf.LIZ, c474660Icf);
                    }
                }
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                final Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = -1L;
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                Chain<Object> chainCreate = Chain.Companion.create();
                chainCreate.trace("PICS_CHECK");
                chainCreate.runOnIO();
                Chain chainCombine = chainCreate.map(new ALambdaS172S0400000_11(longRef, (Ref.LongRef) appContext, (MiniAppContext) appbrandSinglePage, (AppbrandSinglePage) objectRef2, (Ref.ObjectRef<Bitmap>) 7)).map(new ALambdaS331S0300000_11(objectRef3, (Ref.ObjectRef<File>) appContext, (MiniAppContext) objectRef2, (Ref.ObjectRef<Bitmap>) 8)).asMulti().appendJoin(new ALambdaS71S0500000_11(concurrentHashMap, (ConcurrentHashMap<String, C474660Icf>) this, (SecurityPornCheck) objectRef2, (Ref.ObjectRef<Bitmap>) appContext, (MiniAppContext) objectRef3, (Ref.ObjectRef<File>) 2)).appendJoin(new ALambdaS71S0500000_11(concurrentHashMap, (ConcurrentHashMap<String, C474660Icf>) this, (SecurityPornCheck) objectRef2, (Ref.ObjectRef<Bitmap>) appContext, (MiniAppContext) objectRef3, (Ref.ObjectRef<File>) 3)).appendJoin(new ALambdaS35S0600000_11(concurrentHashMap, (ConcurrentHashMap<String, C474660Icf>) this, (SecurityPornCheck) objectRef2, (Ref.ObjectRef<Bitmap>) appContext, (MiniAppContext) objectRef, (Ref.ObjectRef<JSONObject>) extraParams, (Map<String, ? extends Object>) 0)).combine(new Function2<Flow, MultiResult.Multi3<C474650Ice, C474650Ice, C474650Ice>, Unit>() { // from class: com.bytedance.bdp.app.miniapp.business.security.SecurityPornCheck$check$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Flow flow, MultiResult.Multi3<C474650Ice, C474650Ice, C474650Ice> multi3) throws JSONException {
                        long jLongValue;
                        long jLongValue2;
                        boolean z;
                        JSONObject jSONObject3;
                        final JSONObject jSONObject4;
                        Object obj4;
                        long jLongValue3;
                        Long l;
                        Flow combine = flow;
                        MultiResult.Multi3<C474650Ice, C474650Ice, C474650Ice> it = multi3;
                        String str = ProfileManager.VERSION;
                        Intrinsics.checkNotNullParameter(combine, "$this$combine");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C474650Ice p1 = it.getP1();
                        C474650Ice p2 = it.getP2();
                        Long l2 = p1.LJIIIIZZ;
                        if (l2 != null) {
                            jLongValue = l2.longValue();
                        } else {
                            jLongValue = -1;
                        }
                        Long l3 = p2.LJIIIIZZ;
                        if (l3 != null) {
                            jLongValue2 = l3.longValue();
                        } else {
                            jLongValue2 = -1;
                        }
                        long jMax = Math.max(jLongValue, jLongValue2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("「图片检测」结果输出\nporn = ");
                        sb3.append(p1.LJFF);
                        sb3.append("\npolicy = ");
                        sb3.append(p2.LJFF);
                        BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb3));
                        if ((p1.LIZIZ && p1.LIZJ) || (p2.LIZIZ && p2.LIZJ)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Object obj5 = extraParams.get("common_params");
                        if (!(obj5 instanceof JSONObject) || (jSONObject3 = (JSONObject) obj5) == null) {
                            jSONObject3 = new JSONObject();
                        }
                        try {
                            jSONObject4 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.sec.SecurityPornCheck$check$7", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("reportParams 创建失败\n");
                            sb4.append(e);
                            BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb4));
                            jSONObject4 = new JSONObject();
                        }
                        JSONArray jSONArray = new JSONArray();
                        final JSONObject jSONObject5 = new JSONObject();
                        if (p1.LIZIZ && p1.LIZJ) {
                            jSONObject5.put("porn_check", p1.LJ);
                        }
                        if (p2.LIZIZ && p2.LIZJ) {
                            jSONObject5.put("policy_check", p2.LJ);
                        }
                        if (!p1.LIZ) {
                            this.getClass();
                            jSONArray.put("device_pics_check");
                        }
                        if (!p2.LIZ) {
                            jSONArray.put("policy_check");
                        }
                        JSONObject jSONObjectPut = jSONObject4.put("screen_snapshot_duration", longRef.element);
                        if (!p1.LIZIZ && !p2.LIZIZ) {
                            obj4 = "0";
                        } else {
                            obj4 = ProfileManager.VERSION;
                        }
                        JSONObject jSONObjectPut2 = jSONObjectPut.put("success", obj4);
                        if (!p1.LIZJ && !p2.LIZJ) {
                            str = "0";
                        }
                        JSONObject jSONObjectPut3 = jSONObjectPut2.put("result", str);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("【porn: ");
                        sb5.append(p1.LJI);
                        sb5.append("】【policy: ");
                        sb5.append(p2.LJI);
                        sb5.append((char) 12305);
                        JSONObject jSONObjectPut4 = jSONObjectPut3.put("error_msg", StringBuilderCache.release(sb5));
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("【porn: ");
                        sb6.append(p1.LJFF);
                        sb6.append("】【policy: ");
                        sb6.append(p2.LJFF);
                        sb6.append((char) 12305);
                        JSONObject jSONObjectPut5 = jSONObjectPut4.put("output", StringBuilderCache.release(sb6)).put("business_scene", jSONArray.toString()).put("algorithm_duration", jMax);
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("【policy: ");
                        sb7.append(p2.LJIIIZ);
                        sb7.append((char) 12305);
                        JSONObject jSONObjectPut6 = jSONObjectPut5.put("package_version", StringBuilderCache.release(sb7));
                        Object obj6 = extraParams.get("extract_duration");
                        if ((obj6 instanceof Long) && (l = (Long) obj6) != null) {
                            jLongValue3 = l.longValue();
                        } else {
                            jLongValue3 = -1;
                        }
                        jSONObjectPut6.put("extract_duration", jLongValue3).put("duration", System.currentTimeMillis() - jCurrentTimeMillis).put("failed_rules", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5)).put(MiPushMessage.KEY_EXTRA, objectRef.element.optString(MiPushMessage.KEY_EXTRA));
                        if (z) {
                            if (objectRef.element.optBoolean("capture", false)) {
                                SecurityCheckService securityCheckService = (SecurityCheckService) BdpManager.getInst().getService(SecurityCheckService.class);
                                Bitmap bitmap = objectRef2.element;
                                final long j = jCurrentTimeMillis;
                                final MiniAppContext miniAppContext = appContext;
                                securityCheckService.uploadImage(bitmap, new BdpHostImageXUploadListener() { // from class: X.0Icc
                                    @Override // com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener
                                    public final void onResult(boolean z2, String str2, String str3, Map<String, ? extends Object> map) throws JSONException {
                                        Object obj7;
                                        Long l4;
                                        long jCurrentTimeMillis2;
                                        Long l5;
                                        Object obj8 = null;
                                        if (map != null) {
                                            obj7 = map.get("image_upload_start_time");
                                        } else {
                                            obj7 = null;
                                        }
                                        if (obj7 instanceof Long) {
                                            l4 = (Long) obj7;
                                        } else {
                                            l4 = null;
                                        }
                                        long jLongValue4 = -1;
                                        if (l4 != null) {
                                            jCurrentTimeMillis2 = System.currentTimeMillis() - l4.longValue();
                                        } else {
                                            jCurrentTimeMillis2 = -1;
                                        }
                                        if (z2) {
                                            jSONObject5.put("screen_pic", str2);
                                            StringBuilder sb8 = StringBuilderCache.get();
                                            sb8.append("图片上传成功，imageTosKey = ");
                                            sb8.append(str2);
                                            BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb8));
                                        } else {
                                            StringBuilder sb9 = StringBuilderCache.get();
                                            sb9.append("图片上传失败，imageTosKey = ");
                                            sb9.append(str2);
                                            sb9.append(", extraMsg = ");
                                            sb9.append(str3);
                                            BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb9));
                                        }
                                        JSONObject jSONObjectPut7 = jSONObject4.put("screen_pic", str2).put("failed_rules", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
                                        if (map != null) {
                                            obj8 = map.get("imagex_certificate_duration");
                                        }
                                        if ((obj8 instanceof Long) && (l5 = (Long) obj8) != null) {
                                            jLongValue4 = l5.longValue();
                                        }
                                        jSONObjectPut7.put("imagex_certificate_duration", jLongValue4).put("image_upload_duration", jCurrentTimeMillis2).put("duration", System.currentTimeMillis() - j);
                                        StrategyEventHelper strategyEventHelper = StrategyEventHelper.INSTANCE;
                                        AppInfo appInfo = miniAppContext.getAppInfo();
                                        Intrinsics.checkNotNullExpressionValue(appInfo, "appContext.appInfo");
                                        strategyEventHelper.reportBusinessEvent(appInfo, jSONObject4);
                                        AppInfo appInfo2 = miniAppContext.getAppInfo();
                                        Intrinsics.checkNotNullExpressionValue(appInfo2, "appContext.appInfo");
                                        strategyEventHelper.reportInferenceResult(appInfo2, jSONObject4);
                                    }
                                });
                            } else {
                                jSONObject4.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                                StrategyEventHelper strategyEventHelper = StrategyEventHelper.INSTANCE;
                                AppInfo appInfo = appContext.getAppInfo();
                                Intrinsics.checkNotNullExpressionValue(appInfo, "appContext.appInfo");
                                strategyEventHelper.reportBusinessEvent(appInfo, jSONObject4);
                                AppInfo appInfo2 = appContext.getAppInfo();
                                Intrinsics.checkNotNullExpressionValue(appInfo2, "appContext.appInfo");
                                strategyEventHelper.reportInferenceResult(appInfo2, jSONObject4);
                            }
                        } else {
                            jSONObject4.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                            StrategyEventHelper strategyEventHelper2 = StrategyEventHelper.INSTANCE;
                            AppInfo appInfo3 = appContext.getAppInfo();
                            Intrinsics.checkNotNullExpressionValue(appInfo3, "appContext.appInfo");
                            strategyEventHelper2.reportInferenceResult(appInfo3, jSONObject4);
                        }
                        return Unit.INSTANCE;
                    }
                });
                final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(appContext, 87);
                chainCombine.catchJava(Throwable.class, new ICnCall() { // from class: X.0Ho5
                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                    public final Object call(Object param, Flow flow) {
                        Function2 function2 = aLambdaS948S0100000_11;
                        Intrinsics.checkNotNullExpressionValue(flow, "flow");
                        Intrinsics.checkNotNullExpressionValue(param, "param");
                        return function2.invoke(flow, param);
                    }
                }).start();
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("「图片检测」检测规则解析失败，device_pics_check 的 models 为 null 或者空。\npolicy = ");
            sb3.append(policy);
            BdpLogger.d("PICS_CHECK", StringBuilderCache.release(sb3));
        }
    }
}
