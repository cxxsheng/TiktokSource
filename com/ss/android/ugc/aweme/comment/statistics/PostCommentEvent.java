package com.ss.android.ugc.aweme.comment.statistics;

import X.C1027220cjF;
import X.C1044620dBJ;
import X.C1052020dNF;
import X.C1053220dPB;
import X.C1054430dR8;
import X.C1667410tNo;
import X.C16EO;
import X.C381700Er7;
import X.InterfaceC1051350dMA;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.event.mob.PoiMobParamsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CommerceLabelStruct;
import com.ss.ugc.aweme.DcmInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PostCommentEvent extends CommonMetricsEvent<PostCommentEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public Long LJJJZ;
    public String LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public int LJJLIIIJILLIZJL;
    public boolean LJJLIIIJJI;
    public CommentRoot<?> LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public boolean LJJLIIJ;
    public String LJJLIL;
    public int LJJLJ;
    public int LJJLJLI;
    public C1054430dR8 LJJLL;
    public String LJJZ;
    public String LJJZZI;
    public String LJJZZIII;
    public int LJL;
    public String LJLI;
    public int LJLIIIL;
    public int LJLIIL;
    public String LJLIL;
    public String LJLILLLLZI;
    public String LJLJI;
    public String LJLJJI;
    public String LJLJJL;
    public int LJLJJLL;
    public String LJLJL;
    public String LJLJLJ;
    public Integer LJLJLLL;
    public String LJLL;
    public int LJLLI;
    public String LJLLILLLL;
    public String LJLLJ;
    public int LJLLL;
    public String LJLLLL;
    public long LJLLLLLL;
    public int LJLZ;
    public String LJZ;
    public PasteEditMethod LJZI;
    public int LJZL;
    public String LL;
    public boolean LLD;
    public String LLF;
    public final String LLFF;
    public String LLFFF;
    public DcmInfo LLFII;
    public InterfaceC1051350dMA LLFZ;
    public String LLI;
    public String LLIFFJFJJ;
    public String LLII;
    public String LLIIII;
    public String LLIIIILZ;
    public String LLIIIJ;
    public String LLIIIL;

    @Override // X.AbstractC20793016Ib
    public final void LJIJ() {
        super.LJIJ();
        C1053220dPB.LIZIZ(this, this.LLFZ, SupportedCmtTrackChainEvents.POST_COMMENT);
    }

    public PostCommentEvent() {
        super("post_comment");
        this.LJFF = PoiMobParamsService.LIZJ().LIZ("video_comment");
        this.LJII = true;
        this.LJJLJ = 1;
        this.LJLIL = "";
        this.LJLLLLLL = -1L;
        this.LJLZ = -1;
        this.LJZI = PasteEditMethod.NON_PASTE;
        this.LJZL = -1;
        this.LLF = "";
        this.LLFF = "";
        this.LLFFF = "";
        this.LLI = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    @Override // X.AbstractC20793016Ib
    public final void LJIJI() {
        ?? EmptyList;
        String str;
        String event = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(event, "event");
        Map<String, String> map = this.LJIILIIL;
        Intrinsics.checkNotNullExpressionValue(map, "getParams(...)");
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("enter_from");
        if (listMutableListOf != null) {
            EmptyList = new ArrayList();
            for (Object obj : listMutableListOf) {
                HashMap map2 = (HashMap) map;
                if (map2.get(obj) != null) {
                    Object obj2 = map2.get(obj);
                    if (!(obj2 instanceof String) || (str = (String) obj2) == null || str.length() != 0) {
                    }
                }
                EmptyList.add(obj);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!EmptyList.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("埋点：");
            sb.append(event);
            sb.append(", 未上报必传参数 ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(EmptyList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            sb.append("，\n请联系（冯帆 fengfan.forfun@bytedance.com）反馈问题");
            StringBuilderCache.release(sb);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x02e9  */
    @Override // X.AbstractC20793016Ib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1829
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.statistics.PostCommentEvent.LJIIJJI():void");
    }

    public final void LJJJJL(boolean z) {
        String str;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        this.LJLLLL = str;
    }

    public static boolean LJJJJIZL(Aweme aweme) {
        String uid;
        User author;
        if (aweme == null || !aweme.isFamiliar()) {
            C381700Er7 c381700Er7 = C381700Er7.LIZIZ;
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            if (!c381700Er7.LJIIJ(uid)) {
                return false;
            }
        }
        return true;
    }

    public final void LJJJJJ(Comment comment) {
        int followStatus;
        String replyId;
        if (comment == null) {
            return;
        }
        this.LJJJLIIL = comment.getCid();
        User user = comment.getUser();
        if (user == null) {
            return;
        }
        if (comment.getServiceId() != 1201) {
            this.LJLIL = user.getUid();
        }
        if (user.getFollowStatus() == 0 && user.getFollowerStatus() == 1) {
            followStatus = 3;
        } else {
            followStatus = user.getFollowStatus();
        }
        this.LJLIIL = followStatus;
        this.LLIIIILZ = comment.getSortLogId();
        if (C1044620dBJ.LJIIJ(comment) == "original") {
            replyId = comment.getCid();
        } else {
            replyId = comment.getReplyId();
        }
        this.LLIIIJ = replyId;
        this.LLIIIL = comment.getCid();
    }

    public final void LJJJJJL(CommentRoot commentRoot) {
        boolean z;
        String str;
        String str2;
        User userLIZIZ;
        User userLIZIZ2;
        int followStatus;
        User userLIZIZ3;
        String str3;
        String str4;
        String str5;
        String str6;
        if (commentRoot != null && C1052020dNF.LJIILJJIL(commentRoot)) {
            z = true;
        } else {
            z = false;
        }
        String uid = null;
        if (z && C1052020dNF.LIZIZ(commentRoot) != null) {
            Aweme aweme = C1052020dNF.LIZIZ(commentRoot);
            Intrinsics.checkNotNull(aweme);
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            LJIJJLI(aweme);
            aweme.getAid();
            this.LJJLIIIJLLLLLLLZ = C16EO.LJIIJ(aweme);
            this.LJJLIL = C16EO.LJIIIIZZ(aweme);
            this.LJJZ = aweme.getRepostFromGroupId();
            this.LJJZZI = aweme.getRepostFromUserId();
            MixStruct mixInfo = aweme.getMixInfo();
            if (mixInfo != null) {
                str3 = mixInfo.mixId;
            } else {
                str3 = null;
            }
            this.LJJZZIII = str3;
            String str7 = "";
            this.LJLJJI = "";
            this.LJJI = C16EO.LJJIII(aweme);
            this.LJJIFFI = C16EO.LJJIIJZLJL(aweme);
            this.LJJII = aweme.getFolderId();
            if (aweme.isStory()) {
                if (aweme.getAwemeType() == 0) {
                    str6 = "fast_video";
                } else {
                    str6 = "fast_photo";
                }
                this.LJJIII = str6;
            }
            if (C1667410tNo.LIZLLL(aweme)) {
                if (!TextUtils.isEmpty(C1667410tNo.LIZIZ(aweme))) {
                    this.LJLLJ = C1667410tNo.LIZIZ(aweme);
                }
                this.LJLLILLLL = "trailer_prop_like";
            }
            if (LJJJJIZL(aweme)) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            this.LLF = str4;
            CommerceLabelStruct ecomFriendBoughtLabel = aweme.getEcomFriendBoughtLabel();
            if (ecomFriendBoughtLabel != null && (str5 = ecomFriendBoughtLabel.labelText) != null) {
                str7 = str5;
            }
            this.LLI = str7;
            this.LLIFFJFJJ = C1027220cjF.LIZIZ().getShareEventDataService().LJII(aweme);
            this.LLII = C1027220cjF.LIZIZ().getShareEventDataService().LJIIJJI(aweme);
        }
        this.LJJLIIIJJIZ = commentRoot;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        this.LJJIIJZLJL = str;
        if (commentRoot != null && (userLIZIZ3 = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ3.getUid();
        }
        this.LJJJJZI = uid;
        if (commentRoot != null && (userLIZIZ2 = commentRoot.LIZIZ()) != null && (followStatus = userLIZIZ2.getFollowStatus()) != 0 && followStatus != 4) {
            str2 = "follow";
        } else {
            str2 = "unfollow";
        }
        this.LJLI = str2;
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            this.LJLIIIL = userLIZIZ.getFollowStatus();
        }
    }
}
