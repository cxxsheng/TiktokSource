package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C05I4;
import X.C0FXG;
import X.C1705400uN5;
import X.C1705410uN6;
import X.C1720800ulv;
import X.C1722030unu;
import X.C1731680v3T;
import X.C1744080vNT;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20456814uR;
import X.C555440Ljf;
import X.C571770MNw;
import X.C579270Mh0;
import X.InterfaceC1702450uIK;
import X.InterfaceC559030LpS;
import X.InterpolatorC827910WTa;
import Y.ACListenerS50S0100000_13;
import Y.AObjectS171S0100000_34;
import Y.AUListenerS198S0100000_13;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.IMReplyEmojiAnimationSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class EmojiReplyCellUI extends StubCellUI<EmojiReplyState> implements InterfaceC1702450uIK {
    public boolean canShowEmojiReplyBtn;
    public EmojiContent content;
    public Message currentMessage;
    public AnimatorSet hideAnimatorSet;
    public boolean isDanmuEmojiReply;
    public boolean isLightDirectReply;
    public boolean isMorningPunchReply;
    public RemoteImageView replyIcon;
    public View replyRightLL;
    public AnimatorSet showAnimatorSet;
    public TextView textTv;
    public final Observer<Long> gifReplyShowObserver = new AObjectS171S0100000_34(this, 70);
    public final Lazy gifRecomReplyApi$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 477));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d17ca;
    }

    public final boolean getCanShowEmojiReplyBtn() {
        return this.canShowEmojiReplyBtn;
    }

    public final AnimatorSet getHideAnimatorSet() {
        return this.hideAnimatorSet;
    }

    public final RemoteImageView getReplyIcon() {
        return this.replyIcon;
    }

    public final View getReplyRightLL() {
        return this.replyRightLL;
    }

    public final AnimatorSet getShowAnimatorSet() {
        return this.showAnimatorSet;
    }

    public final TextView getTextTv() {
        return this.textTv;
    }

    public final boolean isDanmuEmojiReply() {
        return this.isDanmuEmojiReply;
    }

    public final boolean isLightDirectReply() {
        return this.isLightDirectReply;
    }

    public final boolean isMorningPunchReply() {
        return this.isMorningPunchReply;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        if (C579270Mh0.LIZ()) {
            return R.id.k66;
        }
        return R.id.e5k;
    }

    public final GifRecomReplyApi getGifRecomReplyApi() {
        return (GifRecomReplyApi) this.gifRecomReplyApi$delegate.getValue();
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.laz, false, true, 2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710670uVa
    public ViewGroup.LayoutParams getLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart((int) UExKt.dp(12));
        return layoutParams;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        LiveData<Long> showBtnMsgIndexLivedata;
        super.unBind();
        GifRecomReplyApi gifRecomReplyApi = getGifRecomReplyApi();
        if (gifRecomReplyApi != null && (showBtnMsgIndexLivedata = gifRecomReplyApi.getShowBtnMsgIndexLivedata()) != null) {
            showBtnMsgIndexLivedata.removeObserver(this.gifReplyShowObserver);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateGifReplyBtn() {
        EmojiReplyState emojiReplyState;
        if (this.canShowEmojiReplyBtn && (emojiReplyState = (EmojiReplyState) getMState()) != null && emojiReplyState.getShow()) {
            inflate();
            showGifReplyBtn();
        } else {
            hideGifReplyBtn(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.laz);
        this.replyRightLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1720800ulv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.replyIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.v1__res_0x7f0a9042);
        this.textTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.v2m);
        View view = this.replyRightLL;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 126));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onShow() {
        GifRecomReplyApi replyApi;
        Message message = null;
        if (this.isLightDirectReply) {
            EmojiReplyState emojiReplyState = (EmojiReplyState) getMState();
            if (emojiReplyState != null && (replyApi = emojiReplyState.getReplyApi()) != null) {
                Message message2 = this.currentMessage;
                if (message2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                    message2 = null;
                }
                replyApi.logDirectLightInteractionBtnEvent("show", message2);
            }
            IMInternalProxy.get().getMiscService().forceRefreshActionBar();
        }
        if (this.isMorningPunchReply) {
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            Message message3 = this.currentMessage;
            if (message3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message3 = null;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJIJJLI(message3.getSender(), "from_user_id");
            Message message4 = this.currentMessage;
            if (message4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message4 = null;
            }
            c1849320y7D.LJJIFFI("conversation_id", message4.getConversationId());
            C1866710yZG.LJFF("show_chat_daily_attendance_remind", c1849320y7D.builder());
        }
        Message message5 = this.currentMessage;
        if (message5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        } else {
            message = message5;
        }
        mobOnShow(message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showGifReplyBtn() {
        boolean zIsWallpaperFinalSet;
        int i;
        EmojiContent content;
        showAnimation();
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            zIsWallpaperFinalSet = cellInteractLIZ.isWallpaperFinalSet();
        } else {
            zIsWallpaperFinalSet = false;
        }
        adaptWallpaperBg(zIsWallpaperFinalSet);
        if (this.isDanmuEmojiReply) {
            i = 12;
        } else {
            i = 10;
        }
        Message message = this.currentMessage;
        SessionInfo sessionInfo = null;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        EmojiReplyState emojiReplyState = (EmojiReplyState) getMState();
        if (emojiReplyState != null) {
            content = emojiReplyState.getContent();
        } else {
            content = null;
        }
        EmojiReplyState emojiReplyState2 = (EmojiReplyState) getMState();
        if (emojiReplyState2 != null) {
            sessionInfo = emojiReplyState2.getSessionInfo();
        }
        C1705410uN6.LIZ(new C1705400uN5(i, message, content, sessionInfo));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onShowWithOutController() {
        TextView textView;
        if (this.isLightDirectReply) {
            Message message = this.currentMessage;
            BaseInteractionMessageConf lightDirectReplyConf = null;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            C1722030unu.LIZIZ(conversationId, true);
            EmojiReplyState emojiReplyState = (EmojiReplyState) getMState();
            if (emojiReplyState != null) {
                lightDirectReplyConf = emojiReplyState.getLightDirectReplyConf();
            }
            RemoteImageView remoteImageView = this.replyIcon;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            if (lightDirectReplyConf != null) {
                String strLIZIZ = lightDirectReplyConf.LIZIZ();
                if (strLIZIZ != null) {
                    C555440Ljf c555440Ljf = new C555440Ljf(this.replyIcon);
                    c555440Ljf.LIZ.LIZLLL = strLIZIZ;
                    c555440Ljf.LIZ("cause_GifRecomReplyMsgViewRightLayout");
                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                }
                String strLIZ = lightDirectReplyConf.LIZ();
                if (strLIZ != null && (textView = this.textTv) != null) {
                    textView.setText(strLIZ);
                    return;
                }
                return;
            }
            return;
        }
        if (this.isDanmuEmojiReply) {
            RemoteImageView remoteImageView2 = this.replyIcon;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(8);
            }
            TextView textView2 = this.textTv;
            if (textView2 == null) {
                return;
            }
            String bubbleButtonName = DanmuEmojiSetting.LIZ().getBubbleButtonName();
            if (bubbleButtonName == null) {
                bubbleButtonName = getMHolderContext().getContext().getString(R.string.__res_0x7f113e44);
                Intrinsics.checkNotNullExpressionValue(bubbleButtonName, "getString(...)");
            }
            textView2.setText(bubbleButtonName);
            return;
        }
        RemoteImageView remoteImageView3 = this.replyIcon;
        if (remoteImageView3 != null) {
            remoteImageView3.setVisibility(0);
        }
        RemoteImageView remoteImageView4 = this.replyIcon;
        if (remoteImageView4 != null) {
            remoteImageView4.setImageDrawable(ContextCompat.getDrawable(getMHolderContext().getContext(), R.drawable.im_ic_sticker_ui_opt));
        }
        TextView textView3 = this.textTv;
        if (textView3 == null) {
            return;
        }
        textView3.setText(R.string.__res_0x7f113ba0);
    }

    private final void showAnimation() {
        AnimatorSet animatorSet;
        onShowWithOutController();
        if (getMMyView().getVisibility() == 0) {
            return;
        }
        AnimatorSet animatorSet2 = this.hideAnimatorSet;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.hideAnimatorSet) != null) {
            animatorSet.end();
        }
        AnimatorSet animatorSet3 = this.showAnimatorSet;
        if (animatorSet3 != null && animatorSet3.isRunning()) {
            setVisibility(0);
            return;
        }
        Message message = this.currentMessage;
        Message message2 = null;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1731680v3T.LJ(conversationId).LJIIIZ = new ALambdaS950S0100000_13(this, 56);
        onShow();
        if (((Boolean) IMReplyEmojiAnimationSetting.LIZ.getValue()).booleanValue()) {
            Message message3 = this.currentMessage;
            if (message3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message3 = null;
            }
            String conversationId2 = message3.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            if (C1731680v3T.LJ(conversationId2).LJIIIIZZ) {
                Message message4 = this.currentMessage;
                if (message4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                } else {
                    message2 = message4;
                }
                String conversationId3 = message2.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
                C1731680v3T.LJ(conversationId3).LJIIIIZZ = false;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.32d, 0.94d, 0.6d));
                valueAnimatorOfFloat.setDuration(200L);
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0uo0
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        this.a.setVisibility(0);
                    }
                });
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(this, 10));
                AnimatorSet animatorSet4 = new AnimatorSet();
                animatorSet4.playTogether(valueAnimatorOfFloat);
                animatorSet4.setStartDelay(250L);
                this.showAnimatorSet = animatorSet4;
                animatorSet4.start();
                return;
            }
        }
        getMMyView().setAlpha(1.0f);
        getMMyView().setScaleX(1.0f);
        getMMyView().setScaleY(1.0f);
        setVisibility(0);
    }

    private final void hideGifReplyBtn(boolean z) {
        hide(z);
    }

    public final void setCanShowEmojiReplyBtn(boolean z) {
        this.canShowEmojiReplyBtn = z;
    }

    public final void setDanmuEmojiReply(boolean z) {
        this.isDanmuEmojiReply = z;
    }

    public final void setHideAnimatorSet(AnimatorSet animatorSet) {
        this.hideAnimatorSet = animatorSet;
    }

    public final void setLightDirectReply(boolean z) {
        this.isLightDirectReply = z;
    }

    public final void setMorningPunchReply(boolean z) {
        this.isMorningPunchReply = z;
    }

    public final void setReplyIcon(RemoteImageView remoteImageView) {
        this.replyIcon = remoteImageView;
    }

    public final void setReplyRightLL(View view) {
        this.replyRightLL = view;
    }

    public final void setShowAnimatorSet(AnimatorSet animatorSet) {
        this.showAnimatorSet = animatorSet;
    }

    public final void setTextTv(TextView textView) {
        this.textTv = textView;
    }

    private final void mobOnShow(Message message) {
        String str;
        if (message != null) {
            if (C20456814uR.LIZIZ(message)) {
                str = "group";
            } else {
                str = "private";
            }
            C1848800y6N.LJZ(String.valueOf(message.getSender()), str);
        }
    }

    public final void setVisibility(int i) {
        if (getMMyView().getVisibility() != i) {
            getMMyView().setVisibility(i);
        }
        if (i == 8) {
            getMMyView().clearAnimation();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void adaptWallpaperBg(boolean z) {
        Integer commonBgRes;
        Integer wallPaperBgRes;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.laz);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            Drawable drawable = null;
            if (z) {
                EmojiReplyState emojiReplyState = (EmojiReplyState) getMState();
                if (emojiReplyState != null && (wallPaperBgRes = emojiReplyState.getWallPaperBgRes()) != null) {
                    drawable = ContextCompat.getDrawable(getMHolderContext().getContext(), wallPaperBgRes.intValue());
                }
            } else {
                EmojiReplyState emojiReplyState2 = (EmojiReplyState) getMState();
                if (emojiReplyState2 != null && (commonBgRes = emojiReplyState2.getCommonBgRes()) != null) {
                    drawable = ContextCompat.getDrawable(getMHolderContext().getContext(), commonBgRes.intValue());
                }
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(drawable);
        }
    }

    public final void hide(boolean z) {
        AnimatorSet animatorSet;
        if (getMMyView().getVisibility() == 8) {
            return;
        }
        AnimatorSet animatorSet2 = this.showAnimatorSet;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.showAnimatorSet) != null) {
            animatorSet.end();
        }
        AnimatorSet animatorSet3 = this.hideAnimatorSet;
        if (animatorSet3 != null && animatorSet3.isRunning()) {
            return;
        }
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1731680v3T.LJ(conversationId).LJIIIZ = null;
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.32d, 0.94d, 0.6d));
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(this, 9));
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0unz
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    this.a.setVisibility(8);
                }
            });
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(valueAnimatorOfFloat);
            this.hideAnimatorSet = animatorSet4;
            animatorSet4.start();
            return;
        }
        setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((EmojiReplyState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(EmojiReplyState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        setVisibility(8);
        Message message = state.getMessage();
        if (message == null) {
            return;
        }
        this.currentMessage = message;
        this.content = state.getContent();
        this.isLightDirectReply = state.isLightDirectReply();
        this.isDanmuEmojiReply = state.isDanmuEmojiReply();
        this.isMorningPunchReply = state.isMorningPunchReply();
        View view = this.replyRightLL;
        Message message2 = null;
        if (view != null) {
            Message message3 = this.currentMessage;
            if (message3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message3 = null;
            }
            C1744080vNT.LIZJ(view, message3.getConversationId());
        }
        boolean z = false;
        if (state.isGifReplyMsg()) {
            LifecycleOwner lifecycleOwnerLJIIIZ = CommonExtKt.LJIIIZ(getMHolderContext().getActivity());
            GifRecomReplyApi gifRecomReplyApi = getGifRecomReplyApi();
            if (gifRecomReplyApi != null) {
                C0FXG.LIZLLL(gifRecomReplyApi.getShowBtnMsgIndexLivedata(), lifecycleOwnerLJIIIZ, this.gifReplyShowObserver);
                Long value = gifRecomReplyApi.getShowBtnMsgIndexLivedata().getValue();
                Message message4 = this.currentMessage;
                if (message4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                } else {
                    message2 = message4;
                }
                long index = message2.getIndex();
                if (value != null && value.longValue() == index) {
                    z = true;
                }
                this.canShowEmojiReplyBtn = z;
                updateGifReplyBtn();
                return;
            }
            return;
        }
        this.canShowEmojiReplyBtn = false;
        updateGifReplyBtn();
    }
}
