package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh;

import X.C0MYS;
import X.C0MYY;
import X.C1709040uSx;
import X.C1722340uoP;
import X.C1729600v07;
import X.C1736770vBg;
import X.C1743720vMt;
import X.C20861016dR;
import X.C571770MNw;
import X.C574430MYc;
import X.C576160Mbz;
import X.InterfaceC1709500uTh;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.transfer.card.GroupSplitBillViewHolder;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultViewHolder extends BasicViewHolder<C574430MYc> {
    public ViewGroup M4;
    public TextView N4;
    public final Lazy O4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return this instanceof GroupSplitBillViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final View provideAllContentWallpaperMaskView() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C571770MNw O3() {
        return new C571770MNw(R.id.content, false, false, 6);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        TextView textView;
        Drawable background;
        super.s3();
        this.M4 = (ViewGroup) H2(R.id.content);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null && (background = contentViewContainer.LIZ.getBackground()) != null) {
            background.setAutoMirrored(true);
        }
        View view = this.y;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rm0);
        } else {
            textView = (TextView) H2(R.id.rm0);
        }
        this.N4 = textView;
        if (textView != null) {
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setMaxWidth(C1743720vMt.LIZ(0, context, false));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.n4(msg);
        C576160Mbz.LIZJ(this);
        ABIMExperienceOptPart1.LJIJ(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.O4 = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(itemView, this, 21));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        boolean z;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        T t2 = this.v2;
        if (t2 != 0 && true == t2.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        C0MYS c0mysLIZIZ = MessageCellStyleHelper.LIZIZ(z);
        Context context = this.itemView.getContext();
        if (msg.isRecalled()) {
            i = c0mysLIZIZ.LJFF;
        } else {
            msg.isSelf();
            i = c0mysLIZIZ.LIZLLL;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        TextView textView = this.N4;
        if (textView != null) {
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZJ(true ^ msg.isRecalled());
        }
        if (this.O4.getValue() != null && msg.isSelf()) {
            ContentViewContainer contentViewContainer2 = this.x;
            if (contentViewContainer2 != null) {
                C1722340uoP c1722340uoP = (C1722340uoP) this.O4.getValue();
                Intrinsics.checkNotNull(c1722340uoP);
                contentViewContainer2.LIZ(c1722340uoP);
                return;
            }
            return;
        }
        if (C1709040uSx.LJIILL(msg)) {
            i2 = c0mysLIZIZ.LIZIZ;
        } else {
            i2 = c0mysLIZIZ.LIZ;
        }
        ContentViewContainer contentViewContainer3 = this.x;
        if (contentViewContainer3 == null) {
            return;
        }
        contentViewContainer3.LIZIZ(i2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new C0MYY(message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        Message message = item.LIZ;
        TextContent textContent = (TextContent) item.LIZIZ;
        if (textContent != null) {
            if (textContent.isDefault()) {
                C0MYS c0mysLIZIZ = MessageCellStyleHelper.LIZIZ(message.isSelf());
                if (item.LIZ.getMsgType() == 502) {
                    DefaultFlavorService.LIZIZ().LJJJ();
                }
                if (C1736770vBg.LJIIJJI(message)) {
                    if (C20861016dR.LIZIZ()) {
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZIZ.LJIILL);
                        String string = this.itemView.getContext().getString(R.string.__res_0x7f114d45);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        MessageViewHelper.LJIILJJIL(this.itemView.getContext(), this.N4, textContent.getText(), string, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, message);
                        return;
                    }
                    TextView textView = this.N4;
                    if (textView == null) {
                        return;
                    }
                    textView.setText(textContent.getText());
                    return;
                }
                String strLJIIJJI = C1729600v07.LJIIJJI(message);
                if (strLJIIJJI != null && strLJIIJJI.length() != 0) {
                    SpannableString spannableString = new SpannableString(strLJIIJJI);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198)), 0, strLJIIJJI.length(), 18);
                    TextView textView2 = this.N4;
                    if (textView2 == null) {
                        return;
                    }
                    textView2.setText(spannableString);
                    return;
                }
                MessageViewHelper.LJIJ(this.N4, textContent.getText(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZIZ.LJIILL));
                return;
            }
            TextView textView3 = this.N4;
            if (textView3 == null) {
                return;
            }
            textView3.setText(textContent.getText());
        }
    }
}
