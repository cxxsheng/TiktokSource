package com.bytedance.nita;

import X.C20344114cG;
import X.InterfaceC2305591F6k;
import android.content.Context;
import android.os.Handler;
import com.bytedance.nita.api.INitaMonitor;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes37.dex */
public final class NitaConfigServiceDefault implements INitaConfigService {
    public final C20344114cG LIZ = new InterfaceC2305591F6k() { // from class: X.14cG
        @Override // X.InterfaceC2305591F6k
        public final boolean enable() {
            return false;
        }

        @Override // X.InterfaceC2305591F6k
        public final boolean intercept(String str, Context context) {
            return true;
        }
    };

    @Override // com.bytedance.nita.INitaConfigService
    public final boolean disablePreCreate() {
        return false;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public final Context getContext() {
        return null;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public final boolean getForceAutoClear() {
        return false;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public final Handler getInflateHandler() {
        return null;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public final INitaMonitor getNitaMonitor() {
        return null;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public final Executor getWorkers() {
        return null;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public final int isOpt() {
        return 0;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public final Boolean getDebug() {
        return Boolean.FALSE;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public final InterfaceC2305591F6k getViewTagInterceptor() {
        return this.LIZ;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public final Map<String, Object> getConfigMap() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("key_relay_timeout", Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT)));
    }
}
