package com.ss.android.ugc.aweme.movie.presenter;

import X.C1342130kvA;
import X.C433060Grl;
import X.C693630R2o;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MovieDetailState implements State {
    public final C693630R2o<String> creatorEntranceClickedEvent;
    public final C693630R2o<C433060Grl> currentProfilePortraitData;
    public final C693630R2o<C1342130kvA> favoriteStateChangedEvent;
    public final C693630R2o<Boolean> favoriteSuccessEvent;
    public final C693630R2o<AiPortraitModelListResponse> multiPortraitDataList;
    public final JediUnitEvent shareClickedEvent;
    public final JediBooleanEvent shareEnable;

    public final MovieDetailState copy(C693630R2o<C1342130kvA> c693630R2o, C693630R2o<Boolean> c693630R2o2, C693630R2o<String> c693630R2o3, JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent, C693630R2o<C433060Grl> c693630R2o4, C693630R2o<AiPortraitModelListResponse> c693630R2o5) {
        return new MovieDetailState(c693630R2o, c693630R2o2, c693630R2o3, jediBooleanEvent, jediUnitEvent, c693630R2o4, c693630R2o5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MovieDetailState)) {
            return false;
        }
        MovieDetailState movieDetailState = (MovieDetailState) obj;
        return Intrinsics.areEqual(this.favoriteStateChangedEvent, movieDetailState.favoriteStateChangedEvent) && Intrinsics.areEqual(this.favoriteSuccessEvent, movieDetailState.favoriteSuccessEvent) && Intrinsics.areEqual(this.creatorEntranceClickedEvent, movieDetailState.creatorEntranceClickedEvent) && Intrinsics.areEqual(this.shareEnable, movieDetailState.shareEnable) && Intrinsics.areEqual(this.shareClickedEvent, movieDetailState.shareClickedEvent) && Intrinsics.areEqual(this.currentProfilePortraitData, movieDetailState.currentProfilePortraitData) && Intrinsics.areEqual(this.multiPortraitDataList, movieDetailState.multiPortraitDataList);
    }

    public int hashCode() {
        C693630R2o<C1342130kvA> c693630R2o = this.favoriteStateChangedEvent;
        int iHashCode = (c693630R2o == null ? 0 : c693630R2o.hashCode()) * 31;
        C693630R2o<Boolean> c693630R2o2 = this.favoriteSuccessEvent;
        int iHashCode2 = (iHashCode + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        C693630R2o<String> c693630R2o3 = this.creatorEntranceClickedEvent;
        int iHashCode3 = (iHashCode2 + (c693630R2o3 == null ? 0 : c693630R2o3.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent = this.shareEnable;
        int iHashCode4 = (iHashCode3 + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.shareClickedEvent;
        int iHashCode5 = (iHashCode4 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        C693630R2o<C433060Grl> c693630R2o4 = this.currentProfilePortraitData;
        int iHashCode6 = (iHashCode5 + (c693630R2o4 == null ? 0 : c693630R2o4.hashCode())) * 31;
        C693630R2o<AiPortraitModelListResponse> c693630R2o5 = this.multiPortraitDataList;
        return iHashCode6 + (c693630R2o5 != null ? c693630R2o5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MovieDetailState(favoriteStateChangedEvent=");
        sb.append(this.favoriteStateChangedEvent);
        sb.append(", favoriteSuccessEvent=");
        sb.append(this.favoriteSuccessEvent);
        sb.append(", creatorEntranceClickedEvent=");
        sb.append(this.creatorEntranceClickedEvent);
        sb.append(", shareEnable=");
        sb.append(this.shareEnable);
        sb.append(", shareClickedEvent=");
        sb.append(this.shareClickedEvent);
        sb.append(", currentProfilePortraitData=");
        sb.append(this.currentProfilePortraitData);
        sb.append(", multiPortraitDataList=");
        sb.append(this.multiPortraitDataList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C693630R2o<String> getCreatorEntranceClickedEvent() {
        return this.creatorEntranceClickedEvent;
    }

    public final C693630R2o<C433060Grl> getCurrentProfilePortraitData() {
        return this.currentProfilePortraitData;
    }

    public final C693630R2o<C1342130kvA> getFavoriteStateChangedEvent() {
        return this.favoriteStateChangedEvent;
    }

    public final C693630R2o<Boolean> getFavoriteSuccessEvent() {
        return this.favoriteSuccessEvent;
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

    public MovieDetailState() {
        this(null, null, null, null, null, null, null);
    }

    public MovieDetailState(C693630R2o<C1342130kvA> c693630R2o, C693630R2o<Boolean> c693630R2o2, C693630R2o<String> c693630R2o3, JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent, C693630R2o<C433060Grl> c693630R2o4, C693630R2o<AiPortraitModelListResponse> c693630R2o5) {
        this.favoriteStateChangedEvent = c693630R2o;
        this.favoriteSuccessEvent = c693630R2o2;
        this.creatorEntranceClickedEvent = c693630R2o3;
        this.shareEnable = jediBooleanEvent;
        this.shareClickedEvent = jediUnitEvent;
        this.currentProfilePortraitData = c693630R2o4;
        this.multiPortraitDataList = c693630R2o5;
    }
}
