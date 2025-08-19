package com.ss.android.ugc.aweme.im.format.viewholder;

import X.C1707590uQc;
import X.C1707670uQk;
import X.C1707680uQl;
import X.C1707690uQm;
import X.C1707820uQz;
import X.C1709400uTX;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellUI;
import com.ss.android.ugc.aweme.im.format.chatroom.single.event.InterruptSource;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatInterruptChatServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatSendMsgLoggerLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatMonitorData;
import com.ss.android.ugc.aweme.im.format.log.FormatTechLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.tts.FormatDHSpeakServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class FormatPlogCellUI extends AIPlogCellUI {
    public final Lazy chatListLogicApi$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 779));
    public final Lazy formatReadServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 782));
    public final Lazy formatLoggerServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 781));
    public final Lazy formatInterruptChatServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 780));
    public final Lazy sendMsgLoggerLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 783));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final ListLogicApi getChatListLogicApi() {
        return (ListLogicApi) this.chatListLogicApi$delegate.getValue();
    }

    private final FormatInterruptChatServiceLogic getFormatInterruptChatServiceLogic() {
        return (FormatInterruptChatServiceLogic) this.formatInterruptChatServiceLogic$delegate.getValue();
    }

    private final FormatTechLoggerServiceLogic getFormatLoggerServiceLogic() {
        return (FormatTechLoggerServiceLogic) this.formatLoggerServiceLogic$delegate.getValue();
    }

    private final FormatDHSpeakServiceLogic getFormatReadServiceLogic() {
        return (FormatDHSpeakServiceLogic) this.formatReadServiceLogic$delegate.getValue();
    }

    private final FormatSendMsgLoggerLogic getSendMsgLoggerLogic() {
        return (FormatSendMsgLoggerLogic) this.sendMsgLoggerLogic$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellUI
    public void onStreamStart() {
        FormatDHSpeakServiceLogic formatReadServiceLogic;
        super.onStreamStart();
        Message curMessage = getCurMessage();
        if ((curMessage != null && C1709400uTX.LJIIJJI(curMessage)) || (formatReadServiceLogic = getFormatReadServiceLogic()) == null) {
            return;
        }
        formatReadServiceLogic.LJIJI("stream");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellUI
    public SessionInfo getSessionInfo() {
        String strCellName;
        AbsCellLogic absCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(FormatPlogCellLogic.class)) != null) {
            strCellName = absCellLogic.cellName();
        } else {
            strCellName = null;
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 == null) {
            return null;
        }
        return cellInteractLIZ2.LJ(strCellName);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellUI
    public void onStreamInterrupt() {
        FormatSendMsgLoggerLogic sendMsgLoggerLogic;
        super.onStreamInterrupt();
        FormatInterruptChatServiceLogic formatInterruptChatServiceLogic = getFormatInterruptChatServiceLogic();
        if (formatInterruptChatServiceLogic != null) {
            formatInterruptChatServiceLogic.LJIILLIIL(new C1707680uQl(InterruptSource.TextStreamInterrupt));
        }
        Message curMessage = getCurMessage();
        if (curMessage != null && (sendMsgLoggerLogic = getSendMsgLoggerLogic()) != null) {
            sendMsgLoggerLogic.onEvent(new C1707590uQc(curMessage));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellUI
    public void onAnswerStart() throws JSONException {
        Message curMessage;
        FormatDHSpeakServiceLogic formatReadServiceLogic;
        super.onAnswerStart();
        Message curMessage2 = getCurMessage();
        if (curMessage2 != null && C1709400uTX.LJIIJJI(curMessage2)) {
            Message curMessage3 = getCurMessage();
            if (curMessage3 != null && (formatReadServiceLogic = getFormatReadServiceLogic()) != null) {
                formatReadServiceLogic.onStartFetchAudioStream(new C1707690uQm(curMessage3));
            }
            FormatDHSpeakServiceLogic formatReadServiceLogic2 = getFormatReadServiceLogic();
            if (formatReadServiceLogic2 != null) {
                formatReadServiceLogic2.LJIJI("stream");
            }
            FormatTechLoggerServiceLogic formatLoggerServiceLogic = getFormatLoggerServiceLogic();
            if (formatLoggerServiceLogic != null && (curMessage = getCurMessage()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("duration", String.valueOf(System.currentTimeMillis() - curMessage.getCreatedAt()));
                linkedHashMap.put("msg_id", String.valueOf(curMessage.getMsgId()));
                linkedHashMap.put("req_id", C1709400uTX.LJIIIZ(curMessage));
                linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, C1709400uTX.LJIIIIZZ(curMessage));
                HashMap<String, String> mapLJFF = C1709400uTX.LJFF(curMessage);
                if (mapLJFF != null) {
                    for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL = formatLoggerServiceLogic.LJIILLIIL();
                FormatMonitorData formatMonitorData = FormatMonitorData.DeepSeekLastToken;
                formatLoggerServiceLogicLJIILLIIL.LJIJ(formatMonitorData.getEventName(), linkedHashMap);
                ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
                C1707820uQz.LIZLLL(formatMonitorData, FormatExtensionKtKt.toJSONObject(linkedHashMap));
            }
        }
    }

    @Subscribe
    public final void onInterruptDHTextStreamEvent(C1707670uQk event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }
}
