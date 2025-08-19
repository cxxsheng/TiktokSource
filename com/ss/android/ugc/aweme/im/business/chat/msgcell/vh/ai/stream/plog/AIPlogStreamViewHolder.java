package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.plog;

import X.C0MXT;
import X.C0MYS;
import X.C0MZP;
import X.C1702080uHj;
import X.C1CRP;
import X.C575170MaO;
import X.C576160Mbz;
import X.C576290McC;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown.IMMarkDownMsgTextView;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AIPlogStreamViewHolder extends BasicViewHolder<C575170MaO> {
    public C1CRP M4;
    public View N4;
    public final RecyclerView O4;
    public final Lazy P4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final View provideTextContentContainer() {
        return this.N4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final Drawable provideTextDyDrawableBgIfNeed() {
        return (Drawable) this.P4.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        C1CRP richTextSpanInterceptNoTextView;
        super.s3();
        IMMarkDownMsgTextView iMMarkDownMsgTextView = (IMMarkDownMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
        if (iMMarkDownMsgTextView != null) {
            richTextSpanInterceptNoTextView = iMMarkDownMsgTextView.getRichTextSpanInterceptNoTextView();
        } else {
            richTextSpanInterceptNoTextView = null;
        }
        this.M4 = richTextSpanInterceptNoTextView;
        this.N4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0a4_res_0x7f0aab8e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIPlogStreamViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.O4 = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
        this.P4 = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(this, itemView, 22));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        C1702080uHj c1702080uHj;
        Object obj;
        int i;
        C1702080uHj c1702080uHj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C576290McC c576290McC = this.T1;
        boolean z = false;
        if (c576290McC != null && !c576290McC.LIZIZ()) {
            z = true;
        }
        C0MZP c0mzp = null;
        if (!z) {
            T t2 = this.v2;
            if (t2 != 0) {
                c1702080uHj2 = t2.LIZLLL;
            } else {
                c1702080uHj2 = null;
            }
            C576160Mbz.LIZIZ(this, c1702080uHj2);
        } else {
            T t3 = this.v2;
            if (t3 != 0) {
                c1702080uHj = t3.LIZLLL;
            } else {
                c1702080uHj = null;
            }
            C576160Mbz.LIZLLL(this, c1702080uHj);
        }
        T t4 = this.v2;
        if (t4 != 0) {
            obj = t4.LIZLLL;
        } else {
            obj = null;
        }
        if ((obj instanceof C0MZP) && (c0mzp = (C0MZP) obj) != null && c0mzp.LJJLIIIIJ) {
            C0MXT.LIZIZ(Integer.valueOf(c0mzp.LJJLIIIJILLIZJL), new ALambdaS897S0100000_13(this, 376));
        } else {
            C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
            Context context = this.itemView.getContext();
            if (msg.isRecalled()) {
                i = c0mysLIZ.LJFF;
            } else {
                boolean z2 = this.u2;
                i = c0mysLIZ.LIZLLL;
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
            C1CRP c1crp = this.M4;
            if (c1crp != null) {
                c1crp.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            if (c0mzp != null) {
                c0mzp.LJJLIIIJILLIZJL = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            }
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZJ(!msg.isRecalled());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        C1CRP c1crp = this.M4;
        if (c1crp != null) {
            c1crp.setText(this.itemView.getContext().getString(R.string.__res_0x7f114653));
        }
    }
}
