package com.ss.android.ugc.aweme.sharefeed;

import X.AbstractC1081430e8g;
import X.C1081190e8I;
import X.C1081280e8R;
import X.C1081450e8i;
import X.C1081490e8m;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel.SharePanelModelSimpleNew;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AwemeSharePlatformManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(608));

    /* JADX WARN: Multi-variable type inference failed */
    public static AbstractC1081430e8g LIZIZ(SharePackage sharePackage, String str, boolean z) {
        T c1081490e8m;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (z) {
                if (sharePackage.getExtras().getBoolean("use_new_style_landscape_share_panel")) {
                    c1081490e8m = C1081280e8R.LIZ;
                } else {
                    c1081490e8m = C1081190e8I.LIZ;
                }
            } else if (Intrinsics.areEqual(str, "simpleShare")) {
                int intValue = ABManager.getInstance().getIntValue(true, "simple_share_panel_update_height", 31744, 0);
                CrashlyticsWrapper.log("SimpleSharePanelUpdateHeight", "dialog type " + intValue);
                if (intValue == 1) {
                    c1081490e8m = new SharePanelModelSimpleNew();
                } else {
                    c1081490e8m = new C1081490e8m();
                }
            } else {
                c1081490e8m = C1081450e8i.LIZ;
            }
            callResult.value = c1081490e8m;
        }
        AbstractC1081430e8g abstractC1081430e8g = (AbstractC1081430e8g) callScope.getCallResult().value;
        if (abstractC1081430e8g == null) {
            C1081450e8i c1081450e8i = C1081450e8i.LIZ;
            CrashlyticsWrapper.log(6, "AwemeSharePlatformManager", "dialogPanel is null,so use CommonSharePanelModel as default model");
            return c1081450e8i;
        }
        return abstractC1081430e8g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.app.Dialog LIZJ(android.app.Activity r20, androidx.fragment.app.Fragment r21, com.ss.android.ugc.aweme.feed.model.Aweme r22, X.C1086990eHe r23, com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage r24, android.os.Bundle r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharefeed.AwemeSharePlatformManager.LIZJ(android.app.Activity, androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.feed.model.Aweme, X.0eHe, com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage, android.os.Bundle):android.app.Dialog");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x018d  */
    /* JADX WARN: Type inference failed for: r3v20, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1086920eHX LIZ(android.app.Activity r21, androidx.fragment.app.Fragment r22, com.ss.android.ugc.aweme.feed.model.Aweme r23, X.C1086990eHe r24, com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage r25, android.os.Bundle r26, X.AbstractC1082920eB5 r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 1321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharefeed.AwemeSharePlatformManager.LIZ(android.app.Activity, androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.feed.model.Aweme, X.0eHe, com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage, android.os.Bundle, X.0eB5, java.lang.String):X.0eHX");
    }
}
