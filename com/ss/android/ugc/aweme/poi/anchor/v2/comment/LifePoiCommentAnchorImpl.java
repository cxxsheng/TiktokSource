package com.ss.android.ugc.aweme.poi.anchor.v2.comment;

import X.C0Y0O;
import X.C1028800cln;
import X.C1029780cnN;
import X.C1031970cqu;
import X.C1IUN;
import X.InterfaceC1028790clm;
import X.InterfaceC878110YQc;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorCommentStruct;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.search.ParamsBundle;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class LifePoiCommentAnchorImpl implements ICommentAnchorService {
    public static volatile LifePoiCommentAnchorImpl LIZ;

    public static LifePoiCommentAnchorImpl LJIIL() {
        if (LIZ == null) {
            synchronized (LifePoiCommentAnchorImpl.class) {
                if (LIZ == null) {
                    LIZ = new LifePoiCommentAnchorImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIIZZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.POI_ANCHOR_TYPE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:79|(1:81)(2:86|(0)(43:89|85|497|97|100|(1:104)|105|(1:107)|108|(1:110)(1:306)|(1:112)(1:305)|113|(2:115|(1:(2:118|(1:120))(0))(2:294|(0)(1:304)))|121|(2:123|(1:129))(1:293)|130|(1:134)|135|(1:137)(1:292)|138|(1:140)(1:291)|141|(1:145)|146|(1:150)|151|(1:155)|156|(1:158)|159|(1:167)|168|(1:172)|173|(1:177)|178|(1:182)|183|(1:185)|186|(1:188)|189|(4:191|(1:195)|196|(8:198|(1:202)|203|(1:207)|208|(2:210|(1:212))|213|(8:215|(1:217)(8:244|(35:246|(1:250)|251|(1:253)(1:289)|254|(3:256|(1:258)|259)(1:288)|260|(1:262)(1:287)|263|(7:265|(1:267)(1:285)|268|(1:270)(1:284)|271|(1:273)(1:283)|274)(1:286)|275|(1:279)|280|(0)|219|(1:221)(1:243)|222|(1:224)|(1:242)(1:228)|229|(3:235|(2:(2:241|239)|507)|307)|308|(1:310)(1:371)|311|(3:317|(1:319)(1:370)|320)|321|(1:369)(1:325)|326|(3:328|(1:334)|335)(1:368)|336|(1:(4:339|(1:341)(1:367)|342|(2:366|(1:352))(3:346|(0)(1:350)|(0)))(0))|353|(1:355)(1:365)|356|(19:358|(1:360)(1:364)|361|(3:505|372|375)|(1:377)(1:384)|(1:379)(1:383)|380|(3:501|385|388)|389|(2:391|(4:393|(1:395)(1:424)|396|(2:423|(1:406))(3:400|(0)(1:404)|(0)))(0))|407|(1:409)(1:422)|410|(1:412)|413|(1:421)(1:417)|418|(9:420|503|425|(1:429)|430|(1:432)|433|(1:435)|436)|440)(0))|290|219|(0)(0)|222|(0)|(10:226|242|229|(5:231|233|235|(3:237|(1:239)|507)|307)|308|(0)(0)|311|(5:313|315|317|(0)(0)|320)|321|(10:323|369|326|(0)(0)|336|(0)|353|(0)(0)|356|(0)(0))(0))(0))|218|219|(0)(0)|222|(0)|(0)(0))(0))(0))(0)))|82|(1:84)(0)|85|497|97|100|(13:102|104|105|(0)|108|(0)(0)|(0)(0)|113|(0)|121|(0)(0)|130|(8:132|134|135|(0)(0)|138|(0)(0)|141|(4:143|145|146|(4:148|150|151|(6:153|155|156|(0)|159|(4:161|167|168|(4:170|172|173|(4:175|177|178|(8:180|182|183|(0)|186|(0)|189|(0)(0))(0))(0))(0))(0))(0))(0))(0))(0))(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x019f, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01a0, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r14, "c.s.a.u.aw.p.an.v2.com4.lif2", "bupoibun", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r21 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0484 A[LOOP:0: B:239:0x047e->B:241:0x0484, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017a A[PHI: r4
      0x017a: PHI (r4v16 java.lang.String) = (r4v15 java.lang.String), (r4v24 java.lang.String) binds: [B:87:0x0177, B:83:0x0167] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIZILJ(com.ss.android.ugc.aweme.feed.model.Aweme r32, java.lang.String r33, java.lang.String r34, android.content.Context r35, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r36, androidx.fragment.app.Fragment r37) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.comment.LifePoiCommentAnchorImpl.LJIIZILJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, android.content.Context, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam, androidx.fragment.app.Fragment):boolean");
    }

    public static String LJIILJJIL(PoiStruct poiStruct) {
        LocationResult locationFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-CommonHeadWidgetVtwo_mobNewAnchorEntranceShowEvent_getMob_distance_from_cache"));
        IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
        if (iPoiMobServiceLJJIJIL != null) {
            return iPoiMobServiceLJJIJIL.LJIJ(locationFromCache, poiStruct);
        }
        return null;
    }

    public static String LJIIJJI(String str) throws JSONException {
        boolean z;
        JSONObject jSONObject;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.v2.com4.lif2", "apunuordpar", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        if (jSONObject.has("unused_order_ids")) {
            jSONObject.put("has_unused_order_label", ProfileManager.VERSION);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return str;
    }

    public static String LJIILIIL(Aweme aweme) {
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String str;
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (str = commonAnchorBasicInfoStruct.tracerInfo) != null) {
            try {
                return new JSONObject(str).optString("life_anchor_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.v2.com4.lif2", "gancenso", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
                return null;
            }
        }
        return null;
    }

    public final String LJIILL(Aweme aweme) {
        String aid;
        if (aweme == null) {
            return "";
        }
        C1IUN c1iun = C1IUN.LIZJ;
        ItemMobParam itemMobParamR = c1iun.r();
        if (itemMobParamR != null && itemMobParamR.LJJIJL) {
            aid = aweme.getAid();
            if (aid == null) {
                return "";
            }
        } else {
            c1iun.r();
            if (aweme.getMixInfo() != null) {
                MixStruct mixInfo = aweme.getMixInfo();
                Intrinsics.checkNotNull(mixInfo);
                aid = mixInfo.mixId;
                if (aid == null) {
                    return "";
                }
            } else {
                aid = aweme.getAid();
                if (aid == null) {
                    return "";
                }
            }
        }
        return aid;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LIZIZ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZLLL(c1031970cqu, commonAnchorStruct);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJII(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LJFF(c1031970cqu, commonAnchorStruct);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZLLL(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZIZ(c1031970cqu, commonAnchorStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        return LJIIJ(serviceParam, anchorInfo, "anchor_entrance_click");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        return LJIIJ(serviceParam, anchorInfo, "anchor_entrance_show");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIILLIIL(android.content.Context r2, java.lang.String r3, java.lang.String r4) {
        /*
            if (r2 == 0) goto L5d
            X.0LvQ r0 = X.C1994307ko.b
            r0.getClass()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = X.C562730LvQ.LIZ(r2)
            com.ss.android.ugc.aweme.feed.model.SearchFeedParam r0 = r0.getSearchFeedParam()
            if (r0 == 0) goto L5d
            java.lang.String r2 = r0.getSearchStyle()
        L15:
            java.lang.String r1 = "general_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r0 != 0) goto L5f
            java.lang.String r0 = "search_result"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L5f
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r0 != 0) goto L5f
            java.lang.String r0 = "search_ecommerce"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L5f
            java.lang.String r0 = "search_order_center"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L5f
            java.lang.String r0 = "commodity_center"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L5f
            java.lang.String r0 = "compilation_detail"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L5f
            java.lang.String r0 = "playlist_detail"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L5f
            java.lang.String r0 = "compilation_play"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L5f
            r0 = 0
            return r0
        L5d:
            r2 = 0
            goto L15
        L5f:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.comment.LifePoiCommentAnchorImpl.LJIILLIIL(android.content.Context, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C1031970cqu r14, com.ss.ugc.aweme.CommonAnchorStruct r15, boolean r16) {
        /*
            r13 = this;
            java.lang.String r0 = "serviceParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "anchorInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            X.C1028800cln.LJ(r14, r15)
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = X.C1029780cnN.LIZIZ(r14)
            java.lang.String r5 = X.C1029780cnN.LIZJ(r14)
            r7 = 0
            if (r4 == 0) goto Lc7
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r4.getPoiAnchorStructV2()
        L1c:
            java.lang.String r8 = LJIILJJIL(r0)
            android.content.Context r3 = r14.LIZIZ
            if (r3 == 0) goto Lc4
            X.0LvQ r0 = X.C1994307ko.b
            r0.getClass()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = X.C562730LvQ.LIZ(r3)
            com.ss.android.ugc.aweme.feed.param.PoiFeedParam r0 = r0.getPoiFeedParam()
            if (r0 == 0) goto Lc1
            java.util.Map r9 = r0.getTrackerData()
        L37:
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lbf
            r1 = r3
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto Lbf
            com.ss.android.ugc.aweme.feed.services.ICommonFeedService r0 = com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl.LJJJ()
            java.lang.Object r1 = r0.tryGetCurVideoItemParams(r1)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r1
            if (r1 == 0) goto Lbf
            int r0 = r1.LJIJ()
            int r0 = r0 + 1
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
        L5a:
            X.168t r2 = new X.168t
            java.lang.String r0 = "life_comment_entrance_show"
            r2.<init>(r0)
            X.0lFg r1 = new X.0lFg
            boolean r0 = r3 instanceof android.app.Activity
            if (r0 == 0) goto Lbd
            android.app.Activity r3 = (android.app.Activity) r3
        L69:
            r1.<init>(r3, r4, r5)
            r2.LJFF(r1)
            X.168n r3 = new X.168n
            com.ss.android.ugc.aweme.poi.anchor.AnchorType r6 = com.ss.android.ugc.aweme.poi.anchor.AnchorType.Poi
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r12 = 56
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r2.LJFF(r3)
            r2.LIZJ()
            com.ss.android.ugc.aweme.commercialize.locallife.IFeedAdsLocalLifeMobService r0 = com.ss.android.ugc.aweme.ad.locallife.FeedAdsLocalLifeMobServiceImpl.LJ()
            r0.LIZIZ(r4)
            boolean r0 = X.C193I.LJIIJ(r4, r5)
            if (r0 == 0) goto L92
            java.lang.String r0 = "anchor_ad_entrance_show"
            r13.LJIJ(r4, r0, r5)
        L92:
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJJJL(r5)
            if (r0 == 0) goto Lba
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJJL(r4)
            if (r0 == 0) goto Lba
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r3 = X.C21400218iD.LIZIZ()
            if (r4 == 0) goto Lbb
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r2 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
        La8:
            java.lang.String r1 = "comment_ad"
            java.lang.String r0 = "othershow"
            X.12Zc r2 = r3.LJ(r1, r2, r0, r7)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "poi"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
        Lba:
            return
        Lbb:
            r2 = r7
            goto La8
        Lbd:
            r3 = r7
            goto L69
        Lbf:
            r10 = r7
            goto L5a
        Lc1:
            r9 = r7
            goto L37
        Lc4:
            r9 = r7
            goto L37
        Lc7:
            r0 = r7
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.comment.LifePoiCommentAnchorImpl.LJI(X.0cqu, com.ss.ugc.aweme.CommonAnchorStruct, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(com.ss.android.ugc.aweme.feed.model.Aweme r8, java.lang.String r9, java.lang.String r10) {
        /*
            r7 = this;
            if (r8 == 0) goto Lc5
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r0 == 0) goto Lc5
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Lc5
            r0.longValue()
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r8.commonAnchor
            java.lang.String r6 = "anchor_type"
            java.lang.String r5 = ""
            if (r0 == 0) goto Lca
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto Lca
            java.lang.String r1 = r0.tracerInfo
            if (r1 == 0) goto Lca
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2e
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r6)     // Catch: java.lang.Throwable -> L2e
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L2e
            goto L41
        L2e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.an.v2.com4.lif2"
            java.lang.String r2 = "senadm"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r4)
        L41:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto Lc8
            r4 = r5
        L48:
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r2 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            java.lang.String r0 = "anchor"
            r3 = 0
            X.12Zc r2 = r2.LJ(r0, r1, r9, r3)
            java.lang.String r0 = "enter_from"
            r2.LIZJ(r10, r0)
            java.lang.String r1 = r8.getAuthorUid()
            if (r1 != 0) goto L63
            r1 = r5
        L63:
            java.lang.String r0 = "author_id"
            r2.LIZJ(r1, r0)
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r8.commonAnchor
            if (r0 == 0) goto L74
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto L74
            java.lang.String r1 = r0.id
            if (r1 != 0) goto L75
        L74:
            r1 = r5
        L75:
            java.lang.String r0 = "anchor_id"
            r2.LIZJ(r1, r0)
            java.lang.String r0 = r8.getGroupId()
            if (r0 == 0) goto L81
            r5 = r0
        L81:
            java.lang.String r0 = "group_id"
            r2.LIZJ(r5, r0)
            r2.LIZJ(r4, r6)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r0 == 0) goto Lc6
            int r0 = r0.getStock_type()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L97:
            java.lang.String r0 = "stock_type"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.commercialize.model.AdEventData r0 = r0.getAdEventData()
            if (r0 == 0) goto Lac
            java.lang.String r3 = r0.getHardtosoft()
        Lac:
            java.lang.String r0 = "hardtosoft"
            r2.LIZJ(r3, r0)
            r0 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "cardcomment"
            r2.LIZJ(r1, r0)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "feed_anchor_ad"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
        Lc5:
            return
        Lc6:
            r1 = r3
            goto L97
        Lc8:
            if (r4 != 0) goto L48
        Lca:
            r4 = r5
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.comment.LifePoiCommentAnchorImpl.LJIJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> LJIIJ(C1031970cqu serviceParam, CommonAnchorStruct commonAnchorStruct, String str) throws JSONException {
        VideoCommentPageParam videoCommentPageParam;
        String enterFrom;
        PoiStruct poiAnchorStructV2;
        VideoCommentPageParam videoCommentPageParam2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        boolean z;
        String str2;
        String aid;
        String authorUid;
        String requestId;
        Map<String, String> logExtra;
        Activity activity;
        String str3;
        boolean z2;
        String aid2;
        JSONObject jSONObjectPut;
        String aid3;
        String collectionId;
        JSONObject jSONObjectLIZLLL;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiAnchorCommentStruct anchorComment;
        String str4;
        String strLIZJ = C1029780cnN.LIZJ(serviceParam);
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        InterfaceC1028790clm interfaceC1028790clm = serviceParam.LIZJ;
        if (interfaceC1028790clm instanceof VideoCommentPageParam) {
            videoCommentPageParam = (VideoCommentPageParam) interfaceC1028790clm;
        } else {
            videoCommentPageParam = null;
        }
        if (videoCommentPageParam != null) {
            enterFrom = videoCommentPageParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        Context context = serviceParam.LIZIZ;
        HashMap<String, String> map = new HashMap<>();
        Aweme awemeLIZIZ = C1029780cnN.LIZIZ(serviceParam);
        if (awemeLIZIZ != null) {
            poiAnchorStructV2 = awemeLIZIZ.getPoiAnchorStructV2();
        } else {
            poiAnchorStructV2 = null;
        }
        InterfaceC1028790clm interfaceC1028790clm2 = serviceParam.LIZJ;
        if (interfaceC1028790clm2 instanceof VideoCommentPageParam) {
            videoCommentPageParam2 = (VideoCommentPageParam) interfaceC1028790clm2;
        } else {
            videoCommentPageParam2 = null;
        }
        JSONObject jSONObjectLJI = PoiMobUtilsV2.LJI(awemeLIZIZ);
        String str5 = "";
        if (jSONObjectLJI == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJI)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        map.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        try {
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
            if (commonAnchorBasicInfoStruct != null) {
                str4 = commonAnchorBasicInfoStruct.tracerInfo;
            } else {
                str4 = null;
            }
            HashMap map2 = (HashMap) GsonUtil.fromJson(str4, (Class) new HashMap().getClass());
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    map.put(entry.getKey(), entry.getValue().toString());
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.v2.com4.lif2", "apancp", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        map.put("anchor_type", "poi");
        if (!Intrinsics.areEqual(strLIZJ, "general_search") && !Intrinsics.areEqual(strLIZJ, "search_result") && !Intrinsics.areEqual(strLIZJ, "compilation_detail") && !Intrinsics.areEqual(strLIZJ, "playlist_detail") && !Intrinsics.areEqual(strLIZJ, "search_experience")) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("anchor_type", "poi");
            eventMapBuilderNewBuilder.appendParam("enter_from", strLIZJ);
            if (poiAnchorStructV2 != null) {
                str2 = poiAnchorStructV2.poiId;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("prop_id", str2);
            if (awemeLIZIZ != null) {
                aid = awemeLIZIZ.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            if (awemeLIZIZ != null) {
                authorUid = awemeLIZIZ.getAuthorUid();
            } else {
                authorUid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            if (videoCommentPageParam2 != null) {
                requestId = videoCommentPageParam2.getRequestId();
            } else {
                requestId = null;
            }
            eventMapBuilderNewBuilder.appendParam("impr_id", requestId);
            if (poiAnchorStructV2 != null && (poiExtJsonStruct = poiAnchorStructV2.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (anchorComment = poiItemExtStruct.getAnchorComment()) != null) {
                logExtra = anchorComment.getLogExtra();
            } else {
                logExtra = null;
            }
            if (logExtra != null) {
                for (Map.Entry<String, String> entry2 : logExtra.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
                }
            }
            IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            iAdAppendLogServiceLJIIIIZZ.LIZIZ(awemeLIZIZ, eventMapBuilderNewBuilder);
            if (context instanceof FragmentActivity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            C1IUN c1iun = C1IUN.LIZJ;
            InterfaceC878110YQc interfaceC878110YQcLLZZJLIL = c1iun.LLZZJLIL();
            if (interfaceC878110YQcLLZZJLIL != null && (jSONObjectLIZLLL = interfaceC878110YQcLLZZJLIL.LIZLLL(activity, awemeLIZIZ)) != null) {
                jSONObjectLIZLLL.put("enter_method", "click_comment");
                eventMapBuilderNewBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL));
            } else {
                C0Y0O c0y0oF = c1iun.F();
                ParamsBundle paramsBundle = new ParamsBundle();
                paramsBundle.put((Class<Class>) Aweme.class, (Class) awemeLIZIZ);
                paramsBundle.put("poi_display_position", (String) 2);
                Map<String, String> mapLIZIZ = c0y0oF.LIZIZ(activity, str, paramsBundle);
                if (mapLIZIZ != null) {
                    eventMapBuilderNewBuilder.appendParam(new HashMap<>(mapLIZIZ));
                } else if (LJIILLIIL(context, strLIZJ, enterFrom)) {
                    JSONObject jSONObject = new JSONObject();
                    ItemMobParam itemMobParamR = c1iun.r();
                    if (itemMobParamR == null || (str3 = itemMobParamR.LJIIL) == null) {
                        str3 = "";
                    }
                    jSONObject.put("search_id", str3);
                    jSONObject.put("search_result_id", LJIILL(awemeLIZIZ));
                    if (awemeLIZIZ != null && awemeLIZIZ.isCollectionType()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        if (awemeLIZIZ != null && (collectionId = awemeLIZIZ.getCollectionId()) != null) {
                            str5 = collectionId;
                        }
                        jSONObject.put("list_item_id", str5);
                        if (awemeLIZIZ != null) {
                            aid3 = awemeLIZIZ.getAid();
                        } else {
                            aid3 = null;
                        }
                        jSONObjectPut = jSONObject.put("search_third_item_id", aid3);
                    } else {
                        if (awemeLIZIZ != null) {
                            aid2 = awemeLIZIZ.getAid();
                        } else {
                            aid2 = null;
                        }
                        jSONObjectPut = jSONObject.put("list_item_id", aid2);
                    }
                    eventMapBuilderNewBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_comment");
                }
            }
            map.putAll(eventMapBuilderNewBuilder.builder());
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01be  */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(X.C1031970cqu r23, com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag r24, com.ss.ugc.aweme.CommonAnchorStruct r25, X.InterfaceC1028780cll r26) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.comment.LifePoiCommentAnchorImpl.LJFF(X.0cqu, com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag, com.ss.ugc.aweme.CommonAnchorStruct, X.0cll):boolean");
    }
}
