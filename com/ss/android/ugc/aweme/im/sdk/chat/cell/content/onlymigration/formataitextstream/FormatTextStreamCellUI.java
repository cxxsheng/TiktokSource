package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.formataitextstream;

import X.C1707590uQc;
import X.C1707670uQk;
import X.C1707680uQl;
import X.C1708980uSr;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitextstream.AITextStreamCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.format.chatroom.single.event.InterruptSource;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatInterruptChatServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatSendMsgLoggerLogic;
import com.ss.android.ugc.aweme.im.format.tts.FormatDHSpeakServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.formataitextstream.FormatTextStreamCellUI;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public class FormatTextStreamCellUI extends AITextStreamCellUI {
    public IMMsgTextView tvContent;
    public int tvHeight;
    public final Lazy formatReadServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 835));
    public final Lazy formatInterruptChatServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 834));
    public final Lazy sendMsgLoggerLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 836));
    public final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0uQi
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            ListLogicApi chatListLogicApi;
            IMMsgTextView tvContent = this.a.getTvContent();
            if (tvContent != null) {
                Integer numValueOf = Integer.valueOf(tvContent.getHeight());
                if (numValueOf.intValue() != this.a.tvHeight) {
                    FormatTextStreamCellUI formatTextStreamCellUI = this.a;
                    formatTextStreamCellUI.tvHeight = numValueOf.intValue();
                    ListLogicApi chatListLogicApi2 = formatTextStreamCellUI.getChatListLogicApi();
                    if ((chatListLogicApi2 != null && chatListLogicApi2.longClickWindowsIsShowing()) || (chatListLogicApi = formatTextStreamCellUI.getChatListLogicApi()) == null) {
                        return;
                    }
                    chatListLogicApi.startSmoothScrollToBottom("FormatTextStreamViewHolder");
                }
            }
        }
    };

    public final IMMsgTextView getTvContent() {
        return this.tvContent;
    }

    private final FormatInterruptChatServiceLogic getFormatInterruptChatServiceLogic() {
        return (FormatInterruptChatServiceLogic) this.formatInterruptChatServiceLogic$delegate.getValue();
    }

    private final FormatDHSpeakServiceLogic getFormatReadServiceLogic() {
        return (FormatDHSpeakServiceLogic) this.formatReadServiceLogic$delegate.getValue();
    }

    public final FormatSendMsgLoggerLogic getSendMsgLoggerLogic() {
        return (FormatSendMsgLoggerLogic) this.sendMsgLoggerLogic$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitextstream.AITextStreamCellUI
    public void onStreamStart() {
        FormatDHSpeakServiceLogic formatReadServiceLogic = getFormatReadServiceLogic();
        if (formatReadServiceLogic != null) {
            formatReadServiceLogic.LJIJI("stream");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        if (!IMFormatFpsOptExp.LIZLLL()) {
            IMMsgTextView iMMsgTextView = this.tvContent;
            if (iMMsgTextView != null && (viewTreeObserver = iMMsgTextView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.onGlobalLayoutListener);
            }
            this.tvHeight = 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitextstream.AITextStreamCellUI
    public void onStreamInterrupt() {
        FormatSendMsgLoggerLogic sendMsgLoggerLogic;
        FormatInterruptChatServiceLogic formatInterruptChatServiceLogic = getFormatInterruptChatServiceLogic();
        if (formatInterruptChatServiceLogic != null) {
            formatInterruptChatServiceLogic.LJIILLIIL(new C1707680uQl(InterruptSource.TextStreamInterrupt));
        }
        Message curMessage = getCurMessage();
        if (curMessage != null && (sendMsgLoggerLogic = getSendMsgLoggerLogic()) != null) {
            sendMsgLoggerLogic.onEvent(new C1707590uQc(curMessage));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        String uuid;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        List<Message> messageList;
        Message message;
        super.onAttachedToWindow();
        if (!IMFormatFpsOptExp.LIZLLL()) {
            ListLogicApi chatListLogicApi = getChatListLogicApi();
            String uuid2 = null;
            if (chatListLogicApi != null && (messageList = chatListLogicApi.getMessageList()) != null && (message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) messageList)) != null) {
                uuid = message.getUuid();
            } else {
                uuid = null;
            }
            Message curMessage = getCurMessage();
            if (curMessage != null) {
                uuid2 = curMessage.getUuid();
            }
            boolean zAreEqual = Intrinsics.areEqual(uuid, uuid2);
            Message curMessage2 = getCurMessage();
            if ((curMessage2 != null && C1708980uSr.LJIIJ(curMessage2)) || !zAreEqual) {
                IMMsgTextView iMMsgTextView = this.tvContent;
                if (iMMsgTextView != null && (viewTreeObserver2 = iMMsgTextView.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this.onGlobalLayoutListener);
                    return;
                }
                return;
            }
            IMMsgTextView iMMsgTextView2 = this.tvContent;
            if (iMMsgTextView2 == null || (viewTreeObserver = iMMsgTextView2.getViewTreeObserver()) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.onGlobalLayoutListener);
        }
    }

    public final void setTvContent(IMMsgTextView iMMsgTextView) {
        this.tvContent = iMMsgTextView;
    }

    @Subscribe
    public final void onInterruptDHTextStreamEvent(C1707670uQk event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitextstream.AITextStreamCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.tvHeight = 0;
        this.tvContent = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.content_layout);
    }
}
