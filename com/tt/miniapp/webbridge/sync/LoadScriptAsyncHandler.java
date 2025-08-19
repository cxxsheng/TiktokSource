package com.tt.miniapp.webbridge.sync;

import X.C0JQ4;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.frontendapiinterface.ApiCallResultHelper;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LoadScriptAsyncHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.C0JQ4
    public String act() {
        String path;
        try {
            path = new JSONObject(this.mArgs).optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LoadScriptAsync：");
            sb.append(path);
            BdpLogger.i("LoadScriptAsyncHandler", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.web1.sy.loa29", "act1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("LoadScriptAsyncHandler", Log.getStackTraceString(th));
            callbackFail(JsLoaderBase.LoadScriptErrorCode.INTERNAL_ERROR.getCode(), ApiCallResultHelper.generateThrowableExtraInfo(th), "F");
        }
        if (TextUtils.isEmpty(path)) {
            callbackFail(99, "path is invalid", "U");
            return CharacterUtils.empty();
        }
        BaseWebView webView = this.mRender.getWebView();
        if (webView instanceof NestWebView) {
            Intrinsics.checkNotNullExpressionValue(path, "path");
            Chain<N> map = ((NestWebView) webView).loadScriptAsync(path).map(new ALambdaS948S0100000_11(this, 662));
            final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 663);
            map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.webbridge.sync.LoadScriptAsyncHandler$act$$inlined$catch$1
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final R call(Throwable param, Flow flow) {
                    Function2 function2 = aLambdaS948S0100000_11;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return (R) function2.invoke(flow, param);
                }
            }).start();
        } else {
            callbackFail(JsLoaderBase.LoadScriptErrorCode.INTERNAL_ERROR.getCode(), "webView is invalid", "F");
        }
        return CharacterUtils.empty();
    }
}
