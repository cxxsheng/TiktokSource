package com.ss.android.ugc.aweme.rank.impl.recommend;

import X.C1242770iKu;
import X.C13F6;
import X.C13GR;
import X.C20022913Fw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rank.impl.common.RankSimpleModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class RFRScene$callback$1 {
    public final /* synthetic */ RFRScene LIZ;

    public final void LIZ(Throwable throwable, C13F6 oldContext) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(oldContext, "oldContext");
    }

    public RFRScene$callback$1(RFRScene rFRScene) {
        this.LIZ = rFRScene;
    }

    public final void LIZIZ(C20022913Fw<AwemeRankSimpleModel> result, final C13F6 oldContext, final C13GR sessionConfig) {
        final JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(oldContext, "oldContext");
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        JSONObject jSONObject = result.LIZIZ;
        if (jSONObject != null) {
            jSONObject.optString("pitaya_param_for_sati");
        }
        JSONObject jSONObject2 = result.LIZIZ;
        if (jSONObject2 != null && (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("extra_params")) != null) {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("group_trace_params");
        } else {
            jSONObjectOptJSONObject = null;
        }
        this.LIZ.LIZ.getClass();
        List<BaseRankModel<AwemeRankSimpleModel>> list = result.LIZ;
        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((RankSimpleModel) ((BaseRankModel) it.next()).getOriginItem()).LIZIZ);
        }
        final RFRScene rFRScene = this.LIZ;
        rFRScene.LJFF.post(new Runnable() { // from class: com.ss.android.ugc.aweme.rank.impl.recommend.RFRScene$callback$1$onSuccess$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer num;
                int i;
                Object objCreateFailure;
                List<Aweme> listLIZ = rFRScene.LIZIZ.LIZ();
                if (listLIZ != null && (num = oldContext.LIZ) != null) {
                    int iIntValue = num.intValue();
                    if (rFRScene.LJI().LIZLLL()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    int i2 = iIntValue + i;
                    int size = listLIZ.size() - 1;
                    RFRScene rFRScene2 = rFRScene;
                    C13F6 c13f6 = oldContext;
                    List<Aweme> list2 = arrayList;
                    C13GR c13gr = sessionConfig;
                    JSONObject jSONObject3 = jSONObjectOptJSONObject;
                    try {
                        if (rFRScene2.LJFF(c13f6, list2, i2, size, c13gr)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("newList.size: ");
                            sb.append(list2.size());
                            sb.append(" startReplaceIndex: ");
                            sb.append(i2);
                            sb.append(" endIndex: ");
                            sb.append(size);
                            AdALogHelper.LIZIZ("RFRScene", StringBuilderCache.release(sb));
                            rFRScene2.LJIIIIZZ(list2, i2, size, c13gr, jSONObject3);
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ra.im.rec2.RFRScene$callback$1$onSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    C13GR c13gr2 = sessionConfig;
                    final Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                        C1242770iKu.LIZ(c13gr2.LIZJ, "replace_item_failed", "程序异常", new Function1<HashMap<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.rank.impl.recommend.RFRScene$callback$1$onSuccess$1$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(HashMap<String, String> map) {
                                HashMap<String, String> it2 = map;
                                Intrinsics.checkNotNullParameter(it2, "it");
                                String message = thM1869exceptionOrNullimpl.getMessage();
                                if (message == null) {
                                    message = "";
                                }
                                it2.put("err_msg", message);
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
            }
        });
    }
}
