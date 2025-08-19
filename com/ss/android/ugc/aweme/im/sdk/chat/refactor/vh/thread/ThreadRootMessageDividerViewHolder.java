package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.thread;

import X.C0MTB;
import X.C1740710vI2;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ThreadRootMessageDividerViewHolder extends BasicViewHolder<C0MTB> {
    public final TextView M4;
    public final Lazy N4;
    public final ChatListStillServiceLogic O4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean f4(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final int a3(Message message) {
        if (message != null) {
            return 0;
        }
        return b3(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadRootMessageDividerViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rm0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
        this.N4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 558));
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.O4 = (ChatListStillServiceLogic) RipsDslKt.getRipsService(context, ChatListStillServiceLogic.class, RipsScene.ChatRoom);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.n4(msg);
        if (isWallpaperFinalSet()) {
            TextView textView = this.M4;
            if (textView != null) {
                textView.setBackgroundResource(R.drawable.im_bg_notice_msg_wallpaper);
            }
            TextView textView2 = this.M4;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), R.color.__res_0x7f060f4e));
            }
        } else {
            TextView textView3 = this.M4;
            if (textView3 != null) {
                textView3.setBackgroundResource(0);
            }
            TextView textView4 = this.M4;
            if (textView4 != null) {
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView4.getContext(), R.color.__res_0x7f060198));
            }
        }
        int iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 2.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f);
        TextView textView5 = this.M4;
        if (textView5 != null) {
            textView5.setPadding(iDip2Px2, iDip2Px, iDip2Px2, iDip2Px);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final int c3(Message message, boolean z) {
        int iIntValue;
        Integer num;
        if (message != null) {
            return d3(6);
        }
        int iD3 = d3(7);
        ChatListStillServiceLogic chatListStillServiceLogic = this.O4;
        if (chatListStillServiceLogic != null && (num = chatListStillServiceLogic.d) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return iD3 + iIntValue;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Context context;
        CharSequence text;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        TextView textView = this.M4;
        if (textView != null && (context = textView.getContext()) != null && (text = context.getText(R.string.__res_0x7f114bba)) != null) {
            TextView textView2 = this.M4;
            String str = String.format(text.toString(), Arrays.copyOf(new Object[]{ImThreadConfigsSetting.LIZLLL()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView2.setText(str);
        }
    }
}
