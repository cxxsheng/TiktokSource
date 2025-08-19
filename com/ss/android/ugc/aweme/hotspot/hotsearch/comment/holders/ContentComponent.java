package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders;

import X.C1CNW;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.text.StaticLayout;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.comment.util.NoticeCommentHelperServiceImpl;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedLongDescAnimator;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RtlHelperKt;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ContentComponent {
    public final View LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Function2<String, HashMap<String, String>, Unit> LIZLLL;
    public CommentTextView LJ;
    public Aweme LJFF;
    public Comment LJI;

    public final void LIZIZ() {
        Comment comment = this.LJI;
        if (comment == null) {
            return;
        }
        if (this.LJ != null) {
            CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
            if (commentViewHolderParam != null) {
                commentViewHolderParam.setFolded(Boolean.TRUE);
                commentViewHolderParam.setOnSpanClick(new ALambdaS855S0100000_24(this, 611));
            }
            LJ(comment);
        }
        Function2<String, HashMap<String, String>, Unit> function2 = this.LIZLLL;
        if (function2 != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put("click_target", "click_comment_hide");
            function2.invoke("hotspot_discussion_item_click", map);
        }
    }

    public final int LIZJ() {
        int screenWidth;
        int iDp2px;
        if (this.LIZJ) {
            screenWidth = UIUtils.getScreenWidth(this.LIZ.getContext()) - DuxUnitExtensionKt.dp2px(72);
            iDp2px = DuxUnitExtensionKt.dp2px(16);
        } else {
            screenWidth = UIUtils.getScreenWidth(this.LIZ.getContext()) - DuxUnitExtensionKt.dp2px(44);
            iDp2px = DuxUnitExtensionKt.dp2px(16);
        }
        return screenWidth - (iDp2px * 2);
    }

    public final void LIZ() {
        Object obj;
        Comment comment = this.LJI;
        if (comment == null) {
            return;
        }
        final CommentTextView commentTextView = this.LJ;
        if (commentTextView != null) {
            int height = commentTextView.getHeight();
            CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
            if (commentViewHolderParam != null) {
                commentViewHolderParam.setFolded(Boolean.FALSE);
                commentViewHolderParam.setOnSpanClick(new ALambdaS855S0100000_24(this, 610));
            }
            LJ(comment);
            StaticLayout staticLayoutLIZ = C1CNW.LIZ(comment, commentTextView, NoticeCommentHelperServiceImpl.LIZIZ().getDisplayText(comment, false), LIZJ());
            if (staticLayoutLIZ != null) {
                int height2 = staticLayoutLIZ.getHeight();
                FeedLongDescAnimator feedLongDescAnimator = FeedLongDescAnimator.INSTANCE;
                Lazy lazy = CommentFoldAnimationUtil.LIZ;
                AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0d3F
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        commentTextView.setClickable(true);
                        TimonTransmit.android_animation_Animator_removeListener(animation, this);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        commentTextView.setClickable(false);
                    }
                };
                if (height == height2) {
                    Object value = CommentFoldAnimationUtil.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-emptyAnimator>(...)");
                    obj = value;
                } else {
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, height2);
                    valueAnimatorOfInt.setDuration(300L);
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(commentTextView, 102));
                    if (valueAnimatorOfInt.isRunning()) {
                        valueAnimatorOfInt.cancel();
                    }
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, animatorListenerAdapter);
                    obj = valueAnimatorOfInt;
                }
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(obj);
                feedLongDescAnimator.getClass();
                FeedLongDescAnimator.LIZ(listListOf, null);
            }
        }
        Function2<String, HashMap<String, String>, Unit> function2 = this.LIZLLL;
        if (function2 != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put("click_target", "click_comment_expand");
            function2.invoke("hotspot_discussion_item_click", map);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.comment.model.Comment r19) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.ContentComponent.LJ(com.ss.android.ugc.aweme.comment.model.Comment):void");
    }

    public final void LIZLLL(Aweme aweme, Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        User user = comment.getUser();
        if (user != null && user.isAdFake() && aweme != null) {
            aweme.getAuthor();
        }
        this.LJFF = aweme;
        this.LJI = comment;
        LJ(comment);
    }

    public ContentComponent(View itemView, boolean z, boolean z2, Function2 function2, int i) {
        z = (i & 2) != 0 ? false : z;
        z2 = (i & 4) != 0 ? false : z2;
        function2 = (i & 8) != 0 ? null : function2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = function2;
        CommentTextView commentTextView = (CommentTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kt9);
        this.LJ = commentTextView;
        if (commentTextView != null) {
            commentTextView.setTextSize(1, LargeFontModeService.LIZ().getSpecialDipSize(15.0f, UGCMonitor.EVENT_COMMENT));
        }
        CommentTextView commentTextView2 = this.LJ;
        if (commentTextView2 != null) {
            commentTextView2.setSpanSize(LargeFontModeService.LIZ().getSpecialPxSize(15.0f, UGCMonitor.EVENT_COMMENT));
        }
        CommentTextView commentTextView3 = this.LJ;
        if (commentTextView3 != null) {
            RtlHelperKt.adjustRtlInList(commentTextView3);
        }
        CommentTextView commentTextView4 = this.LJ;
        if (commentTextView4 != null) {
            commentTextView4.setBreakStrategy(0);
        }
    }
}
