package com.ss.android.ugc.aweme.sticker.reply.comment;

import X.AbstractC1680430tio;
import X.C0XNL;
import X.C1043940dAD;
import X.C1338990kq6;
import X.C1665620tKv;
import X.C1666480tMJ;
import X.InterfaceC1665500tKj;
import X.InterfaceC1666970tN6;
import X.ViewTreeObserverOnGlobalLayoutListenerC1680420tin;
import Y.ACListenerS20S0400000_33;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.reply.comment.ConsumeCommentStickerOldView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ReplyToCommentStruct;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS5S0402000_28;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class ConsumeCommentStickerOldView extends LinearLayout implements InterfaceC1665500tKj {
    public LinearLayout a;
    public boolean b;
    public ReplyToCommentStruct c;
    public InteractStickerStruct d;
    public C1666480tMJ e;
    public final int f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void T9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void X9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        return null;
    }

    @Override // X.InterfaceC1665500tKj
    public final void aa(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        C1338990kq6.LIZIZ(this);
    }

    public final int getMReplyTextId() {
        return this.f;
    }

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final SmartCircleImageView getAvatarView() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartCircleImageView) value;
    }

    private final SimpleDraweeView getCommentEmojiView() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    private final LinearLayout getTextLayout() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final DmtTextView getCommentTextView() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView getReplyTextView() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final LinearLayout getRoot() {
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("root");
        return null;
    }

    public final void LIZIZ() {
        int width = getTextLayout().getWidth();
        int width2 = getRoot().getWidth() - getTextLayout().getWidth();
        if (getCommentTextView().getWidth() < width && getReplyTextView().getWidth() < width && !this.b) {
            getLayoutParams().width = width2 + Math.max(getCommentTextView().getWidth(), getReplyTextView().getWidth());
            this.b = true;
            requestLayout();
            return;
        }
        if (getCommentTextView().getLineCount() <= 4) {
            LIZ(new AbstractC1680430tio() { // from class: X.0tip
            });
        } else if (getCommentTextView().getLineCount() <= 6) {
            LIZ(new AbstractC1680430tio() { // from class: X.0tiq
            });
        } else {
            LIZ(new AbstractC1680430tio() { // from class: X.0tir
            });
        }
        getCommentTextView().setMaxLines(8);
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    @Override // X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public final void setRoot(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.a = linearLayout;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1043940dAD comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        if (comment.LIZ == 1) {
            getRoot().setVisibility(8);
        } else {
            getRoot().setVisibility(0);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.rep5.com4.ConsumeCommentStickerOldView", "com_ss_android_ugc_aweme_sticker_reply_comment_ConsumeCommentStickerOldView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAuthorName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getReplyTextView().setText(getContext().getResources().getString(this.f, str));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsumeCommentStickerOldView(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = R.string.__res_0x7f1175f9;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1026));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1028));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1029));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1030));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1027));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0a8b, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        setRoot((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        setBackgroundResource(R.drawable.__res_0x7f081098);
        setOrientation(0);
    }

    public final void LIZJ(UrlModel urlModel) {
        List<String> urlList;
        String str;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && !urlList.isEmpty()) {
            getCommentEmojiView().setVisibility(0);
            List<String> urlList2 = urlModel.getUrlList();
            if (urlList2 != null) {
                str = urlList2.get(0);
            } else {
                str = null;
            }
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.ARGB_8888);
            imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
            imageDecodeOptionsBuilder.setDecodeAllFrames(false);
            imageDecodeOptionsBuilder.setForceStaticImage(true);
            ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(getCommentEmojiView().getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(new ImageRequest[]{imageRequestBuild});
            getCommentEmojiView().setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            return;
        }
        getCommentEmojiView().setVisibility(8);
    }

    public final void setReplyToCommentData(ReplyToCommentStruct replyToCommentStruct) {
        this.c = replyToCommentStruct;
        if (replyToCommentStruct != null) {
            FrescoHelper.LIZJ(getAvatarView(), replyToCommentStruct.commentAuthorAvatar);
            setAuthorName(replyToCommentStruct.commentAuthorNickname);
            if (replyToCommentStruct.commentDeleted) {
                DmtTextView commentTextView = getCommentTextView();
                String str = replyToCommentStruct.commentText;
                if (str == null) {
                    str = "此评论已被删除";
                }
                commentTextView.setText(str);
            } else {
                getCommentTextView().setText(replyToCommentStruct.commentText);
            }
            IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
            if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null && iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getUiService() != null) {
                EmojiViewHelper.checkEmoji(getCommentTextView());
            }
            setImportantForAccessibility(1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getResources().getString(R.string.__res_0x7f110128));
            sb.append(replyToCommentStruct.commentText);
            setContentDescription(StringBuilderCache.release(sb));
            LIZJ(replyToCommentStruct.commentSticker);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC1680420tin(this));
        }
    }

    public final void setReplyToCommentDataWithoutSetSize(ReplyToCommentStruct replyToCommentStruct) {
        setVisibility(4);
        this.c = replyToCommentStruct;
        if (replyToCommentStruct != null) {
            FrescoHelper.LIZJ(getAvatarView(), replyToCommentStruct.commentAuthorAvatar);
            setAuthorName(replyToCommentStruct.commentAuthorNickname);
            if (replyToCommentStruct.commentDeleted) {
                DmtTextView commentTextView = getCommentTextView();
                String str = replyToCommentStruct.commentText;
                if (str == null) {
                    str = "此评论已被删除";
                }
                commentTextView.setText(str);
            } else {
                getCommentTextView().setText(replyToCommentStruct.commentText);
            }
            IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
            if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null && iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getUiService() != null) {
                EmojiViewHelper.checkEmoji(getCommentTextView());
            }
            setImportantForAccessibility(1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getResources().getString(R.string.__res_0x7f110128));
            sb.append(replyToCommentStruct.commentText);
            setContentDescription(StringBuilderCache.release(sb));
            LIZJ(replyToCommentStruct.commentSticker);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC1680420tin(this));
        }
    }

    public final void LIZ(AbstractC1680430tio abstractC1680430tio) {
        int i;
        int fontMetricsInt;
        getReplyTextView().setTextSize(0, UIUtils.dip2Px(getContext(), abstractC1680430tio.LIZ));
        getCommentTextView().setTextSize(0, UIUtils.dip2Px(getContext(), abstractC1680430tio.LIZIZ));
        DmtTextView commentTextView = getCommentTextView();
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), abstractC1680430tio.LIZJ);
        UrlModel urlModel = null;
        if (commentTextView != null && commentTextView.getPaint() != null && iDip2Px != (fontMetricsInt = commentTextView.getPaint().getFontMetricsInt(null))) {
            commentTextView.setLineSpacing(iDip2Px - fontMetricsInt, 1.0f);
        }
        ReplyToCommentStruct replyToCommentStruct = this.c;
        if (replyToCommentStruct != null && replyToCommentStruct.commentSticker != null) {
            ViewGroup.LayoutParams layoutParams = getCommentEmojiView().getLayoutParams();
            ReplyToCommentStruct replyToCommentStruct2 = this.c;
            if (replyToCommentStruct2 != null) {
                urlModel = replyToCommentStruct2.commentSticker;
            }
            Intrinsics.checkNotNull(urlModel);
            float fDip2Px = UIUtils.dip2Px(getContext(), abstractC1680430tio.LIZLLL);
            Integer width = urlModel.getWidth();
            Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
            int iIntValue = width.intValue();
            Integer height = urlModel.getHeight();
            Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
            int iIntValue2 = height.intValue();
            if (iIntValue == 0 || iIntValue2 == 0) {
                Integer width2 = urlModel.getWidth();
                Intrinsics.checkNotNullExpressionValue(width2, "getWidth(...)");
                iIntValue = width2.intValue();
                Integer height2 = urlModel.getHeight();
                Intrinsics.checkNotNullExpressionValue(height2, "getHeight(...)");
                iIntValue2 = height2.intValue();
            }
            int i2 = (int) fDip2Px;
            if (iIntValue > 0 && iIntValue2 > 0) {
                i = (int) ((iIntValue * fDip2Px) / iIntValue2);
            } else {
                i = i2;
            }
            Pair pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
            int iIntValue3 = ((Number) pair.getFirst()).intValue();
            int iIntValue4 = ((Number) pair.getSecond()).intValue();
            if (iIntValue3 == 0 || iIntValue4 == 0) {
                getCommentEmojiView().setVisibility(8);
            }
            if (layoutParams != null) {
                layoutParams.width = iIntValue3;
                layoutParams.height = iIntValue4;
            }
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = data;
        setReplyToCommentDataWithoutSetSize(data.replyToComment);
        this.e = new C1666480tMJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS20S0400000_33(aweme, data, this, interactStickerParams, 2));
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct struct, NormalTrackTimeStamp location, C1665620tKv containerPosition, InteractStickerContainer container, int i, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(containerPosition, "containerPosition");
        Intrinsics.checkNotNullParameter(container, "container");
        setVisibility(4);
        final ALambdaS5S0402000_28 aLambdaS5S0402000_28 = new ALambdaS5S0402000_28(location, struct, this, i, containerPosition, i2, 0);
        requestLayout();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0tim
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.getRoot().getWidth() > 0 && this.a.getCommentTextView().getLineCount() > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                    this.a.LIZIZ();
                    ConsumeCommentStickerOldView consumeCommentStickerOldView = this.a;
                    final Function0<Unit> function0 = aLambdaS5S0402000_28;
                    TimonTransmit.android_view_View_post(consumeCommentStickerOldView, new Runnable() { // from class: X.0JbR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            function0.invoke();
                        }
                    });
                }
            }
        });
    }
}
