package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.comment;

import O.O;
import X.AbstractC1714740uc9;
import X.C0MYS;
import X.C1707880uR5;
import X.C558280LoF;
import X.C571650MNk;
import X.C575070MaE;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.comment.HotspotCommentShareViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HotspotCommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HotspotCommentShareViewHolder extends BasicViewHolder<C571650MNk> {
    public TextView M4;
    public TextView N4;
    public LinearLayout O4;
    public IMMsgTextView P4;
    public View Q4;
    public final RecyclerView R4;
    public final AbstractC1714740uc9 S4;
    public final AdapterController<Message> T4;
    public final Lazy U4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eep);
        this.N4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eer);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eeq);
        this.O4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eds);
        this.P4 = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.edr);
        View view = this.y;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ee0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.Q4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 132));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        String conversationId;
        if (!z) {
            SessionInfo sessionInfo = this.n4;
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotspotCommentShareViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.R4 = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
        this.S4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        this.T4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
        this.U4 = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(itemView, this, 24));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (R2(isWallpaperFinalSet())) {
            View view = this.v;
            if (view != null) {
                C1707880uR5.LIZLLL(view);
            }
            View view2 = this.Q4;
            if (view2 != null) {
                C1707880uR5.LJFF(view2);
                return;
            }
            return;
        }
        View view3 = this.Q4;
        if (view3 != null) {
            C1707880uR5.LIZLLL(view3);
        }
        super.n4(msg);
    }

    public final void o4(C0MYS c0mys) {
        int color;
        if (CommonExtKt.LJIL(Z2())) {
            color = c0mys.LIZLLL;
        } else if (Z2().isSelf()) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            color = ImResUtilKt.getColor(context, R.color.__res_0x7f060096);
        } else {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            color = ImResUtilKt.getColor(context2, R.color.TextSecondary);
        }
        IMMsgTextView iMMsgTextView = this.P4;
        if (iMMsgTextView != null) {
            iMMsgTextView.setTextColor(color);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZ.setBackgroundColor(0);
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
        if (msg.isSelf()) {
            TextView textView = this.M4;
            if (textView != null) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setTextColor(ImResUtilKt.getColor(context, R.color.__res_0x7f060096));
            }
            TextView textView2 = this.N4;
            if (textView2 != null) {
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView2.setTextColor(ImResUtilKt.getColor(context2, R.color.__res_0x7f060096));
            }
            LinearLayout linearLayout = this.O4;
            if (linearLayout != null) {
                linearLayout.setBackground((Drawable) this.U4.getValue());
            }
        } else {
            TextView textView3 = this.M4;
            if (textView3 != null) {
                Context context3 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                textView3.setTextColor(ImResUtilKt.getColor(context3, R.color.__res_0x7f060198));
            }
            TextView textView4 = this.N4;
            if (textView4 != null) {
                Context context4 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                textView4.setTextColor(ImResUtilKt.getColor(context4, R.color.__res_0x7f060198));
            }
            LinearLayout linearLayout2 = this.O4;
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundResource(c0mysLIZ.LIZ);
            }
        }
        o4(c0mysLIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MNh
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return CommonExtKt.LJIL(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return CommonExtKt.LJIL(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return CommonExtKt.LJIL(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (super.LJFF() && CommonExtKt.LJIL(this.LIZIZ)) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(message, baseContent, this, context) { // from class: X.0MNf
            public final /* synthetic */ BaseContent LJIIIZ;
            public final /* synthetic */ HotspotCommentShareViewHolder LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJFF(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                super.LJFF(v);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                super.LJIIJ(v);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                HotspotCommentShareContent hotspotCommentShareContent;
                Intrinsics.checkNotNullParameter(v, "v");
                IMMsgTextView iMMsgTextView = this.LJIIJ.P4;
                if (iMMsgTextView != null) {
                    BaseContent baseContent2 = this.LJIIIZ;
                    String commentText = null;
                    if ((baseContent2 instanceof HotspotCommentShareContent) && (hotspotCommentShareContent = (HotspotCommentShareContent) baseContent2) != null) {
                        commentText = hotspotCommentShareContent.getCommentText();
                    }
                    IMMsgTextViewKt.LIZJ(iMMsgTextView, commentText, "bpea-im_comment_share_message_long_click_copy");
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                HotspotCommentShareContent hotspotCommentShareContent;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIIZ;
                String commentText = null;
                if ((baseContent2 instanceof HotspotCommentShareContent) && (hotspotCommentShareContent = (HotspotCommentShareContent) baseContent2) != null) {
                    commentText = hotspotCommentShareContent.getCommentText();
                }
                if (IMExtensionsKt.isNonNullOrEmpty(commentText)) {
                    Intrinsics.checkNotNull(commentText);
                    C205157159k.LIZ(commentText);
                }
            }

            {
                this.LJIIIZ = baseContent;
                this.LJIIJ = this;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        String commentText;
        String commentText2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        HotspotCommentShareContent hotspotCommentShareContent = (HotspotCommentShareContent) item.LIZIZ;
        if (hotspotCommentShareContent != null) {
            hotspotCommentShareContent.setCommentValid(CommonExtKt.LJIL(Z2()));
        }
        String str = "";
        if (CommonExtKt.LJIL(Z2())) {
            IMMsgTextView iMMsgTextView = this.P4;
            if (iMMsgTextView != null) {
                Message messageZ2 = Z2();
                HotspotCommentShareContent hotspotCommentShareContent2 = (HotspotCommentShareContent) item.LIZIZ;
                if (hotspotCommentShareContent2 != null && (commentText2 = hotspotCommentShareContent2.getCommentText()) != null) {
                    str = commentText2;
                }
                IMMsgTextViewKt.LJFF(iMMsgTextView, messageZ2, str, this.u2);
            }
        } else {
            IMMsgTextView iMMsgTextView2 = this.P4;
            if (iMMsgTextView2 != null) {
                HotspotCommentShareContent hotspotCommentShareContent3 = (HotspotCommentShareContent) item.LIZIZ;
                if (hotspotCommentShareContent3 != null && (commentText = hotspotCommentShareContent3.getCommentText()) != null) {
                    str = commentText;
                }
                iMMsgTextView2.setText(str);
            }
            o4(MessageCellStyleHelper.LIZ(Z2().isSelf()));
        }
        HotspotCommentShareContent hotspotCommentShareContent4 = (HotspotCommentShareContent) item.LIZIZ;
        if (hotspotCommentShareContent4 != null) {
            TextView textView = this.M4;
            if (textView != null) {
                textView.setText(O.C("分享 @", hotspotCommentShareContent4.getCommentUserName()));
            }
            TextView textView2 = this.N4;
            if (textView2 != null) {
                textView2.setText(" 的评论:");
            }
        }
        if (!CommonExtKt.LJIL(Z2())) {
            Q3();
        }
    }
}
