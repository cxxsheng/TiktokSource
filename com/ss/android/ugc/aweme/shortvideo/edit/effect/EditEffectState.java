package com.ss.android.ugc.aweme.shortvideo.edit.effect;

import X.C693740R2z;
import X.C705340Rer;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class EditEffectState extends UiState {
    public final C705340Rer<Void> afterVideoPlay;
    public final List<EffectPointModel> effectPointModelStack;
    public final Boolean enableTimeEffect;
    public final C705340Rer<Void> refreshCorerView;
    public final C705340Rer<Void> regenerateReverseVideo;
    public final JediIntEvent setVideoLength;
    public final UI ui;

    public final EditEffectState copy(UI ui, JediIntEvent jediIntEvent, C705340Rer<Void> c705340Rer, Boolean bool, C705340Rer<Void> c705340Rer2, List<? extends EffectPointModel> list, C705340Rer<Void> c705340Rer3) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditEffectState(ui, jediIntEvent, c705340Rer, bool, c705340Rer2, list, c705340Rer3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditEffectState)) {
            return false;
        }
        EditEffectState editEffectState = (EditEffectState) obj;
        return Intrinsics.areEqual(this.ui, editEffectState.ui) && Intrinsics.areEqual(this.setVideoLength, editEffectState.setVideoLength) && Intrinsics.areEqual(this.regenerateReverseVideo, editEffectState.regenerateReverseVideo) && Intrinsics.areEqual(this.enableTimeEffect, editEffectState.enableTimeEffect) && Intrinsics.areEqual(this.refreshCorerView, editEffectState.refreshCorerView) && Intrinsics.areEqual(this.effectPointModelStack, editEffectState.effectPointModelStack) && Intrinsics.areEqual(this.afterVideoPlay, editEffectState.afterVideoPlay);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediIntEvent jediIntEvent = this.setVideoLength;
        int iHashCode2 = (iHashCode + (jediIntEvent == null ? 0 : jediIntEvent.hashCode())) * 31;
        C705340Rer<Void> c705340Rer = this.regenerateReverseVideo;
        int iHashCode3 = (iHashCode2 + (c705340Rer == null ? 0 : c705340Rer.hashCode())) * 31;
        Boolean bool = this.enableTimeEffect;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        C705340Rer<Void> c705340Rer2 = this.refreshCorerView;
        int iHashCode5 = (iHashCode4 + (c705340Rer2 == null ? 0 : c705340Rer2.hashCode())) * 31;
        List<EffectPointModel> list = this.effectPointModelStack;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        C705340Rer<Void> c705340Rer3 = this.afterVideoPlay;
        return iHashCode6 + (c705340Rer3 != null ? c705340Rer3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditEffectState(ui=");
        sb.append(this.ui);
        sb.append(", setVideoLength=");
        sb.append(this.setVideoLength);
        sb.append(", regenerateReverseVideo=");
        sb.append(this.regenerateReverseVideo);
        sb.append(", enableTimeEffect=");
        sb.append(this.enableTimeEffect);
        sb.append(", refreshCorerView=");
        sb.append(this.refreshCorerView);
        sb.append(", effectPointModelStack=");
        sb.append(this.effectPointModelStack);
        sb.append(", afterVideoPlay=");
        sb.append(this.afterVideoPlay);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C705340Rer<Void> getAfterVideoPlay() {
        return this.afterVideoPlay;
    }

    public final List<EffectPointModel> getEffectPointModelStack() {
        return this.effectPointModelStack;
    }

    public final Boolean getEnableTimeEffect() {
        return this.enableTimeEffect;
    }

    public final C705340Rer<Void> getRefreshCorerView() {
        return this.refreshCorerView;
    }

    public final C705340Rer<Void> getRegenerateReverseVideo() {
        return this.regenerateReverseVideo;
    }

    public final JediIntEvent getSetVideoLength() {
        return this.setVideoLength;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public EditEffectState() {
        this(new C693740R2z(), null, null, null, null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditEffectState(UI ui, JediIntEvent jediIntEvent, C705340Rer<Void> c705340Rer, Boolean bool, C705340Rer<Void> c705340Rer2, List<? extends EffectPointModel> list, C705340Rer<Void> c705340Rer3) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.setVideoLength = jediIntEvent;
        this.regenerateReverseVideo = c705340Rer;
        this.enableTimeEffect = bool;
        this.refreshCorerView = c705340Rer2;
        this.effectPointModelStack = list;
        this.afterVideoPlay = c705340Rer3;
    }
}
