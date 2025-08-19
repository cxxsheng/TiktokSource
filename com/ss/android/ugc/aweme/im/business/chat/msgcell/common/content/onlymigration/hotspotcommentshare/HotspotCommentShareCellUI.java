package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.hotspotcommentshare;

import O.O;
import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MYS;
import X.C1707880uR5;
import X.C1722340uoP;
import X.C571650MNk;
import X.C571670MNm;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HotspotCommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HotspotCommentShareCellUI extends AbsCellUI<HotspotCommentShareState> {
    public AdapterController<Message> adapterController;
    public LinearLayout commentTextContainer;
    public IMMsgTextView commentTextView;
    public TextView commentUserTextView;
    public LinearLayout commentUserTextViewLl;
    public TextView commentUserTextViewRight;
    public HotspotCommentShareContent currentContent;
    public Message currentMessage;
    public boolean isSelfMessage;
    public AbstractC1714740uc9 messageModel;
    public View myWallPaperMask;
    public RecyclerView recyclerView;
    public final Lazy textDyDrawableBg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 346));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final C1722340uoP getTextDyDrawableBg() {
        return (C1722340uoP) this.textDyDrawableBg$delegate.getValue();
    }

    private final boolean isCommentValid() {
        return CommonExtKt.LJIL(getCurrentMessage());
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final void checkStatus() {
        CellInteract cellInteractLIZ;
        LikePanelCellLogic likePanelCellLogic;
        if (!isCommentValid() && (cellInteractLIZ = getMHolderContext().LIZ()) != null && (likePanelCellLogic = (LikePanelCellLogic) cellInteractLIZ.LJIJI(LikePanelCellLogic.class)) != null) {
            likePanelCellLogic.forceHide();
        }
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(HotspotCommentShareCellLogic.class);
        }
        return null;
    }

    private final boolean isWallpaperFinalSet() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ == null || !cellInteractLIZ.isWallpaperFinalSet()) {
            return false;
        }
        return true;
    }

    private final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 29);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void enterFeedCommentPage(View view) {
        if (this.messageModel == null || this.adapterController == null) {
            return;
        }
        C571670MNm.LIZIZ(getCurrentMessage(), getMSessionInfo(), view);
    }

    private final void updateWallpaperMask(Message message) {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && cellInteractLIZ.LJII(isWallpaperFinalSet())) {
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

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindCommentContentText(C571650MNk c571650MNk) {
        String commentText;
        String commentText2;
        String str = "";
        if (isCommentValid()) {
            IMMsgTextView iMMsgTextView = this.commentTextView;
            if (iMMsgTextView != null) {
                Message currentMessage = getCurrentMessage();
                HotspotCommentShareContent hotspotCommentShareContent = (HotspotCommentShareContent) c571650MNk.LIZIZ;
                if (hotspotCommentShareContent != null && (commentText2 = hotspotCommentShareContent.getCommentText()) != null) {
                    str = commentText2;
                }
                IMMsgTextViewKt.LJFF(iMMsgTextView, currentMessage, str, this.isSelfMessage);
            }
        } else {
            IMMsgTextView iMMsgTextView2 = this.commentTextView;
            if (iMMsgTextView2 != null) {
                HotspotCommentShareContent hotspotCommentShareContent2 = (HotspotCommentShareContent) c571650MNk.LIZIZ;
                if (hotspotCommentShareContent2 != null && (commentText = hotspotCommentShareContent2.getCommentText()) != null) {
                    str = commentText;
                }
                iMMsgTextView2.setText(str);
            }
            updateContentTextColor(MessageCellStyleHelper.LIZ(getCurrentMessage().isSelf()));
        }
        HotspotCommentShareContent hotspotCommentShareContent3 = (HotspotCommentShareContent) c571650MNk.LIZIZ;
        if (hotspotCommentShareContent3 != null) {
            TextView textView = this.commentUserTextView;
            if (textView != null) {
                textView.setText(O.C("分享 @", hotspotCommentShareContent3.getCommentUserName()));
            }
            TextView textView2 = this.commentUserTextViewRight;
            if (textView2 != null) {
                textView2.setText(" 的评论:");
            }
        }
    }

    private final void initViewRefs(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.commentUserTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eep);
        this.commentUserTextViewRight = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eer);
        this.commentUserTextViewLl = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eeq);
        this.commentTextContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eds);
        this.commentTextView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.edr);
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.ee0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.myWallPaperMask = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final void updateContentTextColor(C0MYS c0mys) {
        int color;
        if (isCommentValid()) {
            color = c0mys.LIZLLL;
        } else if (getCurrentMessage().isSelf()) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            color = ImResUtilKt.getColor(context, R.color.__res_0x7f060096);
        } else {
            Context context2 = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            color = ImResUtilKt.getColor(context2, R.color.TextSecondary);
        }
        IMMsgTextView iMMsgTextView = this.commentTextView;
        if (iMMsgTextView != null) {
            iMMsgTextView.setTextColor(color);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        initViewRefs(contentView);
        setOnClickListener();
        this.messageModel = (AbstractC1714740uc9) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "message_model");
        this.adapterController = (AdapterController) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "DelegateAdapter");
        this.recyclerView = (RecyclerView) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "recycler_view");
    }

    private final void updateContentBg(Message message) {
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundColor(0);
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(message.isSelf());
        if (message.isSelf()) {
            TextView textView = this.commentUserTextView;
            if (textView != null) {
                Context context = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setTextColor(ImResUtilKt.getColor(context, R.color.__res_0x7f060096));
            }
            TextView textView2 = this.commentUserTextViewRight;
            if (textView2 != null) {
                Context context2 = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView2.setTextColor(ImResUtilKt.getColor(context2, R.color.__res_0x7f060096));
            }
            LinearLayout linearLayout = this.commentTextContainer;
            if (linearLayout != null) {
                linearLayout.setBackground(getTextDyDrawableBg());
            }
        } else {
            TextView textView3 = this.commentUserTextView;
            if (textView3 != null) {
                Context context3 = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                textView3.setTextColor(ImResUtilKt.getColor(context3, R.color.__res_0x7f060198));
            }
            TextView textView4 = this.commentUserTextViewRight;
            if (textView4 != null) {
                Context context4 = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                textView4.setTextColor(ImResUtilKt.getColor(context4, R.color.__res_0x7f060198));
            }
            LinearLayout linearLayout2 = this.commentTextContainer;
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundResource(c0mysLIZ.LIZ);
            }
        }
        updateContentTextColor(c0mysLIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19b8, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((HotspotCommentShareState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(HotspotCommentShareState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.currentContent = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateWallpaperMask(getCurrentMessage());
        updateContentBg(getCurrentMessage());
        HotspotCommentShareContent hotspotCommentShareContent = this.currentContent;
        if (hotspotCommentShareContent != null) {
            hotspotCommentShareContent.setCommentValid(isCommentValid());
        }
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.comment.HotspotCommentShareData");
        bindCommentContentText((C571650MNk) c0mxr);
        checkStatus();
    }
}
