package com.ss.android.ugc.aweme.adjust;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageAdjustState extends UiState {
    public final JediIntEvent clearAllStickersEvent;
    public final Pair<Float, Float> containerLayoutParams;
    public final String creationId;
    public final JediUnitEvent dispatchContainerLayoutParamsEvent;
    public final JediTripeEvent<Integer, String, ImageAdjustInfo> editParams;
    public final JediTripeEvent<Integer, String, ImageAdjustInfo> exportParams;
    public final JediUnitEvent showPanelEvent;
    public final UI ui;

    public final ImageAdjustState copy(UI ui, JediTripeEvent<Integer, String, ImageAdjustInfo> jediTripeEvent, JediTripeEvent<Integer, String, ImageAdjustInfo> jediTripeEvent2, JediUnitEvent jediUnitEvent, JediIntEvent jediIntEvent, String str, JediUnitEvent jediUnitEvent2, Pair<Float, Float> containerLayoutParams) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(containerLayoutParams, "containerLayoutParams");
        return new ImageAdjustState(ui, jediTripeEvent, jediTripeEvent2, jediUnitEvent, jediIntEvent, str, jediUnitEvent2, containerLayoutParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageAdjustState)) {
            return false;
        }
        ImageAdjustState imageAdjustState = (ImageAdjustState) obj;
        return Intrinsics.areEqual(this.ui, imageAdjustState.ui) && Intrinsics.areEqual(this.exportParams, imageAdjustState.exportParams) && Intrinsics.areEqual(this.editParams, imageAdjustState.editParams) && Intrinsics.areEqual(this.showPanelEvent, imageAdjustState.showPanelEvent) && Intrinsics.areEqual(this.clearAllStickersEvent, imageAdjustState.clearAllStickersEvent) && Intrinsics.areEqual(this.creationId, imageAdjustState.creationId) && Intrinsics.areEqual(this.dispatchContainerLayoutParamsEvent, imageAdjustState.dispatchContainerLayoutParamsEvent) && Intrinsics.areEqual(this.containerLayoutParams, imageAdjustState.containerLayoutParams);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediTripeEvent<Integer, String, ImageAdjustInfo> jediTripeEvent = this.exportParams;
        int iHashCode2 = (iHashCode + (jediTripeEvent == null ? 0 : jediTripeEvent.hashCode())) * 31;
        JediTripeEvent<Integer, String, ImageAdjustInfo> jediTripeEvent2 = this.editParams;
        int iHashCode3 = (iHashCode2 + (jediTripeEvent2 == null ? 0 : jediTripeEvent2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.showPanelEvent;
        int iHashCode4 = (iHashCode3 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediIntEvent jediIntEvent = this.clearAllStickersEvent;
        int iHashCode5 = (iHashCode4 + (jediIntEvent == null ? 0 : jediIntEvent.hashCode())) * 31;
        String str = this.creationId;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.dispatchContainerLayoutParamsEvent;
        return ((iHashCode6 + (jediUnitEvent2 != null ? jediUnitEvent2.hashCode() : 0)) * 31) + this.containerLayoutParams.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageAdjustState(ui=");
        sb.append(this.ui);
        sb.append(", exportParams=");
        sb.append(this.exportParams);
        sb.append(", editParams=");
        sb.append(this.editParams);
        sb.append(", showPanelEvent=");
        sb.append(this.showPanelEvent);
        sb.append(", clearAllStickersEvent=");
        sb.append(this.clearAllStickersEvent);
        sb.append(", creationId=");
        sb.append(this.creationId);
        sb.append(", dispatchContainerLayoutParamsEvent=");
        sb.append(this.dispatchContainerLayoutParamsEvent);
        sb.append(", containerLayoutParams=");
        sb.append(this.containerLayoutParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediIntEvent getClearAllStickersEvent() {
        return this.clearAllStickersEvent;
    }

    public final Pair<Float, Float> getContainerLayoutParams() {
        return this.containerLayoutParams;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final JediUnitEvent getDispatchContainerLayoutParamsEvent() {
        return this.dispatchContainerLayoutParamsEvent;
    }

    public final JediTripeEvent<Integer, String, ImageAdjustInfo> getEditParams() {
        return this.editParams;
    }

    public final JediTripeEvent<Integer, String, ImageAdjustInfo> getExportParams() {
        return this.exportParams;
    }

    public final JediUnitEvent getShowPanelEvent() {
        return this.showPanelEvent;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public ImageAdjustState() {
        this(new C693740R2z(), null, null, null, null, null, null, new Pair(Float.valueOf(0.0f), Float.valueOf(0.0f)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageAdjustState(UI ui, JediTripeEvent<Integer, String, ImageAdjustInfo> jediTripeEvent, JediTripeEvent<Integer, String, ImageAdjustInfo> jediTripeEvent2, JediUnitEvent jediUnitEvent, JediIntEvent jediIntEvent, String str, JediUnitEvent jediUnitEvent2, Pair<Float, Float> containerLayoutParams) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(containerLayoutParams, "containerLayoutParams");
        this.ui = ui;
        this.exportParams = jediTripeEvent;
        this.editParams = jediTripeEvent2;
        this.showPanelEvent = jediUnitEvent;
        this.clearAllStickersEvent = jediIntEvent;
        this.creationId = str;
        this.dispatchContainerLayoutParamsEvent = jediUnitEvent2;
        this.containerLayoutParams = containerLayoutParams;
    }
}
