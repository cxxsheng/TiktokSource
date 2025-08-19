package com.ss.android.ugc.aweme.im.business.chat.msgcell;

import X.C05I4;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.group.impl.common.settings.IMGroupAIMessageAdaptEllipsize;
import com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupAssistantAITextCellUI extends TextOnlyCellUI {
    public final boolean longClickWithContext = true;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public boolean getLongClickWithContext() {
        return this.longClickWithContext;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        IMMsgTextView textView = getTextView();
        if (textView != null) {
            textView.setForceSystemTextView(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextOnlyState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public void onBindState(TextOnlyState state, int i, List<? extends Object> payloads) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState(state, i, payloads);
        IMMsgTextView textView = getTextView();
        if (textView != null) {
            Integer maxLines = state.getMaxLines();
            if (maxLines != null) {
                iIntValue = maxLines.intValue();
            } else {
                iIntValue = UserPublishActiveness.INVALID_VALUE;
            }
            Lazy lazy = IMGroupAIMessageAdaptEllipsize.LIZ;
            boolean zBooleanValue = ((Boolean) IMGroupAIMessageAdaptEllipsize.LIZ.getValue()).booleanValue();
            textView.c.setMaxLines(iIntValue);
            textView.c.setEllipsize(TextUtils.TruncateAt.END);
            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = textView.c;
            richTextSpanInterceptNoTextView.f = zBooleanValue;
            richTextSpanInterceptNoTextView.g = "IMMsgTextView";
            textView.setText(textView.i);
        }
    }
}
