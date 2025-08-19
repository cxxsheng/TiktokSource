package com.bytedance.android.shopping.anchorv4.components.topbanner;

import X.C326360Ck3;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HalfStrandVO implements Serializable {
    public static final C326360Ck3 Companion = new C326360Ck3();
    public ComponentDTO component;
    public final Lazy halfStrandMeta$delegate;

    @SerializedName("live_entry_vo")
    public final LiveEntryVO liveEntry;

    public final HalfStrandVO copy(LiveEntryVO liveEntryVO, ComponentDTO componentDTO) {
        return new HalfStrandVO(liveEntryVO, componentDTO);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HalfStrandVO)) {
            return false;
        }
        HalfStrandVO halfStrandVO = (HalfStrandVO) obj;
        return Intrinsics.areEqual(this.liveEntry, halfStrandVO.liveEntry) && Intrinsics.areEqual(this.component, halfStrandVO.component);
    }

    public int hashCode() {
        LiveEntryVO liveEntryVO = this.liveEntry;
        int iHashCode = (liveEntryVO == null ? 0 : liveEntryVO.hashCode()) * 31;
        ComponentDTO componentDTO = this.component;
        return iHashCode + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfStrandVO(liveEntry=");
        sb.append(this.liveEntry);
        sb.append(", component=");
        sb.append(this.component);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ComponentDTO getComponent() {
        return this.component;
    }

    public final LiveEntryVO getLiveEntry() {
        return this.liveEntry;
    }

    public HalfStrandVO() {
        this(null, null);
    }

    public final HalfStrandMeta getHalfStrandMeta() {
        return (HalfStrandMeta) this.halfStrandMeta$delegate.getValue();
    }

    public final void setComponent(ComponentDTO componentDTO) {
        this.component = componentDTO;
    }

    public HalfStrandVO(LiveEntryVO liveEntryVO, ComponentDTO componentDTO) {
        this.liveEntry = liveEntryVO;
        this.component = componentDTO;
        this.halfStrandMeta$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 293));
    }
}
