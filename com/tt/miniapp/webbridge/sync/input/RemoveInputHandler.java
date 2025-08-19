package com.tt.miniapp.webbridge.sync.input;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RemoveInputHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("tma_RemoveInputHandler", this.mArgs);
        try {
            BdpPool.postMain(new ALambdaS536S0200000_11(this, new JSONObject(this.mArgs), 156));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.inp.rem21", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_RemoveInputHandler", e.getStackTrace());
            callbackFailNativeException(e);
        }
        return CharacterUtils.empty();
    }
}
