package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0MTA;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C576790Md0;
import X.C577270Mdm;
import X.C581130Mk0;
import X.C581240MkB;
import X.C581250MkC;
import X.C581260MkD;
import X.C581280MkF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPunishFoldSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS23S0010000_13;
import kotlin.jvm.internal.ALambdaS28S0001000_13;
import kotlin.jvm.internal.ALambdaS64S1000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class NoticeCellLogic extends AbsCellLogic<NoticeState, NoticeCellUI> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    public final void hideNotice() {
        setState(AFLambdaS367S0000000_13.get$arr$(95));
    }

    public final void setTipsForRecall() {
        setState(AFLambdaS367S0000000_13.get$arr$(96));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final C581130Mk0 getNoticeInfo() {
        if (!C577270Mdm.LJI(getCurrentMessage())) {
            StateHelper stateHelper = StateHelper.LIZ;
            Message currentMessage = getCurrentMessage();
            boolean zIsSelfMessage = isSelfMessage();
            BaseContent baseContent = (BaseContent) getSplitData().LIZIZ;
            stateHelper.getClass();
            return StateHelper.LJ(currentMessage, baseContent, zIsSelfMessage, true);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, X.0MkD] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        final C581130Mk0 noticeInfo = getNoticeInfo();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (IMMsgPunishFoldSetting.LIZ() && getCellInteract().LJJIII(getCurrentMessage(), isSelfMessage())) {
            if (getSplitData() instanceof C0MTA) {
                if (C577270Mdm.LIZ(getCurrentMessage(), getContext())) {
                    return;
                }
            }
            ?? LIZ = C581280MkF.LIZ(getCurrentMessage());
            objectRef.element = LIZ;
            if (LIZ != 0 && LIZ.LIZIZ == 1) {
                C581280MkF.LIZJ(getContext(), (C581260MkD) objectRef.element);
            }
        }
        final boolean zIsWallpaperFinalSet = getCellInteract().isWallpaperFinalSet();
        setState(new Function1<NoticeState, NoticeState>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellLogic.asyncUpdateState.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ NoticeState invoke(NoticeState noticeState) {
                NoticeState setState = noticeState;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return new NoticeState(noticeInfo, zIsWallpaperFinalSet, objectRef.element, this.getCurrentMessage(), (BaseContent) this.getSplitData().LIZIZ, null, null, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 255, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void reportSpanShow() {
        SystemContent systemContent;
        int i;
        C581130Mk0 info = ((NoticeState) getStateReference().LIZ).getInfo();
        SystemContent extContent = null;
        if (info != null) {
            systemContent = info.LIZIZ;
        } else {
            systemContent = null;
        }
        C581130Mk0 info2 = ((NoticeState) getStateReference().LIZ).getInfo();
        if (info2 != null) {
            i = info2.LIZJ;
        } else {
            i = 0;
        }
        BaseContent baseContent = (BaseContent) getSplitData().LIZIZ;
        if (baseContent != null && baseContent.getExtContent() != null) {
            BaseContent baseContent2 = (BaseContent) getSplitData().LIZIZ;
            if (baseContent2 != null) {
                extContent = baseContent2.getExtContent();
            }
            MessageViewHelper.LJIIJ(extContent, i, getCurrentMessage().getConversationId(), getSessionInfo());
            return;
        }
        if (systemContent == null) {
            return;
        }
        MessageViewHelper.LJIIJ(systemContent, i, getCurrentMessage().getConversationId(), getSessionInfo());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NoticeCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS23S0010000_13(z, 2));
    }

    public final void setNotice(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setState(new ALambdaS64S1000000_13(text, 7));
    }

    public final void setNoticeViewMaxWidth(int i) {
        setState(new ALambdaS28S0001000_13(i, 4));
    }

    public final void setTipsForModify(C581250MkC c581250MkC) {
        setState(new ALambdaS897S0100000_13(c581250MkC, 226));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, X.0MkD] */
    public final void setBelowInfo(boolean z) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (IMMsgPunishFoldSetting.LIZ() && !z) {
            ?? LIZ = C581280MkF.LIZ(getCurrentMessage());
            objectRef.element = LIZ;
            if (LIZ != 0 && LIZ.LIZIZ == 1) {
                C581280MkF.LIZJ(getContext(), (C581260MkD) objectRef.element);
            }
        }
        setState(new ALambdaS897S0100000_13(objectRef, 225));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        C581130Mk0 noticeInfo = getNoticeInfo();
        if (noticeInfo != null) {
            setState(new ALambdaS897S0100000_13(noticeInfo, 227));
            return;
        }
        NoticeState noticeState = (NoticeState) getStateReference().LIZ;
        if (noticeState != null && noticeState.getBelowInfo() != null) {
            C576790Md0.LJII(getCurrentMessage(), getContext());
        }
    }

    public final void setGroupNotice(final String noticeText, final String str, final GroupNoticeContent content, final int i, final String str2, final int i2) {
        Intrinsics.checkNotNullParameter(noticeText, "noticeText");
        Intrinsics.checkNotNullParameter(content, "content");
        setState(new Function1<NoticeState, NoticeState>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellLogic.setGroupNotice.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ NoticeState invoke(NoticeState noticeState) {
                NoticeState setState = noticeState;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return setState.copy(setState.info, setState.isWallpaperSet, setState.belowInfo, setState.msg, setState.content, setState.smartAssistantTipsData, new C581240MkB(noticeText, str, content, i, str2, i2), setState.noticeViewMaxWidth);
            }
        });
    }
}
