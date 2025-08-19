package com.ss.android.ugc.aweme.comment.sticker.view;

import X.C0XNL;
import X.C418520GMl;
import X.C742990SyU;
import X.InterfaceC743140Syj;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CommentStickerNewViewV1 extends CommentStickerView {
    public final Lazy n;

    private final DmtTextView getVideoFromTv() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    @Override // com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView
    public final void LJIIJJI() {
        InterfaceC743140Syj viewListener = getViewListener();
        if (viewListener != null) {
            viewListener.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView
    public final void LJIIIZ() {
        String commentMsg;
        super.LJIIIZ();
        CommentVideoModel model = getModel();
        if (model != null) {
            commentMsg = model.getCommentMsg();
        } else {
            commentMsg = null;
        }
        if (TextUtils.isEmpty(commentMsg)) {
            LJIIJJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView
    public final void LJIIJ(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d370d, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        setRoot(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        setVisibility(4);
    }

    @Override // com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView
    public void setCommentMsg(String str) {
        if (TextUtils.isEmpty(str)) {
            getCommentTextView().setVisibility(8);
        }
        super.setCommentMsg(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentStickerNewViewV1(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 138));
    }

    @Override // com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.st.v.com306", "com_ss_android_ugc_aweme_comment_sticker_view_CommentStickerNewViewV1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setVideoFrom(String str) {
        try {
            String string = getContext().getString(R.string.__res_0x7f1116a7, str);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            final Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f08318d);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iDip2Px = (int) UIUtils.dip2Px(context, 12.0f);
            drawable.setBounds(0, 0, iDip2Px, iDip2Px);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            final int iDip2Px2 = (int) UIUtils.dip2Px(context2, 2.0f);
            Intrinsics.checkNotNull(drawable);
            ImageSpan imageSpan = new ImageSpan(drawable, iDip2Px2) { // from class: X.08b8
                public final int a;
                public final int b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(drawable);
                    Intrinsics.checkNotNullParameter(drawable, "drawable");
                    this.a = iDip2Px2;
                    this.b = 0;
                }

                @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    Intrinsics.checkNotNullParameter(text, "text");
                    return this.a + super.getSize(paint, text, i, i2, fontMetricsInt) + this.b;
                }

                @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    Drawable drawable2 = getDrawable();
                    Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                    int i6 = ((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable2.getBounds().bottom / 2);
                    canvas.save();
                    canvas.translate(f + this.a, i6);
                    drawable2.draw(canvas);
                    canvas.restore();
                }
            };
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("▶");
            Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
            Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(string);
            Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
            while (matcher.find()) {
                spannableStringBuilder.setSpan(imageSpan, matcher.start(), matcher.end(), 33);
            }
            getVideoFromTv().setText(spannableStringBuilder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.st.v.com306", "sevif", "java/lang/Throwable", ProfileManager.VERSION);
            getVideoFromTv().setText(str);
            ToolsLogUtil.e(C418520GMl.LIZIZ, "setVideoFrom error", th);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentStickerNewViewV1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 138));
    }

    @Override // com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView, X.InterfaceC742960SyR
    public final void LIZLLL(CommentVideoModel commentVideoModel, C742990SyU c742990SyU) {
        UrlModel userAvatar;
        String commentMsg;
        Emoji emoji;
        String userName;
        setModel(commentVideoModel);
        setViewListener(c742990SyU);
        CommentVideoModel model = getModel();
        String title = null;
        if (model != null) {
            userAvatar = model.getUserAvatar();
        } else {
            userAvatar = null;
        }
        setAvatarImage(userAvatar);
        CommentVideoModel model2 = getModel();
        if (model2 != null) {
            commentMsg = model2.getCommentMsg();
        } else {
            commentMsg = null;
        }
        setCommentMsg(commentMsg);
        CommentVideoModel model3 = getModel();
        if (model3 != null) {
            emoji = model3.getEmoji();
        } else {
            emoji = null;
        }
        LJIIL(emoji, true);
        CommentVideoModel model4 = getModel();
        if (model4 != null) {
            userName = model4.getUserName();
        } else {
            userName = null;
        }
        setAuthorName(userName);
        CommentVideoModel model5 = getModel();
        if (model5 != null) {
            title = model5.getTitle();
        }
        setVideoFrom(title);
        LJIIIZ();
    }
}
