package com.ss.android.ugc.aweme.common.circle.label;

import X.AbstractC617202Md;
import X.C12NX;
import X.C19786812Nb;
import X.C19929112rW;
import com.google.gson.annotations.SerializedName;
import com.ss.android.portrait.api.PortraitCenterService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class Age3Label extends AbstractC617202Md<String> {

    @SerializedName("m_age_3_in")
    public List<String> LIZ;

    @SerializedName("m_age_3_not_in")
    public List<String> LIZIZ;

    public static Age3Label LJIIIZ() {
        return new Age3Label();
    }

    @Override // X.AbstractC617202Md
    public final /* bridge */ /* synthetic */ String LJI() {
        return "None";
    }

    @Override // X.AbstractC617202Md
    public final List<String> LJFF() {
        return this.LIZ;
    }

    @Override // X.AbstractC617202Md
    public final List<String> LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC617202Md
    public final String LJ() {
        PortraitCenterService.LJIIJ.getClass();
        String strLIZJ = C19929112rW.LIZ().LIZJ("m_age_3");
        if (strLIZJ == null) {
            return "None";
        }
        return strLIZJ;
    }

    @Override // X.AbstractC617202Md
    public final String LJII(C19786812Nb labelInfo) {
        Intrinsics.checkNotNullParameter(labelInfo, "labelInfo");
        return labelInfo.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICircleLabel
    public final boolean LIZJ(C19786812Nb info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.LIZ() != null || !C12NX.LIZ()) {
            return false;
        }
        PortraitCenterService.LJIIJ.getClass();
        String strLIZJ = C19929112rW.LIZ().LIZJ("m_age_3");
        if (strLIZJ == null) {
            strLIZJ = "None";
        }
        if (Intrinsics.areEqual(strLIZJ, "None")) {
            return false;
        }
        info.LJII(strLIZJ);
        return true;
    }
}
