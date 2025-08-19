package com.ss.android.ugc.aweme.rank.impl.recommend;

import X.C03I3;
import X.C13F2;
import X.C13F5;
import X.C13F6;
import X.C13FJ;
import X.C13FP;
import X.C13G9;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.dolphin_api.rerank.model.FeedStatus;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAwemeShrinkFixAB;
import com.ss.android.ugc.aweme.commercialize.rank.PitayaRearRefreshBugfixAB;
import com.ss.android.ugc.aweme.feed.experiment.FeedLoadLatestFixSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rank.impl.common.RankSimpleModel;
import com.ss.android.ugc.aweme.rank.impl.live.LiveFeatureUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class RFRDataProvider extends C13FJ<Aweme, AwemeRankSimpleModel> implements C03I3 {
    public final C13F5 LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;
    public final LRUCache<String, BaseRankModel<AwemeRankSimpleModel>> LJ;
    public volatile BaseRankModel<AwemeRankSimpleModel> LJFF;
    public long LJI;
    public boolean LJII;
    public volatile int LJIIIIZZ;
    public int LJIIIZ;

    @Override // X.C03I3
    public final void LIZLLL() {
    }

    @Override // X.C13FJ
    public final LRUCache<String, BaseRankModel<AwemeRankSimpleModel>> LJIIJ() {
        return this.LJ;
    }

    @Override // X.C13FJ
    public final BaseRankModel<AwemeRankSimpleModel> LJIILIIL() {
        return this.LJFF;
    }

    @Override // X.C13FJ
    public final long LJIILL() {
        return this.LJI;
    }

    @Override // X.InterfaceC1293370jeW
    public final String LIZIZ() {
        return LJIJJ();
    }

    @Override // X.C13FJ
    public final int LJIILLIIL() {
        return LJIJI();
    }

    @Override // X.C13FJ
    public final Function1<Aweme, AwemeRankSimpleModel> LJIIJJI() {
        return AFLambdaS398S0000000_40.get$arr$(114);
    }

    @Override // X.C13FJ
    public final Function1<Aweme, String> LJIILJJIL() {
        return AFLambdaS353S0000000_1.get$arr$(358);
    }

    @Override // X.C13FJ
    public final C13F6 LJIIL() {
        return new C13F6(this.LIZIZ.getCurIndex(), this.LIZIZ.getItemCount());
    }

    public final int LJIJI() {
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMaxVisitedItemIndex ");
        sb.append(this.LIZIZ.LIZJ());
        sb.append(",maxVisitedItemIndex=");
        sb.append(this.LJIIIIZZ);
        Log.d(str, StringBuilderCache.release(sb));
        if (FeedAwemeShrinkFixAB.LIZ()) {
            return this.LIZIZ.LIZJ();
        }
        return this.LJIIIIZZ;
    }

    @Override // X.C13FJ
    public final List<Aweme> LJIIZILJ() {
        List listEmptyList;
        try {
            List<Aweme> listLIZ = this.LIZIZ.LIZ();
            if (listLIZ == null || (listEmptyList = CollectionsKt___CollectionsKt.takeLast(listLIZ, ((C13FP) this.LIZLLL.getValue()).LIZIZ())) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            return new ArrayList(listEmptyList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ra.im.rec2.rf", "gorimodli", "java/lang/Exception", ProfileManager.VERSION);
            Log.d(this.LIZJ, "在takeLast时引发问题");
            EnsureManager.ensureNotReachHere(e);
            List<Aweme> listLIZ2 = this.LIZIZ.LIZ();
            if (listLIZ2 == null) {
                listLIZ2 = CollectionsKt__CollectionsKt.emptyList();
            }
            return CollectionsKt___CollectionsKt.takeLast(new ArrayList(listLIZ2), ((C13FP) this.LIZLLL.getValue()).LIZIZ());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIJJ() throws JSONException {
        Long adId;
        int i;
        boolean z;
        JSONArray jSONArray = new JSONArray();
        int i2 = 0;
        for (Object obj : LJIIIZ(-1)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            BaseRankModel baseRankModel = (BaseRankModel) obj;
            Aweme aweme = (Aweme) ((RankSimpleModel) baseRankModel.getOriginItem()).LIZIZ;
            JSONObject jSONObject = new JSONObject();
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                adId = awemeRawAdLIZIZ.getAdId();
            } else {
                adId = null;
            }
            jSONObject.put("ad_id", adId);
            jSONObject.put("item_id", aweme.getAid());
            jSONObject.put("item_type", aweme.getAwemeType());
            FeedStatus feedStatus = ((RankSimpleModel) baseRankModel.getOriginItem()).LIZJ;
            try {
                if (feedStatus == FeedStatus.ALREADY_SHOW) {
                    z = true;
                } else {
                    z = false;
                }
                Result.m1866constructorimpl(jSONObject.put("h_s", z));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ra.im.rec2.rf", "grec5iteabs3", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (feedStatus == FeedStatus.NOT_SHOW && i2 - 1 >= 0) {
                JSONArrayProtectorUtils.getJSONObject(jSONArray, i).put("current_item", true);
            }
            jSONArray.put(jSONObject);
            i2 = i3;
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.InterfaceC1293370jeW
    public final void LJ(String pitayaFeature) {
        Intrinsics.checkNotNullParameter(pitayaFeature, "pitayaFeature");
        this.LIZ = pitayaFeature;
    }

    @Override // X.C03I3
    public final void onCompletedPlay(String sourceId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
    }

    public RFRDataProvider(C13F5 fragmentPanelRef) {
        Intrinsics.checkNotNullParameter(fragmentPanelRef, "fragmentPanelRef");
        this.LIZIZ = fragmentPanelRef;
        this.LIZJ = "RFRDataProvider";
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(811));
        this.LIZLLL = lazy;
        this.LJ = new LRUCache<>(((C13FP) lazy.getValue()).LIZIZ() * 2);
        this.LJIIIIZZ = -1;
        this.LJIIIZ = -1;
    }

    @Override // X.InterfaceC1293320jeR
    public final void LJII(int i, int i2) {
        this.LJI = System.currentTimeMillis();
        if (i2 != 0 && i2 != 1) {
            if (i2 != 3) {
                if (i2 != 4) {
                    return;
                }
            } else {
                if (!FeedLoadLatestFixSettings.LIZ()) {
                    return;
                }
                this.LJII = true;
                this.LJIIIIZZ = -1;
                return;
            }
        }
        if (i == 8 && PitayaRearRefreshBugfixAB.LIZ()) {
            return;
        }
        this.LJII = true;
        this.LJIIIIZZ = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1293320jeR
    public final void LIZ(Integer num, List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List<Aweme> adCandidatesList = ((Aweme) it.next()).getAdCandidatesList();
                if (adCandidatesList != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(adCandidatesList, 10));
                    for (Aweme aweme : adCandidatesList) {
                        Intrinsics.checkNotNull(aweme);
                        arrayList.add(new AwemeRankSimpleModel(aweme));
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        RankSimpleModel rankSimpleModel = (RankSimpleModel) it2.next();
                        String str = rankSimpleModel.LIZ;
                        FeedStatus feedStatus = rankSimpleModel.LIZJ;
                        JSONObject jSONObjectLIZ = rankSimpleModel.LIZ();
                        String candidateSrc = ((Aweme) rankSimpleModel.LIZIZ).getCandidateSrc();
                        Intrinsics.checkNotNullExpressionValue(candidateSrc, "getCandidateSrc(...)");
                        arrayList2.add(new BaseRankModel(str, feedStatus, jSONObjectLIZ, candidateSrc, rankSimpleModel));
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        C13F2 candidateManagerByScene = C13G9.LIZIZ.getCandidateManagerByScene("feed");
                        if (candidateManagerByScene != null) {
                            candidateManagerByScene.LIZ(next);
                        }
                    }
                }
            }
        }
    }

    @Override // X.C03I3
    public final void LIZJ(final int i, final Aweme aweme) throws JSONException {
        Aweme awemeLIZIZ;
        if (aweme != null) {
            if (aweme.isStory()) {
                awemeLIZIZ = this.LIZIZ.LIZIZ(i);
            } else {
                awemeLIZIZ = aweme;
            }
            if (awemeLIZIZ != null) {
                if (Math.abs(i - this.LJIIIZ) > 1 && i == 0) {
                    this.LJIIIIZZ = -1;
                }
                if (this.LJII) {
                    if (i == 0) {
                        this.LJII = false;
                    } else {
                        return;
                    }
                }
                if (LJIJI() == -1 && i > 1) {
                    return;
                }
                if (i > LJIJI()) {
                    this.LJIIIIZZ = i;
                }
                this.LJFF = LJIIIIZZ(awemeLIZIZ);
                this.LJIIIIZZ = Math.max(this.LJIIIIZZ, i);
                String str = this.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RFRPosition positon: ");
                sb.append(i);
                sb.append(" getMaxVisitedItemIndex(): ");
                sb.append(LJIJI());
                sb.append(" maxVisitedIndex: ");
                sb.append(this.LJIIIIZZ);
                Log.d(str, StringBuilderCache.release(sb));
                if (LJIJI() == i) {
                    BaseRankModel baseRankModelLJIIIIZZ = LJIIIIZZ(awemeLIZIZ);
                    FeedStatus feedStatus = FeedStatus.ALREADY_SHOW;
                    baseRankModelLJIIIIZZ.setFeedStatus(feedStatus);
                    RankSimpleModel rankSimpleModel = (RankSimpleModel) baseRankModelLJIIIIZZ.getOriginItem();
                    rankSimpleModel.getClass();
                    Intrinsics.checkNotNullParameter(feedStatus, "<set-?>");
                    rankSimpleModel.LIZJ = feedStatus;
                    ((RankSimpleModel) baseRankModelLJIIIIZZ.getOriginItem()).LIZ().put("show_time", System.currentTimeMillis() / 1000);
                    Lazy lazy = LiveFeatureUtils.LIZ;
                    final C13F5 c13f5 = this.LIZIZ;
                    final int iLJIJI = LJIJI();
                    if (iLJIJI > 0) {
                        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0aA7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                String aid;
                                String uid;
                                Integer numValueOf;
                                Map<Integer, Float> scoreInfos;
                                List<Aweme> listLIZ;
                                String uid2;
                                User author;
                                InterfaceC912590ZkM interfaceC912590ZkM = (InterfaceC912590ZkM) LiveFeatureUtils.LIZ.getValue();
                                if (interfaceC912590ZkM != null) {
                                    int i2 = iLJIJI;
                                    C13F5 c13f52 = c13f5;
                                    int i3 = i;
                                    Aweme aweme2 = aweme;
                                    interfaceC912590ZkM.LJIILL("max_visited_aweme_item_index", Integer.valueOf(i2), FeatureType.DYNAMIC);
                                    JSONObject jSONObject = new JSONObject();
                                    JSONObject jSONObjectPutOpt = jSONObject.putOpt("index", Integer.valueOf(i3));
                                    String uid3 = null;
                                    if (aweme2 != null) {
                                        aid = aweme2.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("item_id", aid);
                                    if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                                        uid = author.getUid();
                                    } else {
                                        uid = null;
                                    }
                                    JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("author_id", uid);
                                    if (aweme2 != null) {
                                        numValueOf = Integer.valueOf(aweme2.getAwemeType());
                                    } else {
                                        numValueOf = null;
                                    }
                                    JSONObject jSONObjectPutOpt4 = jSONObjectPutOpt3.putOpt("item_type", numValueOf);
                                    if (aweme2 != null) {
                                        scoreInfos = aweme2.getScoreInfos();
                                    } else {
                                        scoreInfos = null;
                                    }
                                    jSONObjectPutOpt4.putOpt("score_info", scoreInfos);
                                    interfaceC912590ZkM.LJIILL("cur_aweme_item", jSONObject, FeatureType.DYNAMIC);
                                    if (c13f52 != null && (listLIZ = c13f52.LIZ()) != null) {
                                        if (i3 > 0) {
                                            int i4 = i3 - 1;
                                            Aweme aweme3 = listLIZ.get(i4);
                                            JSONObject jSONObject2 = new JSONObject();
                                            JSONObject jSONObjectPutOpt5 = jSONObject2.putOpt("index", Integer.valueOf(i4)).putOpt("item_id", aweme3.getAid());
                                            User author2 = aweme3.getAuthor();
                                            if (author2 != null) {
                                                uid2 = author2.getUid();
                                            } else {
                                                uid2 = null;
                                            }
                                            jSONObjectPutOpt5.putOpt("author_id", uid2).putOpt("item_type", Integer.valueOf(aweme3.getAwemeType())).putOpt("score_info", aweme3.getScoreInfos());
                                            interfaceC912590ZkM.LJIILL("last_aweme_item", jSONObject2, FeatureType.DYNAMIC);
                                        }
                                        int i5 = i3 + 1;
                                        if (listLIZ.size() > i5) {
                                            Aweme aweme4 = listLIZ.get(i5);
                                            JSONObject jSONObject3 = new JSONObject();
                                            JSONObject jSONObjectPutOpt6 = jSONObject3.putOpt("index", Integer.valueOf(i5)).putOpt("item_id", aweme4.getAid());
                                            User author3 = aweme4.getAuthor();
                                            if (author3 != null) {
                                                uid3 = author3.getUid();
                                            }
                                            jSONObjectPutOpt6.putOpt("author_id", uid3).putOpt("item_type", Integer.valueOf(aweme4.getAwemeType())).putOpt("score_info", aweme4.getScoreInfos());
                                            interfaceC912590ZkM.LJIILL("next_aweme_item", jSONObject3, FeatureType.DYNAMIC);
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
                this.LJIIIZ = i;
            }
        }
    }
}
