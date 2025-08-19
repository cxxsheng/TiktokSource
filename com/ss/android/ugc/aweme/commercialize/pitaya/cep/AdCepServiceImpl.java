package com.ss.android.ugc.aweme.commercialize.pitaya.cep;

import X.C1007470cDO;
import X.InterfaceC938900aQn;
import com.bytedance.pitaya.api.PTYCepCallback;
import com.bytedance.pitaya.api.PTYCepResult;
import com.bytedance.pitaya.api.PitayaCep;
import com.bytedance.pitaya.api.bean.PTYCepCallbackMode;
import com.bytedance.pitaya.api.bean.PTYError;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.HardAdConvertAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.SoftAdLiveLandingAB;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes16.dex */
public final class AdCepServiceImpl implements IAdCepService {
    public static volatile AdCepServiceImpl LIZIZ;
    public final List<? extends Triple<? extends InterfaceC938900aQn, ? extends Function0<Unit>, ? extends Function0<Unit>>> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Triple[]{new Triple(SoftAdLiveLandingAB.LIZIZ.getValue(), AFLambdaS320S0000000_22.get$arr$(719), AFLambdaS320S0000000_22.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W)), new Triple(HardAdConvertAB.LIZIZ.getValue(), AFLambdaS329S0000000_31.get$arr$(287), AFLambdaS329S0000000_31.get$arr$(288))});

    public static AdCepServiceImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (AdCepServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCepServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static IAdCepService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdCepService.class, false);
        if (serviceFromMap != null) {
            return (IAdCepService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.pitaya.cep.IAdCepService
    public final void LIZIZ() {
        for (Triple<? extends InterfaceC938900aQn, ? extends Function0<Unit>, ? extends Function0<Unit>> triple : this.LIZ) {
            if (triple.getFirst().isEnable()) {
                String strLIZ = triple.getFirst().LIZ();
                String ruleName = triple.getFirst().getRuleName();
                if (strLIZ != null && ruleName != null) {
                    ConcurrentHashMap<String, ConcurrentHashMap<String, PTYCepCallback>> concurrentHashMap = AdCepManager.LIZ;
                    PitayaCep pitayaCep = (PitayaCep) AdCepManager.LIZJ.getValue();
                    if (pitayaCep != null) {
                        pitayaCep.unregisterCallback(strLIZ, ruleName);
                    } else {
                        ConcurrentHashMap<String, PTYCepCallback> concurrentHashMap2 = AdCepManager.LIZ.get(strLIZ);
                        if (concurrentHashMap2 != null) {
                            concurrentHashMap2.remove(ruleName);
                        }
                    }
                }
                triple.getThird().invoke();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.pitaya.cep.IAdCepService
    public final void LIZ(final Aweme aweme) {
        String logExtra;
        ConcurrentHashMap<String, PTYCepCallback> concurrentHashMapPutIfAbsent;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        for (final Triple<? extends InterfaceC938900aQn, ? extends Function0<Unit>, ? extends Function0<Unit>> triple : this.LIZ) {
            if (triple.getFirst().isEnable()) {
                String strLIZ = triple.getFirst().LIZ();
                final String ruleName = triple.getFirst().getRuleName();
                if (strLIZ != null && ruleName != null) {
                    ConcurrentHashMap<String, ConcurrentHashMap<String, PTYCepCallback>> concurrentHashMap = AdCepManager.LIZ;
                    final Function1<JSONArray, Unit> function1 = new Function1<JSONArray, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.cep.AdCepServiceImpl$registerRules$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(JSONArray jSONArray) {
                            triple.getSecond().invoke();
                            return Unit.INSTANCE;
                        }
                    };
                    final Function2<String, JSONArray, Unit> function2 = new Function2<String, JSONArray, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.cep.AdCepServiceImpl$registerRules$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(String str, JSONArray jSONArray) {
                            Intrinsics.checkNotNullParameter(str, "<unused var>");
                            triple.getThird().invoke();
                            return Unit.INSTANCE;
                        }
                    };
                    final C1007470cDO c1007470cDO = new C1007470cDO();
                    c1007470cDO.LJFF("biz_name", strLIZ);
                    c1007470cDO.LJFF("rule_name", ruleName);
                    Integer numValueOf = null;
                    if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                        logExtra = awemeRawAdLIZIZ2.getLogExtra();
                    } else {
                        logExtra = null;
                    }
                    c1007470cDO.LJFF("log_extra", logExtra);
                    if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                        numValueOf = Integer.valueOf(awemeRawAdLIZIZ.getGroupType());
                    }
                    c1007470cDO.LIZJ(numValueOf, "group_type");
                    PTYCepCallback pTYCepCallback = new PTYCepCallback() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.cep.AdCepManager$registerCallback$callback$1
                        @Override // com.bytedance.pitaya.api.PTYCepCallback
                        public void onFinish(boolean z, PTYError pTYError, PTYCepResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            String aid = null;
                            if (z && Intrinsics.areEqual(ruleName, result.getRuleName())) {
                                function1.invoke(new JSONArray((Collection) result.getMatchedEventsSequences()));
                                StringBuilder sb = new StringBuilder("cep callback ");
                                sb.append(result.getRuleName());
                                sb.append(" success - ");
                                Aweme aweme2 = aweme;
                                if (aweme2 != null) {
                                    aid = aweme2.getAid();
                                }
                                sb.append(aid);
                                AdALogHelper.LJIIIIZZ("AdCepManager", sb.toString());
                                C1007470cDO c1007470cDO2 = c1007470cDO;
                                c1007470cDO2.getClass();
                                c1007470cDO2.LJFF("result", "success");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_cep_trace", c1007470cDO2.LIZ, "com.ss.android.ugc.aweme.commercialize.pitaya.cep.AdCepManager", "com.ss.android.ugc.aweme.commercialize.pitaya.cep.AdCepManager$registerCallback$callback$1", "onFinish", "(ZLcom/bytedance/pitaya/api/bean/PTYError;Lcom/bytedance/pitaya/api/PTYCepResult;)V", "0");
                                return;
                            }
                            if (pTYError == null) {
                                return;
                            }
                            String summary = pTYError.getSummary();
                            if (summary == null) {
                                summary = "Cep Run Error";
                            }
                            JSONArray jSONArray = new JSONArray((Collection) result.getMatchedEventsSequences());
                            function2.invoke(summary, jSONArray);
                            StringBuilder sb2 = new StringBuilder();
                            Aweme aweme3 = aweme;
                            if (aweme3 != null) {
                                aid = aweme3.getAid();
                            }
                            sb2.append(aid);
                            sb2.append(" - cep callback fail ");
                            sb2.append(summary);
                            sb2.append(", ");
                            sb2.append(jSONArray);
                            AdALogHelper.LIZJ("AdCepManager", sb2.toString());
                            C1007470cDO c1007470cDO3 = c1007470cDO;
                            c1007470cDO3.getClass();
                            c1007470cDO3.LJFF("result", "fail");
                            c1007470cDO3.LJFF("fail_reason", summary);
                            c1007470cDO3.LIZJ(jSONArray, "fail_detail");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_cep_trace", c1007470cDO3.LIZ, "com.ss.android.ugc.aweme.commercialize.pitaya.cep.AdCepManager", "com.ss.android.ugc.aweme.commercialize.pitaya.cep.AdCepManager$registerCallback$callback$1", "onFinish", "(ZLcom/bytedance/pitaya/api/bean/PTYError;Lcom/bytedance/pitaya/api/PTYCepResult;)V", "0");
                        }
                    };
                    PitayaCep pitayaCep = (PitayaCep) AdCepManager.LIZJ.getValue();
                    if (pitayaCep != null) {
                        pitayaCep.registerCallback(strLIZ, ruleName, pTYCepCallback, PTYCepCallbackMode.SUCCESS_AND_ERROR);
                    } else {
                        ConcurrentHashMap<String, ConcurrentHashMap<String, PTYCepCallback>> concurrentHashMap2 = AdCepManager.LIZ;
                        ConcurrentHashMap<String, PTYCepCallback> concurrentHashMap3 = concurrentHashMap2.get(strLIZ);
                        if (concurrentHashMap3 == null && (concurrentHashMapPutIfAbsent = concurrentHashMap2.putIfAbsent(strLIZ, (concurrentHashMap3 = new ConcurrentHashMap<>()))) != null) {
                            concurrentHashMap3 = concurrentHashMapPutIfAbsent;
                        }
                        concurrentHashMap3.put(ruleName, pTYCepCallback);
                    }
                }
            }
        }
    }
}
