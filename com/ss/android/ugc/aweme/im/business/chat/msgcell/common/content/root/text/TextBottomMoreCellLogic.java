package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C576700Mcr;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextAppendInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import java.util.List;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TextBottomMoreCellLogic extends AbsCellLogic<TextBottomMoreState, TextBottomMoreCellUI> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        updateState();
    }

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final boolean isRefMsgRecallOrHide() {
        MessageStatus messageStatus;
        ReferenceInfo referenceInfo = getCurrentMessage().getReferenceInfo();
        if (referenceInfo != null) {
            messageStatus = referenceInfo.referenced_message_status;
        } else {
            messageStatus = null;
        }
        if (messageStatus != MessageStatus.RECALLED) {
            C576700Mcr c576700Mcr = C576700Mcr.LIZ;
            ReferenceInfo referenceInfo2 = getCurrentMessage().getReferenceInfo();
            c576700Mcr.getClass();
            if (!C576700Mcr.LJ(referenceInfo2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateState() {
        TextContent textContent;
        TextBottomMoreState textBottomMoreState;
        TextAppendInfo appendInfo;
        String schema;
        Integer type;
        T t2 = getSplitData().LIZIZ;
        String text = null;
        if (t2 instanceof TextContent) {
            textContent = (TextContent) t2;
        } else {
            textContent = null;
        }
        int iIntValue = 0;
        if (textContent != null && (appendInfo = textContent.getAppendInfo()) != null && appendInfo.isValid() && !isRefMsgRecallOrHide()) {
            TextAppendInfo appendInfo2 = textContent.getAppendInfo();
            if (appendInfo2 != null && (type = appendInfo2.getType()) != null) {
                iIntValue = type.intValue();
            }
            Message message = getSplitData().LIZ;
            TextAppendInfo appendInfo3 = textContent.getAppendInfo();
            if (appendInfo3 != null) {
                text = appendInfo3.getText();
            }
            String str = "";
            if (text == null) {
                text = "";
            }
            TextAppendInfo appendInfo4 = textContent.getAppendInfo();
            if (appendInfo4 != null && (schema = appendInfo4.getSchema()) != null) {
                str = schema;
            }
            textBottomMoreState = new TextBottomMoreState(true, iIntValue, message, text, str);
        } else {
            textBottomMoreState = new TextBottomMoreState(false, 0, null, "", "");
        }
        setState(new ALambdaS897S0100000_13(textBottomMoreState, 366));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TextBottomMoreCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        updateState();
    }
}
