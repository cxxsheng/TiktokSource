package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.p025default;

import X.C05I4;
import X.C0MYS;
import X.C1709040uSx;
import X.C1722340uoP;
import X.C1731290v2q;
import X.C1736770vBg;
import X.C1743720vMt;
import X.C20861016dR;
import X.C571770MNw;
import X.C574430MYc;
import X.InterfaceC1702450uIK;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultCellUI extends AbsCellUI<DefaultState> implements InterfaceC1702450uIK {
    public TextContent content;
    public final Lazy contentDyDrawableBg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 338));
    public Message currentMessage;
    public boolean isSelfMessage;
    public C574430MYc itemData;
    public ViewGroup mContentLayout;
    public TextView textView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final ViewGroup getMContentLayout() {
        return this.mContentLayout;
    }

    public final TextView getTextView() {
        return this.textView;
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

    private final C1722340uoP getContentDyDrawableBg() {
        return (C1722340uoP) this.contentDyDrawableBg$delegate.getValue();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.c_b_res_0x7f0a1945, this.isSelfMessage, false, 4);
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(DefaultCellLogic.class);
        }
        return null;
    }

    private final void initTextView() {
        TextView textView;
        if (getMHolderContext().getContentView() != null) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.rm0);
            } else {
                textView = null;
            }
        } else {
            textView = (TextView) bindView(R.id.rm0);
        }
        this.textView = textView;
        if (textView != null) {
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setMaxWidth(C1743720vMt.LIZ(0, context, false));
        }
    }

    public final void setMContentLayout(ViewGroup viewGroup) {
        this.mContentLayout = viewGroup;
    }

    public final void setTextView(TextView textView) {
        this.textView = textView;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Drawable background;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.mContentLayout = (ViewGroup) bindView(R.id.c_b_res_0x7f0a1945);
        View contentView = getMHolderContext().getContentView();
        if (contentView != null && (background = contentView.getBackground()) != null) {
            background.setAutoMirrored(true);
        }
        initTextView();
    }

    private final void updateContentBg(Message message) {
        int i;
        int i2;
        C574430MYc c574430MYc = this.itemData;
        boolean z = false;
        if (c574430MYc != null && true == c574430MYc.LIZIZ()) {
            z = true;
        }
        C0MYS c0mysLIZIZ = MessageCellStyleHelper.LIZIZ(z);
        Context context = getItemView().getContext();
        if (message.isRecalled()) {
            i = c0mysLIZIZ.LJFF;
        } else {
            i = c0mysLIZIZ.LIZLLL;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        TextView textView = this.textView;
        if (textView != null) {
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setEnabled(true ^ message.isRecalled());
        }
        if (getContentDyDrawableBg() != null && message.isSelf()) {
            View contentView2 = getMHolderContext().getContentView();
            if (contentView2 != null) {
                C1722340uoP contentDyDrawableBg = getContentDyDrawableBg();
                Intrinsics.checkNotNull(contentDyDrawableBg);
                contentView2.setBackground(contentDyDrawableBg);
                return;
            }
            return;
        }
        if (C1709040uSx.LJIILL(message)) {
            i2 = c0mysLIZIZ.LIZIZ;
        } else {
            i2 = c0mysLIZIZ.LIZ;
        }
        View contentView3 = getMHolderContext().getContentView();
        if (contentView3 == null) {
            return;
        }
        contentView3.setBackgroundResource(i2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d194d, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((DefaultState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(DefaultState state, int i, List<? extends Object> payloads) {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C574430MYc c574430MYc = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C574430MYc) {
            c574430MYc = (C574430MYc) obj;
        }
        this.itemData = c574430MYc;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        TextContent textContent = this.content;
        if (textContent != null) {
            if (textContent.isDefault()) {
                C0MYS c0mysLIZIZ = MessageCellStyleHelper.LIZIZ(getCurrentMessage().isSelf());
                if (getCurrentMessage().getMsgType() == 502) {
                    DefaultFlavorService.LIZIZ().LJJJ();
                }
                if (C1736770vBg.LJIIJJI(getCurrentMessage())) {
                    if (C20861016dR.LIZIZ()) {
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZIZ.LJIILL);
                        String string = getItemView().getContext().getString(R.string.__res_0x7f114d45);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        MessageViewHelper.LJIILJJIL(getItemView().getContext(), this.textView, textContent.getText(), string, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, getCurrentMessage());
                        return;
                    }
                    TextView textView = this.textView;
                    if (textView == null) {
                        return;
                    }
                    textView.setText(textContent.getText());
                    return;
                }
                String strLJI = C1731290v2q.LJI(getCurrentMessage());
                if (strLJI != null && strLJI.length() != 0) {
                    SpannableString spannableString = new SpannableString(strLJI);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060198)), 0, strLJI.length(), 18);
                    TextView textView2 = this.textView;
                    if (textView2 == null) {
                        return;
                    }
                    textView2.setText(spannableString);
                    return;
                }
                MessageViewHelper.LJIJ(this.textView, textContent.getText(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZIZ.LJIILL));
                return;
            }
            TextView textView3 = this.textView;
            if (textView3 == null) {
                return;
            }
            textView3.setText(textContent.getText());
        }
    }
}
