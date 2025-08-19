package com.ss.android.ugc.gamora.editor.streamedit;

import X.C01QL;
import X.C0R30;
import X.C2182511ANa;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StreamEditState extends UiState {
    public final C2182511ANa effectHelper;
    public final C01QL stickerTimeEditVisibility;
    public final UI ui;

    public final StreamEditState copy(UI ui, C2182511ANa c2182511ANa, C01QL c01ql) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new StreamEditState(ui, c2182511ANa, c01ql);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreamEditState)) {
            return false;
        }
        StreamEditState streamEditState = (StreamEditState) obj;
        return Intrinsics.areEqual(this.ui, streamEditState.ui) && Intrinsics.areEqual(this.effectHelper, streamEditState.effectHelper) && Intrinsics.areEqual(this.stickerTimeEditVisibility, streamEditState.stickerTimeEditVisibility);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamEditState(ui=");
        sb.append(this.ui);
        sb.append(", effectHelper=");
        sb.append(this.effectHelper);
        sb.append(", stickerTimeEditVisibility=");
        sb.append(this.stickerTimeEditVisibility);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2182511ANa getEffectHelper() {
        return this.effectHelper;
    }

    public final C01QL getStickerTimeEditVisibility() {
        return this.stickerTimeEditVisibility;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public StreamEditState() {
        this(new C0R30(), null, null);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2 = this.ui.hashCode() * 31;
        C2182511ANa c2182511ANa = this.effectHelper;
        if (c2182511ANa == null) {
            iHashCode = 0;
        } else {
            iHashCode = c2182511ANa.hashCode();
        }
        int i = (iHashCode2 + iHashCode) * 31;
        C01QL c01ql = this.stickerTimeEditVisibility;
        if (c01ql == null) {
            return i;
        }
        c01ql.getClass();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamEditState(UI ui, C2182511ANa c2182511ANa, C01QL c01ql) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.effectHelper = c2182511ANa;
        this.stickerTimeEditVisibility = c01ql;
    }
}
