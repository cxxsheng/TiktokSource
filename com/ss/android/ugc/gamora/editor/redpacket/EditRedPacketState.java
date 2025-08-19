package com.ss.android.ugc.gamora.editor.redpacket;

import X.C693740R2z;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EditRedPacketState extends UiState {
    public final RedPacketInfo result;
    public final UI ui;

    public final EditRedPacketState copy(RedPacketInfo redPacketInfo, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditRedPacketState(redPacketInfo, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditRedPacketState)) {
            return false;
        }
        EditRedPacketState editRedPacketState = (EditRedPacketState) obj;
        return Intrinsics.areEqual(this.result, editRedPacketState.result) && Intrinsics.areEqual(this.ui, editRedPacketState.ui);
    }

    public int hashCode() {
        RedPacketInfo redPacketInfo = this.result;
        return ((redPacketInfo == null ? 0 : redPacketInfo.hashCode()) * 31) + this.ui.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditRedPacketState(result=");
        sb.append(this.result);
        sb.append(", ui=");
        sb.append(this.ui);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RedPacketInfo getResult() {
        return this.result;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public EditRedPacketState() {
        this(null, new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditRedPacketState(RedPacketInfo redPacketInfo, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.result = redPacketInfo;
        this.ui = ui;
    }
}
