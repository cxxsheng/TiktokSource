package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd;

import X.C0MYS;
import X.C1722340uoP;
import X.C571140MLl;
import X.C575070MaE;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextWelcomeViewHolder;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TextWelcomeViewHolder extends BasicViewHolder<C571140MLl> {
    public IMMsgTextView M4;
    public final RecyclerView N4;
    public final Lazy O4;
    public TextContent P4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.M4 = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xe8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextWelcomeViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.N4 = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
        this.O4 = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(itemView, this, 27));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final boolean handleContentLongClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        IMMsgTextView iMMsgTextView = this.M4;
        if (iMMsgTextView != null) {
            IMMsgTextViewKt.LJIIIIZZ(iMMsgTextView, Z2(), this.P4, this);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        int i;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        if (this.O4.getValue() != null && this.u2) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZ((C1722340uoP) this.O4.getValue());
            }
        } else {
            ContentViewContainer contentViewContainer2 = this.x;
            if (contentViewContainer2 != null) {
                contentViewContainer2.LIZIZ(c0mysLIZ.LIZ);
            }
        }
        Context context = this.itemView.getContext();
        if (msg.isRecalled()) {
            i = c0mysLIZ.LJFF;
        } else {
            i = c0mysLIZ.LIZLLL;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        IMMsgTextView iMMsgTextView = this.M4;
        if (iMMsgTextView != null) {
            iMMsgTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        ContentViewContainer contentViewContainer3 = this.x;
        if (contentViewContainer3 != null) {
            contentViewContainer3.LIZJ(!msg.isRecalled());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MLz
            public final boolean LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return this.LJIIIZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean x0() {
                DefaultFlavorService.LIZIZ().LJJJI();
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                TextContent textContent;
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
                if (baseContent instanceof TextContent) {
                    textContent = (TextContent) baseContent;
                } else {
                    textContent = null;
                }
                boolean z2 = true;
                if (textContent != null && textContent.isDefault() && C1736770vBg.LJIIJJI(message)) {
                    z2 = false;
                }
                this.LJIIIZ = z2;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(message, baseContent, this, context) { // from class: X.0MM0
            public final /* synthetic */ BaseContent LJIIIZ;
            public final /* synthetic */ TextWelcomeViewHolder LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIIZ;
                Intrinsics.checkNotNull(baseContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent");
                String text = ((TextContent) baseContent2).getText();
                if (C1748690vUu.LIZ(text)) {
                    Intrinsics.checkNotNull(text);
                    C205157159k.LIZ(text);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                Intrinsics.checkNotNullParameter(v, "v");
                TextWelcomeViewHolder textWelcomeViewHolder = this.LJIIJ;
                IMMsgTextView iMMsgTextView = textWelcomeViewHolder.M4;
                if (iMMsgTextView != null) {
                    IMMsgTextViewKt.LIZIZ(iMMsgTextView, textWelcomeViewHolder.P4);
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
        FixWidthFrameLayout fixWidthFrameLayout;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        TextContent textContent = (TextContent) item.LIZIZ;
        if (textContent != null) {
            this.P4 = textContent;
            IMMsgTextView iMMsgTextView = this.M4;
            if (iMMsgTextView != null) {
                IMMsgTextViewKt.LJII(iMMsgTextView, Z2(), textContent, false, false, this.u2, null, null, 104);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            fixWidthFrameLayout.setForceDoubleMargin(true);
        }
    }
}
