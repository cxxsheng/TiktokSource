package com.ss.android.ugc.aweme.comment.api;

import X.C1043930dAC;
import X.C1046600dEV;
import X.C1049840dJj;
import X.C1049850dJk;
import X.C1052020dNF;
import X.C10K4;
import X.C10W6;
import X.C1292890jdk;
import X.InterfaceC1049870dJm;
import X.InterfaceC1049890dJo;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.constants.CommonConstants;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.CommentPreloadOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Preload;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentApi {
    public static final IRetrofit LIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ);
    public static final IRetrofitService LIZIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
    public static C1292890jdk LIZJ;

    public static String LJ() {
        int[] iArrLIZ = C10K4.LIZ(100);
        if (iArrLIZ == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iArrLIZ[0]);
        sb.append('_');
        sb.append(iArrLIZ[1]);
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(':');
        sb.append(C10W6.LIZJ().getUid());
        sb.append(':');
        sb.append(DeviceRegisterManager.getDeviceId());
        sb.append(':');
        sb.append(System.currentTimeMillis());
        return StringBuilderCache.release(sb);
    }

    public static Long LIZLLL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (CommonAdDataBaseUtils.LJJJJL(aweme) && !awemeRawAdLIZIZ.isEnableNativeAdCommentSort())) {
            return null;
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        Intrinsics.checkNotNull(awemeRawAdLIZIZ2);
        return awemeRawAdLIZIZ2.getCreativeId();
    }

    public static Observable LJIIIIZZ(C1049850dJk params) {
        int iIntValue;
        String strLJIIJJI;
        String strLJII;
        String strLJI;
        String str;
        String str2;
        String str3;
        String commentToken;
        int i;
        InterfaceC1049890dJo interfaceC1049890dJo;
        Integer channelID;
        Intrinsics.checkNotNullParameter(params, "params");
        CommentRoot<?> commentRoot = params.LJIJ;
        if (commentRoot != null && (interfaceC1049890dJo = commentRoot.LJ) != null && (channelID = interfaceC1049890dJo.getChannelID()) != null) {
            iIntValue = channelID.intValue();
        } else {
            iIntValue = params.LJI;
        }
        CommentRealApi commentRealApi = (CommentRealApi) LIZ.create(CommentRealApi.class);
        String str4 = params.LIZ;
        long j = params.LIZIZ;
        int i2 = params.LIZJ;
        String str5 = params.LIZLLL;
        String str6 = params.LJ;
        String str7 = params.LJFF;
        String str8 = params.LJII;
        Integer num = params.LJIIIIZZ;
        Integer num2 = params.LJIIIZ;
        String strLJ = LJ();
        String str9 = params.LJIIJ;
        int i3 = params.LJIIJJI;
        String str10 = params.LJIIL;
        Integer num3 = params.LJIILIIL;
        String str11 = params.LJIILJJIL;
        String str12 = params.LJIILLIIL;
        CommentRoot<?> commentRoot2 = params.LJIJ;
        if (commentRoot2 != null) {
            strLJIIJJI = C1052020dNF.LJIIJJI(commentRoot2);
        } else {
            strLJIIJJI = null;
        }
        CommentRoot<?> commentRoot3 = params.LJIJ;
        if (commentRoot3 != null) {
            strLJII = C1052020dNF.LJII(commentRoot3);
        } else {
            strLJII = null;
        }
        CommentRoot<?> commentRoot4 = params.LJIJ;
        if (commentRoot4 != null) {
            strLJI = C1052020dNF.LJI(commentRoot4);
        } else {
            strLJI = null;
        }
        String str13 = params.LJIILL;
        String strLIZIZ = C1043930dAC.LIZIZ();
        String str14 = params.LJIJI;
        C1046600dEV c1046600dEV = params.LJIIZILJ;
        if (c1046600dEV != null) {
            str = c1046600dEV.LIZ;
            str2 = c1046600dEV.LIZIZ;
            str3 = c1046600dEV.LIZJ;
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        Comment comment = params.LJIJJ;
        if (comment != null) {
            commentToken = comment.getCommentToken();
        } else {
            commentToken = null;
        }
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(params.LJIJ);
        int awemeType = 0;
        if (awemeLIZIZ != null) {
            i = awemeLIZIZ.is24Story;
        } else {
            i = 0;
        }
        Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(params.LJIJ);
        if (awemeLIZIZ2 != null) {
            awemeType = awemeLIZIZ2.getAwemeType();
        }
        return commentRealApi.fetchReplyTreeListPOST(str4, j, i2, "", str5, str6, str7, iIntValue, str8, num, num2, strLJ, str9, i3, str10, num3, str11, str12, 0, strLJIIJJI, strLJII, strLJI, null, str13, strLIZIZ, commentToken, str14, 0, str, str2, str3, 0, Integer.valueOf(i), Integer.valueOf(awemeType));
    }

    public static Task LIZIZ(C1049840dJj params) {
        String strLIZ;
        String strLJIIJJI;
        String strLJII;
        String strLJI;
        String strLJIIL;
        String commentExtra;
        Long originAwemeCommentCount;
        String highlightItemId;
        String highlightAuthToken;
        String str;
        String str2;
        String str3;
        Integer numValueOf;
        int i;
        String rhapRetrieverNames;
        String strLIZJ;
        String strLIZLLL;
        ExtraInfoModel extraInfoModel;
        AwemeStatistics statistics;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(params.LIZ);
        Long lLIZLLL = params.LJI;
        if (lLIZLLL == null) {
            lLIZLLL = LIZLLL(awemeById);
        }
        if (!CommentPreloadOptAB.LIZLLL && awemeById != null && awemeById.getPreload() != null) {
            Preload preload = awemeById.getPreload();
            Intrinsics.checkNotNull(preload);
            if (preload.commentPreload >= 0 && LIZJ == null) {
                C1292890jdk c1292890jdk = new C1292890jdk(null);
                c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(100000, 1, 1, "cache_comment"));
                LIZJ = c1292890jdk;
            }
        }
        String parentAid = params.LIZ;
        VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(awemeById);
        if (videoHighLightIdsLIZ != null) {
            parentAid = videoHighLightIdsLIZ.getParentAid();
        }
        if (params.LIZIZ == 0) {
            strLIZ = LIZ(parentAid);
        } else {
            strLIZ = params.LJJIIJ;
        }
        CommentRealApi commentRealApi = (CommentRealApi) LIZ.create(CommentRealApi.class);
        long j = params.LIZIZ;
        int i2 = params.LIZJ;
        String str4 = params.LIZLLL;
        Integer numValueOf2 = Integer.valueOf(params.LJ);
        Integer numValueOf3 = Integer.valueOf(params.LJFF);
        int i3 = params.LJII;
        String str5 = params.LJIIIIZZ;
        int i4 = params.LJIIIZ;
        int i5 = params.LJIIJ;
        Integer num = params.LJIIJJI;
        Integer num2 = params.LJIIL;
        int i6 = params.LJJ;
        boolean z = params.LJJII;
        String strLJ = LJ();
        String str6 = params.LJIILIIL;
        int i7 = params.LJIILJJIL;
        C1292890jdk c1292890jdk2 = LIZJ;
        int i8 = params.LJIILL;
        String str7 = params.LJIILLIIL;
        boolean z2 = params.LJIIZILJ;
        Long l = params.LJIJ;
        String str8 = params.LJIJI;
        String str9 = params.LJJI;
        int i9 = params.LJJIII;
        if (StringExtKt.isNotNullOrEmpty(params.LJJIJIIJI)) {
            strLJIIJJI = "0";
        } else {
            strLJIIJJI = params.LJJIJLIJ;
            if (strLJIIJJI == null) {
                strLJIIJJI = C1052020dNF.LJIIJJI(params.LJIJJ);
            }
        }
        if (StringExtKt.isNotNullOrEmpty(params.LJJIJIL)) {
            strLJII = params.LJJIJIL;
        } else {
            strLJII = C1052020dNF.LJII(params.LJIJJ);
        }
        if (StringExtKt.isNotNullOrEmpty(params.LJJIJIL)) {
            strLJI = ProfileManager.VERSION;
        } else {
            strLJI = C1052020dNF.LJI(params.LJIJJ);
        }
        CommentRoot<?> commentRoot = params.LJIJJ;
        if (commentRoot != null) {
            strLJIIL = C1052020dNF.LJIIL(commentRoot);
        } else {
            strLJIIL = "";
        }
        if (awemeById != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeById)) != null) {
            commentExtra = awemeRawAdLIZIZ.getCommentExtra();
        } else {
            commentExtra = null;
        }
        Integer num3 = params.LJIJJLI;
        if (awemeById != null && (statistics = awemeById.getStatistics()) != null) {
            originAwemeCommentCount = statistics.getOriginAwemeCommentCount();
        } else {
            originAwemeCommentCount = null;
        }
        String strLIZIZ = C1043930dAC.LIZIZ();
        Integer num4 = params.LJIL;
        if (videoHighLightIdsLIZ != null) {
            highlightItemId = videoHighLightIdsLIZ.getHighlightItemId();
            highlightAuthToken = videoHighLightIdsLIZ.getHighlightAuthToken();
        } else {
            highlightItemId = null;
            highlightAuthToken = null;
        }
        C1046600dEV c1046600dEV = params.LJJIFFI;
        if (c1046600dEV != null) {
            str = c1046600dEV.LIZ;
            str2 = c1046600dEV.LIZIZ;
            str3 = c1046600dEV.LIZJ;
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        if (awemeById != null) {
            numValueOf = Integer.valueOf(awemeById.friendInteraction);
        } else {
            numValueOf = null;
        }
        String str10 = params.LJJIIJZLJL;
        int i10 = params.LJJIIZ;
        String str11 = params.LJJIIZI;
        Integer num5 = params.LJJIJ;
        int awemeType = 0;
        if (awemeById != null) {
            i = awemeById.is24Story;
        } else {
            i = 0;
        }
        Integer numValueOf4 = Integer.valueOf(i);
        if (awemeById != null) {
            awemeType = awemeById.getAwemeType();
        }
        Integer numValueOf5 = Integer.valueOf(awemeType);
        if (awemeById != null && (extraInfoModel = awemeById.getExtraInfoModel()) != null) {
            rhapRetrieverNames = extraInfoModel.getRhapRetrieverNames();
        } else {
            rhapRetrieverNames = null;
        }
        String str12 = params.LJJIJIIJI;
        String str13 = params.LJJIJIIJIL;
        String str14 = params.LJJIJL;
        CommentRoot<?> commentRoot2 = params.LJIJJ;
        if (commentRoot2 != null) {
            strLIZJ = C1052020dNF.LIZJ(commentRoot2);
        } else {
            strLIZJ = null;
        }
        CommentRoot<?> commentRoot3 = params.LJIJJ;
        if (commentRoot3 != null) {
            strLIZLLL = C1052020dNF.LIZLLL(commentRoot3);
        } else {
            strLIZLLL = null;
        }
        return commentRealApi.fetchCommentListV2Stream(parentAid, j, i2, str4, numValueOf2, numValueOf3, 1, lLIZLLL, i3, str5, i4, i5, num, num2, i6, z, strLJ, str6, i7, c1292890jdk2, i8, str7, z2 ? 1 : 0, l, str8, str9, 0, i9, 1, strLJIIJJI, strLJII, strLJI, strLJIIL, commentExtra, num3, originAwemeCommentCount, strLIZIZ, num4, highlightItemId, highlightAuthToken, 0, str, str2, str3, numValueOf, strLIZ, str10, i10, str11, num5, numValueOf4, numValueOf5, rhapRetrieverNames, str12, str13, str14, strLIZJ, strLIZLLL, params.LJJIL);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fa  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final bolts.Task<com.ss.android.ugc.aweme.comment.model.CommentItemList> LJII(X.C1045900dDN r59) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.api.CommentApi.LJII(X.0dDN):bolts.Task");
    }

    public static Task LIZJ(C1049840dJj params, InterfaceC1049870dJm interfaceC1049870dJm) {
        boolean z;
        boolean z2;
        String strLIZ;
        String strLJIIJJI;
        String strLJII;
        String strLJI;
        String commentExtra;
        Long originAwemeCommentCount;
        String highlightItemId;
        String highlightAuthToken;
        String str;
        String str2;
        String str3;
        Integer numValueOf;
        int i;
        int awemeType;
        String rhapRetrieverNames;
        String strLIZJ;
        String strLIZLLL;
        ExtraInfoModel extraInfoModel;
        AwemeStatistics statistics;
        AwemeRawAd awemeRawAdLIZIZ;
        String str4;
        String commentExtra2;
        Long originAwemeCommentCount2;
        String highlightItemId2;
        String highlightAuthToken2;
        String str5;
        String str6;
        String str7;
        Integer numValueOf2;
        String str8;
        String str9;
        String str10;
        Integer numValueOf3;
        InterfaceC1049890dJo interfaceC1049890dJo;
        Map<String, String> extraParam;
        String str11;
        InterfaceC1049890dJo interfaceC1049890dJo2;
        Map<String, String> extraParam2;
        InterfaceC1049890dJo interfaceC1049890dJo3;
        Map<String, String> extraParam3;
        InterfaceC1049890dJo interfaceC1049890dJo4;
        Map<String, String> extraParam4;
        AwemeStatistics statistics2;
        AwemeRawAd awemeRawAdLIZIZ2;
        InterfaceC1049890dJo interfaceC1049890dJo5;
        Map<String, String> extraParam5;
        InterfaceC1049890dJo interfaceC1049890dJo6;
        Map<String, String> extraParam6;
        Intrinsics.checkNotNullParameter(params, "params");
        if (interfaceC1049870dJm != null && interfaceC1049870dJm.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z && params.LIZIZ == 0) {
            return interfaceC1049870dJm.LIZJ(params);
        }
        if (interfaceC1049870dJm != null && interfaceC1049870dJm.LIZLLL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str12 = null;
        if (z2 && params.LIZIZ != 0) {
            interfaceC1049870dJm.LIZIZ(params);
            return null;
        }
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(params.LIZ);
        Long lLIZLLL = params.LJI;
        if (lLIZLLL == null) {
            lLIZLLL = LIZLLL(awemeById);
        }
        if (!CommentPreloadOptAB.LIZLLL && awemeById != null && awemeById.getPreload() != null) {
            Preload preload = awemeById.getPreload();
            Intrinsics.checkNotNull(preload);
            if (preload.commentPreload >= 0 && LIZJ == null) {
                C1292890jdk c1292890jdk = new C1292890jdk(null);
                c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(100000, 1, 1, "cache_comment"));
                LIZJ = c1292890jdk;
            }
        }
        String parentAid = params.LIZ;
        VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(awemeById);
        if (videoHighLightIdsLIZ != null) {
            parentAid = videoHighLightIdsLIZ.getParentAid();
        }
        if (params.LIZIZ == 0) {
            strLIZ = LIZ(parentAid);
        } else {
            strLIZ = params.LJJIIJ;
        }
        CommentRoot<?> commentRoot = params.LJIJJ;
        if (commentRoot != null && (interfaceC1049890dJo6 = commentRoot.LJ) != null && (extraParam6 = interfaceC1049890dJo6.getExtraParam()) != null) {
            str12 = extraParam6.get(Scene.SCENE_SERVICE);
        }
        String strLJIIL = "";
        if (Intrinsics.areEqual(str12, "viewpoint_comment_page")) {
            CommentRealApi commentRealApi = (CommentRealApi) LIZ.create(CommentRealApi.class);
            long j = params.LIZIZ;
            int i2 = params.LIZJ;
            CommentRoot<?> commentRoot2 = params.LJIJJ;
            if (commentRoot2 == null || (interfaceC1049890dJo5 = commentRoot2.LJ) == null || (extraParam5 = interfaceC1049890dJo5.getExtraParam()) == null || (str4 = extraParam5.get("insert_cids")) == null) {
                str4 = params.LIZLLL;
            }
            Integer numValueOf4 = Integer.valueOf(params.LJ);
            Integer numValueOf5 = Integer.valueOf(params.LJFF);
            int i3 = params.LJII;
            String str13 = params.LJIIIIZZ;
            int i4 = params.LJIIIZ;
            int i5 = params.LJIIJ;
            Integer num = params.LJIIJJI;
            Integer num2 = params.LJIIL;
            int i6 = params.LJJ;
            boolean z3 = params.LJJII;
            String strLJ = LJ();
            String str14 = params.LJIILIIL;
            int i7 = params.LJIILJJIL;
            C1292890jdk c1292890jdk2 = LIZJ;
            int i8 = params.LJIILL;
            String str15 = params.LJIILLIIL;
            boolean z4 = params.LJIIZILJ;
            Long l = params.LJIJ;
            String str16 = params.LJIJI;
            String str17 = params.LJJI;
            int i9 = params.LJJIII;
            String strLJIIJJI2 = C1052020dNF.LJIIJJI(params.LJIJJ);
            String strLJII2 = C1052020dNF.LJII(params.LJIJJ);
            String strLJI2 = C1052020dNF.LJI(params.LJIJJ);
            CommentRoot<?> commentRoot3 = params.LJIJJ;
            if (commentRoot3 != null) {
                strLJIIL = C1052020dNF.LJIIL(commentRoot3);
            }
            if (awemeById != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeById)) != null) {
                commentExtra2 = awemeRawAdLIZIZ2.getCommentExtra();
            } else {
                commentExtra2 = null;
            }
            Integer num3 = params.LJIJJLI;
            if (awemeById != null && (statistics2 = awemeById.getStatistics()) != null) {
                originAwemeCommentCount2 = statistics2.getOriginAwemeCommentCount();
            } else {
                originAwemeCommentCount2 = null;
            }
            String strLIZIZ = C1043930dAC.LIZIZ();
            Integer num4 = params.LJIL;
            if (videoHighLightIdsLIZ != null) {
                highlightItemId2 = videoHighLightIdsLIZ.getHighlightItemId();
                highlightAuthToken2 = videoHighLightIdsLIZ.getHighlightAuthToken();
            } else {
                highlightItemId2 = null;
                highlightAuthToken2 = null;
            }
            CommentRoot<?> commentRoot4 = params.LJIJJ;
            if (commentRoot4 != null && (interfaceC1049890dJo4 = commentRoot4.LJ) != null && (extraParam4 = interfaceC1049890dJo4.getExtraParam()) != null) {
                str5 = extraParam4.get(Scene.SCENE_SERVICE);
            } else {
                str5 = null;
            }
            CommentRoot<?> commentRoot5 = params.LJIJJ;
            if (commentRoot5 != null && (interfaceC1049890dJo3 = commentRoot5.LJ) != null && (extraParam3 = interfaceC1049890dJo3.getExtraParam()) != null) {
                str6 = extraParam3.get("viewpoint_id");
            } else {
                str6 = null;
            }
            CommentRoot<?> commentRoot6 = params.LJIJJ;
            if (commentRoot6 != null && (interfaceC1049890dJo2 = commentRoot6.LJ) != null && (extraParam2 = interfaceC1049890dJo2.getExtraParam()) != null) {
                str7 = extraParam2.get("sentence_id");
            } else {
                str7 = null;
            }
            CommentRoot<?> commentRoot7 = params.LJIJJ;
            if (commentRoot7 != null && (interfaceC1049890dJo = commentRoot7.LJ) != null && (extraParam = interfaceC1049890dJo.getExtraParam()) != null && (str11 = extraParam.get("insert_source")) != null) {
                numValueOf2 = Integer.valueOf(Integer.parseInt(str11));
            } else {
                numValueOf2 = null;
            }
            C1046600dEV c1046600dEV = params.LJJIFFI;
            if (c1046600dEV != null) {
                str8 = c1046600dEV.LIZ;
                str9 = c1046600dEV.LIZIZ;
                str10 = c1046600dEV.LIZJ;
            } else {
                str8 = null;
                str9 = null;
                str10 = null;
            }
            if (awemeById != null) {
                numValueOf3 = Integer.valueOf(awemeById.friendInteraction);
            } else {
                numValueOf3 = null;
            }
            return commentRealApi.fetchViewPointListPost(parentAid, j, i2, str4, numValueOf4, numValueOf5, 1, lLIZLLL, i3, str13, i4, i5, num, num2, i6, z3, strLJ, str14, i7, c1292890jdk2, i8, str15, z4 ? 1 : 0, l, str16, str17, 0, i9, strLJIIJJI2, strLJII2, strLJI2, strLJIIL, commentExtra2, num3, originAwemeCommentCount2, strLIZIZ, num4, highlightItemId2, highlightAuthToken2, 0, str5, str6, str7, numValueOf2, str8, str9, str10, numValueOf3, strLIZ, params.LJJIIJZLJL, params.LJJIIZ);
        }
        CommentRealApi commentRealApi2 = (CommentRealApi) LIZ.create(CommentRealApi.class);
        long j2 = params.LIZIZ;
        int i10 = params.LIZJ;
        String str18 = params.LIZLLL;
        Integer numValueOf6 = Integer.valueOf(params.LJ);
        Integer numValueOf7 = Integer.valueOf(params.LJFF);
        int i11 = params.LJII;
        String str19 = params.LJIIIIZZ;
        int i12 = params.LJIIIZ;
        int i13 = params.LJIIJ;
        Integer num5 = params.LJIIJJI;
        Integer num6 = params.LJIIL;
        int i14 = params.LJJ;
        boolean z5 = params.LJJII;
        String strLJ2 = LJ();
        String str20 = params.LJIILIIL;
        int i15 = params.LJIILJJIL;
        C1292890jdk c1292890jdk3 = LIZJ;
        int i16 = params.LJIILL;
        String str21 = params.LJIILLIIL;
        boolean z6 = params.LJIIZILJ;
        Long l2 = params.LJIJ;
        String str22 = params.LJIJI;
        String str23 = params.LJJI;
        int i17 = params.LJJIII;
        if (StringExtKt.isNotNullOrEmpty(params.LJJIJIIJI)) {
            strLJIIJJI = "0";
        } else {
            strLJIIJJI = params.LJJIJLIJ;
            if (strLJIIJJI == null) {
                strLJIIJJI = C1052020dNF.LJIIJJI(params.LJIJJ);
            }
        }
        if (StringExtKt.isNotNullOrEmpty(params.LJJIJIL)) {
            strLJII = params.LJJIJIL;
        } else {
            strLJII = C1052020dNF.LJII(params.LJIJJ);
        }
        if (StringExtKt.isNotNullOrEmpty(params.LJJIJIL)) {
            strLJI = ProfileManager.VERSION;
        } else {
            strLJI = C1052020dNF.LJI(params.LJIJJ);
        }
        CommentRoot<?> commentRoot8 = params.LJIJJ;
        if (commentRoot8 != null) {
            strLJIIL = C1052020dNF.LJIIL(commentRoot8);
        }
        if (awemeById != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeById)) != null) {
            commentExtra = awemeRawAdLIZIZ.getCommentExtra();
        } else {
            commentExtra = null;
        }
        Integer num7 = params.LJIJJLI;
        if (awemeById != null && (statistics = awemeById.getStatistics()) != null) {
            originAwemeCommentCount = statistics.getOriginAwemeCommentCount();
        } else {
            originAwemeCommentCount = null;
        }
        String strLIZIZ2 = C1043930dAC.LIZIZ();
        Integer num8 = params.LJIL;
        if (videoHighLightIdsLIZ != null) {
            highlightItemId = videoHighLightIdsLIZ.getHighlightItemId();
            highlightAuthToken = videoHighLightIdsLIZ.getHighlightAuthToken();
        } else {
            highlightItemId = null;
            highlightAuthToken = null;
        }
        C1046600dEV c1046600dEV2 = params.LJJIFFI;
        if (c1046600dEV2 != null) {
            str = c1046600dEV2.LIZ;
            str2 = c1046600dEV2.LIZIZ;
            str3 = c1046600dEV2.LIZJ;
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        if (awemeById != null) {
            numValueOf = Integer.valueOf(awemeById.friendInteraction);
        } else {
            numValueOf = null;
        }
        String str24 = params.LJJIIJZLJL;
        int i18 = params.LJJIIZ;
        String str25 = params.LJJIIZI;
        Integer num9 = params.LJJIJ;
        if (awemeById != null) {
            i = awemeById.is24Story;
        } else {
            i = 0;
        }
        Integer numValueOf8 = Integer.valueOf(i);
        if (awemeById != null) {
            awemeType = awemeById.getAwemeType();
        } else {
            awemeType = 0;
        }
        Integer numValueOf9 = Integer.valueOf(awemeType);
        if (awemeById != null && (extraInfoModel = awemeById.getExtraInfoModel()) != null) {
            rhapRetrieverNames = extraInfoModel.getRhapRetrieverNames();
        } else {
            rhapRetrieverNames = null;
        }
        String str26 = params.LJJIJIIJI;
        String str27 = params.LJJIJIIJIL;
        String str28 = params.LJJIJL;
        CommentRoot<?> commentRoot9 = params.LJIJJ;
        if (commentRoot9 != null) {
            strLIZJ = C1052020dNF.LIZJ(commentRoot9);
        } else {
            strLIZJ = null;
        }
        CommentRoot<?> commentRoot10 = params.LJIJJ;
        if (commentRoot10 != null) {
            strLIZLLL = C1052020dNF.LIZLLL(commentRoot10);
        } else {
            strLIZLLL = null;
        }
        return commentRealApi2.fetchCommentListV2Post(parentAid, j2, i10, str18, numValueOf6, numValueOf7, 1, lLIZLLL, i11, str19, i12, i13, num5, num6, i14, z5, strLJ2, str20, i15, c1292890jdk3, i16, str21, z6 ? 1 : 0, l2, str22, str23, 0, i17, strLJIIJJI, strLJII, strLJI, strLJIIL, commentExtra, num7, originAwemeCommentCount, strLIZIZ2, num8, highlightItemId, highlightAuthToken, 0, str, str2, str3, numValueOf, strLIZ, str24, i18, str25, num9, 0, numValueOf8, numValueOf9, rhapRetrieverNames, str26, str27, str28, strLIZJ, strLIZLLL, params.LJJIL);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02c6 A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x033c A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0353 A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x035b A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0367 A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0373 A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0397 A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03a1 A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03ab A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03b7 A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03bd A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03d1 A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03d9 A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x041b A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0085 A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0297 A[Catch: ExecutionException -> 0x04d2, TryCatch #0 {ExecutionException -> 0x04d2, blocks: (B:3:0x0007, B:5:0x0013, B:6:0x0017, B:8:0x001d, B:13:0x0029, B:18:0x003d, B:20:0x004b, B:26:0x0064, B:27:0x0078, B:29:0x007c, B:33:0x0085, B:34:0x0092, B:36:0x0098, B:37:0x00a6, B:38:0x00c7, B:40:0x00cd, B:41:0x00db, B:42:0x00fc, B:44:0x0102, B:45:0x0110, B:46:0x0131, B:48:0x0137, B:49:0x0145, B:50:0x017e, B:52:0x0184, B:54:0x0191, B:56:0x0197, B:57:0x019b, B:58:0x01a8, B:60:0x01ae, B:62:0x01ba, B:63:0x01be, B:65:0x01c5, B:66:0x01e7, B:68:0x01ed, B:70:0x01f5, B:71:0x01f8, B:72:0x0205, B:73:0x020e, B:75:0x0214, B:77:0x0227, B:79:0x022d, B:80:0x0231, B:81:0x023e, B:83:0x0244, B:85:0x026b, B:86:0x0280, B:90:0x0289, B:96:0x029d, B:100:0x02a6, B:102:0x02c6, B:104:0x02ca, B:106:0x02d0, B:107:0x02d4, B:109:0x02da, B:110:0x02dc, B:112:0x033c, B:122:0x0357, B:124:0x035b, B:126:0x035f, B:127:0x0363, B:129:0x0367, B:131:0x036b, B:132:0x036f, B:134:0x0373, B:136:0x0377, B:138:0x037d, B:139:0x0391, B:141:0x0397, B:142:0x039b, B:144:0x03a1, B:145:0x03a5, B:147:0x03ab, B:148:0x03af, B:150:0x03b7, B:151:0x03b9, B:153:0x03bd, B:154:0x03c1, B:156:0x03d1, B:157:0x03d5, B:159:0x03d9, B:160:0x03dd, B:162:0x041b, B:164:0x0430, B:165:0x0451, B:167:0x0455, B:179:0x0483, B:186:0x049a, B:188:0x04a3, B:189:0x04a5, B:191:0x04b1, B:192:0x04b5, B:197:0x04cb, B:181:0x0489, B:183:0x0491, B:185:0x0495, B:198:0x04ce, B:121:0x0353, B:114:0x0343, B:95:0x0297), top: B:203:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02a4  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.comment.model.CommentResponse LJFF(com.ss.android.ugc.aweme.comment.param.CommentPublishParameters r90, int r91) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.api.CommentApi.LJFF(com.ss.android.ugc.aweme.comment.param.CommentPublishParameters, int):com.ss.android.ugc.aweme.comment.model.CommentResponse");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02b6 A[PHI: r5
      0x02b6: PHI (r5v2 int) = (r5v0 int), (r5v3 int) binds: [B:164:0x0412, B:99:0x02b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088 A[PHI: r26
      0x0088: PHI (r26v3 java.lang.String) = (r26v0 java.lang.String), (r26v4 java.lang.String) binds: [B:16:0x0031, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final io.reactivex.Observable<com.ss.android.ugc.aweme.comment.model.PublishEvaluateResponse> LJI(com.ss.android.ugc.aweme.comment.param.CommentPublishParameters r88, int r89) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.api.CommentApi.LJI(com.ss.android.ugc.aweme.comment.param.CommentPublishParameters, int):io.reactivex.Observable");
    }
}
