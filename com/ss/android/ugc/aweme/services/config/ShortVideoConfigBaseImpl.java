package com.ss.android.ugc.aweme.services.config;

import X.C0RZH;
import X.C0RZI;
import X.C0U9C;
import X.C1FEY;
import X.C2317371Fga;
import X.C701690RXo;
import X.C765350TtS;
import android.app.Activity;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.services.IShortVideoConfig;
import java.util.Iterator;

/* loaded from: classes46.dex */
public abstract class ShortVideoConfigBaseImpl implements IShortVideoConfig {
    @Override // com.ss.android.ugc.aweme.services.IShortVideoConfig
    public long maxRecordingTime() {
        return 15000L;
    }

    @Override // com.ss.android.ugc.aweme.services.IShortVideoConfig
    public long maxStitchVideoTime() {
        return 60000L;
    }

    @Override // com.ss.android.ugc.aweme.services.IShortVideoConfig
    public boolean isAllowReopenRecord() {
        return C0RZI.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IShortVideoConfig
    public boolean getUsingOnline() {
        boolean z = C0U9C.LIZ;
        return C0U9C.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IShortVideoConfig
    public boolean isRecording() {
        return C0RZI.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.IShortVideoConfig
    public long maxDuetVideoTime() {
        return C1FEY.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.IShortVideoConfig
    public boolean isHookLibrary() {
        return C765350TtS.LIZ.getBoolean("key_ve_hook_switch", false);
    }

    @Override // com.ss.android.ugc.aweme.services.IShortVideoConfig
    public boolean isCallingInFloatWindowEnable() {
        Iterator<Activity> it = C2317371Fga.LJJIJ.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                Activity next = it.next();
                if ((next instanceof C0RZH) && ((C0RZH) next).isRecording()) {
                    break;
                }
            } else {
                if (ToolVideoRecordFragment.LIZ() && C2317371Fga.LJJIJIL) {
                    return false;
                }
                if (!isRecording() || !C701690RXo.LJ().LJIIJ) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.IShortVideoConfig
    public void enableHookLibrary(boolean z) {
        C765350TtS.LIZ.storeBoolean("key_ve_hook_switch", z);
        if (z) {
            C765350TtS.LIZ();
        }
    }
}
