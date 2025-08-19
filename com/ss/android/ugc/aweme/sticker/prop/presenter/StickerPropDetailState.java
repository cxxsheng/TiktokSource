package com.ss.android.ugc.aweme.sticker.prop.presenter;

import X.C433060Grl;
import X.C693630R2o;
import android.view.View;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class StickerPropDetailState implements State {
    public final C693630R2o<C433060Grl> currentProfilePortraitData;
    public final JediPairEvent<Integer, NewFaceStickerBean> currentSelectedSticker;
    public final JediPairEvent<String, NewFaceStickerBean> customButtonClickedEvent;
    public final C693630R2o<View> favoriteClickedEvent;
    public final C693630R2o<NewFaceStickerBean> favoriteStateChangedEvent;
    public final C693630R2o<AiPortraitModelListResponse> multiPortraitDataList;
    public final JediUnitEvent shareClickedEvent;
    public final JediBooleanEvent shareEnable;
    public final JediPairEvent<Boolean, String> stickerMakerEntranceClickedEvent;

    public final StickerPropDetailState copy(JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent, JediPairEvent<Boolean, String> jediPairEvent, C693630R2o<? extends View> c693630R2o, C693630R2o<? extends NewFaceStickerBean> c693630R2o2, JediPairEvent<Integer, NewFaceStickerBean> jediPairEvent2, C693630R2o<C433060Grl> c693630R2o3, C693630R2o<AiPortraitModelListResponse> c693630R2o4, JediPairEvent<String, NewFaceStickerBean> jediPairEvent3) {
        return new StickerPropDetailState(jediBooleanEvent, jediUnitEvent, jediPairEvent, c693630R2o, c693630R2o2, jediPairEvent2, c693630R2o3, c693630R2o4, jediPairEvent3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerPropDetailState)) {
            return false;
        }
        StickerPropDetailState stickerPropDetailState = (StickerPropDetailState) obj;
        return Intrinsics.areEqual(this.shareEnable, stickerPropDetailState.shareEnable) && Intrinsics.areEqual(this.shareClickedEvent, stickerPropDetailState.shareClickedEvent) && Intrinsics.areEqual(this.stickerMakerEntranceClickedEvent, stickerPropDetailState.stickerMakerEntranceClickedEvent) && Intrinsics.areEqual(this.favoriteClickedEvent, stickerPropDetailState.favoriteClickedEvent) && Intrinsics.areEqual(this.favoriteStateChangedEvent, stickerPropDetailState.favoriteStateChangedEvent) && Intrinsics.areEqual(this.currentSelectedSticker, stickerPropDetailState.currentSelectedSticker) && Intrinsics.areEqual(this.currentProfilePortraitData, stickerPropDetailState.currentProfilePortraitData) && Intrinsics.areEqual(this.multiPortraitDataList, stickerPropDetailState.multiPortraitDataList) && Intrinsics.areEqual(this.customButtonClickedEvent, stickerPropDetailState.customButtonClickedEvent);
    }

    public int hashCode() {
        JediBooleanEvent jediBooleanEvent = this.shareEnable;
        int iHashCode = (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode()) * 31;
        JediUnitEvent jediUnitEvent = this.shareClickedEvent;
        int iHashCode2 = (iHashCode + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediPairEvent<Boolean, String> jediPairEvent = this.stickerMakerEntranceClickedEvent;
        int iHashCode3 = (iHashCode2 + (jediPairEvent == null ? 0 : jediPairEvent.hashCode())) * 31;
        C693630R2o<View> c693630R2o = this.favoriteClickedEvent;
        int iHashCode4 = (iHashCode3 + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        C693630R2o<NewFaceStickerBean> c693630R2o2 = this.favoriteStateChangedEvent;
        int iHashCode5 = (iHashCode4 + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        JediPairEvent<Integer, NewFaceStickerBean> jediPairEvent2 = this.currentSelectedSticker;
        int iHashCode6 = (iHashCode5 + (jediPairEvent2 == null ? 0 : jediPairEvent2.hashCode())) * 31;
        C693630R2o<C433060Grl> c693630R2o3 = this.currentProfilePortraitData;
        int iHashCode7 = (iHashCode6 + (c693630R2o3 == null ? 0 : c693630R2o3.hashCode())) * 31;
        C693630R2o<AiPortraitModelListResponse> c693630R2o4 = this.multiPortraitDataList;
        int iHashCode8 = (iHashCode7 + (c693630R2o4 == null ? 0 : c693630R2o4.hashCode())) * 31;
        JediPairEvent<String, NewFaceStickerBean> jediPairEvent3 = this.customButtonClickedEvent;
        return iHashCode8 + (jediPairEvent3 != null ? jediPairEvent3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerPropDetailState(shareEnable=");
        sb.append(this.shareEnable);
        sb.append(", shareClickedEvent=");
        sb.append(this.shareClickedEvent);
        sb.append(", stickerMakerEntranceClickedEvent=");
        sb.append(this.stickerMakerEntranceClickedEvent);
        sb.append(", favoriteClickedEvent=");
        sb.append(this.favoriteClickedEvent);
        sb.append(", favoriteStateChangedEvent=");
        sb.append(this.favoriteStateChangedEvent);
        sb.append(", currentSelectedSticker=");
        sb.append(this.currentSelectedSticker);
        sb.append(", currentProfilePortraitData=");
        sb.append(this.currentProfilePortraitData);
        sb.append(", multiPortraitDataList=");
        sb.append(this.multiPortraitDataList);
        sb.append(", customButtonClickedEvent=");
        sb.append(this.customButtonClickedEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C693630R2o<C433060Grl> getCurrentProfilePortraitData() {
        return this.currentProfilePortraitData;
    }

    public final JediPairEvent<Integer, NewFaceStickerBean> getCurrentSelectedSticker() {
        return this.currentSelectedSticker;
    }

    public final JediPairEvent<String, NewFaceStickerBean> getCustomButtonClickedEvent() {
        return this.customButtonClickedEvent;
    }

    public final C693630R2o<View> getFavoriteClickedEvent() {
        return this.favoriteClickedEvent;
    }

    public final C693630R2o<NewFaceStickerBean> getFavoriteStateChangedEvent() {
        return this.favoriteStateChangedEvent;
    }

    public final C693630R2o<AiPortraitModelListResponse> getMultiPortraitDataList() {
        return this.multiPortraitDataList;
    }

    public final JediUnitEvent getShareClickedEvent() {
        return this.shareClickedEvent;
    }

    public final JediBooleanEvent getShareEnable() {
        return this.shareEnable;
    }

    public final JediPairEvent<Boolean, String> getStickerMakerEntranceClickedEvent() {
        return this.stickerMakerEntranceClickedEvent;
    }

    public StickerPropDetailState() {
        this(null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StickerPropDetailState(JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent, JediPairEvent<Boolean, String> jediPairEvent, C693630R2o<? extends View> c693630R2o, C693630R2o<? extends NewFaceStickerBean> c693630R2o2, JediPairEvent<Integer, NewFaceStickerBean> jediPairEvent2, C693630R2o<C433060Grl> c693630R2o3, C693630R2o<AiPortraitModelListResponse> c693630R2o4, JediPairEvent<String, NewFaceStickerBean> jediPairEvent3) {
        this.shareEnable = jediBooleanEvent;
        this.shareClickedEvent = jediUnitEvent;
        this.stickerMakerEntranceClickedEvent = jediPairEvent;
        this.favoriteClickedEvent = c693630R2o;
        this.favoriteStateChangedEvent = c693630R2o2;
        this.currentSelectedSticker = jediPairEvent2;
        this.currentProfilePortraitData = c693630R2o3;
        this.multiPortraitDataList = c693630R2o4;
        this.customButtonClickedEvent = jediPairEvent3;
    }
}
