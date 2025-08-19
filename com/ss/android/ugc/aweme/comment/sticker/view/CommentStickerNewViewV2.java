package com.ss.android.ugc.aweme.comment.sticker.view;

import X.C0XNL;
import X.C742990SyU;
import X.InterfaceC743140Syj;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class CommentStickerNewViewV2 extends CommentStickerView {
    public final int n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;

    @Override // com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView
    public int getMReplyTextId() {
        return this.n;
    }

    private final DmtTextView getCommentEmojiText() {
        Object value = this.q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final SmartImageView getCoverView() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    @Override // com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView
    public final void LJIIJJI() {
        InterfaceC743140Syj viewListener = getViewListener();
        if (viewListener != null) {
            viewListener.LIZ();
        }
    }

    public final LottieAnimationView getLoadingView() {
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LottieAnimationView) value;
    }

    @Override // com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView
    public final void LJIIIZ() {
        String commentMsg;
        CommentVideoModel model;
        CommentVideoModel model2;
        super.LJIIIZ();
        CommentVideoModel model3 = getModel();
        String title = null;
        if (model3 != null) {
            commentMsg = model3.getCommentMsg();
        } else {
            commentMsg = null;
        }
        if (!TextUtils.isEmpty(commentMsg) || (model2 = getModel()) == null || !model2.isCommentType()) {
            CommentVideoModel model4 = getModel();
            if (model4 != null) {
                title = model4.getTitle();
            }
            if (!TextUtils.isEmpty(title) || (model = getModel()) == null || !model.isVideoReply()) {
                return;
            }
        }
        LJIIJJI();
    }

    private final void setCoverView(UrlModel urlModel) {
        TimonTransmit.android_view_View_post(getLoadingView(), new Runnable() { // from class: X.1FJR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getLoadingView().playAnimation();
            }
        });
        if (urlModel != null) {
            AVFrescoHelper.bindImage(getCoverView(), urlModel);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView
    public final void LJIIJ(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d370e, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        setRoot(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        setVisibility(4);
    }

    private final void setTitle(String str) {
        CommentVideoModel model = getModel();
        if (model != null && !model.isVideoReply()) {
            return;
        }
        CommentVideoModel model2 = getModel();
        if (model2 != null && model2.isVideoReply() && TextUtils.isEmpty(str)) {
            getCommentTextView().setVisibility(8);
        }
        super.setCommentMsg(str);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.st.v.CommentStickerNewViewV2", "com_ss_android_ugc_aweme_comment_sticker_view_CommentStickerNewViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentStickerNewViewV2(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = R.string.__res_0x7f1175fa;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 140));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 141));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 139));
    }

    @Override // com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView
    public void setAuthorName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        CommentVideoModel model = getModel();
        if (model != null && model.isCommentType()) {
            Intrinsics.checkNotNull(str);
            if (str.length() >= 3) {
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = str.substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("...");
                str = StringBuilderCache.release(sb);
            }
            getReplyTextView().setText(getContext().getResources().getString(getMReplyTextId(), str));
            return;
        }
        getReplyTextView().setText(str);
    }

    @Override // com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView
    public void setCommentMsg(String str) {
        Emoji emoji;
        CommentVideoModel model = getModel();
        if (model != null && model.isCommentType() && TextUtils.isEmpty(str)) {
            getCommentTextView().setVisibility(8);
        }
        CommentVideoModel model2 = getModel();
        if (model2 != null && (emoji = model2.getEmoji()) != null && emoji.getAnimateUrl() != null) {
            getCommentTextView().setMaxLines(1);
            getCommentEmojiText().setVisibility(0);
        }
        super.setCommentMsg(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentStickerNewViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = R.string.__res_0x7f1175fa;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 140));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 141));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 139));
    }

    @Override // com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView, X.InterfaceC742960SyR
    public final void LIZLLL(CommentVideoModel commentVideoModel, C742990SyU c742990SyU) {
        UrlModel userAvatar;
        String commentMsg;
        String userName;
        UrlModel coverImage;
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
            userName = model3.getUserName();
        } else {
            userName = null;
        }
        setAuthorName(userName);
        CommentVideoModel model4 = getModel();
        if (model4 != null) {
            coverImage = model4.getCoverImage();
        } else {
            coverImage = null;
        }
        setCoverView(coverImage);
        CommentVideoModel model5 = getModel();
        if (model5 != null) {
            title = model5.getTitle();
        }
        setTitle(title);
        LJIIIZ();
    }
}
