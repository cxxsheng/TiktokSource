package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitextstream;

import X.C01G4;
import X.C1708980uSr;
import X.C1854630yFm;
import X.C1899560zQF;
import X.C408150Fsg;
import X.InterfaceC581950MlK;
import Y.AObjectS171S0100000_34;
import android.text.Spannable;
import android.view.ViewGroup;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MsgSelectBoxCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MsgSelectCoverCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.EditBackgroundCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.StreamTextDelegate;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.IMAbStreamDisturbedLocalSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamDotSpanAppender;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes29.dex */
public class AITextStreamCellUI extends TextOnlyCellUI {
    public Message curMessage;
    public Disposable disposable;
    public SessionInfo sessionInfo;
    public boolean skipUpdate;
    public String taskId;
    public final Lazy textUpdateDelegate$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 438));
    public boolean uiStreamFinished = true;
    public String omitText = CommonExtKt.LJIIJJI(R.string.__res_0x7f114baf);
    public boolean isChatRoomStateNormal = true;
    public final Lazy roomStateServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 329));
    public final Lazy chatListLogicApi$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 437));

    public void onStreamInterrupt() {
    }

    public void onStreamStart() {
    }

    public final Message getCurMessage() {
        return this.curMessage;
    }

    public final ListLogicApi getChatListLogicApi() {
        return (ListLogicApi) this.chatListLogicApi$delegate.getValue();
    }

    public final ChatRoomStateServiceLogic getRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.roomStateServiceLogic$delegate.getValue();
    }

    public final StreamTextDelegate getTextUpdateDelegate() {
        return (StreamTextDelegate) this.textUpdateDelegate$delegate.getValue();
    }

    private final boolean isMessageExpired() {
        long createdAt;
        long serverTimeMillis = TimeUtils.getServerTimeMillis();
        Message message = this.curMessage;
        if (message != null) {
            createdAt = message.getCreatedAt();
        } else {
            createdAt = 0;
        }
        if (serverTimeMillis - createdAt > 60000) {
            return true;
        }
        return false;
    }

    private final void mobAIChatConsumptionTime() {
        String string;
        Map<String, Long> map = StreamRepository.LJI;
        Long lLIZJ = C1708980uSr.LIZJ(this.curMessage);
        String string2 = null;
        if (lLIZJ != null) {
            string = lLIZJ.toString();
        } else {
            string = null;
        }
        Long l = (Long) ((LinkedHashMap) map).get(string);
        if (l != null) {
            C1854630yFm.LIZLLL(String.valueOf(System.currentTimeMillis() - l.longValue()));
            Long lLIZJ2 = C1708980uSr.LIZJ(this.curMessage);
            if (lLIZJ2 != null) {
                string2 = lLIZJ2.toString();
            }
            TypeIntrinsics.asMutableMap(map).remove(string2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        this.disposable = null;
        StreamTextDelegate textUpdateDelegate = getTextUpdateDelegate();
        textUpdateDelegate.getClass();
        if (IMFormatFpsOptExp.LIZJ()) {
            C1899560zQF c1899560zQF = textUpdateDelegate.LIZLLL;
            if (c1899560zQF != null) {
                c1899560zQF.LIZ();
                return;
            }
            return;
        }
        if (!C01G4.LIZ(4)) {
            return;
        }
        ((StreamDotSpanAppender) textUpdateDelegate.LIZIZ.getValue()).LIZLLL();
    }

    public final void tryDisturbedlocal() {
        CharSequence text;
        if (((Boolean) IMAbStreamDisturbedLocalSettings.LIZ.getValue()).booleanValue()) {
            Integer numLJI = C1708980uSr.LJI(this.curMessage);
            IMMsgTextView textView = getTextView();
            if (textView == null || (text = textView.getText()) == null) {
                text = "";
            }
            if (numLJI != null && numLJI.intValue() <= text.length()) {
                Message message = this.curMessage;
                if (message != null) {
                    StreamRepository.LJIIIIZZ.add(message);
                }
                StreamTextDelegate textUpdateDelegate = getTextUpdateDelegate();
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) text.subSequence(0, numLJI.intValue()));
                sb.append("...");
                textUpdateDelegate.LIZ(StringBuilderCache.release(sb), false, false);
            }
        }
    }

    public final void tryInterruptStream() {
        int length;
        String conversationId;
        Message message;
        String conversationId2;
        Message message2;
        Long lLIZJ;
        AbsCellLogic absCellLogic;
        AbsCellLogic absCellLogic2;
        AbsCellLogic absCellLogic3;
        CharSequence text;
        this.skipUpdate = true;
        IMMsgTextView textView = getTextView();
        if (textView != null && (text = textView.getText()) != null) {
            length = text.length();
        } else {
            length = 0;
        }
        List<String> list = StreamRepository.LIZLLL;
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        StreamRepository.LIZIZ(length, conversationId, null);
        Message message3 = this.curMessage;
        if ((message3 == null || C1708980uSr.LJI(message3) == null) && length > 0 && (message = this.curMessage) != null) {
            C1708980uSr.LJIILIIL(length, message);
            StreamRepository.LJIIIIZZ.add(message);
        }
        ChatRoomStateServiceLogic roomStateServiceLogic = getRoomStateServiceLogic();
        if (roomStateServiceLogic != null && !roomStateServiceLogic.LJIJI(ChatRoomState.NORMAL)) {
            StateHelper stateHelper = StateHelper.LIZ;
            InterfaceC581950MlK holderContext = getMHolderContext();
            stateHelper.getClass();
            Intrinsics.checkNotNullParameter(holderContext, "holderContext");
            CellInteract cellInteractLIZ = holderContext.LIZ();
            if (cellInteractLIZ != null && (absCellLogic3 = (AbsCellLogic) cellInteractLIZ.LJIJI(MsgSelectBoxCellLogic.class)) != null) {
                absCellLogic3.asyncUpdateState();
            }
            CellInteract cellInteractLIZ2 = holderContext.LIZ();
            if (cellInteractLIZ2 != null && (absCellLogic2 = (AbsCellLogic) cellInteractLIZ2.LJIJI(MsgSelectCoverCellLogic.class)) != null) {
                absCellLogic2.asyncUpdateState();
            }
            CellInteract cellInteractLIZ3 = holderContext.LIZ();
            if (cellInteractLIZ3 != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ3.LJIJI(EditBackgroundCellLogic.class)) != null) {
                absCellLogic.asyncUpdateState();
            }
        }
        Message message4 = this.curMessage;
        if (message4 != null && (conversationId2 = message4.getConversationId()) != null && (message2 = this.curMessage) != null && (lLIZJ = C1708980uSr.LIZJ(message2)) != null) {
            ChatRoomApiUtil.LIZ.requestStreamInterrupt(new C408150Fsg(C1708980uSr.LJIIIIZZ(this.curMessage), conversationId2, Long.valueOf(lLIZJ.longValue()))).onErrorResumeNext(Observable.empty()).subscribeOn(Schedulers.io()).subscribe();
            onStreamInterrupt();
        }
    }

    public final void setCurMessage(Message message) {
        this.curMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        IMMsgTextView textView = getTextView();
        if (textView != null) {
            textView.setForceSystemTextView(true);
        }
        StreamTextDelegate textUpdateDelegate = getTextUpdateDelegate();
        IMMsgTextView textView2 = getTextView();
        textUpdateDelegate.LIZ = textView2;
        if (IMFormatFpsOptExp.LIZJ() && textView2 != null) {
            textView2.setSpannableFactory(new Spannable.Factory() { // from class: X.0rQp
                @Override // android.text.Spannable.Factory
                public final Spannable newSpannable(CharSequence charSequence) {
                    Spannable spannable;
                    if (!(charSequence instanceof Spannable) || (spannable = (Spannable) charSequence) == null) {
                        return super.newSpannable(charSequence);
                    }
                    return spannable;
                }
            });
        }
        ChatRoomStateServiceLogic roomStateServiceLogic = getRoomStateServiceLogic();
        if (roomStateServiceLogic != null) {
            roomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34(this, 65));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0252, code lost:
    
        if (r6 == false) goto L120;
     */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setTextData(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState r21) {
        /*
            Method dump skipped, instructions count: 899
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitextstream.AITextStreamCellUI.setTextData(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState):void");
    }
}
