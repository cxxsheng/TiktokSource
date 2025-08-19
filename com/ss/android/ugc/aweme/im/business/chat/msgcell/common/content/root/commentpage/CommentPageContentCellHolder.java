package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage;

import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0MFH;
import X.C0MYS;
import X.C1707880uR5;
import X.C1722340uoP;
import X.C1732790v5G;
import X.C1746200vQt;
import X.C1865790yXm;
import X.C2234501CQz;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommentPageContentCellHolder extends AbsCellUI<CommentPageContentState> {
    public AdapterController<Message> adapterController;
    public LinearLayout commentTextContainer;
    public IMMsgTextView commentTextView;
    public TextView commentUserTextView;
    public LinearLayout commentUserTextViewLl;
    public TextView commentUserTextViewRight;
    public SmartImageView coverView;
    public TextView invalidAwemeTv;
    public View leftLine;
    public View mContentView;
    public LinearLayout mediaContainer;
    public FrameLayout mediaCoverFl;
    public AbstractC1714740uc9 messageModel;
    public View myWallPaperMask;
    public RecyclerView recyclerView;
    public View rightLine;
    public C1722340uoP textDyDrawableBg;

    public final void removeDmLikePanel() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        ImCellUseOpt2Settings.LIZ();
        return R.id.c_b_res_0x7f0a1945;
    }

    private final void checkStatus(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!C1732790v5G.LJIIIIZZ(message)) {
            removeDmLikePanel();
        }
    }

    private final void setOnClickListener(final CommentPageContentState commentPageContentState) {
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MNn
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                if (!C1373505Ja.LIZIZ(view, 500L) && LoaderUtil.INSTANCE.isNotNullOrEmpty(commentPageContentState.getJumpUrl())) {
                    SmartRouter.buildRoute(this.getItemView().getContext(), commentPageContentState.getJumpUrl()).open();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        initViewRefs(parent);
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

    public final boolean isCommentValid(Message message) {
        if (message == null || !CommonExtKt.LJIL(message) || !C1732790v5G.LJIIIIZZ(message)) {
            return false;
        }
        return true;
    }

    private final void updateContentTextColor(Message message) {
        int i;
        if (isCommentValid(message)) {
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

    private final void updateGravity(CommentPageContentState commentPageContentState) {
        ViewGroup.LayoutParams layoutParams;
        IMMsgTextView iMMsgTextView = this.commentTextView;
        if (iMMsgTextView != null) {
            layoutParams = iMMsgTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            if (Intrinsics.areEqual(commentPageContentState.isSender(), Boolean.TRUE)) {
                ((LinearLayout.LayoutParams) layoutParams).gravity = 8388613;
            } else {
                ((LinearLayout.LayoutParams) layoutParams).gravity = 8388611;
            }
        }
        IMMsgTextView iMMsgTextView2 = this.commentTextView;
        if (iMMsgTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(iMMsgTextView2, layoutParams);
        }
    }

    private final void bindLeftRightLine(Message message) {
        int iLJII;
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
        if (C1732790v5G.LJIIIIZZ(message)) {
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindMediaCover(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage.CommentPageContentState r4) {
        /*
            r3 = this;
            r2 = 0
            if (r4 == 0) goto L40
            com.bytedance.im.core.model.Message r0 = r4.getMsg()
            if (r0 == 0) goto L40
            boolean r1 = X.C1732790v5G.LJIIIIZZ(r0)
            r0 = 1
            if (r1 != r0) goto L40
        L10:
            r1 = 8
            if (r0 == 0) goto L31
            r3.bindCover(r4)
            android.widget.FrameLayout r0 = r3.mediaCoverFl
            if (r0 == 0) goto L1e
            r0.setVisibility(r2)
        L1e:
            android.widget.TextView r0 = r3.invalidAwemeTv
            if (r0 == 0) goto L25
            r0.setVisibility(r1)
        L25:
            if (r4 == 0) goto L30
            com.bytedance.im.core.model.Message r0 = r4.getMsg()
            if (r0 == 0) goto L30
            r3.bindLeftRightLine(r0)
        L30:
            return
        L31:
            android.widget.TextView r0 = r3.invalidAwemeTv
            if (r0 == 0) goto L38
            r0.setVisibility(r2)
        L38:
            android.widget.FrameLayout r0 = r3.mediaCoverFl
            if (r0 == 0) goto L25
            r0.setVisibility(r1)
            goto L25
        L40:
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage.CommentPageContentCellHolder.bindMediaCover(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage.CommentPageContentState):void");
    }

    private final void setLocation(CommentPageContentState commentPageContentState) {
        int i;
        LinearLayout linearLayout = this.mediaContainer;
        ViewGroup.LayoutParams layoutParams = null;
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            if (layoutParams2 != null) {
                if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                    if (Intrinsics.areEqual(commentPageContentState.isSender(), Boolean.TRUE)) {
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

    public final void updateContentBg(Message msg) {
        int i;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
        if (msg.isSelf()) {
            LinearLayout linearLayout = this.commentTextContainer;
            if (linearLayout != null) {
                linearLayout.setBackground(this.textDyDrawableBg);
            }
        } else {
            LinearLayout linearLayout2 = this.commentTextContainer;
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundResource(c0mysLIZ.LIZ);
            }
        }
        if (msg.isSelf()) {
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

    private final void bindCommentContentText(CommentPageContentState commentPageContentState) {
        String commentText;
        boolean zBooleanValue;
        String commentText2;
        boolean zIsCommentValid = isCommentValid(commentPageContentState.getMsg());
        CommentPageReplyContent content = commentPageContentState.getContent();
        if (content != null) {
            content.setCommentValid(zIsCommentValid);
        }
        String str = "";
        if (commentPageContentState.getMsg() != null && zIsCommentValid) {
            CommentPageReplyContent content2 = commentPageContentState.getContent();
            if (content2 != null && (commentText2 = content2.getCommentText(false)) != null) {
                str = commentText2;
            }
            IMMsgTextView iMMsgTextView = this.commentTextView;
            if (iMMsgTextView != null) {
                Message msg = commentPageContentState.getMsg();
                Boolean boolIsSender = commentPageContentState.isSender();
                if (boolIsSender != null) {
                    zBooleanValue = boolIsSender.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                IMMsgTextViewKt.LJFF(iMMsgTextView, msg, str, zBooleanValue);
            }
        } else {
            CommentPageReplyContent content3 = commentPageContentState.getContent();
            if (content3 != null && (commentText = content3.getCommentText(true)) != null) {
                str = commentText;
            }
            IMMsgTextView iMMsgTextView2 = this.commentTextView;
            if (iMMsgTextView2 != null) {
                iMMsgTextView2.setText(str);
            }
        }
        Message msg2 = commentPageContentState.getMsg();
        if (msg2 != null) {
            updateContentTextColor(msg2);
        }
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
        CommentPageReplyContent content4 = commentPageContentState.getContent();
        if (content4 != null) {
            TextView textView = this.commentUserTextView;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("分享 @");
                sb.append(content4.getCommentUserName());
                textView.setText(StringBuilderCache.release(sb));
            }
            TextView textView2 = this.commentUserTextViewRight;
            if (textView2 != null) {
                textView2.setText(" 的影视综评价:");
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
        Message msg3 = commentPageContentState.getMsg();
        if (msg3 != null) {
            updateContentBg(msg3);
        }
    }

    private final void bindCover(CommentPageContentState commentPageContentState) {
        GenericDraweeHierarchy hierarchy;
        if (this.coverView == null) {
            return;
        }
        CommentPageReplyContent content = commentPageContentState.getContent();
        ViewGroup.LayoutParams layoutParams = null;
        if (content != null && content.getYszCoverUrl() != null) {
            SmartImageView smartImageView = this.coverView;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
            }
            SmartImageView smartImageView2 = this.coverView;
            if (smartImageView2 != null && (hierarchy = smartImageView2.getHierarchy()) != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
            SmartImageView smartImageView3 = this.coverView;
            if (smartImageView3 != null) {
                ViewGroup.LayoutParams layoutParams2 = smartImageView3.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = DuxUnitExtensionKt.LJII(91.5f);
                    layoutParams2.height = DuxUnitExtensionKt.LJII(122.0f);
                    layoutParams = layoutParams2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, layoutParams);
            }
            C1746200vQt preloadPicData = commentPageContentState.getPreloadPicData();
            if (preloadPicData != null) {
                ImFrescoHelper.LJIIIZ(preloadPicData, this.coverView, null, null, new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060040)), false);
                return;
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.coverView);
            frescoLoadParams.setUrlModel(commentPageContentState.getYszCover());
            frescoLoadParams.setCallerId("cause_CommentShareViewHolder");
            SmartImageView smartImageView4 = this.coverView;
            Intrinsics.checkNotNull(smartImageView4);
            frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartImageView4.getContext(), R.color.__res_0x7f060040));
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    private final void initViewRefs(View view) {
        this.commentUserTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eep);
        this.commentUserTextViewRight = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eer);
        this.commentUserTextViewLl = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eeq);
        this.invalidAwemeTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l6d);
        this.mediaCoverFl = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_t);
        this.commentTextView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.edr);
        this.commentTextContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eds);
        this.mediaContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qnc);
        this.leftLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qn__res_0x7f0a6e96);
        this.rightLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qn__res_0x7f0a6e97);
        this.coverView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3);
        this.myWallPaperMask = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ee0);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.recyclerView = (RecyclerView) InjectionViewModelKt.LIZIZ(context, "recycler_view");
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.messageModel = (AbstractC1714740uc9) InjectionViewModelKt.LIZIZ(context2, "message_model");
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.adapterController = (AdapterController) InjectionViewModelKt.LIZIZ(context3, "DelegateAdapter");
        this.textDyDrawableBg = new C1722340uoP(this.recyclerView, view, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindCommentCover(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage.CommentPageContentState r8) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage.CommentPageContentCellHolder.bindCommentCover(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage.CommentPageContentState):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19b4, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        this.mContentView = viewLIZIZ;
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((CommentPageContentState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(CommentPageContentState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        updateGravity(state);
        if (state.getComment() != null) {
            bindCommentContentText(state);
            bindMediaCover(state);
            bindCommentCover(state);
            setLocation(state);
            setOnClickListener(state);
            Message msg = state.getMsg();
            if (msg != null) {
                checkStatus(msg);
                return;
            }
            return;
        }
        C1707880uR5.LIZLLL(getItemView());
    }
}
