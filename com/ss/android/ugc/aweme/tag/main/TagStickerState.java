package com.ss.android.ugc.aweme.tag.main;

import X.C693740R2z;
import X.InterfaceC726790SWc;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TagStickerState extends UiState {
    public final InterfaceC726790SWc gestureService;
    public final UI ui;

    public final TagStickerState copy(UI ui, InterfaceC726790SWc interfaceC726790SWc) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new TagStickerState(ui, interfaceC726790SWc);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagStickerState)) {
            return false;
        }
        TagStickerState tagStickerState = (TagStickerState) obj;
        return Intrinsics.areEqual(this.ui, tagStickerState.ui) && Intrinsics.areEqual(this.gestureService, tagStickerState.gestureService);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        InterfaceC726790SWc interfaceC726790SWc = this.gestureService;
        return iHashCode + (interfaceC726790SWc == null ? 0 : interfaceC726790SWc.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagStickerState(ui=");
        sb.append(this.ui);
        sb.append(", gestureService=");
        sb.append(this.gestureService);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InterfaceC726790SWc getGestureService() {
        return this.gestureService;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public TagStickerState() {
        this(new C693740R2z(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagStickerState(UI ui, InterfaceC726790SWc interfaceC726790SWc) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.gestureService = interfaceC726790SWc;
    }
}
