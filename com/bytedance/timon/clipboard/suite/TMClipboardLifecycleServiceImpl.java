package com.bytedance.timon.clipboard.suite;

import X.C1243460iM1;
import X.C1243510iM6;
import X.C1243720iMR;
import X.C1244730iO4;
import X.C1244740iO5;
import X.C833450Wg0;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.report.FeatInitialReporter;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public final class TMClipboardLifecycleServiceImpl implements ITMLifecycleService {
    public static volatile TMClipboardLifecycleServiceImpl LIZ;

    public static TMClipboardLifecycleServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (TMClipboardLifecycleServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TMClipboardLifecycleServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "clipboard_suite";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.BACKGROUND;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.MIDDLE;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        return C833450Wg0.LIZ(this);
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
        boolean asBoolean;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        C1244730iO4 c1244730iO4LJFF = C1244740iO5.LJFF(C1244740iO5.LIZ());
        if (c1244730iO4LJFF == null) {
            c1244730iO4LJFF = C1244740iO5.LJFF(C1244740iO5.LIZIZ());
        }
        try {
            jsonObjectLIZ = C1243460iM1.LIZ("cert_config");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.cli7.suite.TMClipboardLifecycleServiceImpl", "onConfigUpdate", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("dynamic_update")) != null) {
            asBoolean = jsonElement.getAsBoolean();
        } else {
            asBoolean = true;
        }
        if (c1244730iO4LJFF != null && asBoolean) {
            C1244740iO5.LIZJ = c1244730iO4LJFF;
        }
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) {
        TimonClipboardSuite.LJIIL.getClass();
        if (TimonClipboardSuite.LJ()) {
            C1243720iMR.LJFF("start initAfterTimonInit after timon init");
            C1244730iO4 c1244730iO4LJFF = C1244740iO5.LJFF(C1244740iO5.LIZIZ());
            if (c1244730iO4LJFF != null) {
                C1244740iO5.LIZJ = c1244730iO4LJFF;
            }
        }
        FeatInitialReporter.LIZJ("clipboard", "4.0.6");
    }
}
