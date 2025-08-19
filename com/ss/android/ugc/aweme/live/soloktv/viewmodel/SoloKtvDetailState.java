package com.ss.android.ugc.aweme.live.soloktv.viewmodel;

import X.C693630R2o;
import android.view.View;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SoloKtvDetailState implements State {
    public final C693630R2o<View> favoriteClickedEvent;
    public final C693630R2o<KtvMusic> favoriteStateChangedEvent;
    public final JediUnitEvent shareClickedEvent;
    public final JediBooleanEvent shareEnable;

    public final SoloKtvDetailState copy(JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent, C693630R2o<? extends View> c693630R2o, C693630R2o<KtvMusic> c693630R2o2) {
        return new SoloKtvDetailState(jediBooleanEvent, jediUnitEvent, c693630R2o, c693630R2o2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SoloKtvDetailState)) {
            return false;
        }
        SoloKtvDetailState soloKtvDetailState = (SoloKtvDetailState) obj;
        return Intrinsics.areEqual(this.shareEnable, soloKtvDetailState.shareEnable) && Intrinsics.areEqual(this.shareClickedEvent, soloKtvDetailState.shareClickedEvent) && Intrinsics.areEqual(this.favoriteClickedEvent, soloKtvDetailState.favoriteClickedEvent) && Intrinsics.areEqual(this.favoriteStateChangedEvent, soloKtvDetailState.favoriteStateChangedEvent);
    }

    public int hashCode() {
        JediBooleanEvent jediBooleanEvent = this.shareEnable;
        int iHashCode = (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode()) * 31;
        JediUnitEvent jediUnitEvent = this.shareClickedEvent;
        int iHashCode2 = (iHashCode + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        C693630R2o<View> c693630R2o = this.favoriteClickedEvent;
        int iHashCode3 = (iHashCode2 + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        C693630R2o<KtvMusic> c693630R2o2 = this.favoriteStateChangedEvent;
        return iHashCode3 + (c693630R2o2 != null ? c693630R2o2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SoloKtvDetailState(shareEnable=");
        sb.append(this.shareEnable);
        sb.append(", shareClickedEvent=");
        sb.append(this.shareClickedEvent);
        sb.append(", favoriteClickedEvent=");
        sb.append(this.favoriteClickedEvent);
        sb.append(", favoriteStateChangedEvent=");
        sb.append(this.favoriteStateChangedEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C693630R2o<View> getFavoriteClickedEvent() {
        return this.favoriteClickedEvent;
    }

    public final C693630R2o<KtvMusic> getFavoriteStateChangedEvent() {
        return this.favoriteStateChangedEvent;
    }

    public final JediUnitEvent getShareClickedEvent() {
        return this.shareClickedEvent;
    }

    public final JediBooleanEvent getShareEnable() {
        return this.shareEnable;
    }

    public SoloKtvDetailState() {
        this(null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SoloKtvDetailState(JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent, C693630R2o<? extends View> c693630R2o, C693630R2o<KtvMusic> c693630R2o2) {
        this.shareEnable = jediBooleanEvent;
        this.shareClickedEvent = jediUnitEvent;
        this.favoriteClickedEvent = c693630R2o;
        this.favoriteStateChangedEvent = c693630R2o2;
    }
}
