package com.ss.android.ugc.aweme.album.model;

import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SlotLivePhotoState implements State {
    public final boolean isLive;
    public final MyMediaModel media;
    public final Integer slotIndex;
    public final long value;

    public final SlotLivePhotoState copy(MyMediaModel myMediaModel, long j, Integer num, boolean z) {
        return new SlotLivePhotoState(myMediaModel, j, num, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SlotLivePhotoState)) {
            return false;
        }
        SlotLivePhotoState slotLivePhotoState = (SlotLivePhotoState) obj;
        return Intrinsics.areEqual(this.media, slotLivePhotoState.media) && this.value == slotLivePhotoState.value && Intrinsics.areEqual(this.slotIndex, slotLivePhotoState.slotIndex) && this.isLive == slotLivePhotoState.isLive;
    }

    public int hashCode() {
        MyMediaModel myMediaModel = this.media;
        int iHashCode = myMediaModel == null ? 0 : myMediaModel.hashCode();
        long j = this.value;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.slotIndex;
        return ((i + (num != null ? num.hashCode() : 0)) * 31) + (this.isLive ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlotLivePhotoState(media=");
        sb.append(this.media);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", slotIndex=");
        sb.append(this.slotIndex);
        sb.append(", isLive=");
        sb.append(this.isLive);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MyMediaModel getMedia() {
        return this.media;
    }

    public final Integer getSlotIndex() {
        return this.slotIndex;
    }

    public final long getValue() {
        return this.value;
    }

    public final boolean isLive() {
        return this.isLive;
    }

    public SlotLivePhotoState(MyMediaModel myMediaModel, long j, Integer num, boolean z) {
        this.media = myMediaModel;
        this.value = j;
        this.slotIndex = num;
        this.isLive = z;
    }
}
