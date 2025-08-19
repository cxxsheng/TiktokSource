package com.ss.android.ugc.aweme.sticker.text2.edit;

import X.C693630R2o;
import X.C693740R2z;
import X.C737920SqJ;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class DTextStickerEditStateV2 extends UiState {
    public final C693630R2o<C737920SqJ> enterEditPanel;
    public final C693630R2o<C737920SqJ> enterTextMentionEditPanel;
    public final JediBooleanEvent exitEditPanel;
    public final JediBooleanEvent hasReadTextAudio;
    public final UI ui;
    public final JediUnitEvent updateSticker;

    public final DTextStickerEditStateV2 copy(UI ui, C693630R2o<C737920SqJ> c693630R2o, JediUnitEvent jediUnitEvent, C693630R2o<C737920SqJ> c693630R2o2, JediBooleanEvent jediBooleanEvent, JediBooleanEvent jediBooleanEvent2) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new DTextStickerEditStateV2(ui, c693630R2o, jediUnitEvent, c693630R2o2, jediBooleanEvent, jediBooleanEvent2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DTextStickerEditStateV2)) {
            return false;
        }
        DTextStickerEditStateV2 dTextStickerEditStateV2 = (DTextStickerEditStateV2) obj;
        return Intrinsics.areEqual(this.ui, dTextStickerEditStateV2.ui) && Intrinsics.areEqual(this.enterEditPanel, dTextStickerEditStateV2.enterEditPanel) && Intrinsics.areEqual(this.updateSticker, dTextStickerEditStateV2.updateSticker) && Intrinsics.areEqual(this.enterTextMentionEditPanel, dTextStickerEditStateV2.enterTextMentionEditPanel) && Intrinsics.areEqual(this.hasReadTextAudio, dTextStickerEditStateV2.hasReadTextAudio) && Intrinsics.areEqual(this.exitEditPanel, dTextStickerEditStateV2.exitEditPanel);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        C693630R2o<C737920SqJ> c693630R2o = this.enterEditPanel;
        int iHashCode2 = (iHashCode + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.updateSticker;
        int iHashCode3 = (iHashCode2 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        C693630R2o<C737920SqJ> c693630R2o2 = this.enterTextMentionEditPanel;
        int iHashCode4 = (iHashCode3 + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent = this.hasReadTextAudio;
        int iHashCode5 = (iHashCode4 + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent2 = this.exitEditPanel;
        return iHashCode5 + (jediBooleanEvent2 != null ? jediBooleanEvent2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DTextStickerEditStateV2(ui=");
        sb.append(this.ui);
        sb.append(", enterEditPanel=");
        sb.append(this.enterEditPanel);
        sb.append(", updateSticker=");
        sb.append(this.updateSticker);
        sb.append(", enterTextMentionEditPanel=");
        sb.append(this.enterTextMentionEditPanel);
        sb.append(", hasReadTextAudio=");
        sb.append(this.hasReadTextAudio);
        sb.append(", exitEditPanel=");
        sb.append(this.exitEditPanel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C693630R2o<C737920SqJ> getEnterEditPanel() {
        return this.enterEditPanel;
    }

    public final C693630R2o<C737920SqJ> getEnterTextMentionEditPanel() {
        return this.enterTextMentionEditPanel;
    }

    public final JediBooleanEvent getExitEditPanel() {
        return this.exitEditPanel;
    }

    public final JediBooleanEvent getHasReadTextAudio() {
        return this.hasReadTextAudio;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final JediUnitEvent getUpdateSticker() {
        return this.updateSticker;
    }

    public DTextStickerEditStateV2() {
        this(new C693740R2z(), null, null, null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DTextStickerEditStateV2(UI ui, C693630R2o<C737920SqJ> c693630R2o, JediUnitEvent jediUnitEvent, C693630R2o<C737920SqJ> c693630R2o2, JediBooleanEvent jediBooleanEvent, JediBooleanEvent jediBooleanEvent2) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.enterEditPanel = c693630R2o;
        this.updateSticker = jediUnitEvent;
        this.enterTextMentionEditPanel = c693630R2o2;
        this.hasReadTextAudio = jediBooleanEvent;
        this.exitEditPanel = jediBooleanEvent2;
    }
}
