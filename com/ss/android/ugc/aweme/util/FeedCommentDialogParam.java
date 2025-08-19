package com.ss.android.ugc.aweme.util;

import X.C0LNF;
import X.C1050820dLJ;
import X.C1072730due;
import X.C1072760duh;
import X.C1072770dui;
import X.C14BS;
import X.InterfaceC1659530tB6;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedCommentDialogParam {
    public static final FeedCommentDialogParam LIZ = new FeedCommentDialogParam();

    @JvmStatic
    public static final FeedLiveShareParams getFeedLiveShareParams(Fragment fragment) {
        return C14BS.LIZIZ.getMobService().LIZLLL(fragment);
    }

    public static long LJIIJJI(IFeedViewHolder iFeedViewHolder) {
        VideoItemParams videoItemParams;
        if (iFeedViewHolder != null) {
            videoItemParams = iFeedViewHolder.getVideoItemParams();
        } else {
            videoItemParams = null;
        }
        if (videoItemParams == null) {
            return 0L;
        }
        long jLJIIIIZZ = iFeedViewHolder.getVideoItemParams().LJIIIIZZ();
        long jLJJIJLIJ = iFeedViewHolder.getVideoItemParams().LJJIJLIJ();
        if (jLJJIJLIJ != 0) {
            return jLJJIJLIJ;
        }
        return jLJIIIIZZ;
    }

    @JvmStatic
    public static final void LJIIIIZZ(VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot) {
        String uid;
        if (videoCommentPageParam != null && commentRoot != null) {
            User userLIZIZ = commentRoot.LIZIZ();
            if (userLIZIZ != null) {
                uid = userLIZIZ.getUid();
            } else {
                uid = null;
            }
            videoCommentPageParam.setAuthorUid(uid);
            videoCommentPageParam.setCommentCount(CommentRoot.LIZ(commentRoot));
            videoCommentPageParam.setEnableComment(true);
        }
    }

    @JvmStatic
    public static final void LJ(VideoCommentPageParam videoCommentPageParam, List list) {
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        if (strJoinToString$default == null) {
            strJoinToString$default = "";
        }
        if (!TextUtils.isEmpty(strJoinToString$default)) {
            if (videoCommentPageParam != null) {
                videoCommentPageParam.setInsertCids(strJoinToString$default, videoCommentPageParam.showReplyWithInsertCid(), videoCommentPageParam.isForceOpenReply());
            }
        } else {
            if (videoCommentPageParam == null) {
                return;
            }
            videoCommentPageParam.setInsertCids(null, false, false);
        }
    }

    @JvmStatic
    public static final void LJFF(C1072730due c1072730due, List list) {
        C0LNF c0lnf;
        C0LNF c0lnf2;
        if (!list.isEmpty()) {
            if (c1072730due != null && (c0lnf2 = c1072730due.LIZLLL) != null) {
                c0lnf2.LIZ = list;
                return;
            }
            return;
        }
        if (c1072730due == null || (c0lnf = c1072730due.LIZLLL) == null) {
            return;
        }
        List<String> topCIDs = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(topCIDs, "topCIDs");
        c0lnf.LIZ = topCIDs;
        c0lnf.LIZIZ = false;
        c0lnf.LIZJ = false;
    }

    @JvmStatic
    public static final List<String> LJIIJ(Aweme aweme, String str) {
        ArrayList arrayList = new ArrayList();
        if (aweme != null && aweme.getOriginCommentIds() != null) {
            List<String> originCommentIds = aweme.getOriginCommentIds();
            Intrinsics.checkNotNull(originCommentIds);
            arrayList.addAll(originCommentIds);
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            Intrinsics.checkNotNull(str);
            arrayList.add(str);
        }
        return arrayList;
    }

    @JvmStatic
    public static final VideoCommentPageParam LJI(Aweme aweme, VideoCommentPageParam videoCommentPageParam) {
        CommentStruct adCommentStruct;
        if (videoCommentPageParam != null && aweme != null) {
            videoCommentPageParam.setRequestId(RequestIdService.LJ().LIZ(videoCommentPageParam.getPageType(), aweme).optString("request_id"));
            videoCommentPageParam.setSource(0);
            boolean z = true;
            videoCommentPageParam.setEnableComment(!aweme.isCmtSwt());
            if (AwemeRawAdExtensions.getAdCommentStruct(aweme) != null && (adCommentStruct = AwemeRawAdExtensions.getAdCommentStruct(aweme)) != null) {
                adCommentStruct.setAid(aweme.getAid());
            } else {
                adCommentStruct = null;
            }
            videoCommentPageParam.setAdCommentStruct(adCommentStruct);
            CommentService.LIZ.getClass();
            videoCommentPageParam.setCommentClose(CommentServiceImpl.LLLL().LLII(aweme));
            if (CommentServiceImpl.LLLL().LLII(aweme) || CommentServiceImpl.LLLL().LLILL(aweme)) {
                z = false;
            }
            videoCommentPageParam.setCommentLimited(z);
            videoCommentPageParam.setAwemeType(aweme.getAwemeType());
            videoCommentPageParam.setInnerAweme(aweme);
            videoCommentPageParam.setLongItem(0);
            videoCommentPageParam.setAd(aweme.isAd());
            LJIIIIZZ(videoCommentPageParam, C1050820dLJ.LIZ(aweme));
        }
        return videoCommentPageParam;
    }

    @JvmStatic
    public static final void LJII(Fragment fragment, VideoCommentPageParam videoCommentPageParam, Aweme aweme) {
        if (aweme == null) {
            return;
        }
        videoCommentPageParam.setFeedLiveShareParams(C14BS.LIZIZ.getMobService().LIZLLL(fragment));
        if (fragment != null) {
            fragment.getActivity();
        }
        LJI(aweme, videoCommentPageParam);
    }

    @JvmStatic
    public static final C1072730due LJIIIZ(C1072730due c1072730due, Aweme aweme, int i) {
        if (c1072730due != null && aweme != null) {
            C1072760duh c1072760duh = c1072730due.LJ;
            c1072760duh.LJIILLIIL = RequestIdService.LJ().LIZ(i, aweme).optString("request_id");
            c1072760duh.LJIIZILJ = aweme.getAwemeType();
            c1072760duh.LJJIIJZLJL = aweme;
            C1072770dui c1072770dui = c1072730due.LJFF;
            c1072770dui.LIZLLL = 0;
            c1072770dui.LJI = !aweme.isCmtSwt();
            CommentStruct adCommentStruct = AwemeRawAdExtensions.getAdCommentStruct(aweme);
            if (adCommentStruct != null) {
                adCommentStruct.setAid(aweme.getAid());
            } else {
                adCommentStruct = null;
            }
            c1072770dui.LJII = adCommentStruct;
            c1072770dui.LJIILLIIL = 0;
            c1072770dui.LJIIZILJ = aweme.isAd();
            CommentRoot<?> commentRootLIZ = C1050820dLJ.LIZ(aweme);
            if (commentRootLIZ != null) {
                c1072730due.LIZIZ = CommentRoot.LIZ(commentRootLIZ);
                c1072730due.LJFF.LJI = true;
            }
        }
        return c1072730due;
    }

    @JvmStatic
    public static final VideoCommentPageParam LIZ(Fragment fragment, InterfaceC1659530tB6 interfaceC1659530tB6, Aweme aweme, VideoCommentPageParam videoCommentPageParam, String str) {
        return LIZIZ(fragment, interfaceC1659530tB6, aweme, videoCommentPageParam, str, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x020c  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam LIZIZ(final androidx.fragment.app.Fragment r15, final X.InterfaceC1659530tB6 r16, com.ss.android.ugc.aweme.feed.model.Aweme r17, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r18, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.util.FeedCommentDialogParam.LIZIZ(androidx.fragment.app.Fragment, X.0tB6, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam, java.lang.String, boolean):com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01db A[LOOP:1: B:117:0x01d5->B:119:0x01db, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c0 A[LOOP:0: B:35:0x00ba->B:37:0x00c0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0179  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C1072730due LIZJ(final androidx.fragment.app.Fragment r13, final X.InterfaceC1659530tB6 r14, com.ss.android.ugc.aweme.feed.model.Aweme r15, X.C1072730due r16, int r17, java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.util.FeedCommentDialogParam.LIZJ(androidx.fragment.app.Fragment, X.0tB6, com.ss.android.ugc.aweme.feed.model.Aweme, X.0due, int, java.lang.String, boolean):X.0due");
    }
}
