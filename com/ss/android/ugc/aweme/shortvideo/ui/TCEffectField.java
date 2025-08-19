package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0RRD;
import X.InterfaceC701290RWa;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class TCEffectField implements Serializable {
    public static final C0RRD Companion = new Object() { // from class: X.0RRD
    };
    public final List<EffectTrackEvent> effectTrackEventList;

    public final TCEffectField copy(List<EffectTrackEvent> list) {
        return new TCEffectField(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TCEffectField) && Intrinsics.areEqual(this.effectTrackEventList, ((TCEffectField) obj).effectTrackEventList);
    }

    public int hashCode() {
        List<EffectTrackEvent> list = this.effectTrackEventList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TCEffectField(effectTrackEventList=");
        sb.append(this.effectTrackEventList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<EffectTrackEvent> getEffectTrackEventList() {
        return this.effectTrackEventList;
    }

    public TCEffectField(List<EffectTrackEvent> list) {
        this.effectTrackEventList = list;
    }

    @JvmStatic
    public static final void register(InterfaceC701290RWa mapping) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        mapping.LIZ(TCEffectField.class, "extra_tc_effect_field");
    }
}
