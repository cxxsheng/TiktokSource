package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I4;
import X.C0MN9;
import X.C0MPV;
import X.C1435805cv;
import X.C1722340uoP;
import X.C1724700usD;
import X.C1743720vMt;
import X.C1748140vU1;
import X.C1748160vU3;
import X.C1750190vXK;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import X.InterfaceC1702770uIq;
import Y.AUListenerS13S0310000_13;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.abtest.IMfixMsgBubblePostSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressUpCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.SelfDressUpCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentAndSireContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentViewContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS333S0300000_13;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class TextOnlyCellUI extends AbsCellUI<TextOnlyState> implements InterfaceC1702450uIK, InterfaceC1702770uIq {
    public AnimatorSet highlightAnimator;
    public boolean highlightBgColorIng;
    public boolean isHighLight;
    public Message lastMsg;
    public final boolean longClickWithContext;
    public TextContent textContent;
    public ViewGroup textContentContainer;
    public C1722340uoP textDyDrawableBg;
    public IMMsgTextView textView;
    public final View.OnLongClickListener onLongClickListener = new View.OnLongClickListener() { // from class: X.0MCN
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, C0MCN.class.getName());
            return LIZ(this, view);
        }

        public static boolean LIZ(C0MCN c0mcn, View view) {
            String text;
            boolean z;
            String simpleName;
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",3,");
                    sb.append(c0mcn.toString());
                    sb.append(',');
                    if (view == null) {
                        simpleName = null;
                    } else {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.tex.TextOnlyCellUI$onLongClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_text_TextOnlyCellUI$onLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
            }
            TextContent textContent = c0mcn.a.textContent;
            if (textContent != null) {
                text = textContent.getText();
            } else {
                text = null;
            }
            if (!TextUtils.isEmpty(text)) {
                IMMsgTextView textView = c0mcn.a.getTextView();
                if (textView != null) {
                    Message lastMsg = c0mcn.a.getLastMsg();
                    TextOnlyCellUI textOnlyCellUI = c0mcn.a;
                    IMMsgTextViewKt.LJIIIZ(textView, lastMsg, textOnlyCellUI.textContent, textOnlyCellUI.getMHolderContext(), c0mcn.a.getLongClickWithContext());
                }
                z = true;
            } else {
                z = false;
            }
            IMModuleTag iMModuleTag = IMModuleTag.CELL_LONG_CLICK;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TextOnlyCellHolder long click invoked, selectStarted:");
            sb2.append(z);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            if (Boolean.TRUE != null) {
                return true;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    };
    public final Set<ViewGroup> bubbleContainerSet = new LinkedHashSet();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    @Override // X.InterfaceC1702770uIq
    public Map<String, String> mobExt() {
        return null;
    }

    public void setItemViewLayoutParams(int i) {
    }

    public int textContainerResId() {
        return R.layout.__res_0x7f0d19e8;
    }

    public int textViewResId() {
        return R.id.content_layout;
    }

    public final AnimatorSet getHighlightAnimator() {
        return this.highlightAnimator;
    }

    public final boolean getHighlightBgColorIng() {
        return this.highlightBgColorIng;
    }

    public final Message getLastMsg() {
        return this.lastMsg;
    }

    public boolean getLongClickWithContext() {
        return this.longClickWithContext;
    }

    public final View.OnLongClickListener getOnLongClickListener() {
        return this.onLongClickListener;
    }

    public final IMMsgTextView getTextView() {
        return this.textView;
    }

    public final boolean isHighLight() {
        return this.isHighLight;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        ImCellUseOpt2Settings.LIZ();
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710670uVa
    public ViewGroup.LayoutParams getLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    private final void bindMsgChange() {
        this.highlightBgColorIng = false;
        AnimatorSet animatorSet = this.highlightAnimator;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.highlightAnimator = null;
    }

    private final void setLongClickListener() {
        getMHolderContext().setLongClickListener(this.onLongClickListener);
    }

    public final ViewGroup getTextContentContainer() {
        ViewGroup viewGroup = this.textContentContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("textContentContainer");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IMMsgTextView iMMsgTextView = this.textView;
        if (iMMsgTextView != null) {
            iMMsgTextView.LIZIZ();
        }
    }

    private final SessionInfo getSessionInfo() {
        String strCellName;
        AbsCellLogic absCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJJ(AbsTextCellLogic.class)) != null) {
            strCellName = absCellLogic.cellName();
        } else {
            strCellName = null;
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 == null) {
            return null;
        }
        return cellInteractLIZ2.LJ(strCellName);
    }

    private final void resetTextViewMaxWidth() {
        boolean z;
        IMMsgTextView iMMsgTextView;
        boolean z2;
        int measuredWidth;
        int iRoundToInt;
        View containerView;
        IMMsgTextView iMMsgTextView2;
        View containerView2;
        Message msg;
        if (!IMMsgSupportBubbleExp.LIZIZ()) {
            return;
        }
        TextOnlyState mState = getMState();
        if (mState != null && mState.isLimitedWidth()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            TextOnlyState mState2 = getMState();
            if (mState2 != null && (msg = mState2.getMsg()) != null && msg.isSelf()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                SelfDressUpCellUI selfDressUpCellUI = (SelfDressUpCellUI) getMHolderContext().LIZJ(SelfDressUpCellUI.class);
                if (selfDressUpCellUI != null && (containerView2 = selfDressUpCellUI.getContainerView()) != null) {
                    measuredWidth = containerView2.getMeasuredWidth();
                } else {
                    measuredWidth = 0;
                }
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                DressUpCellUI dressUpCellUI = (DressUpCellUI) getMHolderContext().LIZJ(DressUpCellUI.class);
                if (dressUpCellUI != null && (containerView = dressUpCellUI.getContainerView()) != null) {
                    measuredWidth = containerView.getMeasuredWidth();
                } else {
                    measuredWidth = 0;
                }
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            int textMaxWidth$default = getTextMaxWidth$default(this, measuredWidth + iRoundToInt, false, 2, null);
            IMMsgTextView iMMsgTextView3 = this.textView;
            if ((iMMsgTextView3 != null && iMMsgTextView3.getMaxWidth() == textMaxWidth$default) || (iMMsgTextView2 = this.textView) == null) {
                return;
            }
            iMMsgTextView2.setMaxWidthPx(textMaxWidth$default);
            return;
        }
        int textMaxWidth$default2 = getTextMaxWidth$default(this, 0, false, 3, null);
        IMMsgTextView iMMsgTextView4 = this.textView;
        if ((iMMsgTextView4 != null && iMMsgTextView4.getMaxWidth() == textMaxWidth$default2) || (iMMsgTextView = this.textView) == null) {
            return;
        }
        iMMsgTextView.setMaxWidthPx(textMaxWidth$default2);
    }

    public C571770MNw provideBackgroundConfig() {
        ExternalRefInfo externalRefInfo;
        TextOnlyState mState;
        Integer numValueOf;
        TextOnlyState mState2;
        TextOnlyState mState3;
        Message msg;
        Message msg2;
        TextOnlyState mState4;
        Message msg3;
        TextContent content;
        TextOnlyState mState5 = getMState();
        if (mState5 != null && (content = mState5.getContent()) != null) {
            externalRefInfo = content.getExternalRefInfo();
        } else {
            externalRefInfo = null;
        }
        boolean z = true;
        if ((externalRefInfo != null || ((mState4 = getMState()) != null && (msg3 = mState4.getMsg()) != null && msg3.getReferenceInfo() != null)) && (mState = getMState()) != null && mState.getRefCellNeedResetBg()) {
            ContentAndSireContainerUI contentAndSireContainerUI = (ContentAndSireContainerUI) getMHolderContext().LJFF(ContentAndSireContainerUI.class);
            if (contentAndSireContainerUI == null) {
                return null;
            }
            numValueOf = Integer.valueOf(contentAndSireContainerUI.getContainerId());
        } else {
            numValueOf = Integer.valueOf(getTextContentContainer().getId());
        }
        if (numValueOf == null) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        TextOnlyState mState6 = getMState();
        if ((mState6 == null || (msg2 = mState6.getMsg()) == null || !msg2.isSelf()) && (((mState2 = getMState()) == null || (msg = mState2.getMsg()) == null || !Intrinsics.areEqual(MsgExtKt.LIZ(msg), Boolean.TRUE)) && !this.isHighLight && ((mState3 = getMState()) == null || !mState3.isPetAIMsg()))) {
            z = false;
        }
        return new C571770MNw(iIntValue, z, false, 4);
    }

    public final void highlightBgColorForTextType() {
        Message msg;
        Object objCreateFailure;
        C1722340uoP c1722340uoP;
        final TextOnlyState mState = getMState();
        if (mState == null || (msg = mState.getMsg()) == null) {
            return;
        }
        boolean zIsSelf = msg.isSelf();
        if (IMChatThemeEntranceSettings.LIZ()) {
            try {
                GradientDrawable background = getBackground(mState);
                if (background instanceof C1722340uoP) {
                    c1722340uoP = (C1722340uoP) background;
                } else {
                    c1722340uoP = null;
                }
                AUListenerS13S0310000_13 aUListenerS13S0310000_13 = new AUListenerS13S0310000_13(c1722340uoP, this, zIsSelf, mState, 0);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
                valueAnimatorOfInt.addUpdateListener(aUListenerS13S0310000_13);
                valueAnimatorOfInt.setDuration(500L);
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(255, 0);
                valueAnimatorOfInt2.addUpdateListener(aUListenerS13S0310000_13);
                valueAnimatorOfInt2.setDuration(500L);
                AnimatorSet animatorSet = this.highlightAnimator;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.highlightAnimator = animatorSet2;
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0MNu
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        onAnimationEnd(animation);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (this.a.getHighlightBgColorIng()) {
                            this.a.setHighlightBgColorIng(false);
                            this.a.updateContentBg(mState);
                        }
                    }
                });
                AnimatorSet animatorSet3 = this.highlightAnimator;
                if (animatorSet3 != null) {
                    animatorSet3.playSequentially(valueAnimatorOfInt, valueAnimatorOfInt2);
                }
                AnimatorSet animatorSet4 = this.highlightAnimator;
                if (animatorSet4 != null) {
                    animatorSet4.start();
                }
                this.highlightBgColorIng = true;
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.tex.TextOnlyCellUI", "hig1bgcolfotety", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        AUListenerS13S0310000_13 aUListenerS13S0310000_132 = new AUListenerS13S0310000_13(this, mState, zIsSelf, msg, 1);
        ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(0, 255);
        valueAnimatorOfInt3.addUpdateListener(aUListenerS13S0310000_132);
        valueAnimatorOfInt3.setDuration(500L);
        ValueAnimator valueAnimatorOfInt4 = ValueAnimator.ofInt(255, 0);
        valueAnimatorOfInt4.addUpdateListener(aUListenerS13S0310000_132);
        valueAnimatorOfInt4.setDuration(500L);
        AnimatorSet animatorSet5 = this.highlightAnimator;
        if (animatorSet5 != null) {
            animatorSet5.cancel();
        }
        AnimatorSet animatorSet6 = new AnimatorSet();
        this.highlightAnimator = animatorSet6;
        TimonTransmit.android_animation_Animator_addListener(animatorSet6, new AnimatorListenerAdapter() { // from class: X.0MNv
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                onAnimationEnd(animation);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.a.getHighlightBgColorIng()) {
                    this.a.setHighlightBgColorIng(false);
                    this.a.updateContentBg(mState);
                }
            }
        });
        AnimatorSet animatorSet7 = this.highlightAnimator;
        if (animatorSet7 != null) {
            animatorSet7.playSequentially(valueAnimatorOfInt3, valueAnimatorOfInt4);
        }
        AnimatorSet animatorSet8 = this.highlightAnimator;
        if (animatorSet8 != null) {
            animatorSet8.start();
        }
        this.highlightBgColorIng = true;
    }

    public final void setHighLight(boolean z) {
        this.isHighLight = z;
    }

    public final void setHighlightAnimator(AnimatorSet animatorSet) {
        this.highlightAnimator = animatorSet;
    }

    public final void setHighlightBgColorIng(boolean z) {
        this.highlightBgColorIng = z;
    }

    public void setIsHighLight(boolean z) {
        this.isHighLight = z;
    }

    public final void setLastMsg(Message message) {
        this.lastMsg = message;
    }

    public final void setTextView(IMMsgTextView iMMsgTextView) {
        this.textView = iMMsgTextView;
    }

    public final void setTextContentContainer(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.textContentContainer = viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        setLongClickListener();
    }

    public final void renderMsgBubble(View view) {
        Message msg;
        TextOnlyState mState = getMState();
        if (mState != null && (msg = mState.getMsg()) != null) {
            ChatBubbleHelper.LJIILJJIL(view, ChatBubbleHelper.LJII(msg), new ALambdaS333S0300000_13(msg, this, view, 3), msg.isSelf());
        }
    }

    public final GradientDrawable getBackground(TextOnlyState textOnlyState) {
        Object parent;
        Drawable background;
        View view;
        if (!textOnlyState.getRefCellNeedResetBg() && !textOnlyState.getOtherCellNeedResetBg()) {
            background = getTextContentContainer().getBackground();
        } else {
            ViewParent parent2 = getTextContentContainer().getParent();
            if (parent2 != null) {
                parent = parent2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                background = view.getBackground();
            } else {
                background = null;
            }
        }
        if (!(background instanceof GradientDrawable)) {
            return null;
        }
        return (GradientDrawable) background;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewReuse(View newItemView) {
        Intrinsics.checkNotNullParameter(newItemView, "newItemView");
        super.onViewReuse(newItemView);
        C1722340uoP c1722340uoP = this.textDyDrawableBg;
        C1722340uoP c1722340uoP2 = null;
        if (c1722340uoP == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textDyDrawableBg");
            c1722340uoP = null;
        }
        c1722340uoP.LIZ = newItemView;
        C1722340uoP c1722340uoP3 = this.textDyDrawableBg;
        if (c1722340uoP3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textDyDrawableBg");
        } else {
            c1722340uoP2 = c1722340uoP3;
        }
        c1722340uoP2.LIZIZ = newItemView;
        setLongClickListener();
        IMMsgTextView iMMsgTextView = this.textView;
        if (iMMsgTextView != null) {
            iMMsgTextView.r = false;
            iMMsgTextView.LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int getfixMaxWidth(boolean r6) {
        /*
            r5 = this;
            X.0MlK r0 = r5.getMHolderContext()
            android.content.Context r2 = r0.getContext()
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic> r1 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic.class
            com.ss.android.ugc.aweme.RipsScene r0 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            java.lang.Object r2 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r2, r1, r0)
            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic r2 = (com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic) r2
            r4 = 0
            if (r2 == 0) goto La7
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.getSessionInfo()
            if (r0 == 0) goto La2
            boolean r1 = r0.isInPadMode()
            r0 = 1
            if (r1 != r0) goto La2
            int r2 = r2.LJIJI()
        L26:
            X.05I4 r0 = r5.getMState()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState) r0
            r3 = 0
            if (r0 == 0) goto La0
            com.bytedance.im.core.model.Message r0 = r0.getMsg()
            if (r0 == 0) goto La0
            boolean r1 = r0.isSelf()
            com.bytedance.keva.Keva r0 = X.C1748120vTz.LIZ
            android.util.LruCache<java.lang.Long, X.0vU1> r0 = com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LIZ
            X.05I4 r0 = r5.getMState()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState) r0
            if (r0 == 0) goto L49
            com.bytedance.im.core.model.Message r3 = r0.getMsg()
        L49:
            java.lang.String r0 = com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LJII(r3)
            if (r0 != 0) goto L51
            java.lang.String r0 = ""
        L51:
            android.graphics.Rect r0 = X.C1748120vTz.LIZ(r0, r1)
            if (r0 == 0) goto La0
            int r3 = r0.left
            int r4 = r0.right
        L5b:
            int r3 = r3 + r4
            r1 = 500(0x1f4, float:7.0E-43)
            if (r6 == 0) goto L81
            X.0MlK r0 = r5.getMHolderContext()
            android.content.Context r0 = r0.getContext()
            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r0, r1)
            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
            X.0MlK r0 = r5.getMHolderContext()
            android.content.Context r1 = r0.getContext()
            r0 = 182(0xb6, float:2.55E-43)
            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r1, r0)
        L7e:
            int r2 = r2 - r0
            int r2 = r2 - r3
            return r2
        L81:
            X.0MlK r0 = r5.getMHolderContext()
            android.content.Context r0 = r0.getContext()
            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r0, r1)
            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
            X.0MlK r0 = r5.getMHolderContext()
            android.content.Context r1 = r0.getContext()
            r0 = 172(0xac, float:2.41E-43)
            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r1, r0)
            goto L7e
        La0:
            r3 = 0
            goto L5b
        La2:
            int r2 = r2.LJIIZILJ()
            goto L26
        La7:
            X.0MlK r0 = r5.getMHolderContext()
            android.content.Context r0 = r0.getContext()
            int r2 = com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI.getfixMaxWidth(boolean):int");
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        IMMsgTextView iMMsgTextView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getTextContentContainer(), textViewResId());
        if (iMMsgTextView != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            if (IMExperienceOpt.LIZ(11)) {
                float f = 12;
                float f2 = 8;
                iMMsgTextView.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        } else {
            iMMsgTextView = null;
        }
        this.textView = iMMsgTextView;
        if (iMMsgTextView != null) {
            iMMsgTextView.setMaxWidthPx(getTextMaxWidth$default(this, 0, false, 3, null));
        }
        this.textDyDrawableBg = new C1722340uoP(getMHolderContext().getRecyclerView(), getItemView(), getItemView());
    }

    public void resetItemViewLayoutParams(View view) {
        TextOnlyState mState;
        View containerView;
        Message msg;
        TextContent content;
        Intrinsics.checkNotNullParameter(view, "view");
        IMMsgTextView iMMsgTextView = this.textView;
        if (iMMsgTextView != null) {
            float f = 12;
            float f2 = 8;
            iMMsgTextView.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        view.setPadding(0, 0, 0, 0);
        TextOnlyState mState2 = getMState();
        if ((mState2 != null && (content = mState2.getContent()) != null && content.getExternalRefInfo() != null) || ((mState = getMState()) != null && (msg = mState.getMsg()) != null && msg.getReferenceInfo() != null)) {
            getTextContentContainer().setPadding(0, 0, 0, 0);
            return;
        }
        ContentAndSireContainerUI contentAndSireContainerUI = (ContentAndSireContainerUI) getMHolderContext().LJFF(ContentAndSireContainerUI.class);
        if (contentAndSireContainerUI == null || (containerView = contentAndSireContainerUI.getContainerView()) == null) {
            return;
        }
        containerView.setPadding(0, 0, 0, 0);
    }

    public void setTextData(TextOnlyState state) {
        int i;
        IMMsgTextView iMMsgTextView;
        Intrinsics.checkNotNullParameter(state, "state");
        CharSequence text = state.getText();
        int lineHeight = 0;
        if (text != null && text.length() != 0) {
            IMMsgTextView iMMsgTextView2 = this.textView;
            if (iMMsgTextView2 != null) {
                iMMsgTextView2.setTextColor(state.getTextColor());
            }
            if (state.getCalculateEmojiSpan()) {
                IMMsgTextView iMMsgTextView3 = this.textView;
                if (iMMsgTextView3 != null && (lineHeight = iMMsgTextView3.getLineHeight()) > 0) {
                    IMKevaConfig.Companion.getClass();
                    C1750190vXK.LIZ().setChatRoomTextLineHeight(lineHeight);
                }
                if (state.getText().length() <= Constants.LIZLLL && lineHeight > 0 && (iMMsgTextView = this.textView) != null) {
                    iMMsgTextView.LJFF(EmojiViewHelper.LJIIIZ(getMHolderContext().getContext(), state.getText(), lineHeight, "TextOnlyCell.onBindState", "chat_room_msg"), state.isSupportLanguage());
                    return;
                }
                return;
            }
            IMMsgTextView iMMsgTextView4 = this.textView;
            if (iMMsgTextView4 == null) {
                return;
            }
            iMMsgTextView4.LJFF(state.getText(), state.isSupportLanguage());
            return;
        }
        IMMsgTextView iMMsgTextView5 = this.textView;
        if (iMMsgTextView5 != null) {
            iMMsgTextView5.LJFF(state.getText(), state.isSupportLanguage());
        }
        IMMsgTextView iMMsgTextView6 = this.textView;
        if (iMMsgTextView6 != null) {
            if (state.isSelfMessage()) {
                i = 8388613;
            } else {
                i = 8388611;
            }
            iMMsgTextView6.setGravity(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa A[PHI: r4
      0x00aa: PHI (r4v2 android.graphics.drawable.Drawable) = 
      (r4v4 android.graphics.drawable.Drawable)
      (r4v5 android.graphics.drawable.Drawable)
      (r4v6 android.graphics.drawable.Drawable)
      (r4v7 android.graphics.drawable.Drawable)
      (r4v8 android.graphics.drawable.Drawable)
     binds: [B:34:0x0098, B:35:0x009a, B:22:0x004c, B:24:0x0051, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateContentBg(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState r6) {
        /*
            r5 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.im.core.model.Message r0 = r6.getMsg()
            if (r0 == 0) goto Lad
            boolean r1 = r0.isSelf()
            r0 = 1
            if (r1 != r0) goto Lad
        L12:
            r3 = 0
            if (r0 == 0) goto L22
            X.0uoP r4 = r5.textDyDrawableBg
            if (r4 != 0) goto Laa
            java.lang.String r0 = "textDyDrawableBg"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L1e:
            r5.setBackground(r6, r3)
            return
        L22:
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ImColorCardBugfixExp.LIZ()
            java.lang.String r2 = "updateContentBg"
            if (r0 == 0) goto L7e
            boolean r0 = r5.isHighLight
            if (r0 != 0) goto L67
            boolean r0 = r6.isPetAIMsg()
            if (r0 != 0) goto L67
            java.lang.Integer r0 = r6.getTextBackgroundDrawable()
            if (r0 == 0) goto L1e
            int r1 = r0.intValue()
            X.0MlK r0 = r5.getMHolderContext()
            android.content.Context r0 = r0.getContext()
            android.graphics.drawable.Drawable r4 = androidx.core.content.ContextCompat.getDrawable(r0, r1)
            boolean r0 = r4 instanceof android.graphics.drawable.GradientDrawable
            if (r0 == 0) goto Laa
            r3 = r4
            android.graphics.drawable.GradientDrawable r3 = (android.graphics.drawable.GradientDrawable) r3
            if (r3 == 0) goto Laa
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper r0 = com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper.LJIILIIL(r3)
            X.0MlK r0 = r5.getMHolderContext()
            android.content.Context r0 = r0.getContext()
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper.LIZIZ(r0, r3, r2)
            goto L1e
        L67:
            java.lang.Integer r0 = r6.getTextBackgroundDrawable()
            if (r0 == 0) goto L1e
            int r1 = r0.intValue()
            X.0MlK r0 = r5.getMHolderContext()
            android.content.Context r0 = r0.getContext()
            android.graphics.drawable.Drawable r3 = androidx.core.content.ContextCompat.getDrawable(r0, r1)
            goto L1e
        L7e:
            java.lang.Integer r0 = r6.getTextBackgroundDrawable()
            if (r0 == 0) goto L1e
            int r1 = r0.intValue()
            X.0MlK r0 = r5.getMHolderContext()
            android.content.Context r0 = r0.getContext()
            android.graphics.drawable.Drawable r4 = androidx.core.content.ContextCompat.getDrawable(r0, r1)
            if (r4 == 0) goto L1e
            boolean r0 = r5.isHighLight
            if (r0 != 0) goto Laa
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper r1 = com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper.LIZ
            X.0MlK r0 = r5.getMHolderContext()
            android.content.Context r0 = r0.getContext()
            r1.getClass()
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper.LIZIZ(r0, r4, r2)
        Laa:
            r3 = r4
            goto L1e
        Lad:
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI.updateContentBg(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), textContainerResId(), itemView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        setTextContentContainer((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return getTextContentContainer();
    }

    public int getTextMaxWidth(int i, boolean z) {
        SessionInfo sessionInfo;
        int screenWidth;
        FixWidthFrameLayout fixWidthFrameLayout;
        if (ABIMExperienceOptPart1.LJIILLIIL().LIZ().LJFF() && (((sessionInfo = getSessionInfo()) != null && sessionInfo.isInPadMode()) || !PlatformAbility.LIZIZ.getPad().isPad())) {
            ChatScreenSizeLogic chatScreenSizeLogic = (ChatScreenSizeLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatScreenSizeLogic.class, RipsScene.ChatRoom);
            if (chatScreenSizeLogic != null) {
                SessionInfo sessionInfo2 = getSessionInfo();
                if (sessionInfo2 != null && sessionInfo2.isInPadMode()) {
                    screenWidth = chatScreenSizeLogic.LJIJI();
                } else {
                    screenWidth = chatScreenSizeLogic.LJIIZILJ();
                }
            } else {
                screenWidth = UIUtils.getScreenWidth(getMHolderContext().getContext());
            }
            ContentViewContainerUI contentViewContainerUI = (ContentViewContainerUI) getMHolderContext().LJFF(ContentViewContainerUI.class);
            View containerView = null;
            if (contentViewContainerUI != null) {
                containerView = contentViewContainerUI.getContainerView();
            }
            if ((containerView instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) containerView) != null) {
                fixWidthFrameLayout.setNoWidthLimit(true);
            }
            if (i != 0) {
                return getfixMaxWidth(z);
            }
            return RangesKt___RangesKt.coerceAtMost(screenWidth, ZoomUtils.LJI(getMHolderContext().getContext(), LivePhotoEditExperiments.DEFAULT)) - ZoomUtils.LJI(getMHolderContext().getContext(), 136);
        }
        SessionInfo sessionInfo3 = getSessionInfo();
        if (sessionInfo3 != null && sessionInfo3.isInPadMode()) {
            return C1743720vMt.LIZIZ(getMHolderContext().getContext());
        }
        if (i != 0) {
            return getfixMaxWidth(z);
        }
        return C1743720vMt.LIZ(0, getMHolderContext().getContext(), true);
    }

    public final void setBackground(TextOnlyState textOnlyState, Drawable drawable) {
        NinePatchDrawable ninePatchDrawableLIZJ;
        Object parent;
        Boolean boolValueOf;
        View view;
        View view2;
        Object parent2;
        View view3;
        boolean zIsSelf;
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        Integer numLJI = ChatBubbleHelper.LJI(textOnlyState.getMsg());
        String strLJII = ChatBubbleHelper.LJII(textOnlyState.getMsg());
        Message msg = null;
        if (strLJII != null) {
            LruCache<String, NinePatchDrawable> lruCache2 = C1748160vU3.LIZ;
            Message msg2 = textOnlyState.getMsg();
            if (msg2 != null) {
                zIsSelf = msg2.isSelf();
            } else {
                zIsSelf = false;
            }
            ninePatchDrawableLIZJ = C1748160vU3.LIZJ(strLJII, zIsSelf);
        } else {
            ninePatchDrawableLIZJ = null;
        }
        if (numLJI != null && ninePatchDrawableLIZJ != null) {
            return;
        }
        if (!textOnlyState.getRefCellNeedResetBg() && !textOnlyState.getOtherCellNeedResetBg()) {
            ViewParent parent3 = getTextContentContainer().getParent();
            if (parent3 != null) {
                parent2 = parent3.getParent();
            } else {
                parent2 = null;
            }
            if ((parent2 instanceof ViewGroup) && (view3 = (View) parent2) != null) {
                view3.setBackgroundResource(0);
            }
            getTextContentContainer().setBackground(drawable);
        } else {
            ViewParent parent4 = getTextContentContainer().getParent();
            if (parent4 != null) {
                parent = parent4.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null) {
                view2.setBackground(drawable);
            }
            if (textOnlyState.getOtherCellNeedResetBg()) {
                Message msg3 = textOnlyState.getMsg();
                if (msg3 != null) {
                    boolValueOf = Boolean.valueOf(msg3.isSelf());
                } else {
                    boolValueOf = null;
                }
                if (UnitExtensionKt.LIZ(boolValueOf)) {
                    Object parent5 = getTextContentContainer().getParent();
                    if ((parent5 instanceof ViewGroup) && (view = (View) parent5) != null) {
                        view.setBackgroundResource(0);
                    }
                }
            }
            getTextContentContainer().setBackgroundResource(0);
        }
        C571770MNw c571770MNwProvideBackgroundConfig = provideBackgroundConfig();
        if (c571770MNwProvideBackgroundConfig != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), c571770MNwProvideBackgroundConfig.LIZ);
            boolean z = c571770MNwProvideBackgroundConfig.LIZIZ;
            boolean z2 = c571770MNwProvideBackgroundConfig.LIZJ;
            TextOnlyState mState = getMState();
            if (mState != null) {
                msg = mState.getMsg();
            }
            C0MN9.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z, z2, msg);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextOnlyState) c05i4, i, (List<? extends Object>) list);
    }

    private final void renderMsgBubbleByThemeData(final ViewGroup viewGroup, final int i, final View view) {
        Message msg;
        Object objCreateFailure;
        boolean z;
        final Integer numValueOf;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        TextOnlyState mState = getMState();
        Message msg2 = null;
        if (mState != null) {
            msg = mState.getMsg();
        } else {
            msg = null;
        }
        if (ChatBubbleHelper.LIZ(msg)) {
            booleanRef.element = true;
        }
        try {
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && cellInteractLIZ.LJJLI()) {
                z = true;
            } else {
                z = false;
            }
            if (!(viewGroup instanceof ViewGroup) || viewGroup == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i)) == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight());
            }
            BubbleSkinHelper bubbleSkinHelper = BubbleSkinHelper.LIZ;
            Integer numValueOf2 = Integer.valueOf(i);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e4w);
            TextOnlyState mState2 = getMState();
            if (mState2 != null) {
                msg2 = mState2.getMsg();
            }
            RecyclerView recyclerView = getMHolderContext().getRecyclerView();
            View itemView = getItemView();
            boolean z2 = booleanRef.element;
            bubbleSkinHelper.getClass();
            BubbleSkinHelper.LJIIJJI(viewGroup, i, numValueOf2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, msg2, recyclerView, itemView, z, null, z2);
            final boolean z3 = z;
            objCreateFailure = Boolean.valueOf(TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0MNL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Message msg3;
                    Integer numValueOf3;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    LruCache<Long, C1748140vU1> lruCache2 = ChatBubbleHelper.LIZ;
                    TextOnlyState mState3 = this.a.getMState();
                    Message msg4 = null;
                    if (mState3 != null) {
                        msg3 = mState3.getMsg();
                    } else {
                        msg3 = null;
                    }
                    if (ChatBubbleHelper.LIZIZ(msg3) && ((Boolean) IMfixMsgBubblePostSetting.LIZ.getValue()).booleanValue()) {
                        TextOnlyCellUI textOnlyCellUI = this.a;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        textOnlyCellUI.renderMsgBubble(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                        return;
                    }
                    ViewGroup viewGroup2 = viewGroup;
                    if ((viewGroup2 instanceof ViewGroup) && viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, i)) != null) {
                        numValueOf3 = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getHeight());
                    } else {
                        numValueOf3 = null;
                    }
                    if (Intrinsics.areEqual(numValueOf3, numValueOf)) {
                        return;
                    }
                    BubbleSkinHelper bubbleSkinHelper2 = BubbleSkinHelper.LIZ;
                    ViewGroup viewGroup3 = viewGroup;
                    int i2 = i;
                    Integer numValueOf4 = Integer.valueOf(i2);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e4w);
                    TextOnlyState mState4 = this.a.getMState();
                    if (mState4 != null) {
                        msg4 = mState4.getMsg();
                    }
                    RecyclerView recyclerView2 = this.a.getMHolderContext().getRecyclerView();
                    View itemView2 = this.a.getItemView();
                    boolean z4 = z3;
                    C571770MNw c571770MNwProvideBackgroundConfig = this.a.provideBackgroundConfig();
                    boolean z5 = booleanRef.element;
                    bubbleSkinHelper2.getClass();
                    BubbleSkinHelper.LJIIJJI(viewGroup3, i2, numValueOf4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, msg4, recyclerView2, itemView2, z4, c571770MNwProvideBackgroundConfig, z5);
                }
            }));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.tex.TextOnlyCellUI", "renderMsgBubbleByThemeData", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("render bubble error ");
            sb.append(thM1869exceptionOrNullimpl);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
    }

    public void onBindState(TextOnlyState state, int i, List<? extends Object> payloads) {
        FixWidthFrameLayout fixWidthFrameLayout;
        IMMsgTextView iMMsgTextView;
        Message msg;
        int containerId;
        Object parent;
        Object parent2;
        View view;
        ViewParent parent3;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View view2;
        View containerView;
        View view3;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        setIsHighLight(state.isHighLight());
        this.textContent = state.getContent();
        setTextData(state);
        if (!Intrinsics.areEqual(this.lastMsg, state.getMsg())) {
            bindMsgChange();
        }
        this.lastMsg = state.getMsg();
        C0MPV.LIZ("CellPerf/bindState/text", "3->", new ALambdaS538S0200000_13(this, state, 20));
        Object parent4 = getTextContentContainer().getParent();
        if ((parent4 instanceof View) && (view3 = (View) parent4) != null) {
            C1435805cv.LIZIZ(view3, String.valueOf(state.getText()));
        }
        View contentView = getMHolderContext().getContentView();
        if (contentView instanceof FixWidthFrameLayout) {
            fixWidthFrameLayout = (FixWidthFrameLayout) contentView;
        } else {
            fixWidthFrameLayout = null;
        }
        if (fixWidthFrameLayout != null) {
            fixWidthFrameLayout.setForceDoubleMargin(true);
        }
        if (IMChatThemeEntranceSettings.LIZ()) {
            TextContent content = state.getContent();
            if ((((content == null || content.getExternalRefInfo() == null) && ((msg = state.getMsg()) == null || msg.getReferenceInfo() == null)) || !state.getRefCellNeedResetBg()) && !state.getOtherCellNeedResetBg()) {
                containerId = getTextContentContainer().getId();
            } else {
                ContentAndSireContainerUI contentAndSireContainerUI = (ContentAndSireContainerUI) getMHolderContext().LJFF(ContentAndSireContainerUI.class);
                if (contentAndSireContainerUI != null) {
                    containerId = contentAndSireContainerUI.getContainerId();
                } else {
                    return;
                }
            }
            ContentAndSireContainerUI contentAndSireContainerUI2 = (ContentAndSireContainerUI) getMHolderContext().LJFF(ContentAndSireContainerUI.class);
            if (contentAndSireContainerUI2 != null && (containerView = contentAndSireContainerUI2.getContainerView()) != null) {
                parent = containerView.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ConstraintLayout) && (view2 = (View) parent) != null) {
                parent2 = view2.getParent();
            } else {
                parent2 = null;
            }
            if ((parent2 instanceof ViewGroup) && (view = (View) parent2) != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, containerId);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    parent3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
                } else {
                    parent3 = null;
                }
                if ((parent3 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent3) != null) {
                    this.bubbleContainerSet.add(viewGroup);
                    for (ViewGroup viewGroup3 : this.bubbleContainerSet) {
                        BubbleSkinHelper.LIZ.getClass();
                        BubbleSkinHelper.LJII(viewGroup3);
                    }
                    if (!Intrinsics.areEqual(viewGroup, view)) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, containerId);
                        while (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && !Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, view)) {
                            Object parent5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getParent();
                            if (parent5 instanceof View) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = (View) parent5;
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                            }
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
                                viewGroup2.setClipChildren(false);
                            }
                        }
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, containerId);
                    if (IMMsgSupportBubbleExp.LIZIZ()) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                        resetItemViewLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                    }
                    LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
                    if (ChatBubbleHelper.LIZIZ(state.getMsg())) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                        renderMsgBubble(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                    } else {
                        renderMsgBubbleByThemeData(viewGroup, containerId, view);
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        if (ABIMExperienceOptPart1.LJIILLIIL().LIZ().LJFF()) {
            int textMaxWidth$default = getTextMaxWidth$default(this, 0, false, 3, null);
            IMMsgTextView iMMsgTextView2 = this.textView;
            if ((iMMsgTextView2 == null || iMMsgTextView2.getMaxWidth() != textMaxWidth$default) && (iMMsgTextView = this.textView) != null) {
                iMMsgTextView.setMaxWidthPx(textMaxWidth$default);
            }
        }
        resetTextViewMaxWidth();
    }

    public static /* synthetic */ int getTextMaxWidth$default(TextOnlyCellUI textOnlyCellUI, int i, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            if ((i2 & 2) != 0) {
                z = false;
            }
            return textOnlyCellUI.getTextMaxWidth(i, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTextMaxWidth");
    }

    @Override // X.InterfaceC1702770uIq
    public void mobBindTime(long j, long j2, int i, int i2, Boolean bool, Message msg) {
        String string;
        TextContent content;
        Intrinsics.checkNotNullParameter(msg, "msg");
        TextOnlyState mState = getMState();
        if (mState == null || (content = mState.getContent()) == null || (string = Integer.valueOf(content.getType()).toString()) == null) {
            string = "";
        }
        C1724700usD.LJIIIIZZ("7", string, String.valueOf(i), String.valueOf(i2));
    }
}
