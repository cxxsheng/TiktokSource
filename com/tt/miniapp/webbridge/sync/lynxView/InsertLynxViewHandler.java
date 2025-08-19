package com.tt.miniapp.webbridge.sync.lynxView;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.lynx.BdpBulletService;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InsertLynxViewHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.C0JQ4
    public String act() {
        Integer numValueOf;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderID: ");
        WebViewManager.IRender iRender = this.mRender;
        if (iRender != null) {
            numValueOf = Integer.valueOf(iRender.getWebViewId());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("InsertLynxViewHandler", objArr);
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).ensureEnvInit(getAppContext().getApplicationContext());
            BdpPool.postMain(new ALambdaS536S0200000_11(this, jSONObject, 157));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.lyn20.ins24", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            callbackFailNativeException(e);
        }
        return CharacterUtils.empty();
    }
}
