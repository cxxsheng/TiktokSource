package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textonceview;

import X.C05I4;
import X.C539450Kyy;
import X.C559610LqO;
import X.C571780MNx;
import X.C572130MPg;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class TextOnceViewCellUI extends TextOnlyCellUI {
    public final Lazy textOnceViewManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 396));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public int textContainerResId() {
        return R.layout.__res_0x7f0d19e7;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final C572130MPg getTextOnceViewManager() {
        return (C572130MPg) this.textOnceViewManager$delegate.getValue();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageRecalled(C571780MNx event) {
        C572130MPg textOnceViewManager;
        Intrinsics.checkNotNullParameter(event, "event");
        Message lastMsg = getLastMsg();
        if (lastMsg != null && event.LIZ.getMsgId() == lastMsg.getMsgId() && (textOnceViewManager = getTextOnceViewManager()) != null) {
            textOnceViewManager.d.add(Long.valueOf(event.LIZ.getMsgId()));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public void setTextData(TextOnlyState state) {
        TextContent content;
        Intrinsics.checkNotNullParameter(state, "state");
        Message msg = state.getMsg();
        if (msg == null || (content = state.getContent()) == null || content.getText() == null) {
            return;
        }
        TextOnceViewHelper.LJII(msg, getTextView(), getTextOnceViewManager(), content, null, false, state.isSelfMessage());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public void setItemViewLayoutParams(int i) {
        Message msg;
        boolean z;
        if (getMState() == null) {
            return;
        }
        TextOnlyState mState = getMState();
        TextContent content = null;
        if (mState != null) {
            msg = mState.getMsg();
        } else {
            msg = null;
        }
        TextOnlyState mState2 = getMState();
        if (mState2 != null) {
            content = mState2.getContent();
        }
        if (msg != null && content != null) {
            TextOnlyState mState3 = getMState();
            if (mState3 != null && mState3.isSelfMessage()) {
                z = true;
            } else {
                z = false;
            }
            TextOnceViewHelper.LJII(msg, getTextView(), getTextOnceViewManager(), content, Integer.valueOf(i), false, z);
            IMMsgTextView textView = getTextView();
            if (textView != null) {
                textView.setTextColor(i);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextOnlyState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public void onBindState(TextOnlyState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        setHighLight(false);
        super.onBindState(state, i, payloads);
        Message msg = state.getMsg();
        if (msg != null && C539450Kyy.LIZJ(msg)) {
            C559610LqO.LIZJ(msg);
        }
    }
}
