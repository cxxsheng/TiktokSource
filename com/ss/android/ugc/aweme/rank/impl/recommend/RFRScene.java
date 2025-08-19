package com.ss.android.ugc.aweme.rank.impl.recommend;

import X.C1242770iKu;
import X.C13F5;
import X.C13F6;
import X.C13FG;
import X.C13FN;
import X.C13FP;
import X.C13FZ;
import X.C13G6;
import X.C13GK;
import X.C13GR;
import X.C13GV;
import X.C13GW;
import X.C13GY;
import X.C20021413Fh;
import X.C20022813Fv;
import X.C20023013Fx;
import X.InterfaceC1234380i7N;
import X.InterfaceC20021313Fg;
import com.GlobalProxyLancet;
import com.bytedance.dolphin_api.rerank.api.TransformType;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.dolphin_api.rerank.model.FieldType;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rank.impl.recommend.AwemeRankSimpleModel;
import com.ss.android.ugc.aweme.rank.impl.recommend.RFRScene;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class RFRScene extends C13FG<Aweme, AwemeRankSimpleModel> implements InterfaceC20021313Fg<Aweme> {
    public static final Set<String> LJIIIZ = new LinkedHashSet();
    public final C13F5 LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final TransmitHandler LJFF;
    public final Lazy LJI;
    public final C13G6<AwemeRankSimpleModel> LJII;
    public final C20023013Fx LJIIIIZZ;

    @Override // X.C13FG
    public final void LIZJ() {
    }

    @Override // X.C13FG
    public final RFRScene$callback$1 LIZ() {
        return new RFRScene$callback$1(this);
    }

    @Override // X.InterfaceC20021313Fg
    public final List<Aweme> getItems() {
        return this.LIZIZ.LIZ();
    }

    public final AdPitayaReRankClientAbModel LJI() {
        return (AdPitayaReRankClientAbModel) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC20021313Fg
    public final C20021413Fh getContext() {
        return new C20021413Fh(this.LIZIZ.getCurIndex(), this.LIZIZ.getItemCount());
    }

    @Override // X.C13FG
    public final C20022813Fv<AwemeRankSimpleModel> LIZIZ() {
        String str;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String strValueOf = String.valueOf(appContextManager.getAppId());
        String strLJJII = LJI().LJJII();
        int iLJIL = (int) LJI().LJIL();
        String strValueOf2 = String.valueOf(appContextManager.getUpdateVersionCode());
        if (LJI().LJIIIIZZ()) {
            str = "2.0";
        } else {
            str = "";
        }
        C20022813Fv<AwemeRankSimpleModel> c20022813Fv = new C20022813Fv<>(0, strValueOf, strLJJII, null, null, iLJIL, strValueOf2, str, 284);
        c20022813Fv.LIZJ = true;
        c20022813Fv.LJFF = true;
        c20022813Fv.LJI = this.LJII;
        c20022813Fv.LIZLLL = new C13GK<AwemeRankSimpleModel>() { // from class: X.13Ft
            @Override // X.C13GK
            public final List<C13G7<AwemeRankSimpleModel>> LIZIZ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C13GK
            public final JSONObject LIZ(TransformType transformType, Object obj) {
                Intrinsics.checkNotNullParameter(transformType, "transformType");
                return null;
            }

            @Override // X.C13GK
            public final void onEventV3(String event, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(event, "event");
                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                if (iAppLogDepend != null) {
                    iAppLogDepend.onEventV3Json(event, jSONObject);
                }
            }
        };
        C20023013Fx c20023013Fx = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(c20023013Fx, "<set-?>");
        c20022813Fv.LIZIZ = c20023013Fx;
        return c20022813Fv;
    }

    @Override // X.InterfaceC20021313Fg
    public final boolean j4(int i, Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.LIZIZ.LJ(i, item);
    }

    public final C13GR LJII(int i, JSONObject jSONObject) throws JSONException {
        String str = this.LIZ.LIZ;
        String str2 = (String) this.LJ.getValue();
        int iLIZIZ = ((C13FP) this.LIZLLL.getValue()).LIZIZ();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("async_get_ad_info", jSONObject);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        C13GR c13gr = new C13GR(i, iLIZIZ, str, str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null);
        c13gr.LIZ = this.LIZ.LJIILL();
        c13gr.LIZIZ = true;
        return c13gr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFRScene(C13F5 fragmentPanelRef, RFRDataProvider provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(fragmentPanelRef, "fragmentPanelRef");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZIZ = fragmentPanelRef;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(814));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(815));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 245));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RFRScene_<init>_handler");
        this.LJFF = transmitHandler;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 246));
        this.LJII = new C13G6<>(new C13FN(10, 10, 30, 3, 10), new Function5<Integer, JSONObject, Boolean, Function1<? super JSONObject, ? extends Unit>, Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super List<? extends BaseRankModel<AwemeRankSimpleModel>>, ? super JSONObject, ? extends Unit>, Unit>() { // from class: com.ss.android.ugc.aweme.rank.impl.recommend.RFRScene$asyncConfig$1
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, JSONObject jSONObject, Boolean bool, Function1<? super JSONObject, ? extends Unit> function1, Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super List<? extends BaseRankModel<AwemeRankSimpleModel>>, ? super JSONObject, ? extends Unit> function5) throws JSONException {
                final int i;
                int iLJIILLIIL;
                int size;
                List<Aweme> listSubList;
                int iIntValue = num.intValue();
                JSONObject pitayaParam = jSONObject;
                boolean zBooleanValue = bool.booleanValue();
                Function1<? super JSONObject, ? extends Unit> function12 = function1;
                final Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super List<? extends BaseRankModel<AwemeRankSimpleModel>>, ? super JSONObject, ? extends Unit> function52 = function5;
                Intrinsics.checkNotNullParameter(pitayaParam, "pitayaParam");
                final RFRScene rFRScene = this.this$0;
                rFRScene.getClass();
                String strOptString = pitayaParam.optString("pitaya_param_for_sati");
                Object obj = rFRScene.LIZ;
                Intrinsics.checkNotNull(strOptString);
                obj.getClass();
                Intrinsics.checkNotNullParameter(strOptString, "<set-?>");
                JSONObject jSONObjectOptJSONObject = pitayaParam.optJSONObject("request_json");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                long jOptLong = jSONObjectOptJSONObject.optLong("async_get_ad_ts", -1L);
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("async_get_similar_ad");
                boolean zLJII = rFRScene.LJI().LIZ().LJII();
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
                    rFRScene.LIZLLL(rFRScene.LJII(i, jSONObject2));
                } else {
                    List<Aweme> listLIZ = rFRScene.LIZIZ.LIZ();
                    if (listLIZ == null || (iLJIILLIIL = rFRScene.LIZ.LJIILLIIL() + 1) >= (size = listLIZ.size())) {
                        listSubList = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        listSubList = listLIZ.subList(iLJIILLIIL, size);
                    }
                    C13FZ c13fz = new C13FZ(iIntValue, function12, pitayaParam);
                    c13fz.LJIIIZ = listSubList;
                    c13fz.LJIIJ = new ALambdaS871S0100000_40(rFRScene, 247);
                    C13GV c13gv = new C13GV(c13fz);
                    c13gv.LIZ((List) rFRScene.LJI.getValue());
                    c13gv.LIZIZ().LIZIZ(new C13GY<C13GW<C13FZ>>() { // from class: X.13FY
                        @Override // X.C13GY
                        public final void onSuccess(C13GW<C13FZ> c13gw) {
                            ArrayList arrayList;
                            C13GW<C13FZ> result = c13gw;
                            Intrinsics.checkNotNullParameter(result, "result");
                            C13FZ c13fz2 = result.LIZ;
                            List<? extends Aweme> list = c13fz2.LJIIIIZZ;
                            if (list != null) {
                                RFRScene rFRScene2 = rFRScene;
                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                Iterator<T> it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(rFRScene2.LIZ.LJIJ(it.next()));
                                }
                            } else {
                                arrayList = null;
                            }
                            Function5<Boolean, Boolean, Boolean, List<? extends BaseRankModel<AwemeRankSimpleModel>>, JSONObject, Unit> function53 = function52;
                            if (function53 != null) {
                                function53.invoke(Boolean.valueOf(c13fz2.LJFF), Boolean.valueOf(c13fz2.LJI), Boolean.valueOf(c13fz2.LJII), arrayList, c13fz2.LJ);
                            }
                            RFRScene rFRScene3 = rFRScene;
                            rFRScene3.LIZLLL(rFRScene3.LJII(i, c13fz2.LIZLLL));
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
        C20023013Fx c20023013Fx = new C20023013Fx("aweme_id", "aweme_status", "aweme_data", "aweme_action_data", "aweme_candidate_data", "recent_aweme_list", "async_get_ad");
        if (!LJI().LJIIIIZZ()) {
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
        this.LJIIIIZZ = c20023013Fx;
    }

    @Override // X.InterfaceC20021313Fg
    public final boolean LJ(int i, List<Aweme> item, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    public final void LJIIIIZZ(final List<? extends Aweme> list, final int i, final int i2, final C13GR c13gr, final JSONObject jSONObject) {
        boolean z;
        final ArrayList arrayList;
        if (i < i2) {
            List<Aweme> listLIZ = this.LIZIZ.LIZ();
            if (listLIZ != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Aweme) it.next()).getAid());
                }
            } else {
                arrayList = new ArrayList();
            }
            this.LIZIZ.LJFF("ad_client_ai_rerank_trace", list, i, i2, new InterfaceC1234380i7N() { // from class: com.ss.android.ugc.aweme.rank.impl.recommend.RFRScene$replaceItems$1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:147:0x041a  */
                /* JADX WARN: Removed duplicated region for block: B:41:0x015a  */
                @Override // X.InterfaceC1234380i7N
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r28) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 1164
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rank.impl.recommend.RFRScene$replaceItems$1.onSuccess(java.util.List):void");
                }

                @Override // X.InterfaceC1234380i7N
                public final void LIZ(final Exception exc, final String str) {
                    String str2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("replace_item_failed ");
                    String str3 = "";
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    sb.append(str2);
                    AdALogHelper.LIZIZ("RFRScene", StringBuilderCache.release(sb));
                    int i3 = c13gr.LIZJ;
                    if (str != null) {
                        str3 = str;
                    }
                    C1242770iKu.LIZ(i3, "replace_item_failed", str3, new Function1<HashMap<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.rank.impl.recommend.RFRScene$replaceItems$1$onFail$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(HashMap<String, String> map) {
                            String message;
                            HashMap<String, String> it2 = map;
                            Intrinsics.checkNotNullParameter(it2, "it");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append(' ');
                            Exception exc2 = exc;
                            if (exc2 != null) {
                                message = exc2.getMessage();
                            } else {
                                message = null;
                            }
                            sb2.append(message);
                            it2.put("err_msg", StringBuilderCache.release(sb2));
                            return Unit.INSTANCE;
                        }
                    });
                }
            });
            return;
        }
        AdALogHelper.LIZIZ("RFRScene", "replace_item_failed startIndex >= endIndex");
        int i3 = c13gr.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startIndex >= endIndex, ");
        if (i == i2) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1242770iKu.LIZ(i3, "replace_item_failed", StringBuilderCache.release(sb), null);
    }

    public final boolean LJFF(C13F6 c13f6, List<? extends Aweme> list, int i, int i2, C13GR c13gr) {
        Aweme aweme;
        Object orNull;
        if (!Intrinsics.areEqual(this.LIZIZ.getItemCount(), c13f6.LIZIZ)) {
            C1242770iKu.LIZ(c13gr.LIZJ, "replace_item_failed", "", AFLambdaS357S0000000_5.get$arr$(128));
            return false;
        }
        if (Intrinsics.areEqual(this.LIZIZ.isScrollDragging(), Boolean.TRUE)) {
            C1242770iKu.LIZ(c13gr.LIZJ, "replace_item_failed", "", AFLambdaS357S0000000_5.get$arr$(129));
            return false;
        }
        if (!Intrinsics.areEqual(this.LIZIZ.getCurIndex(), c13f6.LIZ)) {
            C1242770iKu.LIZ(c13gr.LIZJ, "replace_item_failed", "", AFLambdaS357S0000000_5.get$arr$(130));
            return false;
        }
        List<Aweme> listLIZ = this.LIZIZ.LIZ();
        if (listLIZ == null) {
            return false;
        }
        List<Aweme> listSubList = listLIZ.subList(i, i2);
        if (listSubList.size() == list.size() && CollectionsKt___CollectionsKt.toSet(list).size() != list.size()) {
            EnsureManager.ensureNotReachHere("newList中有重复内容");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("newList中有重复内容: newList: ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(540), 31, null));
            AdALogHelper.LJIIIIZZ("RFRScene", StringBuilderCache.release(sb));
            C1242770iKu.LIZ(c13gr.LIZJ, "replace_item_failed", "", AFLambdaS364S0000000_11.get$arr$(79));
            return false;
        }
        Integer curIndex = this.LIZIZ.getCurIndex();
        if (curIndex == null || (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listLIZ, curIndex.intValue())) == null || (orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null) {
            return false;
        }
        if (Intrinsics.areEqual(aweme, orNull)) {
            EnsureManager.ensureNotReachHere("新列表的首位和当前观看的首位一致");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("新列表的首位和当前观看的首位一致: curItem: ");
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            sb2.append(aid);
            sb2.append("newList: ");
            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(541), 31, null));
            sb2.append(" oldList: ");
            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(listSubList, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(542), 31, null));
            AdALogHelper.LJIIIIZZ("RFRScene", StringBuilderCache.release(sb2));
            C1242770iKu.LIZ(c13gr.LIZJ, "replace_item_failed", "", AFLambdaS364S0000000_11.get$arr$(80));
            return false;
        }
        return true;
    }
}
