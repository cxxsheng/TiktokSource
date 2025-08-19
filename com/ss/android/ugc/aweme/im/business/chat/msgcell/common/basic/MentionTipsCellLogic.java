package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C01N7;
import X.C0MW4;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1705700uNZ;
import X.C1722330uoO;
import X.C572130MPg;
import X.C576340McH;
import X.C576390McM;
import X.C576800Md1;
import X.C580020MiD;
import X.C581270MkE;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.PFPMessageTipsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS28S0001000_13;
import kotlin.jvm.internal.ALambdaS41S0100100_13;
import kotlin.jvm.internal.ALambdaS64S1000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MentionTipsCellLogic extends AbsCellLogic<MentionState, MentionCellUI> {
    public static final C576800Md1 Companion = new Object() { // from class: X.0Md1
    };
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public Observer<C1705700uNZ> petAIObserver;
    public String refMsgUid;
    public final Lazy textOnceViewManager$delegate;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final C572130MPg getTextOnceViewManager() {
        return (C572130MPg) this.textOnceViewManager$delegate.getValue();
    }

    private final boolean enableMentionTips() {
        StateHelper stateHelper = StateHelper.LIZ;
        Message currentMessage = getCurrentMessage();
        C572130MPg textOnceViewManager = getTextOnceViewManager();
        stateHelper.getClass();
        RefMsgHint refMsgHintLJIJI = StateHelper.LJIJI(currentMessage, textOnceViewManager);
        if (refMsgHintLJIJI == null) {
            return true;
        }
        switch (C576340McH.LIZ[C576390McM.LIZ(refMsgHintLJIJI).produce(refMsgHintLJIJI).ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                if (!(getCellInteract() instanceof C0MW4)) {
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0026  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void asyncUpdateState() {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MentionTipsCellLogic.asyncUpdateState():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MentionTipsCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.textOnceViewManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 312));
    }

    private final int updateTextColorByChatFullBg(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.__res_0x7f060097);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.TextReverse3);
    }

    private final String getPetAINameIfPetAI(String str, String str2) {
        boolean z;
        C580020MiD c580020MiD;
        boolean z2 = C01N7.LIZ;
        if (!C01N7.LIZ) {
            return null;
        }
        if (str == null && str2 == null) {
            return null;
        }
        long msgId = getCurrentMessage().getMsgId();
        Conversation conversation = getConversation();
        boolean zLJI = MessageExtKt.LJI(getCurrentMessage());
        C581270MkE c581270MkEStyleConfigOverlay = getCellInteract().styleConfigOverlay();
        if (c581270MkEStyleConfigOverlay != null && (c580020MiD = c581270MkEStyleConfigOverlay.LIZJ) != null && c580020MiD.LIZLLL.invoke(str).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        String strLIZIZ = IMUserExtKt.LIZIZ(conversation, str, str2, z, zLJI, new ALambdaS41S0100100_13(msgId, this, 3));
        if (strLIZIZ == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("回复了 ");
        sb.append(strLIZIZ);
        return StringBuilderCache.release(sb);
    }

    public final void bindExtraMentionTips(final String str, final float f) {
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        StateHelper stateHelper = StateHelper.LIZ;
        Message currentMessage = getCurrentMessage();
        C572130MPg textOnceViewManager = getTextOnceViewManager();
        stateHelper.getClass();
        if (StateHelper.LJIJI(currentMessage, textOnceViewManager) != null) {
            return;
        }
        if (C1722330uoO.LIZJ(Boolean.valueOf(getSessionInfo().getFromHalfScreen()), Boolean.valueOf(getSessionInfo().getChatWallpaperSet()), getSessionInfo().getConversationId())) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = updateTextColorByChatFullBg(Boolean.valueOf(C1722330uoO.LIZ));
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.__res_0x7f060198);
        }
        if (str != null && str.length() != 0) {
            NameCellLogic nameCellLogic = (NameCellLogic) getCellInteract().LJIJI(NameCellLogic.class);
            if (nameCellLogic != null) {
                nameCellLogic.hideNameCell();
            }
            PFPMessageTipsCellLogic pFPMessageTipsCellLogic = (PFPMessageTipsCellLogic) getCellInteract().LJIJI(PFPMessageTipsCellLogic.class);
            if (pFPMessageTipsCellLogic != null) {
                pFPMessageTipsCellLogic.hideMessageTips();
            }
            setState(new Function1<MentionState, MentionState>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MentionTipsCellLogic.bindExtraMentionTips.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ MentionState invoke(MentionState mentionState) {
                    MentionState setState = mentionState;
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return setState.copy(str, f, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), true, setState.isSender);
                }
            });
            return;
        }
        setState(new ALambdaS28S0001000_13(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 3));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        boolean z;
        C580020MiD c580020MiD;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        Conversation conversation = getConversation();
        String str = this.refMsgUid;
        boolean zLJI = MessageExtKt.LJI(getCurrentMessage());
        C581270MkE c581270MkEStyleConfigOverlay = getCellInteract().styleConfigOverlay();
        if (c581270MkEStyleConfigOverlay != null && (c580020MiD = c581270MkEStyleConfigOverlay.LIZJ) != null && c580020MiD.LIZLLL.invoke(this.refMsgUid).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        String strLIZIZ = IMUserExtKt.LIZIZ(conversation, str, null, z, zLJI, null);
        if (strLIZIZ != null) {
            setState(new ALambdaS64S1000000_13(strLIZIZ, 5));
        }
    }
}
