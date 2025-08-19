package com.ss.android.ugc.aweme.interaction.quick.view;

import X.C0XNL;
import X.C1044620dBJ;
import X.C1748690vUu;
import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class FeedStoryCommentListTextView extends DuxTextView {
    public Comment i;
    public final SpannableStringBuilder j;
    public VideoItemParams k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10955m;

    public final CommentService getCommentService() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CommentService) value;
    }

    public final ICommonFeedService getCommonFeedService() {
        return (ICommonFeedService) this.f10955m.getValue();
    }

    public /* synthetic */ FeedStoryCommentListTextView(Context context) {
        this(context, null, 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        getPaint().setShadowLayer(2.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000"));
        super.onDraw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.q.v.FeedStoryCommentListTextView", "com_ss_android_ugc_aweme_interaction_quick_view_FeedStoryCommentListTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final SpannableString LJIL(User user) {
        String strLIZIZ = UserNameUtils.LIZIZ(user, "");
        if (strLIZIZ.length() > 9) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = strLIZIZ.substring(0, 9);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            strLIZIZ = StringBuilderCache.release(sb);
        }
        SpannableString spannableString = new SpannableString(strLIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060096)), 0, spannableString.length(), 17);
        return spannableString;
    }

    private final void setComment(Comment comment) {
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        String text = comment.getText();
        String str = "";
        if (text == null) {
            text = "";
        }
        String strLLJILJILJ = commentServiceLLLL.LLJILJILJ(comment, text);
        if (C1748690vUu.LIZIZ(comment.getImageList())) {
            comment.setText("[查看图片]");
        } else if (comment.getEmoji() != null) {
            comment.setText("[查看表情]");
        }
        String text2 = comment.getText();
        if ((text2 != null && text2.length() != 0) || !C1044620dBJ.LJJI(comment)) {
            str = strLLJILJILJ;
        }
        if (!TextUtils.isEmpty(str)) {
            new SpannableString(str);
            setVisibility(0);
        } else {
            setVisibility(8);
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse);
        SpannableString spannableString = new SpannableString(comment.getText());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), 0, spannableString.length(), 33);
        this.j.append((CharSequence) spannableString);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedStoryCommentListTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new SpannableStringBuilder();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(633));
        this.f10955m = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(367));
        setGravity(8388611);
        setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 283, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setMaxLines(2);
        setTextSize(14.0f);
        setEllipsize(TextUtils.TruncateAt.END);
        setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setTextSize(0, getTextSize());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        float f = 2;
        layoutParams.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(com.ss.android.ugc.aweme.feed.model.VideoItemParams r9, com.ss.android.ugc.aweme.comment.model.Comment r10, java.util.List<com.ss.android.ugc.aweme.comment.model.Comment> r11) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.quick.view.FeedStoryCommentListTextView.LJIJJLI(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.comment.model.Comment, java.util.List):void");
    }
}
