package com.ss.android.ugc.aweme.interaction.quick.view;

import X.C0XNL;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class FeedStoryCommentBarrageTextView extends DuxTextView {
    public Comment i;
    public VideoItemParams j;
    public final Lazy k;
    public final Lazy l;

    public final CommentService getCommentService() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CommentService) value;
    }

    public final ICommonFeedService getCommonFeedService() {
        return (ICommonFeedService) this.l.getValue();
    }

    public /* synthetic */ FeedStoryCommentBarrageTextView(Context context) {
        this(context, null, 0);
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.q.v.FeedStoryCommentBarrageTextView", "com_ss_android_ugc_aweme_interaction_quick_view_FeedStoryCommentBarrageTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, FeedUiOptAB.LIZ(f));
    }

    public final void LJIJJLI(VideoItemParams videoItemParams, Comment comment) {
        String aid;
        String eventType;
        int pageType;
        Aweme aweme;
        if (comment == null) {
            return;
        }
        this.j = videoItemParams;
        this.i = comment;
        User user = comment.getUser();
        if (user == null) {
            return;
        }
        String text = comment.getText();
        if (text == null) {
            text = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        StringBuilder sb = StringBuilderCache.get();
        String strLIZIZ = UserNameUtils.LIZIZ(user, "");
        if (strLIZIZ.length() > 9) {
            StringBuilder sb2 = StringBuilderCache.get();
            String strSubstring = strLIZIZ.substring(0, 9);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb2.append(strSubstring);
            sb2.append("...");
            strLIZIZ = StringBuilderCache.release(sb2);
        }
        sb.append(strLIZIZ);
        sb.append(": ");
        String strRelease = StringBuilderCache.release(sb);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060096));
        spannableStringBuilder.append((CharSequence) strRelease);
        spannableStringBuilder.setSpan(foregroundColorSpan, 0, spannableStringBuilder.length(), 33);
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        spannableStringBuilder.append((CharSequence) text);
        spannableStringBuilder.setSpan(foregroundColorSpan2, strRelease.length(), spannableStringBuilder.length(), 33);
        setText(spannableStringBuilder);
        EmojiViewHelper.checkEmoji(this);
        Context context = getContext();
        if (context != null) {
            VideoItemParams videoItemParams2 = this.j;
            String cid = null;
            if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            VideoItemParams videoItemParams3 = this.j;
            if (videoItemParams3 != null) {
                eventType = videoItemParams3.getEventType();
            } else {
                eventType = null;
            }
            VideoItemParams videoItemParams4 = this.j;
            if (videoItemParams4 != null) {
                pageType = videoItemParams4.getPageType();
            } else {
                pageType = 0;
            }
            VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid, eventType, pageType, CommentListScene.CHANNEL);
            videoCommentPageParam.setLocatePageType(1);
            videoCommentPageParam.forceRefresh(true);
            videoCommentPageParam.setHideVideoDesc(false);
            Comment comment2 = this.i;
            if (comment2 != null) {
                cid = comment2.getCid();
            }
            videoCommentPageParam.setInsertCids(cid, false, false);
            videoCommentPageParam.setEnterMethod("click_interaction_tag");
            ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS227S0300000_4(this, context, videoCommentPageParam, 20));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedStoryCommentBarrageTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(632));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(366));
        setGravity(3);
        setBackgroundResource(R.drawable.__res_0x7f081dbd);
        setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 283, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setMaxLines(2);
        setTextSize(14.0f);
        setEllipsize(TextUtils.TruncateAt.END);
        setTextSize(0, getTextSize());
    }
}
