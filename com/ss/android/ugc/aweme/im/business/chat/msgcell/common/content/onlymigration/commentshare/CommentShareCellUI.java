package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commentshare;

import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0MFH;
import X.C0MNZ;
import X.C1707880uR5;
import X.C1724700usD;
import X.C1732790v5G;
import X.C1746200vQt;
import X.C1865790yXm;
import X.C2234501CQz;
import X.C558280LoF;
import X.C571550MNa;
import X.C574910MZy;
import X.InterfaceC1744050vNQ;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class CommentShareCellUI extends AbsCellUI<CommentShareState> {
    public LinearLayout commentTextContainer;
    public IMMsgTextView commentTextView;
    public TextView commentUserTextView;
    public LinearLayout commentUserTextViewLl;
    public TextView commentUserTextViewRight;
    public SmartImageView coverView;
    public TextView invalidAwemeTv;
    public View leftLine;
    public LinearLayout mediaContainer;
    public FrameLayout mediaCoverFl;
    public View myWallPaperMask;
    public View playIcon;
    public View rightLine;
    public final Lazy messageModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 336));
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 335));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final LinearLayout getCommentTextContainerView() {
        return this.commentTextContainer;
    }

    private final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
    }

    private final AbstractC1714740uc9 getMessageModel() {
        return (AbstractC1714740uc9) this.messageModel$delegate.getValue();
    }

    private final void setOnClickListener() {
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MNe
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                if (!C1373505Ja.LIZIZ(view, 500L)) {
                    this.a.enterFeedCommentPage(view, sessionInfo);
                }
            }
        });
    }

    private final void removeDmLikePanel() {
        LikePanelCellLogic likePanelCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (likePanelCellLogic = (LikePanelCellLogic) cellInteractLIZ.LJIJI(LikePanelCellLogic.class)) != null) {
            likePanelCellLogic.forceHide();
        }
    }

    private final boolean isCommentValid() {
        Message message;
        CommentShareState mState;
        Message message2;
        CommentShareState mState2 = getMState();
        if (mState2 != null && (message = mState2.getMessage()) != null && CommonExtKt.LJIL(message) && (mState = getMState()) != null && (message2 = mState.getMessage()) != null && C1732790v5G.LJIIIIZZ(message2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        setOnClickListener();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        initViewRefs(parent);
    }

    private final void checkStatus(CommentShareState commentShareState) {
        Message message = commentShareState.getMessage();
        Intrinsics.checkNotNull(message);
        if (!C0MNZ.LIZ(message)) {
            removeDmLikePanel();
        }
    }

    private final boolean enableWallpaperMask(boolean z) {
        String conversationId;
        Message message;
        if (!z) {
            CommentShareState mState = getMState();
            if (mState != null && (message = mState.getMessage()) != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            if (!C558280LoF.LJFF(conversationId)) {
                return false;
            }
            return true;
        }
        return true;
    }

    private final void updateLineColor(View view) {
        int i;
        if (C1865790yXm.LJIILJJIL()) {
            i = R.drawable.im_bg_ref_msg_line_night;
        } else {
            i = R.drawable.im_bg_ref_msg_line_opt;
        }
        if (view != null) {
            view.setBackgroundResource(i);
        }
    }

    private final void updateContentBg(Message message) {
        int i;
        if (message.isSelf()) {
            i = R.color.__res_0x7f060095;
        } else {
            i = R.color.TextPrimary;
        }
        TextView textView = this.commentUserTextView;
        if (textView != null) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(ImResUtilKt.getColor(context, i));
        }
        TextView textView2 = this.commentUserTextViewRight;
        if (textView2 != null) {
            Context context2 = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setTextColor(ImResUtilKt.getColor(context2, i));
        }
    }

    private final void updateWallpaperMask(CommentShareState commentShareState) {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        boolean z = false;
        if (cellInteractLIZ != null && cellInteractLIZ.isWallpaperFinalSet()) {
            z = true;
        }
        if (enableWallpaperMask(z) && !commentShareState.getShowMsgBubble()) {
            View view = this.myWallPaperMask;
            if (view != null) {
                C1707880uR5.LJFF(view);
                return;
            }
            return;
        }
        View view2 = this.myWallPaperMask;
        if (view2 == null) {
            return;
        }
        C1707880uR5.LIZLLL(view2);
    }

    private final void bindLeftRightLine(CommentShareState commentShareState) {
        int iLJII;
        Message message = commentShareState.getMessage();
        Intrinsics.checkNotNull(message);
        if (message.isSelf()) {
            View view = this.rightLine;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.leftLine;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        } else {
            View view3 = this.rightLine;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.leftLine;
            if (view4 != null) {
                view4.setVisibility(0);
            }
        }
        updateLineColor(this.leftLine);
        updateLineColor(this.rightLine);
        if (C0MNZ.LIZ(commentShareState.getMessage())) {
            iLJII = DuxUnitExtensionKt.LJII(122.0f);
        } else {
            iLJII = DuxUnitExtensionKt.LJII(24.0f);
        }
        View view5 = this.leftLine;
        ViewGroup.LayoutParams layoutParams = null;
        if (view5 != null) {
            ViewGroup.LayoutParams layoutParams2 = view5.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = iLJII;
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams2);
        }
        View view6 = this.rightLine;
        if (view6 != null) {
            ViewGroup.LayoutParams layoutParams3 = view6.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.height = iLJII;
                layoutParams = layoutParams3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams);
        }
    }

    private final void bindMediaCover(CommentShareState commentShareState) {
        String awemeId;
        Message message = commentShareState.getMessage();
        Intrinsics.checkNotNull(message);
        if (C0MNZ.LIZ(message)) {
            bindCover(commentShareState);
            FrameLayout frameLayout = this.mediaCoverFl;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            TextView textView = this.invalidAwemeTv;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            TextView textView2 = this.invalidAwemeTv;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            FrameLayout frameLayout2 = this.mediaCoverFl;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        bindLeftRightLine(commentShareState);
        InterfaceC1744050vNQ aweme = PlatformAbility.LIZIZ.getAweme();
        CommentShareContent content = commentShareState.getContent();
        if (content != null) {
            awemeId = content.getAwemeId();
        } else {
            awemeId = null;
        }
        if (aweme.LLIIJLIL(awemeId)) {
            TextView textView3 = this.invalidAwemeTv;
            if (textView3 != null) {
                textView3.setText(ContextCompat.getString(getItemView().getContext(), R.string.__res_0x7f113d3c));
                return;
            }
            return;
        }
        TextView textView4 = this.invalidAwemeTv;
        if (textView4 == null) {
            return;
        }
        textView4.setText(ContextCompat.getString(getItemView().getContext(), R.string.__res_0x7f113d35));
    }

    private final void setLocation(CommentShareState commentShareState) {
        int i;
        LinearLayout linearLayout = this.mediaContainer;
        ViewGroup.LayoutParams layoutParams = null;
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            if (layoutParams2 != null) {
                if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                    Message message = commentShareState.getMessage();
                    Intrinsics.checkNotNull(message);
                    if (message.isSelf()) {
                        i = 8388613;
                    } else {
                        i = 8388611;
                    }
                    layoutParams3.gravity = i;
                    layoutParams3.topMargin = DuxUnitExtensionKt.LJII(8.0f);
                }
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
        }
        IMMsgTextView iMMsgTextView = this.commentTextView;
        if (iMMsgTextView != null) {
            ViewGroup.LayoutParams layoutParams4 = iMMsgTextView.getLayoutParams();
            if (layoutParams4 != null) {
                if (layoutParams4 instanceof LinearLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams4;
                    layoutParams5.gravity = 8388611;
                    layoutParams5.topMargin = DuxUnitExtensionKt.LJII(6.0f);
                }
            } else {
                layoutParams4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(iMMsgTextView, layoutParams4);
        }
        LinearLayout linearLayout2 = this.commentUserTextViewLl;
        if (linearLayout2 != null) {
            ViewGroup.LayoutParams layoutParams6 = linearLayout2.getLayoutParams();
            if (layoutParams6 != null) {
                if (layoutParams6 instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) layoutParams6).gravity = 8388611;
                }
                layoutParams = layoutParams6;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
        }
    }

    private final void updateContentTextColor(Message message) {
        int i;
        MessageCellStyleHelper.LIZ(message.isSelf());
        if (isCommentValid()) {
            if (message.isSelf()) {
                i = R.color.__res_0x7f060096;
            } else {
                i = R.color.TextSecondary;
            }
        } else if (message.isSelf()) {
            i = R.color.__res_0x7f060097;
        } else {
            i = R.color.__res_0x7f060198;
        }
        IMMsgTextView iMMsgTextView = this.commentTextView;
        if (iMMsgTextView != null) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iMMsgTextView.setTextColor(ImResUtilKt.getColor(context, i));
        }
    }

    private final void bindCommentContentText(CommentShareState commentShareState) {
        String commentText;
        String commentText2;
        String str = "";
        if (isCommentValid()) {
            CommentShareContent content = commentShareState.getContent();
            if (content != null && (commentText2 = content.getCommentText(false)) != null) {
                str = commentText2;
            }
            IMMsgTextView iMMsgTextView = this.commentTextView;
            if (iMMsgTextView != null) {
                Message message = commentShareState.getMessage();
                Intrinsics.checkNotNull(message);
                IMMsgTextViewKt.LJFF(iMMsgTextView, message, str, commentShareState.isSelfMessage());
            }
        } else {
            CommentShareContent content2 = commentShareState.getContent();
            if (content2 != null && (commentText = content2.getCommentText(true)) != null) {
                str = commentText;
            }
            IMMsgTextView iMMsgTextView2 = this.commentTextView;
            if (iMMsgTextView2 != null) {
                iMMsgTextView2.setText(str);
            }
        }
        Message message2 = commentShareState.getMessage();
        Intrinsics.checkNotNull(message2);
        updateContentTextColor(message2);
        if (str.length() == 0) {
            IMMsgTextView iMMsgTextView3 = this.commentTextView;
            if (iMMsgTextView3 != null) {
                C1707880uR5.LIZLLL(iMMsgTextView3);
            }
        } else {
            IMMsgTextView iMMsgTextView4 = this.commentTextView;
            if (iMMsgTextView4 != null) {
                C1707880uR5.LJFF(iMMsgTextView4);
            }
        }
        CommentShareContent content3 = commentShareState.getContent();
        if (content3 != null) {
            TextView textView = this.commentUserTextView;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("分享 @");
                sb.append(content3.getCommentUserName());
                textView.setText(StringBuilderCache.release(sb));
            }
            TextView textView2 = this.commentUserTextViewRight;
            if (textView2 != null) {
                textView2.setText(" 的评论:");
            }
        }
        TextView textView3 = this.commentUserTextView;
        if (textView3 != null) {
            textView3.setTextSize(17.0f);
        }
        TextView textView4 = this.commentUserTextViewRight;
        if (textView4 != null) {
            textView4.setTextSize(17.0f);
        }
        ViewExtensionFunctionsKt.setBold(this.commentUserTextView, true, false);
        ViewExtensionFunctionsKt.setBold(this.commentUserTextViewRight, true, false);
    }

    private final void bindCover(CommentShareState commentShareState) {
        IMUrlModel coverUrl;
        List<C1746200vQt> listLJIIJJI;
        SmartImageView smartImageView;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        if (this.coverView == null) {
            return;
        }
        CommentShareContent content = commentShareState.getContent();
        C1746200vQt c1746200vQt = null;
        if (content != null && (coverUrl = content.getCoverUrl()) != null) {
            SmartImageView smartImageView2 = this.coverView;
            if (smartImageView2 != null) {
                smartImageView2.setVisibility(0);
            }
            SmartImageView smartImageView3 = this.coverView;
            if (smartImageView3 != null && (hierarchy2 = smartImageView3.getHierarchy()) != null) {
                hierarchy2.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
            SmartImageView smartImageView4 = this.coverView;
            if (smartImageView4 != null) {
                ViewGroup.LayoutParams layoutParams = smartImageView4.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = DuxUnitExtensionKt.LJII(91.5f);
                    layoutParams.height = DuxUnitExtensionKt.LJII(122.0f);
                } else {
                    layoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView4, layoutParams);
            }
            if (ABIMExperienceOptPart1.LJFF() && (smartImageView = this.coverView) != null && (hierarchy = smartImageView.getHierarchy()) != null) {
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(ABIMExperienceOptPart1.LJIIL()));
            }
            C571550MNa splitData = commentShareState.getSplitData();
            if (splitData != null && (listLJIIJJI = splitData.LJIIJJI()) != null) {
                c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
            }
            if (c1746200vQt != null) {
                ImFrescoHelper.LJIIIZ(c1746200vQt, this.coverView, null, null, new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060040)), false);
                return;
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.coverView);
            frescoLoadParams.setUrlModel(coverUrl);
            frescoLoadParams.setCallerId("cause_CommentShareViewHolder");
            SmartImageView smartImageView5 = this.coverView;
            Intrinsics.checkNotNull(smartImageView5);
            frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartImageView5.getContext(), R.color.__res_0x7f060040));
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    private final void initViewRefs(View view) {
        this.commentUserTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eep);
        this.commentUserTextViewRight = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eer);
        this.commentUserTextViewLl = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eeq);
        this.commentTextContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eds);
        this.invalidAwemeTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l6d);
        this.mediaCoverFl = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_t);
        this.commentTextView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.edr);
        this.mediaContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qnc);
        this.leftLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qn__res_0x7f0a6e96);
        this.rightLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qn__res_0x7f0a6e97);
        this.coverView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3);
        this.myWallPaperMask = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ee0);
        this.playIcon = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nbj);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindCommentCover(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commentshare.CommentShareState r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent r0 = r8.getContent()
            r3 = 0
            if (r0 == 0) goto Lef
            com.ss.android.ugc.aweme.emoji.model.IMUrlModel r6 = r0.getCommentUrl()
        Lb:
            boolean r0 = X.C574910MZy.LIZIZ(r6)
            r2 = 2131369994(0x7f0a200a, float:1.8359982E38)
            if (r0 == 0) goto Lfe
            boolean r0 = r7.isCommentValid()
            if (r0 == 0) goto Lfe
            android.view.View r1 = r7.getItemView()
            r0 = 2131369993(0x7f0a2009, float:1.835998E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r5 = (com.ss.android.ugc.aweme.base.ui.RemoteImageView) r5
            if (r5 == 0) goto L98
            android.view.View r0 = r7.getItemView()
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r2)
            X.C1707880uR5.LJFF(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1.LJFF()
            if (r0 == 0) goto Le6
            float r0 = com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1.LJIIL()
        L3e:
            X.C1749930vWu.LJFF(r0, r5)
            com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent r0 = r8.getContent()
            r4 = 1
            if (r0 == 0) goto Le3
            int r1 = r0.getCommentContentType()
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0MPW r0 = r0.getAwemeComment()
            r0.LJJIIJZLJL()
            r0 = 3
            if (r1 != r0) goto Le3
            r0 = 1
        L59:
            r2 = 1119289344(0x42b70000, float:91.5)
            if (r0 == 0) goto L9b
            int r1 = com.im.infra.utils.DuxUnitExtensionKt.LJII(r2)
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            if (r0 == 0) goto L6c
            r0.width = r1
            r0.height = r1
            r3 = r0
        L6c:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r3)
            X.C0MOY.LIZJ(r5, r6, r1, r1, r4)
        L72:
            com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent r0 = r8.getContent()
            if (r0 == 0) goto L99
            int r1 = r0.getCommentContentType()
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0MPW r0 = r0.getAwemeComment()
            r0.LJIJJLI()
            r0 = 4
            if (r1 != r0) goto L99
        L88:
            r1 = 2131383831(0x7f0a5617, float:1.8388047E38)
            if (r4 == 0) goto Lf2
            android.view.View r0 = r7.getItemView()
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r1)
            X.C1707880uR5.LJFF(r0)
        L98:
            return
        L99:
            r4 = 0
            goto L88
        L9b:
            com.facebook.drawee.interfaces.DraweeHierarchy r1 = r5.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r1 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r1
            if (r1 == 0) goto La8
            com.facebook.drawee.drawable.ScalingUtils$ScaleType r0 = com.facebook.drawee.drawable.ScalingUtils.ScaleType.CENTER_CROP
            r1.setActualImageScaleType(r0)
        La8:
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            if (r1 == 0) goto Lbd
            int r0 = com.im.infra.utils.DuxUnitExtensionKt.LJII(r2)
            r1.width = r0
            r0 = 1123287040(0x42f40000, float:122.0)
            int r0 = com.im.infra.utils.DuxUnitExtensionKt.LJII(r0)
            r1.height = r0
            r3 = r1
        Lbd:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r3)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r3 = new com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams
            r3.<init>(r5)
            r3.setUrlModel(r6)
            android.graphics.drawable.ColorDrawable r2 = new android.graphics.drawable.ColorDrawable
            android.content.Context r1 = r5.getContext()
            r0 = 2131099712(0x7f060040, float:1.7811785E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.<init>(r0)
            r3.LJJIIJ = r2
            java.lang.String r0 = "cause_CommentShareViewHolder"
            r3.setCallerId(r0)
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(r3)
            goto L72
        Le3:
            r0 = 0
            goto L59
        Le6:
            r0 = 1094713344(0x41400000, float:12.0)
            int r0 = com.im.infra.utils.DuxUnitExtensionKt.LJII(r0)
            float r0 = (float) r0
            goto L3e
        Lef:
            r6 = r3
            goto Lb
        Lf2:
            android.view.View r0 = r7.getItemView()
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r1)
            X.C1707880uR5.LIZLLL(r0)
            return
        Lfe:
            android.view.View r0 = r7.getItemView()
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r2)
            X.C1707880uR5.LIZLLL(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commentshare.CommentShareCellUI.bindCommentCover(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commentshare.CommentShareState):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19b3, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    public final void enterFeedCommentPage(View view, SessionInfo sessionInfo) {
        Message message;
        Message message2;
        AdapterController<Message> adapterController = getAdapterController();
        if (adapterController == null) {
            return;
        }
        CommentShareState mState = getMState();
        if (mState != null) {
            message = mState.getMessage();
        } else {
            message = null;
        }
        C1724700usD.LJIILJJIL(message);
        CommentShareState mState2 = getMState();
        if (mState2 != null && (message2 = mState2.getMessage()) != null) {
            C574910MZy.LIZ(message2, sessionInfo, view, getMessageModel(), CollectionsKt___CollectionsKt.toMutableList((Collection) adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)));
        }
    }

    private final void bindTextColor(boolean z, Message message) {
        Integer numLJI = ChatBubbleHelper.LJI(message);
        if (z && numLJI != null && message != null) {
            IMMsgTextView iMMsgTextView = this.commentTextView;
            if (iMMsgTextView != null) {
                iMMsgTextView.LIZLLL(numLJI.intValue(), message, "");
            }
            TextView textView = this.commentUserTextView;
            if (textView != null) {
                textView.setTextColor(numLJI.intValue());
            }
            TextView textView2 = this.commentUserTextViewRight;
            if (textView2 != null) {
                textView2.setTextColor(numLJI.intValue());
                return;
            }
            return;
        }
        LinearLayout linearLayout = this.commentTextContainer;
        if (linearLayout == null) {
            return;
        }
        float f = 12;
        float f2 = 8;
        linearLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((CommentShareState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(CommentShareState state, int i, List<? extends Object> payloads) {
        String awemeId;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CommentShareContent content = state.getContent();
        if (content != null) {
            content.setCommentValid(isCommentValid());
        }
        updateWallpaperMask(state);
        Message message = state.getMessage();
        Intrinsics.checkNotNull(message);
        updateContentBg(message);
        bindCommentContentText(state);
        bindMediaCover(state);
        bindCommentCover(state);
        setLocation(state);
        checkStatus(state);
        bindTextColor(state.getShowMsgBubble(), state.getMessage());
        InterfaceC1744050vNQ aweme = PlatformAbility.LIZIZ.getAweme();
        CommentShareContent content2 = state.getContent();
        if (content2 != null) {
            awemeId = content2.getAwemeId();
        } else {
            awemeId = null;
        }
        if (aweme.LLIIJLIL(awemeId)) {
            View view = this.playIcon;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.playIcon;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(0);
    }
}
