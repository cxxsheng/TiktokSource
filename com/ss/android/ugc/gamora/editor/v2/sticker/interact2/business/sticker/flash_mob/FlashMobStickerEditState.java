package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import X.C693630R2o;
import X.C693740R2z;
import X.C738790Sri;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FlashMobStickerEditState extends UiState {
    public final JediUnitEvent cancelEditAutoRead;
    public final C693630R2o<C738790Sri> clickEntrance;
    public final JediBooleanEvent hasReadTextAudio;
    public final JediUnitEvent showDynamicTipsView;
    public final UI ui;

    public final FlashMobStickerEditState copy(UI ui, C693630R2o<C738790Sri> c693630R2o, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediBooleanEvent jediBooleanEvent) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new FlashMobStickerEditState(ui, c693630R2o, jediUnitEvent, jediUnitEvent2, jediBooleanEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashMobStickerEditState)) {
            return false;
        }
        FlashMobStickerEditState flashMobStickerEditState = (FlashMobStickerEditState) obj;
        return Intrinsics.areEqual(this.ui, flashMobStickerEditState.ui) && Intrinsics.areEqual(this.clickEntrance, flashMobStickerEditState.clickEntrance) && Intrinsics.areEqual(this.showDynamicTipsView, flashMobStickerEditState.showDynamicTipsView) && Intrinsics.areEqual(this.cancelEditAutoRead, flashMobStickerEditState.cancelEditAutoRead) && Intrinsics.areEqual(this.hasReadTextAudio, flashMobStickerEditState.hasReadTextAudio);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        C693630R2o<C738790Sri> c693630R2o = this.clickEntrance;
        int iHashCode2 = (iHashCode + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.showDynamicTipsView;
        int iHashCode3 = (iHashCode2 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.cancelEditAutoRead;
        int iHashCode4 = (iHashCode3 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent = this.hasReadTextAudio;
        return iHashCode4 + (jediBooleanEvent != null ? jediBooleanEvent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashMobStickerEditState(ui=");
        sb.append(this.ui);
        sb.append(", clickEntrance=");
        sb.append(this.clickEntrance);
        sb.append(", showDynamicTipsView=");
        sb.append(this.showDynamicTipsView);
        sb.append(", cancelEditAutoRead=");
        sb.append(this.cancelEditAutoRead);
        sb.append(", hasReadTextAudio=");
        sb.append(this.hasReadTextAudio);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediUnitEvent getCancelEditAutoRead() {
        return this.cancelEditAutoRead;
    }

    public final C693630R2o<C738790Sri> getClickEntrance() {
        return this.clickEntrance;
    }

    public final JediBooleanEvent getHasReadTextAudio() {
        return this.hasReadTextAudio;
    }

    public final JediUnitEvent getShowDynamicTipsView() {
        return this.showDynamicTipsView;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public FlashMobStickerEditState() {
        this(new C693740R2z(), null, null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobStickerEditState(UI ui, C693630R2o<C738790Sri> c693630R2o, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediBooleanEvent jediBooleanEvent) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.clickEntrance = c693630R2o;
        this.showDynamicTipsView = jediUnitEvent;
        this.cancelEditAutoRead = jediUnitEvent2;
        this.hasReadTextAudio = jediBooleanEvent;
    }
}
