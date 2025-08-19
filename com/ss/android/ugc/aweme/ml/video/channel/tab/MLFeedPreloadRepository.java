package com.ss.android.ugc.aweme.ml.video.channel.tab;

import X.C09I5;
import X.C09I9;
import X.C09IA;
import X.C09IB;
import X.C1AZY;
import X.C2202831B3e;
import X.C410180Fvx;
import X.C569200MDz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.OutFlowParamsManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataFilterManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MLFeedPreloadRepository {
    public static volatile boolean LJ;
    public static List<C410180Fvx> LJII;
    public static MLViewChannelResponse LJIIIIZZ;
    public static Boolean LJIIIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(488));
    public static final OutFlowParamsManager LIZIZ = OutFlowParamsManager.LIZ;
    public static final PullType LIZJ = PullType.CHANNELED_PRELOAD;
    public static final DataFilterManager LIZLLL = new DataFilterManager("0", true);
    public static String LJFF = "";
    public static String LJI = "";

    public static boolean LIZIZ() {
        List<Aweme> feedList;
        if (LJIIIZ == null) {
            MLViewChannelResponse mLViewChannelResponse = LJIIIIZZ;
            boolean z = false;
            if (mLViewChannelResponse != null && (feedList = mLViewChannelResponse.getFeedList()) != null && !feedList.isEmpty() && LJ) {
                z = true;
            }
            LJIIIZ = Boolean.valueOf(z);
        }
        return Intrinsics.areEqual(LJIIIZ, Boolean.TRUE);
    }

    public static C09I5 LIZ(List list, C2202831B3e c2202831B3e) {
        Exception exc;
        final boolean z;
        try {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final String strLIZ = ((C410180Fvx) obj).LIZ();
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                final String str = "recently_viewed";
                final String str2 = "placer_related";
                arrayList.add(new Object(strLIZ, str, str2, z) { // from class: X.01fV

                    @SerializedName("item_id")
                    public final String LIZ;

                    @SerializedName("recall_reason_type")
                    public final String LIZIZ;

                    @SerializedName("source")
                    public final String LIZJ;

                    @SerializedName("is_big_card")
                    public final boolean LIZLLL;

                    public final Object[] LIZ() {
                        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
                    }

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (obj2 instanceof C432601fV) {
                            return CheckNpe.checkEqual(((C432601fV) obj2).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("OutflowPlacerItemRecallStruct:%s,%s,%s,%s", LIZ());
                    }

                    {
                        Intrinsics.checkNotNullParameter(strLIZ, "itemId");
                        Intrinsics.checkNotNullParameter(str, "recallReasonType");
                        Intrinsics.checkNotNullParameter(str2, "source");
                        this.LIZ = strLIZ;
                        this.LIZIZ = str;
                        this.LIZJ = str2;
                        this.LIZLLL = z;
                    }
                });
                i = i2;
            }
            String json = GsonUtil.toJson(arrayList);
            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(c2202831B3e.LIZIZ);
            mutableMap.put("outflow_placer_item_recall_list", json);
            c2202831B3e.LIZIZ = mutableMap;
            try {
                MLVideoChannelApi.LIZ.getClass();
                SsResponse<MLViewChannelResponse> ssResponseExecute = MLVideoChannelApi.Companion.LIZJ.getMediumFeed(c2202831B3e.LIZ, c2202831B3e.LIZIZ).execute();
                if (ssResponseExecute.isSuccessful()) {
                    MLViewChannelResponse mLViewChannelResponseBody = ssResponseExecute.body();
                    Intrinsics.checkNotNullExpressionValue(mLViewChannelResponseBody, "body(...)");
                    MLViewChannelResponse mLViewChannelResponse = mLViewChannelResponseBody;
                    LJIIIIZZ = mLViewChannelResponse;
                    DataFilterManager dataFilterManager = LIZLLL;
                    List<Aweme> feedList = mLViewChannelResponse.getFeedList();
                    if (feedList == null) {
                        feedList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    return new C09I9(new C569200MDz(CollectionsKt___CollectionsKt.toMutableList((Collection) dataFilterManager.LIZ(feedList)), true));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpected response code: ");
                sb.append(ssResponseExecute.code());
                throw new Exception(StringBuilderCache.release(sb));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.tab.mlf1", "oremed4fe", "java/lang/Exception", ProfileManager.VERSION);
                C09IA c09iaLIZ = C09IB.LIZ(e);
                C1AZY.LJIILL.LIZLLL(null, c09iaLIZ, MapsKt__MapsKt.emptyMap());
                return c09iaLIZ;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.tab.mlf1", "oremed4fe", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                if (!(thM1869exceptionOrNullimpl instanceof Exception) || (exc = (Exception) thM1869exceptionOrNullimpl) == null) {
                    exc = new Exception();
                }
                return C09IB.LIZ(exc);
            }
            return C09IB.LIZ(new Exception());
        }
    }
}
