package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.C0O3W;
import X.C0VSS;
import X.C1036730cya;
import X.C1037980d0b;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1043750d9u;
import X.C1044550dBC;
import X.C1044620dBJ;
import X.C1047160dFP;
import X.C1054630dRS;
import X.C16EO;
import X.C1741480vJH;
import X.C508560JqF;
import X.InterfaceC1036670cyU;
import X.InterfaceC1039780d3V;
import X.InterfaceC1046730dEi;
import X.InterfaceC1051010dLc;
import X.InterfaceC1051350dMA;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS38S0001000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListLongPressAndShareListener implements InterfaceC1036670cyU, InterfaceC1051010dLc, InterfaceC1039780d3V {
    public final FragmentActivity a;
    public final Fragment b;
    public final InterfaceC1046730dEi c;
    public final C1043750d9u d;
    public final Lazy e;
    public CommentRoot<?> f;
    public VideoCommentPageParam g;
    public final Lazy h;

    public final VideoCommentPageParam LJJIIZ() {
        VideoCommentPageParam videoCommentPageParam = this.g;
        if (videoCommentPageParam == null) {
            return this.d.b.getValue();
        }
        return videoCommentPageParam;
    }

    @Override // X.InterfaceC1036670cyU
    public final void LJ(C1036730cya param) {
        String authorUid;
        String str;
        String enterFrom;
        InterfaceC1051350dMA commentTrackNode;
        CommentListPanelConfig commentListPanelConfig;
        Intrinsics.checkNotNullParameter(param, "param");
        Comment comment = param.LIZ;
        int i = param.LIZIZ;
        CommentVHHelper.LIZIZ(this.b);
        if (comment != null && LJJIIZ() != null) {
            VideoCommentPageParam videoCommentPageParamLJJIIZ = LJJIIZ();
            if (videoCommentPageParamLJJIIZ != null && (commentListPanelConfig = videoCommentPageParamLJJIIZ.getCommentListPanelConfig()) != null && !commentListPanelConfig.isCanItemLongClick()) {
                return;
            }
            VideoCommentPageParam videoCommentPageParamLJJIIZ2 = LJJIIZ();
            if (videoCommentPageParamLJJIIZ2 != null) {
                authorUid = videoCommentPageParamLJJIIZ2.getAuthorUid();
            } else {
                authorUid = null;
            }
            boolean zEquals = TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId());
            boolean zEquals2 = TextUtils.equals(AccountProxyService.userService().getCurUserId(), C1044620dBJ.LJIIIIZZ(comment));
            if (comment.getCommentType() != 304 && comment.getCommentType() != 305 && comment.getCommentType() != 306) {
                str = null;
            } else {
                str = "comment_tree";
            }
            VideoCommentPageParam videoCommentPageParamLJJIIZ3 = LJJIIZ();
            if (videoCommentPageParamLJJIIZ3 != null) {
                enterFrom = videoCommentPageParamLJJIIZ3.getEnterFrom();
            } else {
                enterFrom = null;
            }
            CommentRoot<?> commentRoot = this.f;
            VideoCommentPageParam videoCommentPageParamLJJIIZ4 = LJJIIZ();
            if (videoCommentPageParamLJJIIZ4 != null) {
                commentTrackNode = videoCommentPageParamLJJIIZ4.getCommentTrackNode();
            } else {
                commentTrackNode = null;
            }
            CommentStatisticsPart2.LJII(new C1054630dRS(enterFrom, commentRoot, comment, zEquals, zEquals2, str, "long_press", commentTrackNode));
            if (C1044550dBC.LIZIZ(comment)) {
                return;
            }
            if (!C1047160dFP.LIZ.isDuringPostingAndRetryOrToast(comment, this.a, new ALambdaS549S0200000_24(this, comment, 38))) {
                ((CommentOperationDialogHelper) this.h.getValue()).LIZJ(comment, false, new ALambdaS38S0001000_24(i, 13));
            }
            C1041840d6p.LIZ(new C1041850d6q("cell_longpress", C0O3W.LIZIZ(this.b), this.f, comment, true, 96), null);
        }
    }

    @Override // X.InterfaceC1039780d3V
    public final void LJIIL(Comment comment) {
        String enterFrom;
        boolean zLJ;
        String str;
        CommentVHHelper.LIZIZ(this.b);
        boolean zEquals = TextUtils.equals(AccountProxyService.userService().getCurUserId(), C1044620dBJ.LJIIIIZZ(comment));
        VideoCommentPageParam videoCommentPageParamLJJIIZ = LJJIIZ();
        InterfaceC1051350dMA commentTrackNode = null;
        if (videoCommentPageParamLJJIIZ != null) {
            enterFrom = videoCommentPageParamLJJIIZ.getEnterFrom();
        } else {
            enterFrom = null;
        }
        CommentRoot<?> commentRoot = this.f;
        if (commentRoot != null) {
            zLJ = commentRoot.LJ();
        } else {
            zLJ = false;
        }
        if (comment.getCommentType() != 304 && comment.getCommentType() != 305 && comment.getCommentType() != 306) {
            str = null;
        } else {
            str = "comment_tree";
        }
        VideoCommentPageParam videoCommentPageParamLJJIIZ2 = LJJIIZ();
        if (videoCommentPageParamLJJIIZ2 != null) {
            commentTrackNode = videoCommentPageParamLJJIIZ2.getCommentTrackNode();
        }
        CommentStatisticsPart2.LJII(new C1054630dRS(enterFrom, commentRoot, comment, zLJ, zEquals, str, "click_share_button", commentTrackNode));
        if (!C1044550dBC.LIZIZ(comment) && !C1047160dFP.LIZ.isDuringPostingAndRetryOrToast(comment, this.a, new ALambdaS549S0200000_24(this, comment, 37))) {
            ((CommentOperationDialogHelper) this.h.getValue()).LIZJ(comment, false, AFLambdaS382S0000000_24.get$arr$(62));
        }
    }

    @Override // X.InterfaceC1051010dLc
    public final void LIZJ(Comment comment) {
        Long lValueOf;
        String enterFrom;
        String str;
        VideoCommentPageParam videoCommentPageParamLJJIIZ = LJJIIZ();
        FragmentActivity activity = this.a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        String str2 = null;
        if (comment != null && comment.getEmoji() != null && videoCommentPageParamLJJIIZ != null) {
            if (!AccountProxyService.userService().isLogin()) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                String enterFrom2 = videoCommentPageParamLJJIIZ.getEnterFrom();
                if (enterFrom2 == null) {
                    enterFrom2 = "";
                }
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("group_id", videoCommentPageParamLJJIIZ.getGroupId());
                c0vss.LIZ.putString("log_pb", C16EO.LJIJ(videoCommentPageParamLJJIIZ.getGroupId()));
                AccountProxyService.showLogin(currentActivity, enterFrom2, "like_comment", c0vss.LIZ);
                return;
            }
            Emoji emoji = comment.getEmoji();
            if (emoji == null) {
                return;
            }
            EmojiServiceProxy.get().LJIILLIIL();
            boolean z = !C1741480vJH.LIZ.LJIILIIL(emoji);
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            String strLJFF = EmojiBusinessMobHelper.LJFF(emoji.getEmojiType(), null, null);
            if (!z) {
                DmtToast.makeNeutralToast(activity, R.string.__res_0x7f112ab7).show();
                return;
            }
            UrlModel animateUrl = emoji.getAnimateUrl();
            if (animateUrl == null) {
                return;
            }
            String enterFrom3 = videoCommentPageParamLJJIIZ.getEnterFrom();
            String awemeId = comment.getAwemeId();
            String cid = comment.getCid();
            Emoji emoji2 = comment.getEmoji();
            if (emoji2 != null) {
                lValueOf = Long.valueOf(emoji2.getId());
            } else {
                lValueOf = null;
            }
            EmojiBusinessMobHelper.LJIILIIL(false, enterFrom3, awemeId, cid, "", "", lValueOf, "pop_click", strLJFF, "long_press");
            if (!ABIMEmojiMobOpt.LIZ() || (enterFrom = videoCommentPageParamLJJIIZ.getEnterFrom()) == null) {
                enterFrom = UGCMonitor.EVENT_COMMENT;
            }
            EmojiServiceProxy.get().LJIILLIIL();
            C1741480vJH c1741480vJH = C1741480vJH.LIZ;
            long id = emoji.getId();
            String uri = animateUrl.getUri();
            List<String> urlList = animateUrl.getUrlList();
            if (urlList != null) {
                str2 = urlList.get(0);
            }
            long resourcesId = emoji.getResourcesId();
            int stickerType = emoji.getStickerType();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("emoji_type", strLJFF);
            if (ABIMEmojiMobOpt.LIZ()) {
                str = "long_press_comment_emoji";
            } else {
                str = "long_press";
            }
            linkedHashMap.put("enter_method", str);
            String singleHeyCanId = emoji.getSingleHeyCanId();
            if (singleHeyCanId == null) {
                singleHeyCanId = String.valueOf(emoji.getId());
            }
            linkedHashMap.put("emoji_id", singleHeyCanId);
            linkedHashMap.put("emoji_set_id", String.valueOf(emoji.getResourcesId()));
            linkedHashMap.put("emoji_source", "comment_sticker");
            linkedHashMap.put("sticker_info_source", "comment_sticker");
            c1741480vJH.LJ(stickerType, id, resourcesId, uri, str2, enterFrom, linkedHashMap, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommentListLongPressAndShareListener(FragmentActivity activity, Fragment fragment, InterfaceC1046730dEi interfaceC1046730dEi) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = fragment;
        this.c = interfaceC1046730dEi;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.d = c1043750d9uLIZIZ;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 389));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 388));
        activity = fragment != 0 ? fragment : activity;
        c1043750d9uLIZIZ.a.observe(activity, new C508560JqF(new ALambdaS908S0100000_24(this, 296)));
        c1043750d9uLIZIZ.b.observe(activity, new C508560JqF(new ALambdaS908S0100000_24(this, 297)));
    }
}
