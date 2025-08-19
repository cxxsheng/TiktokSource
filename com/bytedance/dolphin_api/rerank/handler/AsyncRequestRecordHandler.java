package com.bytedance.dolphin_api.rerank.handler;

import X.C13F2;
import X.C13FN;
import X.C13G6;
import X.C13G7;
import X.C13GA;
import X.C13GI;
import X.C13GJ;
import X.C13GK;
import X.C20022813Fv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AsyncRequestRecordHandler<ORIGIN_MODEL> extends C13G7<ORIGIN_MODEL> {
    @Override // X.C13G7
    public final void LIZIZ(final C13GA<ORIGIN_MODEL> chain, C13GI<ORIGIN_MODEL> c13gi) {
        final C13GJ c13gj;
        final C13GK<ORIGIN_MODEL> c13gk;
        final C13F2<BaseRankModel<ORIGIN_MODEL>> c13f2;
        final C13FN c13fn;
        Object objCreateFailure;
        Function5<Integer, JSONObject, Boolean, Function1<? super JSONObject, Unit>, Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super List<? extends BaseRankModel<ORIGIN_MODEL>>, ? super JSONObject, Unit>, Unit> function5;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C20022813Fv<ORIGIN_MODEL> c20022813Fv = chain.LJFF;
        C13G6<ORIGIN_MODEL> c13g6 = c20022813Fv.LJI;
        if (c13g6 != null && (c13gj = c13g6.LIZ) != null && (c13gk = c20022813Fv.LIZLLL) != null && (c13f2 = chain.LIZ) != null && (c13fn = c13g6.LIZJ) != null) {
            try {
                JsonObject asJsonObject = chain.LJ.LIZLLL.getAsJsonObject("rst");
                if (asJsonObject == null) {
                    asJsonObject = new JsonObject();
                }
                objCreateFailure = new JSONObject(asJsonObject.toString());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.dolphin_api.rer.ha.AsyncRequestRecordHandler", "int1h", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
                objCreateFailure = new JSONObject();
            }
            C13G6<ORIGIN_MODEL> c13g62 = chain.LJFF.LJI;
            if (c13g62 != null && (function5 = c13g62.LIZLLL) != null) {
                function5.invoke(Integer.valueOf(chain.LJ.LIZJ.LIZJ), objCreateFailure, Boolean.TRUE, new ALambdaS513S0200000_40(c13gk, chain, 2), new Function5<Boolean, Boolean, Boolean, List<? extends BaseRankModel<ORIGIN_MODEL>>, JSONObject, Unit>() { // from class: com.bytedance.dolphin_api.rerank.handler.AsyncRequestRecordHandler$internalHandle$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(5);
                    }

                    @Override // kotlin.jvm.functions.Function5
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2, Boolean bool3, Object obj, JSONObject jSONObject) throws JSONException {
                        boolean zBooleanValue = bool.booleanValue();
                        boolean zBooleanValue2 = bool2.booleanValue();
                        boolean zBooleanValue3 = bool3.booleanValue();
                        List list = (List) obj;
                        JSONObject mobParams = jSONObject;
                        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                        if (zBooleanValue) {
                            c13gj.LIZIZ = System.currentTimeMillis();
                            if (zBooleanValue2) {
                                if (!zBooleanValue3) {
                                    c13gj.LIZ(c13fn, System.currentTimeMillis());
                                    C13GK c13gk2 = c13gk;
                                    mobParams.put("trigger_source", chain.LJ.LIZJ.LIZJ);
                                    mobParams.put("status", "request_success_no_diff");
                                    mobParams.put(Scene.SCENE_SERVICE, chain.LIZIZ);
                                    mobParams.put(Constants.APP_ID, chain.LJFF.LJII);
                                    c13gk2.onEventV3("ad_client_ai_async_trace", mobParams);
                                } else {
                                    C13GK c13gk3 = c13gk;
                                    mobParams.put("trigger_source", chain.LJ.LIZJ.LIZJ);
                                    mobParams.put("status", "request_success");
                                    mobParams.put(Scene.SCENE_SERVICE, chain.LIZIZ);
                                    mobParams.put(Constants.APP_ID, chain.LJFF.LJII);
                                    c13gk3.onEventV3("ad_client_ai_async_trace", mobParams);
                                }
                                if (list != null) {
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        c13f2.LIZ(it.next());
                                    }
                                }
                            } else {
                                C13GK c13gk4 = c13gk;
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("trigger_source", chain.LJ.LIZJ.LIZJ);
                                jSONObject2.put("status", "request_failed");
                                jSONObject2.put(Scene.SCENE_SERVICE, chain.LIZIZ);
                                jSONObject2.put(Constants.APP_ID, chain.LJFF.LJII);
                                c13gk4.onEventV3("ad_client_ai_async_trace", jSONObject2);
                                c13gj.LIZ(c13fn, System.currentTimeMillis());
                            }
                        } else {
                            C13GK c13gk5 = c13gk;
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("trigger_source", chain.LJ.LIZJ.LIZJ);
                            jSONObject3.put("status", "request_failed");
                            jSONObject3.put(Scene.SCENE_SERVICE, chain.LIZIZ);
                            jSONObject3.put(Constants.APP_ID, chain.LJFF.LJII);
                            c13gk5.onEventV3("ad_client_ai_async_trace", jSONObject3);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }
}
