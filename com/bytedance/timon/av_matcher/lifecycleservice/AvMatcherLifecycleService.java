package com.bytedance.timon.av_matcher.lifecycleservice;

import X.C1243510iM6;
import X.C1246300iQb;
import X.C833450Wg0;
import android.app.Application;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public final class AvMatcherLifecycleService implements ITMLifecycleService {
    public static volatile AvMatcherLifecycleService LIZ;

    public static AvMatcherLifecycleService LIZIZ() {
        if (LIZ == null) {
            synchronized (AvMatcherLifecycleService.class) {
                if (LIZ == null) {
                    LIZ = new AvMatcherLifecycleService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "av_matcher";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.BACKGROUND;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.HIGH;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        if (C833450Wg0.LIZ(this)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) {
        if (C1246300iQb.LIZIZ) {
            C1246300iQb.LIZ(application);
        }
    }
}
