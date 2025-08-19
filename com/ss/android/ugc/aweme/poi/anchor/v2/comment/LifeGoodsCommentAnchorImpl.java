package com.ss.android.ugc.aweme.poi.anchor.v2.comment;

import X.C1028800cln;
import X.C1029780cnN;
import X.C1031970cqu;
import X.C1354850lFg;
import X.C193I;
import X.C207682168n;
import X.C207688168t;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.ad.locallife.FeedAdsLocalLifeMobServiceImpl;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class LifeGoodsCommentAnchorImpl implements ICommentAnchorService {
    public static volatile LifeGoodsCommentAnchorImpl LIZ;

    public static LifeGoodsCommentAnchorImpl LJIIJJI() {
        if (LIZ == null) {
            synchronized (LifeGoodsCommentAnchorImpl.class) {
                if (LIZ == null) {
                    LIZ = new LifeGoodsCommentAnchorImpl();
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
        return CommentAnchorType.POI_TRADE_GOODS_ANCHOR_TYPE;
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
        return LJIIJ(serviceParam, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        return LJIIJ(serviceParam, anchorInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> LJIIJ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str;
        HashMap<String, String> map = new HashMap<>();
        JSONObject jSONObjectLJI = PoiMobUtilsV2.LJI(C1029780cnN.LIZIZ(c1031970cqu));
        if (jSONObjectLJI == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJI)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        map.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        try {
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
            if (commonAnchorBasicInfoStruct != null) {
                str = commonAnchorBasicInfoStruct.tracerInfo;
            } else {
                str = null;
            }
            HashMap map2 = (HashMap) GsonUtil.fromJson(str, (Class) new HashMap().getClass());
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    map.put(entry.getKey(), entry.getValue().toString());
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.v2.com4.lif3", "apancp", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJI(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo, boolean z) {
        Activity activity;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C1028800cln.LJ(serviceParam, anchorInfo);
        PoiTradeGoodsLifeComment poiTradeGoodsLifeCommentLIZ = C1029780cnN.LIZ(anchorInfo);
        if (poiTradeGoodsLifeCommentLIZ == null) {
            return;
        }
        Aweme awemeLIZIZ = C1029780cnN.LIZIZ(serviceParam);
        String strLIZJ = C1029780cnN.LIZJ(serviceParam);
        C207688168t c207688168t = new C207688168t("life_comment_entrance_show");
        Context context = serviceParam.LIZIZ;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        c207688168t.LJFF(new C1354850lFg(activity, awemeLIZIZ, strLIZJ));
        c207688168t.LJFF(new C207682168n(awemeLIZIZ, strLIZJ, AnchorType.Goods, poiTradeGoodsLifeCommentLIZ, null, null, null, Boolean.TRUE, 496));
        c207688168t.LIZJ();
        FeedAdsLocalLifeMobServiceImpl.LJ().LIZIZ(awemeLIZIZ);
        if (C193I.LJIIJ(awemeLIZIZ, strLIZJ)) {
            LJIIL(awemeLIZIZ, "anchor_ad_entrance_show", strLIZJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme r8, java.lang.String r9, java.lang.String r10) {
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
            java.lang.String r3 = "c.s.a.u.aw.p.an.v2.com4.lif3"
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.comment.LifeGoodsCommentAnchorImpl.LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0359 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x01b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b6  */
    /* JADX WARN: Type inference failed for: r2v65, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r2v69, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r2v72, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r9v12, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(X.C1031970cqu r30, com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag r31, com.ss.ugc.aweme.CommonAnchorStruct r32, X.InterfaceC1028780cll r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.comment.LifeGoodsCommentAnchorImpl.LJFF(X.0cqu, com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag, com.ss.ugc.aweme.CommonAnchorStruct, X.0cll):boolean");
    }
}
