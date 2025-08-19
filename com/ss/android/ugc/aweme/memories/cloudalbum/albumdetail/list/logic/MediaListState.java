package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$NAVIGATE;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MediaListState extends UiState {
    public JediBooleanEvent albumDeleted;
    public final JediBooleanEvent exitManageMode;
    public final JediPairEvent<EcAssetListApi$NAVIGATE, Integer> navigationEvent;
    public final JediBooleanEvent previewOn;
    public final JediIntEvent selectCountEvent;
    public JediIntEvent showStatus;
    public final JediIntEvent stateEvent;
    public final String title;
    public final UI ui;

    public final MediaListState copy(UI ui, JediBooleanEvent jediBooleanEvent, JediIntEvent jediIntEvent, JediPairEvent<EcAssetListApi$NAVIGATE, Integer> jediPairEvent, JediIntEvent jediIntEvent2, JediIntEvent jediIntEvent3, JediBooleanEvent jediBooleanEvent2, JediBooleanEvent jediBooleanEvent3, String str) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new MediaListState(ui, jediBooleanEvent, jediIntEvent, jediPairEvent, jediIntEvent2, jediIntEvent3, jediBooleanEvent2, jediBooleanEvent3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaListState)) {
            return false;
        }
        MediaListState mediaListState = (MediaListState) obj;
        return Intrinsics.areEqual(this.ui, mediaListState.ui) && Intrinsics.areEqual(this.previewOn, mediaListState.previewOn) && Intrinsics.areEqual(this.stateEvent, mediaListState.stateEvent) && Intrinsics.areEqual(this.navigationEvent, mediaListState.navigationEvent) && Intrinsics.areEqual(this.selectCountEvent, mediaListState.selectCountEvent) && Intrinsics.areEqual(this.showStatus, mediaListState.showStatus) && Intrinsics.areEqual(this.albumDeleted, mediaListState.albumDeleted) && Intrinsics.areEqual(this.exitManageMode, mediaListState.exitManageMode) && Intrinsics.areEqual(this.title, mediaListState.title);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediBooleanEvent jediBooleanEvent = this.previewOn;
        int iHashCode2 = (iHashCode + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        JediIntEvent jediIntEvent = this.stateEvent;
        int iHashCode3 = (iHashCode2 + (jediIntEvent == null ? 0 : jediIntEvent.hashCode())) * 31;
        JediPairEvent<EcAssetListApi$NAVIGATE, Integer> jediPairEvent = this.navigationEvent;
        int iHashCode4 = (iHashCode3 + (jediPairEvent == null ? 0 : jediPairEvent.hashCode())) * 31;
        JediIntEvent jediIntEvent2 = this.selectCountEvent;
        int iHashCode5 = (iHashCode4 + (jediIntEvent2 == null ? 0 : jediIntEvent2.hashCode())) * 31;
        JediIntEvent jediIntEvent3 = this.showStatus;
        int iHashCode6 = (iHashCode5 + (jediIntEvent3 == null ? 0 : jediIntEvent3.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent2 = this.albumDeleted;
        int iHashCode7 = (iHashCode6 + (jediBooleanEvent2 == null ? 0 : jediBooleanEvent2.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent3 = this.exitManageMode;
        int iHashCode8 = (iHashCode7 + (jediBooleanEvent3 == null ? 0 : jediBooleanEvent3.hashCode())) * 31;
        String str = this.title;
        return iHashCode8 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaListState(ui=");
        sb.append(this.ui);
        sb.append(", previewOn=");
        sb.append(this.previewOn);
        sb.append(", stateEvent=");
        sb.append(this.stateEvent);
        sb.append(", navigationEvent=");
        sb.append(this.navigationEvent);
        sb.append(", selectCountEvent=");
        sb.append(this.selectCountEvent);
        sb.append(", showStatus=");
        sb.append(this.showStatus);
        sb.append(", albumDeleted=");
        sb.append(this.albumDeleted);
        sb.append(", exitManageMode=");
        sb.append(this.exitManageMode);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediBooleanEvent getAlbumDeleted() {
        return this.albumDeleted;
    }

    public final JediBooleanEvent getExitManageMode() {
        return this.exitManageMode;
    }

    public final JediPairEvent<EcAssetListApi$NAVIGATE, Integer> getNavigationEvent() {
        return this.navigationEvent;
    }

    public final JediBooleanEvent getPreviewOn() {
        return this.previewOn;
    }

    public final JediIntEvent getSelectCountEvent() {
        return this.selectCountEvent;
    }

    public final JediIntEvent getShowStatus() {
        return this.showStatus;
    }

    public final JediIntEvent getStateEvent() {
        return this.stateEvent;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public MediaListState() {
        this(new C693740R2z(), null, null, null, null, null, null, null, null);
    }

    public final void setAlbumDeleted(JediBooleanEvent jediBooleanEvent) {
        this.albumDeleted = jediBooleanEvent;
    }

    public final void setShowStatus(JediIntEvent jediIntEvent) {
        this.showStatus = jediIntEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaListState(UI ui, JediBooleanEvent jediBooleanEvent, JediIntEvent jediIntEvent, JediPairEvent<EcAssetListApi$NAVIGATE, Integer> jediPairEvent, JediIntEvent jediIntEvent2, JediIntEvent jediIntEvent3, JediBooleanEvent jediBooleanEvent2, JediBooleanEvent jediBooleanEvent3, String str) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.previewOn = jediBooleanEvent;
        this.stateEvent = jediIntEvent;
        this.navigationEvent = jediPairEvent;
        this.selectCountEvent = jediIntEvent2;
        this.showStatus = jediIntEvent3;
        this.albumDeleted = jediBooleanEvent2;
        this.exitManageMode = jediBooleanEvent3;
        this.title = str;
    }
}
