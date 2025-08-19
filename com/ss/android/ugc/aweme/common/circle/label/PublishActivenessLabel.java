package com.ss.android.ugc.aweme.common.circle.label;

import X.AbstractC617202Md;
import X.C12NW;
import X.C12NX;
import X.C19786812Nb;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PublishActivenessLabel extends AbstractC617202Md<Integer> {

    @SerializedName("publish_activeness_in")
    public List<Integer> LIZ;

    @SerializedName("publish_activeness_not_in")
    public List<Integer> LIZIZ;

    public static PublishActivenessLabel LJIIIZ() {
        return new PublishActivenessLabel();
    }

    @Override // X.AbstractC617202Md
    public final List<Integer> LJFF() {
        return this.LIZ;
    }

    @Override // X.AbstractC617202Md
    public final List<Integer> LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC617202Md
    public final Integer LJI() {
        return Integer.valueOf(UserPublishActiveness.INVALID_VALUE);
    }

    @Override // X.AbstractC617202Md
    /* renamed from: LJIIJ, reason: merged with bridge method [inline-methods] */
    public final Integer LJ() {
        int iIntValue;
        Integer numInvoke;
        C12NW c12nw = C12NX.LIZ;
        if (c12nw != null && (numInvoke = c12nw.LJI.invoke()) != null) {
            iIntValue = numInvoke.intValue();
        } else {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        }
        return Integer.valueOf(iIntValue);
    }

    @Override // X.AbstractC617202Md
    public final Integer LJII(C19786812Nb labelInfo) {
        Intrinsics.checkNotNullParameter(labelInfo, "labelInfo");
        return labelInfo.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICircleLabel
    public final boolean LIZJ(C19786812Nb info) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.LJFF() != null || !C12NX.LIZ() || (iIntValue = LJ().intValue()) == Integer.MAX_VALUE) {
            return false;
        }
        info.LJIIL(Integer.valueOf(iIntValue));
        return true;
    }
}
