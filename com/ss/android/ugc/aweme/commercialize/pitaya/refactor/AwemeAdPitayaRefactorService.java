package com.ss.android.ugc.aweme.commercialize.pitaya.refactor;

import X.C13EK;
import X.C13F5;
import X.C13FM;
import X.C13FN;
import X.C13FP;
import X.C13FQ;
import X.C13FZ;
import X.C13G6;
import X.C13G9;
import X.C13GK;
import X.C13GQ;
import X.C13GR;
import X.C13GW;
import X.C13GY;
import X.C13S7;
import X.C20021413Fh;
import X.C20022813Fv;
import X.C20022913Fw;
import X.C20023013Fx;
import X.InterfaceC1232480i4J;
import X.InterfaceC20021313Fg;
import X.InterfaceC951840alf;
import Y.ACallableS427S0100000_40;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dolphin_api.rerank.api.TransformType;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.dolphin_api.rerank.model.FeedStatus;
import com.bytedance.dolphin_api.rerank.model.FieldType;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYErrorCode;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAwemeShrinkFixAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.FeedDolphinAsyncConfigAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService$mRecordJsonMap$2$1;
import com.ss.android.ugc.aweme.commercialize.pitaya.utils.PitayaPipelineThread;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rank.api.service.IReRankOuterService;
import com.ss.android.ugc.aweme.rank.impl.common.PitayaTaskDepend;
import com.ss.android.ugc.aweme.rank.impl.feed.impl.FeedAsyncFetchAdStrategy;
import com.ss.android.ugc.aweme.rank.impl.service.ReRankOuterService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS16S0002000_40;
import kotlin.jvm.internal.ALambdaS184S0101000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AwemeAdPitayaRefactorService implements InterfaceC20021313Fg<Aweme>, InterfaceC1232480i4J, InterfaceC951840alf {
    public static final AwemeAdPitayaRefactorService LIZ;
    public static final TransmitHandler LIZIZ;
    public static C13F5 LIZJ;
    public static volatile int LIZLLL;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static long LJI;
    public static int LJII;
    public static long LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;
    public static final Lazy LJIIJJI;
    public static String LJIIL;
    public static final C20022813Fv<C13FM> LJIILIIL;

    @Override // X.InterfaceC951840alf
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJFF(Map<String, String> map) {
    }

    @Override // X.InterfaceC1232480i4J
    public final void LIZJ() {
        QmiHandler.removeCallbacksAndMessages2(LIZIZ, null);
    }

    @Override // X.InterfaceC1232480i4J
    public final void LIZLLL() {
        Lazy lazy = PitayaPipelineThread.LIZ;
        PitayaPipelineThread.LIZ(AFLambdaS338S0000000_40.get$arr$(205));
    }

    public final AdPitayaReRankClientAbModel LJIIIIZZ() {
        return (AdPitayaReRankClientAbModel) LJIIIZ.getValue();
    }

    @Override // X.InterfaceC20021313Fg
    public final List<Aweme> getItems() {
        C13F5 c13f5 = LIZJ;
        if (c13f5 != null) {
            return c13f5.LIZ();
        }
        return null;
    }

    public final List<Aweme> LJIIIZ() {
        List<Aweme> listLIZ;
        C13F5 c13f5 = LIZJ;
        if (c13f5 != null && (listLIZ = c13f5.LIZ()) != null) {
            return new ArrayList(listLIZ);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final int LJIIJ() {
        if (FeedAwemeShrinkFixAB.LIZ()) {
            C13F5 c13f5 = LIZJ;
            if (c13f5 != null) {
                return c13f5.LIZJ();
            }
            return -1;
        }
        return LIZLLL;
    }

    @Override // X.InterfaceC20021313Fg
    public final C20021413Fh getContext() {
        Integer curIndex;
        C13F5 c13f5 = LIZJ;
        Integer itemCount = null;
        if (c13f5 != null) {
            curIndex = c13f5.getCurIndex();
        } else {
            curIndex = null;
        }
        C13F5 c13f52 = LIZJ;
        if (c13f52 != null) {
            itemCount = c13f52.getItemCount();
        }
        return new C20021413Fh(curIndex, itemCount);
    }

    public final List<Aweme> LJIIJJI() {
        if (LIZJ != null) {
            AwemeAdPitayaRefactorService awemeAdPitayaRefactorService = LIZ;
            int iLJIIJ = awemeAdPitayaRefactorService.LJIIJ();
            List<Aweme> listLJIIIZ = awemeAdPitayaRefactorService.LJIIIZ();
            if ((!listLJIIIZ.isEmpty()) && iLJIIJ < listLJIIIZ.size()) {
                return listLJIIIZ.subList(0, iLJIIJ + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final List<Aweme> LJIIL() {
        if (LIZJ != null) {
            AwemeAdPitayaRefactorService awemeAdPitayaRefactorService = LIZ;
            List<Aweme> listLJIIIZ = awemeAdPitayaRefactorService.LJIIIZ();
            int iLJIIJ = awemeAdPitayaRefactorService.LJIIJ() + 1;
            int size = listLJIIIZ.size();
            if (iLJIIJ >= size) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return listLJIIIZ.subList(iLJIIJ, size);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ce A[PHI: r14
      0x00ce: PHI (r14v2 float) = (r14v1 float), (r14v4 float), (r14v4 float) binds: [B:53:0x00cd, B:18:0x0052, B:20:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL() {
        /*
            r15 = this;
            com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel r0 = r15.LJIIIIZZ()
            boolean r0 = r0.LJIJJ()
            if (r0 != 0) goto Lb
            return
        Lb:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r11 = com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService.LIZIZ
            r10 = 0
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacksAndMessages2(r11, r10)
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS
            com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel r0 = r15.LJIIIIZZ()
            long r0 = r0.LJJIIZ()
            long r1 = r9.toMillis(r0)
            kotlin.Lazy r3 = com.ss.android.ugc.aweme.commercialize.rank.FeedPitayaReRankRunPeriodSettings.LIZIZ
            java.lang.Object r0 = r3.getValue()
            X.13FE r0 = (X.C13FE) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L7a
            java.lang.Object r8 = r3.getValue()
            X.13FE r8 = (X.C13FE) r8
            int r4 = r8.LIZ()
            r7 = 1
            r3 = 0
            if (r4 == 0) goto Lbc
            if (r4 == r7) goto Lab
            r0 = 2
            if (r4 == r0) goto L9a
            X.0jHR r0 = X.AnonymousClass1373.LIZ()
            if (r0 == 0) goto Lcd
            X.0bhT r0 = (X.C987680bhT) r0
            X.0cMX r0 = r0.LIZ
            if (r0 == 0) goto Lcd
            float r14 = r0.LIZ()
        L50:
            int r0 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r0 <= 0) goto Lce
            r0 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 > 0) goto Lce
        L5a:
            float r13 = r8.LJ()
            long r5 = r8.LIZJ()
            float r12 = r8.LJII()
            long r3 = r8.LJI()
            if (r7 == 0) goto L7a
            boolean r0 = r8.LIZLLL()
            if (r0 == 0) goto L8b
            int r0 = (r14 > r13 ? 1 : (r14 == r13 ? 0 : -1))
            if (r0 < 0) goto L8b
            long r1 = r9.toMillis(r5)
        L7a:
            X.13F5 r0 = com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService.LIZJ
            if (r0 == 0) goto L82
            java.lang.Integer r10 = r0.getCurIndex()
        L82:
            X.13Ek r0 = new X.13Ek
            r0.<init>()
            r11.postDelayed(r0, r1)
            return
        L8b:
            boolean r0 = r8.LJFF()
            if (r0 == 0) goto L7a
            int r0 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r0 > 0) goto L7a
            long r1 = r9.toMillis(r3)
            goto L7a
        L9a:
            X.0jHR r0 = X.AnonymousClass1373.LIZ()
            if (r0 == 0) goto Lcd
            X.0bhT r0 = (X.C987680bhT) r0
            X.0cMX r0 = r0.LIZ
            if (r0 == 0) goto Lcd
            float r14 = r0.LIZ()
            goto L50
        Lab:
            X.0jHR r0 = X.AnonymousClass1373.LIZ()
            if (r0 == 0) goto Lcd
            X.0bhT r0 = (X.C987680bhT) r0
            X.0cMX r0 = r0.LIZ
            if (r0 == 0) goto Lcd
            float r14 = r0.LIZIZ()
            goto L50
        Lbc:
            X.0jHR r0 = X.AnonymousClass1373.LIZ()
            if (r0 == 0) goto Lcd
            X.0bhT r0 = (X.C987680bhT) r0
            X.0cMX r0 = r0.LIZ
            if (r0 == 0) goto Lcd
            float r14 = r0.LIZJ()
            goto L50
        Lcd:
            r14 = 0
        Lce:
            r7 = 0
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService.LJIILL():void");
    }

    static {
        String str;
        IReRankOuterService iReRankOuterServiceLIZJ;
        AwemeAdPitayaRefactorService awemeAdPitayaRefactorService = new AwemeAdPitayaRefactorService();
        LIZ = awemeAdPitayaRefactorService;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AwemeAdPitayaRefactorService_<clinit>_uiHandler");
        LIZIZ = transmitHandler;
        LIZLLL = -1;
        LJII = -1;
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(201));
        LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(203));
        LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(202));
        C20023013Fx c20023013Fx = new C20023013Fx("aweme_id", "aweme_status", "aweme_data", "aweme_action_data", "aweme_candidate_data", "recent_aweme_list", "async_get_ad");
        if (!awemeAdPitayaRefactorService.LJIIIIZZ().LJIIIIZZ()) {
            FieldType fieldType = FieldType.JSON_ARRAY;
            Intrinsics.checkNotNullParameter(fieldType, "<set-?>");
            c20023013Fx.LIZ = fieldType;
            FieldType fieldType2 = FieldType.JSON;
            Intrinsics.checkNotNullParameter(fieldType2, "<set-?>");
            c20023013Fx.LIZIZ = fieldType2;
            c20023013Fx.LIZLLL = true;
        }
        FieldType fieldType3 = FieldType.JSON;
        Intrinsics.checkNotNullParameter(fieldType3, "<set-?>");
        c20023013Fx.LIZJ = fieldType3;
        C13G6 c13g6 = new C13G6(new C13FN(awemeAdPitayaRefactorService.LJIIIIZZ().LIZ().LIZJ(), awemeAdPitayaRefactorService.LJIIIIZZ().LIZ().LJIIJJI(), awemeAdPitayaRefactorService.LJIIIIZZ().LIZ().LJIILIIL(), awemeAdPitayaRefactorService.LJIIIIZZ().LIZ().LJIIL(), awemeAdPitayaRefactorService.LJIIIIZZ().LIZ().LJIIJ()), (AwemeAdPitayaRefactorService$asyncConfigV2$1) new Function5<Integer, JSONObject, Boolean, Function1<? super JSONObject, ? extends Unit>, Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super List<? extends BaseRankModel<C13FM>>, ? super JSONObject, ? extends Unit>, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService$asyncConfigV2$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v10, types: [X.13FX] */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, JSONObject jSONObject, Boolean bool, Function1<? super JSONObject, ? extends Unit> function1, Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super List<? extends BaseRankModel<C13FM>>, ? super JSONObject, ? extends Unit> function5) throws JSONException {
                final int i;
                int iIntValue = num.intValue();
                JSONObject pitayaParam = jSONObject;
                boolean zBooleanValue = bool.booleanValue();
                Function1<? super JSONObject, ? extends Unit> function12 = function1;
                final Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super List<? extends BaseRankModel<C13FM>>, ? super JSONObject, ? extends Unit> function52 = function5;
                Intrinsics.checkNotNullParameter(pitayaParam, "pitayaParam");
                AwemeAdPitayaRefactorService awemeAdPitayaRefactorService2 = AwemeAdPitayaRefactorService.LIZ;
                RecentFeedRecorderService.LJIJ = pitayaParam.optString("pitaya_param_for_sati");
                JSONObject jSONObjectOptJSONObject = pitayaParam.optJSONObject("request_json");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                long jOptLong = jSONObjectOptJSONObject.optLong("async_get_ad_ts", -1L);
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("async_get_similar_ad");
                boolean zLJII = awemeAdPitayaRefactorService2.LJIIIIZZ().LIZ().LJII();
                if (zOptBoolean && zLJII) {
                    i = 8;
                } else {
                    i = 7;
                }
                if (!zBooleanValue) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("async_get_ad_ts", jOptLong);
                    jSONObject2.put("req_success", false);
                    jSONObject2.put("req_failed_reason", "time interval error");
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("async_get_ad_info", jSONObject2);
                    awemeAdPitayaRefactorService2.LJIIZILJ(i, jSONObject3);
                } else {
                    List<Aweme> listLJIIL = awemeAdPitayaRefactorService2.LJIIL();
                    C13FZ c13fz = new C13FZ(iIntValue, function12, pitayaParam);
                    c13fz.LJIIIZ = listLJIIL;
                    c13fz.LJIIJ = AFLambdaS338S0000000_40.get$arr$(206);
                    FeedAsyncFetchAdStrategy.LJ().LIZLLL(c13fz, new C13GY<C13GW<C13FZ>>() { // from class: X.13FX
                        @Override // X.C13GY
                        public final void onSuccess(C13GW<C13FZ> c13gw) throws JSONException {
                            Integer curIndex;
                            Integer itemCount;
                            C13GW<C13FZ> result = c13gw;
                            Intrinsics.checkNotNullParameter(result, "result");
                            C13FZ c13fz2 = result.LIZ;
                            List<? extends Aweme> list = c13fz2.LJIIIIZZ;
                            ArrayList arrayList = null;
                            if (list != null) {
                                ArrayList arrayList2 = new ArrayList();
                                for (Aweme aweme : list) {
                                    RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
                                    C13F5 c13f5 = AwemeAdPitayaRefactorService.LIZJ;
                                    if (c13f5 != null) {
                                        curIndex = c13f5.getCurIndex();
                                    } else {
                                        curIndex = null;
                                    }
                                    C13F5 c13f52 = AwemeAdPitayaRefactorService.LIZJ;
                                    if (c13f52 != null) {
                                        itemCount = c13f52.getItemCount();
                                    } else {
                                        itemCount = null;
                                    }
                                    BaseRankModel baseRankModelLJIILIIL = RecentFeedRecorderService.LJIILIIL(curIndex, aweme, itemCount);
                                    if (baseRankModelLJIILIIL != null) {
                                        arrayList2.add(baseRankModelLJIILIIL);
                                    }
                                }
                                arrayList = arrayList2;
                            }
                            Function5<Boolean, Boolean, Boolean, List<? extends BaseRankModel<C13FM>>, JSONObject, Unit> function53 = function52;
                            if (function53 != null) {
                                function53.invoke(Boolean.valueOf(c13fz2.LJFF), Boolean.valueOf(c13fz2.LJI), Boolean.valueOf(c13fz2.LJII), arrayList, c13fz2.LJ);
                            }
                            AwemeAdPitayaRefactorService awemeAdPitayaRefactorService3 = AwemeAdPitayaRefactorService.LIZ;
                            int i2 = i;
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("async_get_ad_info", c13fz2.LIZLLL);
                            awemeAdPitayaRefactorService3.LJIIZILJ(i2, jSONObject4);
                        }

                        @Override // X.C13GY
                        public final void LIZ(Object chain, Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            Intrinsics.checkNotNullParameter(chain, "chain");
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        });
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String strValueOf = String.valueOf(appContextManager.getAppId());
        String strLJJII = awemeAdPitayaRefactorService.LJIIIIZZ().LJJII();
        int iLJIL = (int) awemeAdPitayaRefactorService.LJIIIIZZ().LJIL();
        String strValueOf2 = String.valueOf(appContextManager.getUpdateVersionCode());
        if (awemeAdPitayaRefactorService.LJIIIIZZ().LJIIIIZZ()) {
            str = "2.0";
        } else {
            str = "";
        }
        C20022813Fv<C13FM> c20022813Fv = new C20022813Fv<>(0, strValueOf, strLJJII, null, null, iLJIL, strValueOf2, str, 284);
        c20022813Fv.LIZJ = true;
        c20022813Fv.LJFF = true;
        C13G6 c13g62 = c13g6;
        if (((Boolean) FeedDolphinAsyncConfigAB.LIZ.getValue()).booleanValue()) {
            c13g62 = c13g6;
            if (!awemeAdPitayaRefactorService.LJIIIIZZ().LIZ().LJI()) {
                c13g62 = null;
            }
        }
        c20022813Fv.LJI = c13g62;
        c20022813Fv.LIZLLL = new C13GK<C13FM>() { // from class: X.13Fu
            @Override // X.C13GK
            public final List<C13G7<C13FM>> LIZIZ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C13GK
            public final void onEventV3(String str2, JSONObject jSONObject) throws JSONException {
                C12ZV.LIZ(str2, jSONObject);
            }

            @Override // X.C13GK
            public final JSONObject LIZ(TransformType transformType, Object obj) {
                Intrinsics.checkNotNullParameter(transformType, "transformType");
                return null;
            }
        };
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IReRankOuterService.class, false);
        if (serviceFromMap != null) {
            iReRankOuterServiceLIZJ = (IReRankOuterService) serviceFromMap;
        } else {
            iReRankOuterServiceLIZJ = ReRankOuterService.LIZJ();
        }
        iReRankOuterServiceLIZJ.LIZIZ();
        c20022813Fv.LJ = PitayaTaskDepend.LIZ;
        c20022813Fv.LIZIZ = c20023013Fx;
        C13FQ c13fq = new C13FQ(true);
        c20022813Fv.LIZ = c13fq;
        c13fq.LIZ = new C13EK() { // from class: X.13Ee
            @Override // X.C13EK
            public final void onResult(boolean z, JSONObject jSONObject) throws JSONException {
                if (z && jSONObject != null && jSONObject.has("message_trigger")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("message_trigger");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("message_trigger", jSONObjectOptJSONObject);
                    jSONObject2.put("client_side_params", jSONObject3);
                    AwemeAdPitayaRefactorService.LIZ.LJIIZILJ(6, jSONObject2);
                }
            }
        };
        LJIILIIL = c20022813Fv;
    }

    @Override // X.InterfaceC1232480i4J
    public final void onCompletedPlay(String str) {
        Lazy lazy = PitayaPipelineThread.LIZ;
        PitayaPipelineThread.LIZ(AFLambdaS338S0000000_40.get$arr$(204));
    }

    public static void LJIILJJIL(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C13S7.LJIIJ(LIZ.LJIIIIZZ().LIZ().LIZ(), (Aweme) it.next());
        }
    }

    @Override // X.InterfaceC1232480i4J
    public final void LIZ(Integer num, List list) {
        Task.callInBackground(new ACallableS427S0100000_40(list, 1));
    }

    @Override // X.InterfaceC20021313Fg
    public final boolean j4(int i, Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C13F5 c13f5 = LIZJ;
        if (c13f5 != null && c13f5.LJ(i, item)) {
            if (LJIIIIZZ().LIZ().LJFF()) {
                LJIILJJIL(CollectionsKt__CollectionsJVMKt.listOf(item));
            }
            return true;
        }
        return false;
    }

    public final void LJIIZILJ(final int i, final JSONObject jSONObject) {
        Integer curIndex;
        C13F5 c13f5;
        final Integer curIndex2;
        final Integer itemCount;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runPitayaReRankPipeline, triggerSource=");
        sb.append(i);
        sb.append(", index=");
        C13F5 c13f52 = LIZJ;
        if (c13f52 != null) {
            curIndex = c13f52.getCurIndex();
        } else {
            curIndex = null;
        }
        sb.append(curIndex);
        sb.append(", maxIndex=");
        sb.append(LJIIJ());
        StringBuilderCache.release(sb);
        if (!LJIIIIZZ().LJIIJ() && !LJIIIIZZ().LJIIJJI()) {
            return;
        }
        RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
        if (!RecentFeedRecorderService.LIZIZ && (c13f5 = LIZJ) != null && (curIndex2 = c13f5.getCurIndex()) != null) {
            curIndex2.intValue();
            C13F5 c13f53 = LIZJ;
            if (c13f53 != null && (itemCount = c13f53.getItemCount()) != null) {
                itemCount.intValue();
                if (itemCount.intValue() - curIndex2.intValue() < 2 || curIndex2.intValue() < LJIIJ()) {
                    return;
                }
                LJIILL();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - LJI < LJIIIIZZ().LJIL() * 1000 && i != 5 && i != 7 && i != 8) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(LJII);
                    sb2.append(' ');
                    sb2.append(i);
                    LJIILIIL(i, "try_start_failed", StringBuilderCache.release(sb2), null);
                    return;
                }
                LJI = jCurrentTimeMillis;
                LJII = i;
                final List<Aweme> listLJIIL = LJIIL();
                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                Task.callInBackground(new Callable() { // from class: X.13Ec
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        AwemeAdPitayaRefactorService awemeAdPitayaRefactorService = AwemeAdPitayaRefactorService.LIZ;
                        String str = "";
                        awemeAdPitayaRefactorService.LJIILIIL(i, "start_prepare", "", null);
                        final int i2 = i;
                        final long j = jCurrentTimeMillis2;
                        final int iIntValue = curIndex2.intValue();
                        final int iIntValue2 = itemCount.intValue();
                        final List<Aweme> list = listLJIIL;
                        final JSONObject jSONObject2 = jSONObject;
                        if (!AwemeAdPitayaRefactorService.LJFF) {
                            C13G9.LIZIZ.registerScene("feed_v2", AwemeAdPitayaRefactorService.LJIILIIL);
                            AwemeAdPitayaRefactorService.LJFF = true;
                        }
                        try {
                            if (awemeAdPitayaRefactorService.LJIIIIZZ().LIZIZ() && !AwemeAdPitayaRefactorService.LJ) {
                                IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                                String strLJJII = awemeAdPitayaRefactorService.LJIIIIZZ().LJJII();
                                if (strLJJII != null) {
                                    str = strLJJII;
                                }
                                core.queryPackage(str, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService$runPitayaInternal$1
                                    @Override // com.bytedance.pitaya.api.PTYPackageCallback
                                    public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) throws JSONException {
                                        boolean z2;
                                        Integer numValueOf;
                                        String summary;
                                        if (z) {
                                            AwemeAdPitayaRefactorService awemeAdPitayaRefactorService2 = AwemeAdPitayaRefactorService.LIZ;
                                            AwemeAdPitayaRefactorService.LJ = true;
                                            AwemeAdPitayaRefactorService.LJIILLIIL(iIntValue, iIntValue2, i2, jSONObject2, list, j);
                                            return;
                                        }
                                        if (pTYError != null && pTYError.getCode() == PTYErrorCode.PACKAGE_NOT_READY.getCode()) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        String str2 = "";
                                        if (z2) {
                                            IPitayaCore core2 = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                                            String strLJJII2 = AwemeAdPitayaRefactorService.LIZ.LJIIIIZZ().LJJII();
                                            if (strLJJII2 == null) {
                                                strLJJII2 = "";
                                            }
                                            core2.downloadPackage(strLJJII2, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService$runPitayaInternal$1$onResult$1
                                                @Override // com.bytedance.pitaya.api.PTYPackageCallback
                                                public void onResult(boolean z3, PTYError pTYError2, PTYPackageInfo pTYPackageInfo2) {
                                                }
                                            });
                                        }
                                        AwemeAdPitayaRefactorService awemeAdPitayaRefactorService3 = AwemeAdPitayaRefactorService.LIZ;
                                        int i3 = i2;
                                        Pair[] pairArr = new Pair[2];
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        Integer numValueOf2 = null;
                                        if (pTYError != null) {
                                            numValueOf = Integer.valueOf(pTYError.getCode());
                                        } else {
                                            numValueOf = null;
                                        }
                                        sb3.append(numValueOf);
                                        sb3.append('-');
                                        if (pTYError != null) {
                                            numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                                        }
                                        sb3.append(numValueOf2);
                                        pairArr[0] = TuplesKt.to("err_code", StringBuilderCache.release(sb3));
                                        if (pTYError != null && (summary = pTYError.getSummary()) != null) {
                                            str2 = summary;
                                        }
                                        pairArr[1] = TuplesKt.to("err_msg", str2);
                                        awemeAdPitayaRefactorService3.LJIILIIL(i3, "request_failed", "packageError-intercept", MapsKt__MapsKt.mapOf(pairArr));
                                    }
                                });
                            } else {
                                AwemeAdPitayaRefactorService.LJIILLIIL(iIntValue, iIntValue2, i2, jSONObject2, list, j);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.re.awe32", "rupiint1", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(th.getClass());
                            sb3.append(' ');
                            sb3.append(th.getMessage());
                            awemeAdPitayaRefactorService.LJIILIIL(i2, "request_failed", "failed", MapsKt__MapsKt.mapOf(TuplesKt.to("err_code", GeckoXAdapter.INVALID_BUCKET_ID), TuplesKt.to("err_msg", StringBuilderCache.release(sb3))));
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJII(Aweme aweme, int i, C13F5 c13f5) {
        String aid;
        Lazy lazy = PitayaPipelineThread.LIZ;
        PitayaPipelineThread.LIZ(new ALambdaS184S0101000_40(c13f5, i, 2));
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        LJIIL = aid;
    }

    @Override // X.InterfaceC20021313Fg
    public final boolean LJ(int i, List<Aweme> item, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (LJIIIIZZ().LIZ().LJ()) {
            LJIILJJIL(item);
        } else {
            C13F5 c13f5 = LIZJ;
            if (c13f5 != null && c13f5.LIZLLL(i, item)) {
                LJIILJJIL(item);
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJI(int i, int i2, int i3, boolean z) {
        Lazy lazy = PitayaPipelineThread.LIZ;
        PitayaPipelineThread.LIZ(new ALambdaS16S0002000_40(i2, i, 0));
    }

    public final void LJIILIIL(int i, String status, String message, Map<String, String> map) {
        Integer curIndex;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        Pair[] pairArr = new Pair[7];
        C20022813Fv<C13FM> c20022813Fv = LJIILIIL;
        pairArr[0] = TuplesKt.to(Constants.APP_ID, c20022813Fv.LJII);
        pairArr[1] = TuplesKt.to("trigger_source", String.valueOf(i));
        pairArr[2] = TuplesKt.to("status", status);
        pairArr[3] = TuplesKt.to("message", message);
        pairArr[4] = TuplesKt.to(Scene.SCENE_SERVICE, "feed_v2");
        pairArr[5] = TuplesKt.to("item_count", String.valueOf(LJIIIZ().size()));
        C13F5 c13f5 = LIZJ;
        if (c13f5 != null) {
            curIndex = c13f5.getCurIndex();
        } else {
            curIndex = null;
        }
        pairArr[6] = TuplesKt.to("cur_index", String.valueOf(curIndex));
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (map != null) {
            mapHashMapOf.putAll(map);
        }
        C13G9.LIZIZ.reportRankResult(c20022813Fv, mapHashMapOf);
    }

    public static final void LJIILLIIL(final int i, final int i2, final int i3, JSONObject jSONObject, final List<? extends Aweme> list, final long j) throws JSONException {
        Object objCreateFailure;
        BaseRankModel baseRankModelLJIILIIL;
        BaseRankModel baseRankModelLJIILIIL2;
        RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        AwemeAdPitayaRefactorService awemeAdPitayaRefactorService = LIZ;
        List<Aweme> listLJIIL = awemeAdPitayaRefactorService.LJIIL();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLJIIL.iterator();
        int size = 0;
        int i4 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            RecentFeedRecorderService recentFeedRecorderService2 = RecentFeedRecorderService.LIZ;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme = (Aweme) next;
            if (aweme != null && (baseRankModelLJIILIIL2 = RecentFeedRecorderService.LJIILIIL(numValueOf, aweme, numValueOf2)) != null) {
                ((C13FM) baseRankModelLJIILIIL2.getOriginItem()).LIZJ.put("aweme_position", ((C13FM) baseRankModelLJIILIIL2.getOriginItem()).LIZ.awemePosition);
                arrayList.add(baseRankModelLJIILIIL2);
            }
            i4 = i5;
        }
        List<Aweme> listLJIIJJI = awemeAdPitayaRefactorService.LJIIJJI();
        ArrayList arrayList2 = new ArrayList();
        if (listLJIIJJI.size() >= recentFeedRecorderService.LJIIJJI().LIZJ()) {
            size = listLJIIJJI.size() - recentFeedRecorderService.LJIIJJI().LIZJ();
        }
        int size2 = listLJIIJJI.size();
        while (size < size2) {
            Aweme aweme2 = listLJIIJJI.get(size);
            if (aweme2 != null) {
                RecentFeedRecorderService$mRecordJsonMap$2$1 recentFeedRecorderService$mRecordJsonMap$2$1LJIILLIIL = RecentFeedRecorderService.LJIILLIIL();
                String aid = aweme2.getAid();
                if (aid == null) {
                    aid = "";
                }
                JSONObject jSONObject2 = (JSONObject) recentFeedRecorderService$mRecordJsonMap$2$1LJIILLIIL.get((Object) aid);
                if (jSONObject2 != null && (baseRankModelLJIILIIL = RecentFeedRecorderService.LJIILIIL(-1, aweme2, -1)) != null) {
                    FeedStatus feedStatus = FeedStatus.ALREADY_SHOW;
                    baseRankModelLJIILIIL.setFeedStatus(feedStatus);
                    ((C13FM) baseRankModelLJIILIIL.getOriginItem()).LIZIZ = feedStatus.getStatus();
                    C13FM c13fm = (C13FM) baseRankModelLJIILIIL.getOriginItem();
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("aweme_action_data");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    c13fm.getClass();
                    c13fm.LIZJ = jSONObjectOptJSONObject;
                    arrayList2.add(baseRankModelLJIILIIL);
                }
            }
            size++;
        }
        arrayList2.addAll(arrayList);
        C13G9 c13g9 = C13G9.LIZIZ;
        RecentFeedRecorderService recentFeedRecorderService3 = RecentFeedRecorderService.LIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(RecentFeedRecorderService.LJFF);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        try {
            objCreateFailure = FastJSONObject.LIZIZ((JsonElement) RecentFeedRecorderService.LJI.getValue());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.re.awe32", "cran1sescon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject3 = (JSONObject) objCreateFailure;
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        C13GR c13gr = new C13GR(i3, ((C13FP) LJIIJJI.getValue()).LIZIZ(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "", jSONObject);
        c13gr.LIZ = LJIIIIZZ;
        c13gr.LIZIZ = ((Boolean) LJIIJ.getValue()).booleanValue();
        c13g9.startRankTask("feed_v2", c13gr, arrayList2, new C13GQ<C13FM>() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService$runPitayaInternal$run$1
            @Override // X.C13GQ
            public final void onFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.C13GQ
            public final void LIZ(C20022913Fw<C13FM> result) {
                String strOptString;
                final String strOptString2;
                Intrinsics.checkNotNullParameter(result, "result");
                List<BaseRankModel<C13FM>> list2 = result.LIZ;
                final ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((C13FM) ((BaseRankModel) it2.next()).getOriginItem()).LIZ);
                }
                JSONObject jSONObject4 = result.LIZIZ;
                if (jSONObject4 == null || (strOptString = jSONObject4.optString("pitaya_param_for_sati")) == null) {
                    strOptString = "";
                }
                JSONObject jSONObject5 = result.LIZIZ;
                if (jSONObject5 != null) {
                    strOptString2 = jSONObject5.optString("group_trace_params");
                } else {
                    strOptString2 = null;
                }
                RecentFeedRecorderService.LJIJ = strOptString;
                if (arrayList3.isEmpty()) {
                    return;
                }
                final int i6 = i3;
                final int i7 = i;
                final int i8 = i2;
                final List<Aweme> list3 = list;
                final long j2 = j;
                AwemeAdRankUtilsKt.runOnUIThread(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService$runPitayaInternal$run$1$onSuccess$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:17:0x0092  */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                        /*
                            Method dump skipped, instructions count: 390
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService$runPitayaInternal$run$1$onSuccess$1.invoke():java.lang.Object");
                    }
                });
            }
        });
    }
}
