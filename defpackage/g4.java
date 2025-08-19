package defpackage;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("scan_bottom_hint_shake_config")
/* loaded from: classes.dex */
public final class g4 {
    public static final String LIZ;

    static {
        String str = "识别中请保持手机稳定";
        String stringValue = ABManager.getInstance().getStringValue(true, "scan_bottom_hint_shake_config", 31744, "识别中请保持手机稳定");
        if (stringValue != null) {
            str = stringValue;
        }
        LIZ = str;
    }
}
