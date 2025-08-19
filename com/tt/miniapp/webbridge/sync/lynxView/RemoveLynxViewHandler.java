package com.tt.miniapp.webbridge.sync.lynxView;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RemoveLynxViewHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.C0JQ4
    public String act() {
        Integer numValueOf;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderId: ");
        WebViewManager.IRender iRender = this.mRender;
        if (iRender != null) {
            numValueOf = Integer.valueOf(iRender.getWebViewId());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" mArgs: ");
        sb.append(this.mArgs);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("RemoveLynxCardHandler", objArr);
        try {
            BdpPool.postMain(new ALambdaS536S0200000_11(this, new JSONObject(this.mArgs), 159));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.lyn20.rem30", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("RemoveLynxCardHandler", e.getStackTrace());
            callbackFailNativeException(e);
        }
        return CharacterUtils.empty();
    }
}
