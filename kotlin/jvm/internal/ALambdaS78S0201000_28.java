package kotlin.jvm.internal;

import X.AbstractC1320090kLc;
import X.C0G0D;
import X.C1309060k3p;
import X.C1309070k3q;
import X.C1311300k7R;
import X.C1311310k7S;
import X.C1320140kLh;
import X.C1320480kMF;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.discover.hotspot.data.HotSpotAwemes;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.data.HotSpotRepo;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotInitNode;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNode;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.TeenDiggWidget$getBaseVideoItemView$1;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.c2.LikeClickHandler;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallenge;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ALambdaS78S0201000_28 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS78S0201000_28 aLambdaS78S0201000_28, Object obj) {
        Throwable th = (Throwable) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        ((TeenDiggWidget$getBaseVideoItemView$1) aLambdaS78S0201000_28.l1).LJIILL(aLambdaS78S0201000_28.i2);
        C1311300k7R.LIZ(0, ((C1311310k7S) aLambdaS78S0201000_28.l0).LIZ, th.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS78S0201000_28 aLambdaS78S0201000_28, Object obj) {
        int i;
        Throwable th = (Throwable) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        LikeClickHandler likeClickHandler = (LikeClickHandler) aLambdaS78S0201000_28.l1;
        int i2 = aLambdaS78S0201000_28.i2;
        likeClickHandler.LIZIZ(true);
        if (i2 == 1) {
            i = R.string.__res_0x7f112497;
        } else {
            i = R.string.__res_0x7f11b4dc;
        }
        DmtToast.makeNeutralToast(UiExtKt.LJI(), i).show();
        C1311300k7R.LIZ(0, ((C1311310k7S) aLambdaS78S0201000_28.l0).LIZ, th.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS78S0201000_28 aLambdaS78S0201000_28, Object obj) {
        String parentId;
        HotSpotAwemes hotSpotAwemes = (HotSpotAwemes) obj;
        ((HotSpotInitNode) aLambdaS78S0201000_28.l1).LIZ.LIZIZ = hotSpotAwemes.getCursor();
        C1320140kLh c1320140kLh = ((HotSpotInitNode) aLambdaS78S0201000_28.l1).LIZ;
        boolean z = false;
        if (hotSpotAwemes.getHasMore() && ((parentId = ((HotSpotInitNode) aLambdaS78S0201000_28.l1).LJIILIIL.getParentId()) == null || parentId.length() == 0)) {
            z = true;
        }
        c1320140kLh.LIZ = z;
        ((HotSpotInitNode) aLambdaS78S0201000_28.l1).LIZLLL = hotSpotAwemes.getTotal();
        HotSpotRepo hotSpotRepo = ((HotSpotInitNode) aLambdaS78S0201000_28.l1).LJIIJJI;
        C1320480kMF c1320480kMF = (C1320480kMF) aLambdaS78S0201000_28.l0;
        Intrinsics.checkNotNull(hotSpotAwemes);
        hotSpotRepo.getClass();
        HotSpotRepo.LJI(hotSpotAwemes, c1320480kMF);
        HotSpotRepo hotSpotRepo2 = ((HotSpotInitNode) aLambdaS78S0201000_28.l1).LJIIJJI;
        C1320480kMF c1320480kMF2 = (C1320480kMF) aLambdaS78S0201000_28.l0;
        hotSpotRepo2.getClass();
        HotSpotRepo.LJFF(hotSpotAwemes, c1320480kMF2);
        HotSpotInitNode hotSpotInitNode = (HotSpotInitNode) aLambdaS78S0201000_28.l1;
        Function4<? super AbstractC1320090kLc, ? super List<? extends Aweme>, ? super Integer, Object, Unit> function4 = hotSpotInitNode.LJII;
        if (function4 != null) {
            function4.invoke(hotSpotInitNode, C0G0D.LIZ(hotSpotAwemes.getAwemeList()), Integer.valueOf(aLambdaS78S0201000_28.i2), hotSpotAwemes);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS78S0201000_28 aLambdaS78S0201000_28, Object obj) {
        boolean z;
        HotSpotAwemes hotSpotAwemes = (HotSpotAwemes) obj;
        ((HotSpotNode) aLambdaS78S0201000_28.l1).LIZ.LIZIZ = hotSpotAwemes.getCursor();
        C1320140kLh c1320140kLh = ((HotSpotNode) aLambdaS78S0201000_28.l1).LIZ;
        if (hotSpotAwemes.getHasMore() && !((HotSpotNode) aLambdaS78S0201000_28.l1).LJIILIIL.f10430m) {
            z = true;
        } else {
            z = false;
        }
        c1320140kLh.LIZ = z;
        ((HotSpotNode) aLambdaS78S0201000_28.l1).LIZLLL = hotSpotAwemes.getTotal();
        HotSpotRepo hotSpotRepo = ((HotSpotNode) aLambdaS78S0201000_28.l1).LJIIJJI;
        C1320480kMF c1320480kMF = (C1320480kMF) aLambdaS78S0201000_28.l0;
        Intrinsics.checkNotNull(hotSpotAwemes);
        hotSpotRepo.getClass();
        HotSpotRepo.LJI(hotSpotAwemes, c1320480kMF);
        HotSpotRepo hotSpotRepo2 = ((HotSpotNode) aLambdaS78S0201000_28.l1).LJIIJJI;
        C1320480kMF c1320480kMF2 = (C1320480kMF) aLambdaS78S0201000_28.l0;
        hotSpotRepo2.getClass();
        HotSpotRepo.LJFF(hotSpotAwemes, c1320480kMF2);
        HotSpotNode hotSpotNode = (HotSpotNode) aLambdaS78S0201000_28.l1;
        Function4<? super AbstractC1320090kLc, ? super List<? extends Aweme>, ? super Integer, Object, Unit> function4 = hotSpotNode.LJII;
        if (function4 != null) {
            function4.invoke(hotSpotNode, C0G0D.LIZ(hotSpotAwemes.getAwemeList()), Integer.valueOf(aLambdaS78S0201000_28.i2), hotSpotAwemes);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS78S0201000_28 aLambdaS78S0201000_28, Object obj) {
        String str;
        boolean z;
        boolean z2;
        BaseResponse baseResponse = (BaseResponse) obj;
        boolean z3 = false;
        int i = 1;
        if (baseResponse != null && baseResponse.status_code == 0) {
            Aweme aweme = ((TeenDiggWidget$getBaseVideoItemView$1) aLambdaS78S0201000_28.l1).d;
            if (aweme != null) {
                int i2 = aLambdaS78S0201000_28.i2;
                C1309070k3q c1309070k3q = C1309060k3p.LIZ;
                if (i2 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                c1309070k3q.getClass();
                C1309070k3q.LIZJ(z);
                if (i2 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ModelExtKt.LJIILIIL(aweme, z2);
                if (i2 == 1) {
                    z3 = true;
                }
                EventBusWrapper.post(new DiggChangeEvent(aweme, z3));
            }
            C1311300k7R.LIZIZ(((C1311310k7S) aLambdaS78S0201000_28.l0).LIZ);
        } else {
            ((TeenDiggWidget$getBaseVideoItemView$1) aLambdaS78S0201000_28.l1).LJIILL(aLambdaS78S0201000_28.i2);
            if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                i = 2;
            }
            String str2 = ((C1311310k7S) aLambdaS78S0201000_28.l0).LIZ;
            Integer numValueOf = Integer.valueOf(i);
            if (baseResponse != null) {
                str = baseResponse.status_msg;
            } else {
                str = null;
            }
            C1311300k7R.LIZ(numValueOf, str2, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS78S0201000_28 aLambdaS78S0201000_28, Object obj) throws JSONException {
        String imprId;
        String imprId2;
        String queryId;
        JSONObject sendAppLog = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(sendAppLog, "$this$sendAppLog");
        JSONObject jSONObject = new JSONObject();
        LogPbBean logPbBeanLJJLIIIJLJLI = ((SearchSugChallengeList) aLambdaS78S0201000_28.l1).LJJLIIIJLJLI();
        String str = "";
        if (logPbBeanLJJLIIIJLJLI == null || (imprId = logPbBeanLJJLIIIJLJLI.getImprId()) == null) {
            imprId = "";
        }
        jSONObject.put("impr_id", imprId);
        sendAppLog.put("log_pb", jSONObject);
        LogPbBean logPbBeanLJJLIIIJLJLI2 = ((SearchSugChallengeList) aLambdaS78S0201000_28.l1).LJJLIIIJLJLI();
        if (logPbBeanLJJLIIIJLJLI2 == null || (imprId2 = logPbBeanLJJLIIIJLJLI2.getImprId()) == null) {
            imprId2 = "";
        }
        sendAppLog.put("impr_id", imprId2);
        sendAppLog.put("words_position", aLambdaS78S0201000_28.i2);
        sendAppLog.put("words_content", ((SearchSugChallenge) aLambdaS78S0201000_28.l0).getChallengeName());
        sendAppLog.put("words_source", "sug");
        sendAppLog.put("raw_query", ((SearchSugChallengeList) aLambdaS78S0201000_28.l1).b);
        sendAppLog.put("rank", -1);
        sendAppLog.put("search_position", "live_challenge");
        sendAppLog.put("group_id", ((SearchSugChallenge) aLambdaS78S0201000_28.l0).getGroupId());
        RecommendWordMob recommendWordMob = ((SearchSugChallengeList) aLambdaS78S0201000_28.l1).getRecommendWordMob();
        if (recommendWordMob != null && (queryId = recommendWordMob.getQueryId()) != null) {
            str = queryId;
        }
        sendAppLog.put("query_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS78S0201000_28 aLambdaS78S0201000_28, Object obj) throws JSONException {
        String imprId;
        String imprId2;
        String queryId;
        JSONObject sendAppLog = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(sendAppLog, "$this$sendAppLog");
        JSONObject jSONObject = new JSONObject();
        LogPbBean logPbBeanLJJLIIIJLJLI = ((SearchSugChallengeList) aLambdaS78S0201000_28.l1).LJJLIIIJLJLI();
        String str = "";
        if (logPbBeanLJJLIIIJLJLI == null || (imprId = logPbBeanLJJLIIIJLJLI.getImprId()) == null) {
            imprId = "";
        }
        jSONObject.put("impr_id", imprId);
        sendAppLog.put("log_pb", jSONObject);
        LogPbBean logPbBeanLJJLIIIJLJLI2 = ((SearchSugChallengeList) aLambdaS78S0201000_28.l1).LJJLIIIJLJLI();
        if (logPbBeanLJJLIIIJLJLI2 == null || (imprId2 = logPbBeanLJJLIIIJLJLI2.getImprId()) == null) {
            imprId2 = "";
        }
        sendAppLog.put("impr_id", imprId2);
        sendAppLog.put("words_position", aLambdaS78S0201000_28.i2);
        sendAppLog.put("words_content", ((SearchSugChallenge) aLambdaS78S0201000_28.l0).getChallengeName());
        sendAppLog.put("words_source", "sug");
        sendAppLog.put("raw_query", ((SearchSugChallengeList) aLambdaS78S0201000_28.l1).b);
        sendAppLog.put("rank", -1);
        sendAppLog.put("search_position", "live_challenge");
        sendAppLog.put("group_id", ((SearchSugChallenge) aLambdaS78S0201000_28.l0).getGroupId());
        RecommendWordMob recommendWordMob = ((SearchSugChallengeList) aLambdaS78S0201000_28.l1).getRecommendWordMob();
        if (recommendWordMob != null && (queryId = recommendWordMob.getQueryId()) != null) {
            str = queryId;
        }
        sendAppLog.put("query_id", str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0087, code lost:
    
        r6.add(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS78S0201000_28 r9, java.lang.Object r10) {
        /*
            com.ss.android.ugc.aweme.discover.hotspot.data.HotSpotAwemes r10 = (com.ss.android.ugc.aweme.discover.hotspot.data.HotSpotAwemes) r10
            java.lang.Object r0 = r9.l1
            com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode r0 = (com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode) r0
            X.0kLh r1 = r0.LIZ
            int r0 = r10.getCursor()
            r1.LIZIZ = r0
            java.lang.Object r0 = r9.l1
            com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode r0 = (com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode) r0
            X.0kLh r1 = r0.LIZ
            boolean r0 = r10.getHasMore()
            r1.LIZ = r0
            java.util.List r0 = r10.getAwemeList()
            r6 = 0
            if (r0 == 0) goto L8b
            java.lang.Object r7 = r9.l1
            com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode r7 = (com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode) r7
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r8 = r0.iterator()
        L2e:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L8b
            java.lang.Object r5 = r8.next()
            r4 = r5
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            X.0kLc r0 = r7.LJ
            if (r0 == 0) goto L64
            java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.LIZIZ
            if (r0 == 0) goto L64
            java.util.Iterator r3 = r0.iterator()
        L47:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L64
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            java.lang.String r0 = r4.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L47
            if (r2 != 0) goto L2e
        L64:
            java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r7.LIZIZ
            java.util.Iterator r3 = r0.iterator()
        L6a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            java.lang.String r0 = r4.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6a
            if (r2 != 0) goto L2e
        L87:
            r6.add(r5)
            goto L2e
        L8b:
            r10.setAwemeList(r6)
            java.lang.Object r0 = r9.l1
            com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode r0 = (com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode) r0
            com.ss.android.ugc.aweme.hotspot.data.HotSpotRepo r1 = r0.LJIIJJI
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            java.lang.Object r0 = r9.l0
            X.0kMF r0 = (X.C1320480kMF) r0
            r1.getClass()
            com.ss.android.ugc.aweme.hotspot.data.HotSpotRepo.LJFF(r10, r0)
            java.lang.Object r3 = r9.l1
            com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode r3 = (com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode) r3
            kotlin.jvm.functions.Function4<? super X.0kLc, ? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>, ? super java.lang.Integer, java.lang.Object, kotlin.Unit> r2 = r3.LJII
            if (r2 == 0) goto Lb6
            java.util.List r1 = r10.getAwemeList()
            int r0 = r9.i2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.invoke(r3, r1, r0, r10)
        Lb6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS78S0201000_28.invoke$2(kotlin.jvm.internal.ALambdaS78S0201000_28, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS78S0201000_28 aLambdaS78S0201000_28, Object obj) {
        int i;
        String str;
        boolean z;
        boolean z2;
        BaseResponse baseResponse = (BaseResponse) obj;
        boolean z3 = false;
        int i2 = 1;
        if (baseResponse != null && baseResponse.status_code == 0) {
            C1309070k3q c1309070k3q = C1309060k3p.LIZ;
            if (aLambdaS78S0201000_28.i2 == 1) {
                z = true;
            } else {
                z = false;
            }
            c1309070k3q.getClass();
            C1309070k3q.LIZJ(z);
            Aweme aweme = ((LikeClickHandler) aLambdaS78S0201000_28.l1).a;
            if (aLambdaS78S0201000_28.i2 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            ModelExtKt.LJIILIIL(aweme, z2);
            Aweme aweme2 = ((LikeClickHandler) aLambdaS78S0201000_28.l1).a;
            if (aLambdaS78S0201000_28.i2 == 1) {
                z3 = true;
            }
            EventBusWrapper.post(new DiggChangeEvent(aweme2, z3));
            C1311300k7R.LIZIZ(((C1311310k7S) aLambdaS78S0201000_28.l0).LIZ);
        } else {
            LikeClickHandler likeClickHandler = (LikeClickHandler) aLambdaS78S0201000_28.l1;
            int i3 = aLambdaS78S0201000_28.i2;
            likeClickHandler.LIZIZ(true);
            if (i3 == 1) {
                i = R.string.__res_0x7f112497;
            } else {
                i = R.string.__res_0x7f11b4dc;
            }
            DmtToast.makeNeutralToast(UiExtKt.LJI(), i).show();
            if (NetworkUtils.isNetworkAvailable(UiExtKt.LJI())) {
                i2 = 2;
            }
            String str2 = ((C1311310k7S) aLambdaS78S0201000_28.l0).LIZ;
            Integer numValueOf = Integer.valueOf(i2);
            if (baseResponse != null) {
                str = baseResponse.status_msg;
            } else {
                str = null;
            }
            C1311300k7R.LIZ(numValueOf, str2, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0201000_28(HotSpotNode hotSpotNode, C1320480kMF c1320480kMF, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = hotSpotNode;
        this.l0 = c1320480kMF;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0201000_28(LikeClickHandler likeClickHandler, int i, C1311310k7S c1311310k7S, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = likeClickHandler;
        this.i2 = i;
        this.l0 = c1311310k7S;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0201000_28(TeenDiggWidget$getBaseVideoItemView$1 teenDiggWidget$getBaseVideoItemView$1, int i, C1311310k7S c1311310k7S, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = teenDiggWidget$getBaseVideoItemView$1;
        this.i2 = i;
        this.l0 = c1311310k7S;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0201000_28(HotSpotInitNode hotSpotInitNode, C1320480kMF c1320480kMF, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = hotSpotInitNode;
        this.l0 = c1320480kMF;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0201000_28(HotSpotHiddenVideoNode hotSpotHiddenVideoNode, C1320480kMF c1320480kMF, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = hotSpotHiddenVideoNode;
        this.l0 = c1320480kMF;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0201000_28(SearchSugChallengeList searchSugChallengeList, int i, SearchSugChallenge searchSugChallenge, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = searchSugChallengeList;
        this.i2 = i;
        this.l0 = searchSugChallenge;
    }
}
