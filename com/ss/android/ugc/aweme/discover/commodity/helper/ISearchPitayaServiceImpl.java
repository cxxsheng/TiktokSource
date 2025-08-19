package com.ss.android.ugc.aweme.discover.commodity.helper;

import X.C1164630gIs;
import X.C1168290gOm;
import X.C894550YwM;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.commercialize.ecom.ISearchPitayaService;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ISearchPitayaServiceImpl implements ISearchPitayaService {
    public static volatile ISearchPitayaServiceImpl LJ;
    public final String LIZ = "update_pitaya_upload_info";
    public final String LIZIZ = "pitaya_upload_info";
    public final String LIZJ = "entrance";
    public final String LIZLLL = "intermediate_state_square";

    public static ISearchPitayaServiceImpl LIZIZ() {
        if (LJ == null) {
            synchronized (ISearchPitayaServiceImpl.class) {
                if (LJ == null) {
                    LJ = new ISearchPitayaServiceImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.ecom.ISearchPitayaService
    public final void LIZ(final JSONObject message) {
        Intrinsics.checkNotNullParameter(message, "message");
        CachalotContext cachalotContext = C1168290gOm.LIZ;
        if (cachalotContext != null) {
            cachalotContext.LJI(new C894550YwM(new IEvent(this, message) { // from class: X.0gOn
                public final String LIZ;
                public final JSONObject LIZIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return this.LIZ;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZIZ;
                }

                {
                    this.LIZ = this.LIZ;
                    this.LIZIZ = message;
                }
            }));
        }
        if (Intrinsics.areEqual(message.optString(this.LIZJ), this.LIZLLL)) {
            C1164630gIs.g = JSONObjectProtectorUtils.getString(message, this.LIZIZ);
        }
    }
}
