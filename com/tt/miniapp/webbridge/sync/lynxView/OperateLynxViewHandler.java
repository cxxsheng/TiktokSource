package com.tt.miniapp.webbridge.sync.lynxView;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class OperateLynxViewHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        JSONObject jSONObject;
        String embedId;
        Integer numValueOf;
        BaseAppComponent componentV1;
        if (DebugUtil.DEBUG) {
            BdpLogger.i("OperateLynxViewHandler", this.mArgs);
        }
        try {
            jSONObject = new JSONObject(this.mArgs);
            embedId = jSONObject.optString("embedId");
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OperateLynxView webId: ");
            WebViewManager.IRender iRender = this.mRender;
            if (iRender != null) {
                numValueOf = Integer.valueOf(iRender.getWebViewId());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", embedId: ");
            sb.append(embedId);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i("OperateLynxViewHandler", objArr);
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            Intrinsics.checkNotNullExpressionValue(embedId, "embedId");
            componentV1 = nativeComponentService.getComponentV1(embedId);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.lyn20.ope101", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            callbackFailNativeException(e);
        }
        if (componentV1 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("can't find embedId: ");
            sb2.append(embedId);
            BdpLogger.e("OperateLynxViewHandler", StringBuilderCache.release(sb2));
            return CharacterUtils.empty();
        }
        if (componentV1.getComponentName() != null && !Intrinsics.areEqual(componentV1.getComponentName(), "lynxView")) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("embedId is not lynxComponent ");
            sb3.append(embedId);
            sb3.append(' ');
            sb3.append(componentV1.getComponentName());
            BdpLogger.e("OperateLynxViewHandler", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("embedId is not lynxComponent ");
            sb4.append(embedId);
            sb4.append(' ');
            sb4.append(componentV1.getComponentName());
            callbackFailInternalError(StringBuilderCache.release(sb4));
            return CharacterUtils.empty();
        }
        BdpPool.postMain(new ALambdaS536S0200000_11(componentV1, jSONObject, 158));
        return CharacterUtils.empty();
    }
}
