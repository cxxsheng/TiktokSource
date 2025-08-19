package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group;

import X.C0MXE;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.views.InterceptTouchConstraintLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.ALambdaS3S0002000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupStrengthenGuidanceFirstInviteViewHolder extends BasicViewHolder<C0MXE> {
    public Conversation M4;
    public String N4;
    public Message O4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    public final void o4() {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sbo);
        if (textView != null) {
            textView.setTextColor(ViewExtentionKt.getResToColor(R.color.__res_0x7f060198));
        }
        MessageViewHelper.LJIILL(this.itemView.getContext(), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sbo), isWallpaperFinalSet());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupStrengthenGuidanceFirstInviteViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        QmiHandler.setName2(new TransmitHandler(), "GroupStrengthenGuidanceFirstInviteViewHolder_<init>_mHandler");
        itemView.getContext();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        boolean z;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        InterceptTouchConstraintLayout interceptTouchConstraintLayout = (InterceptTouchConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view);
        if (chatRoomState != ChatRoomState.NORMAL) {
            z = true;
        } else {
            z = false;
        }
        interceptTouchConstraintLayout.setIntercept(z);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (isWallpaperFinalSet()) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLJ = ZoomUtils.LJ(context, 10.0d);
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ALambdaS3S0002000_13 aLambdaS3S0002000_13 = new ALambdaS3S0002000_13(iLJ, ZoomUtils.LJ(context2, 4.0d), 3);
            aLambdaS3S0002000_13.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j9l));
            aLambdaS3S0002000_13.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sbo));
            o4();
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j9l).setBackgroundColor(0);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j9l)).setPadding(0, 0, 0, 0);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j9l)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sbo).setBackgroundColor(0);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sbo)).setPadding(0, 0, 0, 0);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sbo)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
        o4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02ed  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r23, int r24, java.util.List r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.GroupStrengthenGuidanceFirstInviteViewHolder.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
