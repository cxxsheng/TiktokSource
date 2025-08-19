package com.ss.android.ugc.aweme.forward.comment.longpress.item;

import X.C1035760cx1;
import X.C1044620dBJ;
import X.C1067330dlw;
import X.C1093580eSH;
import X.C763260Tq5;
import X.C817760Vvn;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS437S0000000_24;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ForwardCommentAsStoryHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(155));

    public static void LIZ(Map map, Aweme originAweme, Comment originComment) {
        String uid;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(originAweme, "originAweme");
        Intrinsics.checkNotNullParameter(originComment, "originComment");
        map.put("share_to_story_enter_method", "comment_share");
        map.put("is_share_from_comment", ProfileManager.VERSION);
        String cid = originComment.getCid();
        String str = "";
        if (cid == null) {
            cid = "";
        }
        map.put("comment_id", cid);
        map.put("share_comment_type", C1035760cx1.LIZ(originComment));
        map.put("comment_like_cnt", String.valueOf(originComment.getDiggCount()));
        User user = originComment.getUser();
        if (user != null && (uid = user.getUid()) != null) {
            str = uid;
        }
        map.put("share_comment_to_user_id", str);
        map.put("is_user_comment", String.valueOf(C1044620dBJ.LJJIFFI(originComment)));
    }

    public static void LIZIZ(Context context, Comment comment, Aweme aweme, String str, Map map) {
        String nickname;
        String strRelease;
        String str2;
        UrlModel cover;
        List<String> urlList;
        String str3 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(comment, "comment");
        if (aweme == null) {
            return;
        }
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
        C763260Tq5 c763260Tq5 = new C763260Tq5();
        boolean z = false;
        if (C1044620dBJ.LJJII(comment)) {
            strRelease = comment.getText();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            User user = comment.getUser();
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f110978);
            Intrinsics.checkNotNull(strLJFF);
            Object[] objArr = new Object[1];
            if (user == null || (nickname = user.getNickname()) == null) {
                nickname = "";
            }
            objArr[0] = nickname;
            String str4 = String.format(strLJFF, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            sb.append(str4);
            sb.append(comment.getText());
            strRelease = StringBuilderCache.release(sb);
        }
        c763260Tq5.LIZLLL = strRelease;
        Video video = aweme.getVideo();
        if (video != null && (cover = video.getCover()) != null && (urlList = cover.getUrlList()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        } else {
            str2 = null;
        }
        c763260Tq5.LJIIJ = str2;
        c763260Tq5.LJIIJJI = false;
        Pair[] pairArr = new Pair[1];
        if (str3 == null) {
            str3 = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str3);
        c763260Tq5.LJIIL = MapsKt__MapsKt.hashMapOf(pairArr);
        c763260Tq5.LJFF = C1093580eSH.LIZIZ.LIZJ().LJFF();
        c763260Tq5.LJIILLIIL = false;
        c763260Tq5.LJIIZILJ = "转发评论不支持编辑";
        c763260Tq5.LJIJ = true;
        c763260Tq5.LJII = new ALambdaS90S0400000_12(context, (Context) aweme, (Aweme) comment, (Comment) map, (Map<String, String>) 2);
        if (C1067330dlw.LIZ(comment) != null) {
            z = true;
        }
        c763260Tq5.LJIILIIL = z;
        iToolsExternalBusinessServiceLJJJJZI.LJIIIIZZ(context, c763260Tq5, AFLambdaS437S0000000_24.get$arr$(12));
    }
}
