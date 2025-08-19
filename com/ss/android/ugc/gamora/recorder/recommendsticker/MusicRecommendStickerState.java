package com.ss.android.ugc.gamora.recorder.recommendsticker;

import X.C693630R2o;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MusicRecommendStickerState extends UiState {
    public final JediBooleanEvent animateShowOrHideList;
    public final JediUnitEvent countDownModeChange;
    public final C693630R2o<Object> effectDownloadStateEvent;
    public final C693630R2o<List<Object>> effectList;
    public final JediBooleanEvent enableSwitchCamera;
    public final C693630R2o<Object> scrollDirectionEvent;
    public final JediBooleanEvent showCountDown;
    public final JediUnitEvent switchCamera;
    public final UI ui;

    public final MusicRecommendStickerState copy(UI ui, C693630R2o<? extends List<Object>> c693630R2o, C693630R2o<Object> c693630R2o2, JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent, JediBooleanEvent jediBooleanEvent2, JediUnitEvent jediUnitEvent2, C693630R2o<Object> c693630R2o3, JediBooleanEvent jediBooleanEvent3) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new MusicRecommendStickerState(ui, c693630R2o, c693630R2o2, jediBooleanEvent, jediUnitEvent, jediBooleanEvent2, jediUnitEvent2, c693630R2o3, jediBooleanEvent3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicRecommendStickerState)) {
            return false;
        }
        MusicRecommendStickerState musicRecommendStickerState = (MusicRecommendStickerState) obj;
        return Intrinsics.areEqual(this.ui, musicRecommendStickerState.ui) && Intrinsics.areEqual(this.effectList, musicRecommendStickerState.effectList) && Intrinsics.areEqual(this.scrollDirectionEvent, musicRecommendStickerState.scrollDirectionEvent) && Intrinsics.areEqual(this.enableSwitchCamera, musicRecommendStickerState.enableSwitchCamera) && Intrinsics.areEqual(this.switchCamera, musicRecommendStickerState.switchCamera) && Intrinsics.areEqual(this.showCountDown, musicRecommendStickerState.showCountDown) && Intrinsics.areEqual(this.countDownModeChange, musicRecommendStickerState.countDownModeChange) && Intrinsics.areEqual(this.effectDownloadStateEvent, musicRecommendStickerState.effectDownloadStateEvent) && Intrinsics.areEqual(this.animateShowOrHideList, musicRecommendStickerState.animateShowOrHideList);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        C693630R2o<List<Object>> c693630R2o = this.effectList;
        int iHashCode2 = (iHashCode + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        C693630R2o<Object> c693630R2o2 = this.scrollDirectionEvent;
        int iHashCode3 = (iHashCode2 + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent = this.enableSwitchCamera;
        int iHashCode4 = (iHashCode3 + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.switchCamera;
        int iHashCode5 = (iHashCode4 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent2 = this.showCountDown;
        int iHashCode6 = (iHashCode5 + (jediBooleanEvent2 == null ? 0 : jediBooleanEvent2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.countDownModeChange;
        int iHashCode7 = (iHashCode6 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        C693630R2o<Object> c693630R2o3 = this.effectDownloadStateEvent;
        int iHashCode8 = (iHashCode7 + (c693630R2o3 == null ? 0 : c693630R2o3.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent3 = this.animateShowOrHideList;
        return iHashCode8 + (jediBooleanEvent3 != null ? jediBooleanEvent3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicRecommendStickerState(ui=");
        sb.append(this.ui);
        sb.append(", effectList=");
        sb.append(this.effectList);
        sb.append(", scrollDirectionEvent=");
        sb.append(this.scrollDirectionEvent);
        sb.append(", enableSwitchCamera=");
        sb.append(this.enableSwitchCamera);
        sb.append(", switchCamera=");
        sb.append(this.switchCamera);
        sb.append(", showCountDown=");
        sb.append(this.showCountDown);
        sb.append(", countDownModeChange=");
        sb.append(this.countDownModeChange);
        sb.append(", effectDownloadStateEvent=");
        sb.append(this.effectDownloadStateEvent);
        sb.append(", animateShowOrHideList=");
        sb.append(this.animateShowOrHideList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediBooleanEvent getAnimateShowOrHideList() {
        return this.animateShowOrHideList;
    }

    public final JediUnitEvent getCountDownModeChange() {
        return this.countDownModeChange;
    }

    public final C693630R2o<Object> getEffectDownloadStateEvent() {
        return this.effectDownloadStateEvent;
    }

    public final C693630R2o<List<Object>> getEffectList() {
        return this.effectList;
    }

    public final JediBooleanEvent getEnableSwitchCamera() {
        return this.enableSwitchCamera;
    }

    public final C693630R2o<Object> getScrollDirectionEvent() {
        return this.scrollDirectionEvent;
    }

    public final JediBooleanEvent getShowCountDown() {
        return this.showCountDown;
    }

    public final JediUnitEvent getSwitchCamera() {
        return this.switchCamera;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MusicRecommendStickerState(UI ui, C693630R2o<? extends List<Object>> c693630R2o, C693630R2o<Object> c693630R2o2, JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent, JediBooleanEvent jediBooleanEvent2, JediUnitEvent jediUnitEvent2, C693630R2o<Object> c693630R2o3, JediBooleanEvent jediBooleanEvent3) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.effectList = c693630R2o;
        this.scrollDirectionEvent = c693630R2o2;
        this.enableSwitchCamera = jediBooleanEvent;
        this.switchCamera = jediUnitEvent;
        this.showCountDown = jediBooleanEvent2;
        this.countDownModeChange = jediUnitEvent2;
        this.effectDownloadStateEvent = c693630R2o3;
        this.animateShowOrHideList = jediBooleanEvent3;
    }
}
