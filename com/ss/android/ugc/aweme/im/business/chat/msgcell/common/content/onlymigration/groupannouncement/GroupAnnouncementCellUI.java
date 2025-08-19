package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupannouncement;

import X.C05I4;
import X.C0MYS;
import X.C1722340uoP;
import X.C20848916bU;
import X.C574510MYk;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupAnnouncementContent;
import com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupAnnouncementCellUI extends AbsCellUI<GroupAnnouncementState> {
    public GroupAnnouncementContent currentContent;
    public Message currentMessage;
    public View divider;
    public C1722340uoP dynamicDrawable;
    public ImageView icon;
    public LinearLayout titleLayout;
    public RichTextSpanInterceptNoTextView tvContent;
    public DmtTextView tvTitle;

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

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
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
    }

    public final void initViewRefs(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zub);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.titleLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.icon = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.tvTitle = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.tvContent = (RichTextSpanInterceptNoTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.evc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.divider = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View contentView = getMHolderContext().getContentView();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.dynamicDrawable = new C1722340uoP((RecyclerView) InjectionViewModelKt.LIZIZ(context, "recycler_view"), itemView, contentView);
    }

    private final void updateContentBg(Message message) {
        View contentView;
        View contentView2;
        View contentView3;
        if (message == null) {
            return;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(message.isSelf());
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = null;
        if (message.isSelf()) {
            InterfaceC581950MlK mHolderContext = getMHolderContext();
            if (mHolderContext != null && (contentView3 = mHolderContext.getContentView()) != null) {
                C1722340uoP c1722340uoP = this.dynamicDrawable;
                if (c1722340uoP == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dynamicDrawable");
                    c1722340uoP = null;
                }
                contentView3.setBackground(c1722340uoP);
            }
        } else {
            InterfaceC581950MlK mHolderContext2 = getMHolderContext();
            if (mHolderContext2 != null && (contentView = mHolderContext2.getContentView()) != null) {
                contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
            }
        }
        DmtTextView dmtTextView = this.tvTitle;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            dmtTextView = null;
        }
        DmtTextView dmtTextView2 = this.tvTitle;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            dmtTextView2 = null;
        }
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIJJLI));
        View view = this.divider;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("divider");
            view = null;
        }
        view.setBackgroundResource(c0mysLIZ.LJIL);
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = this.tvContent;
        if (richTextSpanInterceptNoTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
            richTextSpanInterceptNoTextView2 = null;
        }
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView3 = this.tvContent;
        if (richTextSpanInterceptNoTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
        } else {
            richTextSpanInterceptNoTextView = richTextSpanInterceptNoTextView3;
        }
        richTextSpanInterceptNoTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(richTextSpanInterceptNoTextView.getContext(), c0mysLIZ.LIZLLL));
        InterfaceC581950MlK mHolderContext3 = getMHolderContext();
        if (mHolderContext3 != null && (contentView2 = mHolderContext3.getContentView()) != null) {
            contentView2.setEnabled(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1903, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((GroupAnnouncementState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GroupAnnouncementState state, int i, List<? extends Object> payloads) {
        FixWidthFrameLayout fixWidthFrameLayout;
        String conversationId;
        Conversation conversationLJJIJLIJ;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.currentContent = state.getContent$im_chatroom_base_release();
        updateContentBg(getCurrentMessage());
        GroupAnnouncementContent groupAnnouncementContent = this.currentContent;
        ImageView imageView = null;
        if (groupAnnouncementContent != null) {
            DmtTextView dmtTextView = this.tvTitle;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                dmtTextView = null;
            }
            dmtTextView.setText(groupAnnouncementContent.getTitle());
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            boolean z = false;
            if (cellInteractLIZ != null && cellInteractLIZ.LIZIZ()) {
                z = true;
            }
            C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(z);
            int i2 = c0mysLIZ.LJIILL;
            boolean z2 = c0mysLIZ.LJIILLIIL;
            if (groupAnnouncementContent.getLinkContent() != null) {
                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.tvContent;
                if (richTextSpanInterceptNoTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                    richTextSpanInterceptNoTextView = null;
                }
                C574510MYk.LIZ(richTextSpanInterceptNoTextView, groupAnnouncementContent.getLinkContent(), null, z2, i2);
            } else {
                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = this.tvContent;
                if (richTextSpanInterceptNoTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                    richTextSpanInterceptNoTextView2 = null;
                }
                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView3 = this.tvContent;
                if (richTextSpanInterceptNoTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                    richTextSpanInterceptNoTextView3 = null;
                }
                String announcement = groupAnnouncementContent.getAnnouncement();
                CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
                if (cellInteractLIZ2 != null && (conversationLJJIJLIJ = cellInteractLIZ2.LJJIJLIJ()) != null) {
                    conversationId = conversationLJJIJLIJ.getConversationId();
                } else {
                    conversationId = null;
                }
                richTextSpanInterceptNoTextView2.setText(C20848916bU.LJIIJ(richTextSpanInterceptNoTextView3, announcement, conversationId, i2, z2));
            }
            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView4 = this.tvContent;
            if (richTextSpanInterceptNoTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                richTextSpanInterceptNoTextView4 = null;
            }
            richTextSpanInterceptNoTextView4.requestLayout();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.c_b_res_0x7f0a1945);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            fixWidthFrameLayout.setForceDoubleMargin(true);
        }
        if (!TiktokSkinHelper.isNightMode() && !getCurrentMessage().isSelf()) {
            ImageView imageView2 = this.icon;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("icon");
            } else {
                imageView = imageView2;
            }
            imageView.setImageResource(R.drawable.im_icon_group_announcement_msg_dark);
            return;
        }
        ImageView imageView3 = this.icon;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icon");
        } else {
            imageView = imageView3;
        }
        imageView.setImageResource(R.drawable.im_icon_group_announcement_msg);
    }
}
