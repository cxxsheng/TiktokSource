package com.ss.android.ugc.aweme.setting;

import X.C2268221DjV;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ShortCutPublishText {
    public static final ShortCutPublishText INSTANCE = new ShortCutPublishText();

    public final String getDiaryPublishText() {
        String strLJI = C2268221DjV.LIZ().LIZLLL().LJI();
        if (strLJI == null || strLJI.length() == 0) {
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1120ac);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return strLJI;
    }

    public final String getLightningCheckboxSubTitle() {
        String strLJFF = C2268221DjV.LIZ().LIZLLL().LJFF();
        if (strLJFF == null || strLJFF.length() == 0) {
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f115094);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return strLJFF;
    }

    public final String getLightningCheckboxTitle() {
        String strLIZIZ = C2268221DjV.LIZ().LIZLLL().LIZIZ();
        if (strLIZIZ == null || strLIZIZ.length() == 0) {
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1120ac);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return strLIZIZ;
    }

    public final String getValue() {
        String strLJI = C2268221DjV.LIZ().LIZLLL().LJI();
        if (strLJI == null || strLJI.length() == 0) {
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1120ae);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return strLJI;
    }
}
