package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.share;

import X.C1743720vMt;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C571770MNw;
import X.C573610MUy;
import X.C574760MZj;
import X.C575070MaE;
import X.InterfaceC1709500uTh;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.text.DynamicLayout;
import android.text.Layout;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public final class ShareMergeViewHolder extends BasicViewHolder<C573610MUy> {
    public final int M4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C571770MNw O3() {
        return new C571770MNw(R.id.ohi, false, false, 6);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ShareMergeDataManager.LIZLLL;
        if (C574760MZj.LIZ(Z2())) {
            NoticeSessionUtilsKt.LIZJ("preload share merge", new ALambdaS844S0100000_13(this, 426), true);
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("event_type", "show");
        C1866710yZG.LJFF("message_share_card", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 145));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ohi);
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        IMViewExtKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C1743720vMt.LIZ(0, context, false));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMergeViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.M4 = C1743720vMt.LIZ(0, context, false);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MZh
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZIZ() {
                return super.LIZIZ();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final String o4(DmtTextView dmtTextView, String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'\n'}, false, 0, 6, (Object) null);
        StringBuilder sb = new StringBuilder();
        int paddingStart = (this.M4 - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ohi).getPaddingStart()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ohi).getPaddingEnd();
        int size = listSplit$default.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("\n");
            }
            sb.append((String) listSplit$default.get(i));
            if (new DynamicLayout(EmojiViewHelper.LJIIIZ(dmtTextView.getContext(), sb, dmtTextView.getLineHeight(), "ShareMergeViewHolder.handlerSubTitle", "chat_room_msg"), dmtTextView.getPaint(), paddingStart, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() >= 3) {
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a6  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r19, int r20, java.util.List r21) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.share.ShareMergeViewHolder.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
