package com.bytedance.android.ug.expore.diafrequency;

import X.AbstractC2236331CYa;
import X.AnonymousClass0202;
import X.C405700Foj;
import com.bytedance.android.ug.expore.diafrequency.DialogFrequencySaveKeva;
import com.bytedance.android.ug.expore.diafrequency.DialogFrequencySettings;
import com.bytedance.android.ug.expore.diafrequency.DialogFrequencySettingsForCompliance;
import com.bytedance.keva.Keva;
import com.example.ug.explore.api.DialogKey;
import com.example.ug.explore.api.IDialogFrequencyService;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Collections;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class DialogFrequencyServiceImpl implements IDialogFrequencyService {
    public static volatile DialogFrequencyServiceImpl LIZ;

    public static DialogFrequencyServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (DialogFrequencyServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DialogFrequencyServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IDialogFrequencyService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDialogFrequencyService.class, false);
        if (serviceFromMap != null) {
            return (IDialogFrequencyService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.example.ug.explore.api.IDialogFrequencyService
    public final boolean LIZIZ(DialogKey dialogKey) {
        Intrinsics.checkNotNullParameter(dialogKey, "dialogKey");
        return new AbstractC2236331CYa() { // from class: X.1CYb
            {
                Lazy lazy = DialogFrequencySettingsForCompliance.LIZ;
            }

            @Override // X.AbstractC2236331CYa
            public final boolean LIZ(DialogKey dialogKey2, boolean z) {
                Intrinsics.checkNotNullParameter(dialogKey2, "dialogKey");
                C2236351CYc.LIZ(dialogKey2);
                if (this.LIZ == null) {
                    C405700Foj c405700Foj = (C405700Foj) AnonymousClass0202.LIZ(C405700Foj.class, DialogFrequencySaveKeva.LIZ(dialogKey2));
                    if (c405700Foj != null && c405700Foj.LIZJ() >= 1) {
                        return false;
                    }
                    return true;
                }
                return super.LIZ(dialogKey2, false);
            }
        }.LIZ(dialogKey, false);
    }

    @Override // com.example.ug.explore.api.IDialogFrequencyService
    public final void LIZJ(DialogKey dialogKey) {
        Intrinsics.checkNotNullParameter(dialogKey, "dialogKey");
        C405700Foj c405700Foj = (C405700Foj) AnonymousClass0202.LIZ(C405700Foj.class, DialogFrequencySaveKeva.LIZ(dialogKey));
        if (c405700Foj != null) {
            HashSet<Long> hashSetLIZ = c405700Foj.LIZ();
            Intrinsics.checkNotNull(hashSetLIZ);
            hashSetLIZ.add(Long.valueOf(System.currentTimeMillis()));
            if (hashSetLIZ.size() >= 30) {
                hashSetLIZ.remove(Collections.min(hashSetLIZ));
            }
            c405700Foj.LIZLLL(c405700Foj.LIZJ() + 1);
            String json = GsonUtil.toJson(c405700Foj);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            Object value = DialogFrequencySaveKeva.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Keva) value).storeString(dialogKey.getValue(), json);
        }
    }

    @Override // com.example.ug.explore.api.IDialogFrequencyService
    public final boolean LIZ(DialogKey dialogKey, boolean z) {
        Intrinsics.checkNotNullParameter(dialogKey, "dialogKey");
        return new AbstractC2236331CYa() { // from class: X.18Bu
            {
                JsonObject jsonObject = DialogFrequencySettings.LIZ;
            }
        }.LIZ(dialogKey, z);
    }
}
