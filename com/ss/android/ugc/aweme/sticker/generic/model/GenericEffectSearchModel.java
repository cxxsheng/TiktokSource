package com.ss.android.ugc.aweme.sticker.generic.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class GenericEffectSearchModel {
    public final List<GenericEffectPanelModel> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericEffectSearchModel)) {
            return false;
        }
        GenericEffectSearchModel genericEffectSearchModel = (GenericEffectSearchModel) obj;
        return Intrinsics.areEqual(this.LIZ, genericEffectSearchModel.LIZ) && Intrinsics.areEqual(this.LIZIZ, genericEffectSearchModel.LIZIZ) && Intrinsics.areEqual(this.LIZJ, genericEffectSearchModel.LIZJ) && this.LIZLLL == genericEffectSearchModel.LIZLLL;
    }

    public final int hashCode() {
        List<GenericEffectPanelModel> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericEffectSearchModel(data=");
        sb.append(this.LIZ);
        sb.append(", searchId=");
        sb.append(this.LIZIZ);
        sb.append(", searchTips=");
        sb.append(this.LIZJ);
        sb.append(", isHot=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<GenericEffectPanelModel> getData() {
        return this.LIZ;
    }

    public GenericEffectSearchModel() {
        this(null, null, null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GenericEffectSearchModel(List<? extends GenericEffectPanelModel> list, String str, String str2, boolean z) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
    }
}
