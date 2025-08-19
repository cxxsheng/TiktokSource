package com.bytedance.timon_monitor_impl.call.stastics;

import android.content.Context;
import com.bytedance.helios.api.consumer.EventHandler;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;

/* loaded from: classes21.dex */
public final class ApiStatisticsEventHandler implements EventHandler {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.helios.api.consumer.EventHandler
    public final int stage() {
        return 5;
    }

    public ApiStatisticsEventHandler(Context context) {
    }

    @Override // com.bytedance.helios.api.consumer.EventHandler
    public final void LIZ(PrivacyEventLegacy privacyEventLegacy) {
        String str = privacyEventLegacy.f7556X;
        int iHashCode = str.hashCode();
        if (iHashCode != -1679166229) {
            if (iHashCode == -865545071 && str.equals("SensitiveApiInterceptException")) {
                ActionSender.LIZ(Companion.LIZ(privacyEventLegacy, true), null);
                return;
            }
            return;
        }
        if (!str.equals("SensitiveApiException")) {
            return;
        }
        ActionSender.LIZ(Companion.LIZ(privacyEventLegacy, false), null);
    }

    public static final class Companion {
        public static int LIZIZ(int i) {
            if (i == -4) {
                return -1;
            }
            if (i == -2 || i == -1) {
                return 3;
            }
            return i != 0 ? 0 : 4;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0134  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static X.C1244790iOA LIZ(com.bytedance.helios.api.consumer.PrivacyEventLegacy r46, boolean r47) {
            /*
                Method dump skipped, instructions count: 469
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon_monitor_impl.call.stastics.ApiStatisticsEventHandler.Companion.LIZ(com.bytedance.helios.api.consumer.PrivacyEventLegacy, boolean):X.0iOA");
        }
    }
}
